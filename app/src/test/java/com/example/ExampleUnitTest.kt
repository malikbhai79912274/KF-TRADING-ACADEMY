package com.example

import com.example.ui.viewmodel.CalculatorUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun positionSizingCalculation_isAccurate() {
        val calc = CalculatorUiState(
            capitalInput = "100000",
            riskPercentInput = "1",
            entryPriceInput = "500",
            stopLossInput = "480",
            targetPriceInput = "550"
        )
        assertEquals(50, calc.recommendedQty)
        assertEquals(2.5, calc.riskRewardRatio, 0.01)
        assertTrue(calc.isValidSetup)
    }
}
