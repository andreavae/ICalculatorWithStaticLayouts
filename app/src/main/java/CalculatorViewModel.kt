package com.example.icalculatorwithstaticlayouts

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CalculatorViewModel : ViewModel() {

    val displayOperation = MutableLiveData("")  // show the operation
    val displayResult = MutableLiveData("0")    // Mostra current number, result or errors

    private var firstNumber: Double? = null
    private var operator: String? = null
    private var waitingForNewNumber: Boolean = false
    private var errorState: Boolean = false
    private var lastInputWasOperator: Boolean = false

    // Aggiunge un numero al display
    fun appendNumber(n: String) {
        if (errorState) clear() // reset after error

        if (waitingForNewNumber) {
            displayResult.value = n
            waitingForNewNumber = false
        } else {
            displayResult.value = if (displayResult.value == "0") n else displayResult.value + n
        }

        lastInputWasOperator = false
    }

    fun setOperator(op: String) {
        if (errorState) return

        // check missing input
        if (lastInputWasOperator) {
            displayResult.value = "Missing input"
            errorState = true
            return
        }

        try {
            firstNumber = displayResult.value!!.toDouble()
        } catch (e: NumberFormatException) {
            displayResult.value = "Error"
            errorState = true
            return
        }

        operator = op
        waitingForNewNumber = true
        lastInputWasOperator = true

        displayOperation.value = "${firstNumber!!.toCleanString()} $op"
    }

    fun calculate() {
        if (errorState) return

        if (lastInputWasOperator || displayResult.value.isNullOrEmpty()) {
            displayResult.value = "Missing input"
            errorState = true
            return
        }

        val second: Double
        try {
            second = displayResult.value!!.toDouble()
        } catch (e: NumberFormatException) {
            displayResult.value = "Error"
            errorState = true
            return
        }

        val first = firstNumber ?: return

        val result = when (operator) {
            "+" -> first + second
            "-" -> first - second
            "×" -> first * second
            "÷" -> if (second != 0.0) first / second else {
                displayResult.value = "Error"
                errorState = true
                return
            }
            else -> second
        }

        displayOperation.value = "${first.toCleanString()} $operator ${second.toCleanString()}"
        displayResult.value = result.toCleanString()

        firstNumber = result
        waitingForNewNumber = true
        lastInputWasOperator = false
    }

    fun clear() {
        displayOperation.value = ""
        displayResult.value = "0"
        firstNumber = null
        operator = null
        waitingForNewNumber = false
        errorState = false
        lastInputWasOperator = false
    }

    private fun Double.toCleanString(): String {
        return if (this % 1.0 == 0.0) this.toInt().toString() else this.toString()
    }
}
