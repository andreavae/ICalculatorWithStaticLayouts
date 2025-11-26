package com.example.icalculatorwithstaticlayouts

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.icalculatorwithstaticlayouts.databinding.CalculatorBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: CalculatorBinding
    private lateinit var calc: CalculatorViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = CalculatorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        calc = ViewModelProvider(this).get(CalculatorViewModel::class.java)
        binding.calc = calc
        binding.lifecycleOwner = this

        setupNumberButtons()
        setupOperatorButtons()
        setupSpecialButtons()
    }

    private fun setupNumberButtons() {
        val numbers = mapOf(
            binding.button0 to "0",
            binding.button1 to "1",
            binding.button2 to "2",
            binding.button3 to "3",
            binding.button4 to "4",
            binding.button5 to "5",
            binding.button6 to "6",
            binding.button7 to "7",
            binding.button8 to "8",
            binding.button9 to "9"
        )

        numbers.forEach { (button, number) ->
            button.setOnClickListener {
                calc.appendNumber(number)
            }
        }
    }

    private fun setupOperatorButtons() {
        val operators = mapOf(
            binding.buttonPlus to "+",
            binding.buttonMinus to "-",
            binding.buttonTimes to "×",
            binding.buttonDivide to "÷"
        )

        operators.forEach { (button, op) ->
            button.setOnClickListener {
                calc.setOperator(op)
            }
        }
    }

    private fun setupSpecialButtons() {
        binding.buttonEquals.setOnClickListener {
            calc.calculate()
        }

        binding.buttonClear.setOnClickListener {
            calc.clear()
        }
    }
}
