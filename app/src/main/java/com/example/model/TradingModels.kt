package com.example.model

enum class SkillLevel(val label: String, val hinglishDesc: String) {
    BOTH("Both", "Beginner + Pro dono tracks"),
    BEGINNER("Beginner", "Zero se basics seekho"),
    PRO("Pro", "Price action & risk mastery")
}

enum class ThemePreference(val label: String) {
    DARK("Dark"),
    LIGHT("Light"),
    SYSTEM("System")
}

enum class SignalBias(val label: String) {
    BULLISH("Bullish • Upward"),
    BEARISH("Bearish • Downward"),
    NEUTRAL("Indecision • Wait")
}

enum class PatternCategory(val label: String) {
    CANDLESTICK("Candlesticks"),
    CHART("Chart Patterns")
}

enum class TradeAction(val label: String) {
    BUY("BUY (Long)"),
    SELL("SELL (Short)"),
    WAIT("WAIT (No Trade)")
}

data class CandleData(
    val open: Float,
    val high: Float,
    val low: Float,
    val close: Float
) {
    val isBullish: Boolean get() = close >= open
}

data class LessonSection(
    val heading: String,
    val body: String
)

data class LessonItem(
    val id: String,
    val moduleId: String,
    val title: String,
    val subtitle: String,
    val level: SkillLevel,
    val durationMinutes: Int,
    val sections: List<LessonSection>,
    val keyTakeaways: List<String>,
    val proTip: String,
    val previewCandles: List<CandleData> = emptyList(),
    val supportLevel: Float? = null,
    val resistanceLevel: Float? = null
)

data class CourseModule(
    val id: String,
    val title: String,
    val subtitle: String,
    val level: SkillLevel,
    val badge: String,
    val lessons: List<LessonItem>
)

data class PatternCard(
    val id: String,
    val name: String,
    val hinglishTitle: String,
    val category: PatternCategory,
    val bias: SignalBias,
    val level: SkillLevel,
    val candles: List<CandleData>,
    val supportLine: Float? = null,
    val resistanceLine: Float? = null,
    val psychology: String,
    val entryRule: String,
    val stopLossRule: String,
    val mistakeToAvoid: String
)

data class QuizQuestion(
    val id: String,
    val question: String,
    val level: SkillLevel,
    val candles: List<CandleData>? = null,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class SimulationScenario(
    val id: String,
    val title: String,
    val symbolTag: String,
    val timeframe: String,
    val level: SkillLevel,
    val setupDescription: String,
    val setupCandles: List<CandleData>,
    val outcomeCandles: List<CandleData>,
    val supportLine: Float,
    val resistanceLine: Float,
    val bestAction: TradeAction,
    val entryPriceLabel: String,
    val slPriceLabel: String,
    val targetPriceLabel: String,
    val explanation: String
)

data class GlossaryTerm(
    val term: String,
    val fullForm: String,
    val category: String,
    val meaning: String,
    val example: String
)
