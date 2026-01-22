package com.example.frankcalculadora.presentation

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class CalculadorafrankViewModel : ViewModel() {

    var display = mutableStateOf("0")
        private set

    private var firstNumber = 0.0
    private var operation = ""
    private var isNewNumber = true

    fun onNumber(number: String) {
        display.value =
            if (display.value == "0" || isNewNumber) {
                isNewNumber = false
                number
            } else {
                display.value + number
            }
    }

    fun onDecimal() {
        if (!display.value.contains(".")) {
            display.value += "."
            isNewNumber = false
        }
    }

    fun onOperation(op: String) {
        firstNumber = display.value.toDouble()
        operation = op
        isNewNumber = true
    }

    fun onEqual() {
        val secondNumber = display.value.toDouble()

        val result = when (operation) {
            "+" -> firstNumber + secondNumber
            "-" -> firstNumber - secondNumber
            "×" -> firstNumber * secondNumber
            "÷" -> if (secondNumber != 0.0) firstNumber / secondNumber else 0.0
            else -> secondNumber
        }

        display.value =
            if (result % 1 == 0.0) result.toInt().toString()
            else result.toString()

        isNewNumber = true
    }

    fun onClear() {
        display.value = "0"
        firstNumber = 0.0
        operation = ""
        isNewNumber = true
    }
}
