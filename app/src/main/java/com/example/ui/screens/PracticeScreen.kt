package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowDownward
import androidx.compose.material.icons.rounded.ArrowUpward
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.HourglassTop
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.TradeAction
import com.example.ui.components.LevelBadge
import com.example.ui.components.TradingChartCanvas
import com.example.ui.theme.LocalTradingColors
import com.example.ui.viewmodel.AcademyUiState

@Composable
fun PracticeScreen(
    state: AcademyUiState,
    onSimDecision: (TradeAction) -> Unit,
    onNextSim: () -> Unit,
    onSelectQuizOption: (Int) -> Unit,
    onNextQuizQuestion: () -> Unit,
    onRestartQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val tabs = listOf("Chart Simulator", "Hinglish Quiz")

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Practice Arena",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        tabs.forEachIndexed { index, title ->
                            SegmentedButton(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                shape = SegmentedButtonDefaults.itemShape(index = index, count = tabs.size),
                                modifier = Modifier.testTag("practice_tab_$index")
                            ) {
                                Text(title, style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            }

            if (selectedTab == 0) {
                item {
                    SimulatorContent(
                        state = state,
                        onSimDecision = onSimDecision,
                        onNextSim = onNextSim
                    )
                }
            } else {
                item {
                    QuizContent(
                        state = state,
                        onSelectOption = onSelectQuizOption,
                        onNextQuestion = onNextQuizQuestion,
                        onRestart = onRestartQuiz
                    )
                }
            }
        }
    }
}

@Composable
private fun SimulatorContent(
    state: AcademyUiState,
    onSimDecision: (TradeAction) -> Unit,
    onNextSim: () -> Unit
) {
    val tradingColors = LocalTradingColors.current
    val sims = state.simulations
    val simState = state.simulatorState
    val scenario = sims.getOrNull(simState.scenarioIndex % sims.size.coerceAtLeast(1))

    if (scenario == null) {
        Text("Is mode mein koi simulation available nahi hai.")
        return
    }

    val allCandles = scenario.setupCandles + scenario.outcomeCandles

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        // Score Strip
        Surface(
            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f),
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Setup ${simState.scenarioIndex + 1} of ${sims.size}",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "Accuracy: ${simState.wins}/${simState.attempts} Trades",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }

        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    1.dp,
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
                    MaterialTheme.shapes.large
                )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = scenario.symbolTag,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    LevelBadge(level = scenario.level)
                }

                Text(
                    text = scenario.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                TradingChartCanvas(
                    candles = allCandles,
                    supportLevel = scenario.supportLine,
                    resistanceLevel = scenario.resistanceLine,
                    outcomeStartIndex = scenario.setupCandles.size,
                    showOutcome = simState.revealedOutcome,
                    height = 210.dp
                )

                Text(
                    text = scenario.setupDescription,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (!simState.revealedOutcome) {
                    Text(
                        text = "Aapka Faisla Kya Hoga?",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = { onSimDecision(TradeAction.BUY) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = tradingColors.bull,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("sim_buy_button")
                        ) {
                            Icon(Icons.Rounded.ArrowUpward, contentDescription = null)
                            Text(" BUY", style = MaterialTheme.typography.labelLarge)
                        }

                        Button(
                            onClick = { onSimDecision(TradeAction.SELL) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = tradingColors.bear,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("sim_sell_button")
                        ) {
                            Icon(Icons.Rounded.ArrowDownward, contentDescription = null)
                            Text(" SELL", style = MaterialTheme.typography.labelLarge)
                        }
                    }

                    OutlinedButton(
                        onClick = { onSimDecision(TradeAction.WAIT) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("sim_wait_button")
                    ) {
                        Icon(Icons.Rounded.HourglassTop, contentDescription = null)
                        Text("  WAIT (No Trade Zone)", style = MaterialTheme.typography.labelLarge)
                    }
                }

                AnimatedVisibility(visible = simState.revealedOutcome) {
                    val isCorrect = simState.userAction == scenario.bestAction
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Surface(
                            color = if (isCorrect) {
                                MaterialTheme.colorScheme.primaryContainer
                            } else {
                                MaterialTheme.colorScheme.errorContainer
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = if (isCorrect) {
                                        "Zabardast Trade Call! (${scenario.bestAction.label})"
                                    } else {
                                        "Seekhne Ka Mauka! Sahi Call: ${scenario.bestAction.label}"
                                    },
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (isCorrect) {
                                        MaterialTheme.colorScheme.onPrimaryContainer
                                    } else {
                                        MaterialTheme.colorScheme.onErrorContainer
                                    }
                                )
                                Text(
                                    text = scenario.explanation,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            MetricMiniBox("Entry", scenario.entryPriceLabel, Modifier.weight(1f))
                            MetricMiniBox("Stop-Loss", scenario.slPriceLabel, Modifier.weight(1f))
                            MetricMiniBox("Target", scenario.targetPriceLabel, Modifier.weight(1f))
                        }

                        Button(
                            onClick = onNextSim,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("sim_next_button")
                        ) {
                            Text("Agla Chart Setup Dekho", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MetricMiniBox(label: String, value: String, modifier: Modifier = Modifier) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(10.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
private fun QuizContent(
    state: AcademyUiState,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onRestart: () -> Unit
) {
    val questions = state.quizQuestions
    val quiz = state.quizState

    if (questions.isEmpty()) {
        Text("Koi quiz question available nahi hai.")
        return
    }

    if (quiz.isFinished) {
        val percent = ((quiz.correctCount.toFloat() / questions.size) * 100).toInt()
        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    1.dp,
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.5f),
                    MaterialTheme.shapes.large
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.EmojiEvents,
                    contentDescription = "Quiz complete",
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(bottom = 4.dp)
                )
                Text(
                    text = "Quiz Complete!",
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = "${quiz.correctCount} / ${questions.size} Sahi ($percent%)",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = if (percent >= 75) {
                        "Shandaar! Aapke trading fundamentals solid ho rahe hain."
                    } else {
                        "Acchi koshish! Ek baar lessons aur chart bible revise karke dobara try karo."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Button(
                    onClick = onRestart,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quiz_restart_button")
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null)
                    Text("  Dobara Quiz Khelo", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
        return
    }

    val question = questions[quiz.currentIndex.coerceAtMost(questions.lastIndex)]
    val progress = (quiz.currentIndex + 1).toFloat() / questions.size

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Question ${quiz.currentIndex + 1} of ${questions.size}",
                style = MaterialTheme.typography.labelLarge
            )
            LevelBadge(level = question.level)
        }

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(4.dp))
        )

        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    1.dp,
                    MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
                    MaterialTheme.shapes.large
                )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = question.question,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (!question.candles.isNullOrEmpty()) {
                    TradingChartCanvas(
                        candles = question.candles,
                        height = 140.dp
                    )
                }

                question.options.forEachIndexed { idx, optionText ->
                    val isSelected = quiz.selectedOptionIndex == idx
                    val isAnswered = quiz.selectedOptionIndex != null
                    val isCorrectOption = idx == question.correctIndex

                    val containerColor = when {
                        !isAnswered -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.65f)
                        isCorrectOption -> MaterialTheme.colorScheme.primaryContainer
                        isSelected && !isCorrectOption -> MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                    }

                    Surface(
                        onClick = { onSelectOption(idx) },
                        enabled = !isAnswered,
                        color = containerColor,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("quiz_option_$idx")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = optionText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            if (isAnswered && isCorrectOption) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "Correct option",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }

                AnimatedVisibility(visible = quiz.selectedOptionIndex != null) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Surface(
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = question.explanation,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                        Button(
                            onClick = onNextQuestion,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quiz_next_button")
                        ) {
                            Text(
                                text = if (quiz.currentIndex + 1 >= questions.size) "Result Dekho" else "Agla Sawaal",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        }
    }
}
