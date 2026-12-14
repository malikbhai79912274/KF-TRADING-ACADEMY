package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.WarningAmber
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.model.GlossaryTerm
import com.example.model.SkillLevel
import com.example.model.ThemePreference
import com.example.ui.theme.LocalTradingColors
import com.example.ui.viewmodel.AcademyUiState
import java.util.Locale

@Composable
fun ToolsScreen(
    state: AcademyUiState,
    onUpdateCalc: (
        capital: String?,
        riskPercent: String?,
        entryPrice: String?,
        stopLoss: String?,
        targetPrice: String?
    ) -> Unit,
    onGlossaryQueryChange: (String) -> Unit,
    onSelectSkillLevel: (SkillLevel) -> Unit,
    onSelectTheme: (ThemePreference) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val tabs = listOf("Risk Calculator", "Glossary & Mode")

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
                        text = "Pro Trader Tools",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        tabs.forEachIndexed { index, title ->
                            SegmentedButton(
                                selected = selectedTab == index,
                                onClick = { selectedTab = index },
                                shape = SegmentedButtonDefaults.itemShape(index = index, count = tabs.size),
                                modifier = Modifier.testTag("tools_tab_$index")
                            ) {
                                Text(title, style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            }

            if (selectedTab == 0) {
                item {
                    RiskCalculatorCard(state = state, onUpdateCalc = onUpdateCalc)
                }
            } else {
                item {
                    PreferencesCard(
                        selectedSkill = state.prefs.skillLevel,
                        selectedTheme = state.prefs.themePreference,
                        onSelectSkillLevel = onSelectSkillLevel,
                        onSelectTheme = onSelectTheme
                    )
                }

                item {
                    OutlinedTextField(
                        value = state.glossaryQuery,
                        onValueChange = onGlossaryQueryChange,
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = "Search glossary") },
                        label = { Text("Trading Shabd Search Karo (e.g., VWAP, SL)") },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("glossary_search_input")
                    )
                }

                items(state.glossaryTerms, key = { it.term }) { term ->
                    GlossaryCard(term = term)
                }
            }
        }
    }
}

@Composable
private fun RiskCalculatorCard(
    state: AcademyUiState,
    onUpdateCalc: (String?, String?, String?, String?, String?) -> Unit
) {
    val calc = state.calculatorState
    val tradingColors = LocalTradingColors.current

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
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
                    text = "Position Size & Risk:Reward Calculator",
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = "Trade lene se pehle exact quantity aur max loss check karein.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    CalcField(
                        value = calc.capitalInput,
                        onValueChange = { onUpdateCalc(it, null, null, null, null) },
                        label = "Total Capital (₹)",
                        testTag = "calc_capital_input",
                        modifier = Modifier.weight(1.4f)
                    )
                    CalcField(
                        value = calc.riskPercentInput,
                        onValueChange = { onUpdateCalc(null, it, null, null, null) },
                        label = "Risk %",
                        testTag = "calc_risk_input",
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CalcField(
                        value = calc.entryPriceInput,
                        onValueChange = { onUpdateCalc(null, null, it, null, null) },
                        label = "Entry (₹)",
                        testTag = "calc_entry_input",
                        modifier = Modifier.weight(1f)
                    )
                    CalcField(
                        value = calc.stopLossInput,
                        onValueChange = { onUpdateCalc(null, null, null, it, null) },
                        label = "Stop-Loss",
                        testTag = "calc_sl_input",
                        modifier = Modifier.weight(1f)
                    )
                    CalcField(
                        value = calc.targetPriceInput,
                        onValueChange = { onUpdateCalc(null, null, null, null, it) },
                        label = "Target",
                        testTag = "calc_target_input",
                        modifier = Modifier.weight(1f)
                    )
                }

                if (calc.riskPercent > 2.5) {
                    Surface(
                        color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.WarningAmber,
                                contentDescription = "High risk warning",
                                tint = MaterialTheme.colorScheme.error
                            )
                            Text(
                                text = "Warning: 2% se zyada risk per trade dangerous hota hai!",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }

        // Output Summary Card
        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    1.dp,
                    MaterialTheme.colorScheme.primary.copy(alpha = 0.45f),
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
                    Column {
                        Text(
                            text = "Recommended Quantity",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "${calc.recommendedQty} Shares",
                            style = MaterialTheme.typography.displaySmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Surface(
                        color = if (calc.riskRewardRatio >= 2.0) {
                            tradingColors.bull.copy(alpha = 0.16f)
                        } else {
                            tradingColors.gold.copy(alpha = 0.16f)
                        },
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            horizontalAlignment = Alignment.End
                        ) {
                            Text(
                                text = "Risk : Reward",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = String.format(Locale.US, "1 : %.2f", calc.riskRewardRatio),
                                style = MaterialTheme.typography.titleLarge,
                                color = if (calc.riskRewardRatio >= 2.0) tradingColors.bull else tradingColors.gold
                            )
                        }
                    }
                }

                // Visual Risk vs Reward Bar
                val totalSpan = (calc.actualRiskRupees + calc.potentialProfit).coerceAtLeast(1.0)
                val riskWeight = (calc.actualRiskRupees / totalSpan).toFloat().coerceIn(0.08f, 0.92f)
                val rewardWeight = (1f - riskWeight).coerceAtLeast(0.08f)

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(5.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .weight(riskWeight)
                            .fillMaxHeight()
                            .background(tradingColors.bear)
                    )
                    Box(
                        modifier = Modifier
                            .weight(rewardWeight)
                            .fillMaxHeight()
                            .background(tradingColors.bull)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CalcStatBox(
                        title = "Max Loss",
                        value = String.format(Locale.US, "₹%.0f", calc.actualRiskRupees),
                        valueColor = tradingColors.bear,
                        modifier = Modifier.weight(1f)
                    )
                    CalcStatBox(
                        title = "Target Profit",
                        value = String.format(Locale.US, "₹%.0f", calc.potentialProfit),
                        valueColor = tradingColors.bull,
                        modifier = Modifier.weight(1f)
                    )
                    CalcStatBox(
                        title = "Capital Used",
                        value = String.format(Locale.US, "₹%.0f", calc.positionValue),
                        valueColor = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                }

                if (!calc.isValidSetup) {
                    Text(
                        text = "Tip: Long trade mein Target > Entry > Stop-Loss hona chahiye (ya Short mein ulta).",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }
        }
    }
}

@Composable
private fun CalcField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    testTag: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = { input ->
            if (input.all { it.isDigit() || it == '.' }) {
                onValueChange(input)
            }
        },
        label = { Text(label, style = MaterialTheme.typography.bodySmall) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        shape = RoundedCornerShape(12.dp),
        modifier = modifier.testTag(testTag)
    )
}

@Composable
private fun CalcStatBox(
    title: String,
    value: String,
    valueColor: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = value,
                style = MaterialTheme.typography.labelLarge,
                color = valueColor
            )
        }
    }
}

@Composable
private fun PreferencesCard(
    selectedSkill: SkillLevel,
    selectedTheme: ThemePreference,
    onSelectSkillLevel: (SkillLevel) -> Unit,
    onSelectTheme: (ThemePreference) -> Unit
) {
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
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "Academy Mode & Theme Settings",
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = "Skill Mode (Beginner / Pro / Both)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SkillLevel.entries.forEach { level ->
                    FilterChip(
                        selected = selectedSkill == level,
                        onClick = { onSelectSkillLevel(level) },
                        label = { Text(level.label) },
                        modifier = Modifier.testTag("settings_skill_${level.name.lowercase()}")
                    )
                }
            }
            Text(
                text = "App Theme (Dark / Light / System)",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                ThemePreference.entries.forEach { pref ->
                    FilterChip(
                        selected = selectedTheme == pref,
                        onClick = { onSelectTheme(pref) },
                        label = { Text(pref.label) },
                        modifier = Modifier.testTag("settings_theme_${pref.name.lowercase()}")
                    )
                }
            }
        }
    }
}

@Composable
private fun GlossaryCard(term: GlossaryTerm) {
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                1.dp,
                MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                MaterialTheme.shapes.medium
            )
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = term.term,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Surface(
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = term.category,
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }
            Text(
                text = term.fullForm,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = term.meaning,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Example: ${term.example}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}
