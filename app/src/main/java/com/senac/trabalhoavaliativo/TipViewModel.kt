package com.senac.trabalhoavaliativo

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import java.text.NumberFormat
import java.util.Locale

class TipViewModel : ViewModel() {
    var amountInput by mutableStateOf("")
        private set

    var customPercent by mutableStateOf(18f)
        private set

    fun onAmountChange(newAmount: String) {
        if (newAmount.all { it.isDigit() || it == '.' }) {
            amountInput = newAmount
        }
    }

    fun onCustomPercentChange(newPercent: Float) {
        customPercent = newPercent
    }

    private val amount: Double
        get() = amountInput.toDoubleOrNull() ?: 0.0

    val tip15: String
        get() = formatCurrency(amount * 0.15)

    val total15: String
        get() = formatCurrency(amount + (amount * 0.15))

    val tipCustom: String
        get() = formatCurrency(amount * (customPercent / 100))

    val totalCustom: String
        get() = formatCurrency(amount + (amount * (customPercent / 100)))

    private fun formatCurrency(value: Double): String {
        return NumberFormat.getCurrencyInstance(Locale.US).format(value)
    }
}
