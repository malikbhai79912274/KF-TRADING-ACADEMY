package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.model.CandleData
import com.example.model.SignalBias
import com.example.model.SkillLevel
import com.example.ui.theme.LocalTradingColors
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min

@Composable
fun TradingChartCanvas(
    candles: List<CandleData>,
    modifier: Modifier = Modifier,
    height: Dp = 180.dp,
    supportLevel: Float? = null,
    resistanceLevel: Float? = null,
    outcomeStartIndex: Int? = null,
    showOutcome: Boolean = true
) {
    val tradingColors = LocalTradingColors.current
    val surfaceColor = tradingColors.chartCanvasBg
    val gridColor = tradingColors.chartGrid
    val outlineColor = MaterialTheme.colorScheme.outline

    val visibleCount = if (outcomeStartIndex != null && !showOutcome) {
        outcomeStartIndex.coerceAtMost(candles.size)
    } else {
        candles.size
    }

    val outcomeAlpha by animateFloatAsState(
        targetValue = if (showOutcome) 1f else 0f,
        animationSpec = tween(durationMillis = 450, easing = FastOutSlowInEasing),
        label = "outcomeAlpha"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(16.dp))
            .background(surfaceColor)
            .border(1.dp, outlineColor.copy(alpha = 0.5f), RoundedCornerShape(16.dp))
    ) {
        Canvas(
            modifier = Modifier
                .matchParentSize()
                .padding(horizontal = 14.dp, vertical = 12.dp)
        ) {
            val w = size.width
            val h = size.height

            // Grid lines
            val gridSteps = 4
            for (i in 0..gridSteps) {
                val y = h * (i / gridSteps.toFloat())
                drawLine(
                    color = gridColor.copy(alpha = 0.65f),
                    start = Offset(0f, y),
                    end = Offset(w, y),
                    strokeWidth = 1.dp.toPx()
                )
            }

            // Support line
            if (supportLevel != null) {
                val y = h * (1f - supportLevel.coerceIn(0.05f, 0.95f))
                drawLine(
                    color = tradingColors.bull.copy(alpha = 0.75f),
                    start = Offset(0f, y),
                    end = Offset(w, y),
                    strokeWidth = 1.5.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
                )
            }

            // Resistance line
            if (resistanceLevel != null) {
                val y = h * (1f - resistanceLevel.coerceIn(0.05f, 0.95f))
                drawLine(
                    color = tradingColors.gold.copy(alpha = 0.85f),
                    start = Offset(0f, y),
                    end = Offset(w, y),
                    strokeWidth = 1.5.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f), 0f)
                )
            }

            if (candles.isEmpty()) return@Canvas

            val totalSlots = candles.size.coerceAtLeast(4)
            val slotWidth = w / totalSlots
            val bodyWidth = (slotWidth * 0.52f).coerceIn(8.dp.toPx(), 28.dp.toPx())
            val wickWidth = 2.dp.toPx()

            // Vertical divider before outcome candles in simulator mode
            if (outcomeStartIndex != null && outcomeStartIndex in 1 until totalSlots) {
                val divX = slotWidth * outcomeStartIndex
                drawLine(
                    color = outlineColor.copy(alpha = 0.7f),
                    start = Offset(divX, 0f),
                    end = Offset(divX, h),
                    strokeWidth = 1.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f), 0f)
                )
            }

            for (index in 0 until visibleCount) {
                val c = candles[index]
                val isOutcomeCandle = outcomeStartIndex != null && index >= outcomeStartIndex
                val alpha = if (isOutcomeCandle) outcomeAlpha else 1f
                if (alpha <= 0.02f) continue

                val baseColor = if (c.isBullish) tradingColors.bull else tradingColors.bear
                val candleColor = baseColor.copy(alpha = alpha)

                val centerX = slotWidth * index + slotWidth / 2f
                val highY = h * (1f - c.high.coerceIn(0.02f, 0.98f))
                val lowY = h * (1f - c.low.coerceIn(0.02f, 0.98f))
                val openY = h * (1f - c.open.coerceIn(0.02f, 0.98f))
                val closeY = h * (1f - c.close.coerceIn(0.02f, 0.98f))

                // Wick
                drawLine(
                    color = candleColor,
                    start = Offset(centerX, highY),
                    end = Offset(centerX, lowY),
                    strokeWidth = wickWidth
                )

                // Body
                val topY = min(openY, closeY)
                val rawBodyH = abs(closeY - openY)
                val bodyH = max(rawBodyH, 3.dp.toPx())
                drawRoundRect(
                    color = candleColor,
                    topLeft = Offset(centerX - bodyWidth / 2f, topY),
                    size = Size(bodyWidth, bodyH),
                    cornerRadius = CornerRadius(3.dp.toPx(), 3.dp.toPx())
                )

                if (isOutcomeCandle) {
                    drawRoundRect(
                        color = candleColor.copy(alpha = alpha * 0.4f),
                        topLeft = Offset(centerX - bodyWidth / 2f - 2.dp.toPx(), topY - 2.dp.toPx()),
                        size = Size(bodyWidth + 4.dp.toPx(), bodyH + 4.dp.toPx()),
                        cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx()),
                        style = Stroke(width = 1.dp.toPx())
                    )
                }
            }
        }

        // Optional subtle legend inside chart corners
        if (supportLevel != null || resistanceLevel != null) {
            Row(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (resistanceLevel != null) {
                    ChartLegendTag(label = "RES", color = tradingColors.gold)
                }
                if (supportLevel != null) {
                    ChartLegendTag(label = "SUP", color = tradingColors.bull)
                }
            }
        }
    }
}

@Composable
private fun ChartLegendTag(label: String, color: androidx.compose.ui.graphics.Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.85f))
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun LevelBadge(level: SkillLevel, modifier: Modifier = Modifier) {
    val (bg, fg) = when (level) {
        SkillLevel.BEGINNER -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        SkillLevel.PRO -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        SkillLevel.BOTH -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
    }
    Surface(
        color = bg,
        shape = RoundedCornerShape(8.dp),
        modifier = modifier
    ) {
        Text(
            text = level.label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = fg,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

@Composable
fun BiasBadge(bias: SignalBias, modifier: Modifier = Modifier) {
    val tradingColors = LocalTradingColors.current
    val (bg, fg) = when (bias) {
        SignalBias.BULLISH -> tradingColors.bull.copy(alpha = 0.16f) to tradingColors.bull
        SignalBias.BEARISH -> tradingColors.bear.copy(alpha = 0.16f) to tradingColors.bear
        SignalBias.NEUTRAL -> tradingColors.gold.copy(alpha = 0.16f) to tradingColors.gold
    }
    Surface(
        color = bg,
        shape = RoundedCornerShape(8.dp),
        modifier = modifier
    ) {
        Text(
            text = bias.label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            color = fg,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}
