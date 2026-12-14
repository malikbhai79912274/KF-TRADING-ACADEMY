package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AcademyCurriculumData
import com.example.data.AcademyPracticeData
import com.example.data.UserPrefsState
import com.example.data.UserPreferencesRepository
import com.example.model.CourseModule
import com.example.model.GlossaryTerm
import com.example.model.LessonItem
import com.example.model.PatternCard
import com.example.model.PatternCategory
import com.example.model.QuizQuestion
import com.example.model.SimulationScenario
import com.example.model.SkillLevel
import com.example.model.ThemePreference
import com.example.model.TradeAction
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.roundToInt

data class QuizUiState(
    val currentIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val correctCount: Int = 0,
    val isFinished: Boolean = false
)

data class SimulatorUiState(
    val scenarioIndex: Int = 0,
    val userAction: TradeAction? = null,
    val revealedOutcome: Boolean = false,
    val wins: Int = 0,
    val attempts: Int = 0
)

data class CalculatorUiState(
    val capitalInput: String = "50000",
    val riskPercentInput: String = "1.5",
    val entryPriceInput: String = "250",
    val stopLossInput: String = "240",
    val targetPriceInput: String = "275"
) {
    val capital: Double get() = capitalInput.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
    val riskPercent: Double get() = riskPercentInput.toDoubleOrNull()?.coerceIn(0.0, 100.0) ?: 0.0
    val entryPrice: Double get() = entryPriceInput.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
    val stopLoss: Double get() = stopLossInput.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0
    val targetPrice: Double get() = targetPriceInput.toDoubleOrNull()?.coerceAtLeast(0.0) ?: 0.0

    val riskPerShare: Double get() = abs(entryPrice - stopLoss)
    val rewardPerShare: Double get() = abs(targetPrice - entryPrice)
    val maxRiskRupees: Double get() = capital * (riskPercent / 100.0)
    val recommendedQty: Int
        get() = if (riskPerShare > 0.0) floor(maxRiskRupees / riskPerShare).toInt() else 0
    val positionValue: Double get() = recommendedQty * entryPrice
    val potentialProfit: Double get() = recommendedQty * rewardPerShare
    val actualRiskRupees: Double get() = recommendedQty * riskPerShare
    val riskRewardRatio: Double
        get() = if (riskPerShare > 0.0) rewardPerShare / riskPerShare else 0.0
    val isValidSetup: Boolean
        get() = capital > 0 && entryPrice > 0 && riskPerShare > 0 && rewardPerShare > 0 &&
            ((entryPrice > stopLoss && targetPrice > entryPrice) ||
                (entryPrice < stopLoss && targetPrice < entryPrice))
}

data class AcademyUiState(
    val prefs: UserPrefsState = UserPrefsState(),
    val modules: List<CourseModule> = emptyList(),
    val patterns: List<PatternCard> = emptyList(),
    val selectedPatternCategory: PatternCategory? = null,
    val quizQuestions: List<QuizQuestion> = emptyList(),
    val quizState: QuizUiState = QuizUiState(),
    val simulations: List<SimulationScenario> = emptyList(),
    val simulatorState: SimulatorUiState = SimulatorUiState(),
    val calculatorState: CalculatorUiState = CalculatorUiState(),
    val glossaryQuery: String = "",
    val glossaryTerms: List<GlossaryTerm> = emptyList()
)

class AcademyViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = UserPreferencesRepository(application.applicationContext)

    private val patternCategoryFilter = MutableStateFlow<PatternCategory?>(null)
    private val quizState = MutableStateFlow(QuizUiState())
    private val simulatorState = MutableStateFlow(SimulatorUiState())
    private val calculatorState = MutableStateFlow(CalculatorUiState())
    private val glossaryQuery = MutableStateFlow("")

    val uiState: StateFlow<AcademyUiState> = combine(
        prefsRepo.userPrefs,
        patternCategoryFilter,
        quizState,
        simulatorState,
        calculatorState,
        glossaryQuery
    ) { values ->
        val prefs = values[0] as UserPrefsState
        val catFilter = values[1] as PatternCategory?
        val quiz = values[2] as QuizUiState
        val sim = values[3] as SimulatorUiState
        val calc = values[4] as CalculatorUiState
        val query = values[5] as String

        val level = prefs.skillLevel
        val filteredModules = AcademyCurriculumData.modules.mapNotNull { module ->
            val matchingLessons = module.lessons.filter { lessonMatchesLevel(it.level, level) }
            if (matchingLessons.isEmpty()) null else module.copy(lessons = matchingLessons)
        }

        val filteredPatterns = AcademyCurriculumData.patterns.filter { pattern ->
            lessonMatchesLevel(pattern.level, level) &&
                (catFilter == null || pattern.category == catFilter)
        }

        val filteredQuiz = AcademyPracticeData.quizQuestions.filter {
            lessonMatchesLevel(it.level, level)
        }

        val filteredSims = AcademyPracticeData.simulations.filter {
            lessonMatchesLevel(it.level, level)
        }

        val filteredGlossary = AcademyPracticeData.glossaryTerms.filter { term ->
            query.isBlank() ||
                term.term.contains(query, ignoreCase = true) ||
                term.fullForm.contains(query, ignoreCase = true) ||
                term.meaning.contains(query, ignoreCase = true)
        }

        AcademyUiState(
            prefs = prefs,
            modules = filteredModules,
            patterns = filteredPatterns,
            selectedPatternCategory = catFilter,
            quizQuestions = filteredQuiz,
            quizState = quiz,
            simulations = filteredSims,
            simulatorState = sim,
            calculatorState = calc,
            glossaryQuery = query,
            glossaryTerms = filteredGlossary
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AcademyUiState(
            modules = AcademyCurriculumData.modules,
            patterns = AcademyCurriculumData.patterns,
            quizQuestions = AcademyPracticeData.quizQuestions,
            simulations = AcademyPracticeData.simulations,
            glossaryTerms = AcademyPracticeData.glossaryTerms
        )
    )

    private fun lessonMatchesLevel(itemLevel: SkillLevel, selectedMode: SkillLevel): Boolean {
        return when (selectedMode) {
            SkillLevel.BOTH -> true
            SkillLevel.BEGINNER -> itemLevel == SkillLevel.BEGINNER || itemLevel == SkillLevel.BOTH
            SkillLevel.PRO -> itemLevel == SkillLevel.PRO || itemLevel == SkillLevel.BOTH
        }
    }

    fun setSkillLevel(level: SkillLevel) {
        viewModelScope.launch {
            prefsRepo.setSkillLevel(level)
            quizState.value = QuizUiState()
            simulatorState.value = SimulatorUiState()
        }
    }

    fun setThemePreference(theme: ThemePreference) {
        viewModelScope.launch {
            prefsRepo.setThemePreference(theme)
        }
    }

    fun toggleLessonCompleted(lessonId: String) {
        viewModelScope.launch {
            prefsRepo.toggleLessonCompleted(lessonId)
        }
    }

    fun markLessonCompleted(lessonId: String) {
        viewModelScope.launch {
            prefsRepo.markLessonCompleted(lessonId)
        }
    }

    fun setPatternCategoryFilter(category: PatternCategory?) {
        patternCategoryFilter.value = category
    }

    fun findLesson(lessonId: String): LessonItem? {
        return AcademyCurriculumData.modules.flatMap { it.lessons }.firstOrNull { it.id == lessonId }
    }

    fun selectQuizOption(optionIndex: Int) {
        val questions = uiState.value.quizQuestions
        val current = quizState.value
        if (current.selectedOptionIndex != null || current.isFinished) return
        val question = questions.getOrNull(current.currentIndex) ?: return
        val isCorrect = optionIndex == question.correctIndex
        quizState.update {
            it.copy(
                selectedOptionIndex = optionIndex,
                correctCount = if (isCorrect) it.correctCount + 1 else it.correctCount
            )
        }
    }

    fun nextQuizQuestion() {
        val questions = uiState.value.quizQuestions
        val current = quizState.value
        if (current.currentIndex + 1 >= questions.size) {
            val scorePct = if (questions.isNotEmpty()) {
                ((current.correctCount.toFloat() / questions.size) * 100f).roundToInt()
            } else 0
            quizState.update { it.copy(isFinished = true) }
            viewModelScope.launch {
                prefsRepo.updateBestQuizScore(scorePct)
            }
        } else {
            quizState.update {
                it.copy(
                    currentIndex = it.currentIndex + 1,
                    selectedOptionIndex = null
                )
            }
        }
    }

    fun restartQuiz() {
        quizState.value = QuizUiState()
    }

    fun submitSimulationDecision(action: TradeAction) {
        val sims = uiState.value.simulations
        val current = simulatorState.value
        if (current.revealedOutcome) return
        val scenario = sims.getOrNull(current.scenarioIndex) ?: return
        val isWin = action == scenario.bestAction
        simulatorState.update {
            it.copy(
                userAction = action,
                revealedOutcome = true,
                wins = if (isWin) it.wins + 1 else it.wins,
                attempts = it.attempts + 1
            )
        }
    }

    fun nextSimulation() {
        val sims = uiState.value.simulations
        if (sims.isEmpty()) return
        simulatorState.update {
            val nextIdx = (it.scenarioIndex + 1) % sims.size
            it.copy(
                scenarioIndex = nextIdx,
                userAction = null,
                revealedOutcome = false
            )
        }
    }

    fun updateCalculator(
        capital: String? = null,
        riskPercent: String? = null,
        entryPrice: String? = null,
        stopLoss: String? = null,
        targetPrice: String? = null
    ) {
        calculatorState.update { current ->
            current.copy(
                capitalInput = capital ?: current.capitalInput,
                riskPercentInput = riskPercent ?: current.riskPercentInput,
                entryPriceInput = entryPrice ?: current.entryPriceInput,
                stopLossInput = stopLoss ?: current.stopLossInput,
                targetPriceInput = targetPrice ?: current.targetPriceInput
            )
        }
    }

    fun updateGlossaryQuery(query: String) {
        glossaryQuery.value = query
    }
}
