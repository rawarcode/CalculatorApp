package com.example.calculatorapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CalculatorActivity : AppCompatActivity() {
    private var currentInput: String  = ""
    private var firstOperand: Double  = 0.0
    private var currentOperator: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        val tvDisplay: TextView = findViewById(R.id.tv_display)

        val btn0: Button = findViewById(R.id.btn_0)
        val btn1: Button = findViewById(R.id.btn_1)
        val btn2: Button = findViewById(R.id.btn_2)
        val btn3: Button = findViewById(R.id.btn_3)
        val btn4: Button = findViewById(R.id.btn_4)
        val btn5: Button = findViewById(R.id.btn_5)
        val btn6: Button = findViewById(R.id.btn_6)
        val btn7: Button = findViewById(R.id.btn_7)
        val btn8: Button = findViewById(R.id.btn_8)
        val btn9: Button = findViewById(R.id.btn_9)
        val btnDot: Button    = findViewById(R.id.btn_dot)
        val btnAdd: Button    = findViewById(R.id.btn_add)
        val btnSub: Button    = findViewById(R.id.btn_sub)
        val btnMul: Button    = findViewById(R.id.btn_mul)
        val btnDiv: Button    = findViewById(R.id.btn_div)
        val btnEquals: Button = findViewById(R.id.btn_equals)
        val btnClear: Button  = findViewById(R.id.btn_clear)

        val digitListener = { digit: String ->
            if (digit == "." && currentInput.contains(".")) {
            } else {
                currentInput += digit
                tvDisplay.text = currentInput
            }
        }

        btn0.setOnClickListener { digitListener("0") }
        btn1.setOnClickListener { digitListener("1") }
        btn2.setOnClickListener { digitListener("2") }
        btn3.setOnClickListener { digitListener("3") }
        btn4.setOnClickListener { digitListener("4") }
        btn5.setOnClickListener { digitListener("5") }
        btn6.setOnClickListener { digitListener("6") }
        btn7.setOnClickListener { digitListener("7") }
        btn8.setOnClickListener { digitListener("8") }
        btn9.setOnClickListener { digitListener("9") }
        btnDot.setOnClickListener { digitListener(".") }

        val operatorListener = { op: String ->
            if (currentInput.isNotEmpty()) {
                firstOperand = currentInput.toDoubleOrNull() ?: 0.0
            }
            currentOperator = op
            currentInput = ""
            tvDisplay.text = firstOperand.let {
                if (it % 1.0 == 0.0) it.toLong().toString() else it.toString()
            }
        }

        btnAdd.setOnClickListener { operatorListener("+") }
        btnSub.setOnClickListener { operatorListener("-") }
        btnMul.setOnClickListener { operatorListener("*") }
        btnDiv.setOnClickListener { operatorListener("/") }

        btnEquals.setOnClickListener {
            if (currentOperator.isEmpty() || currentInput.isEmpty()) return@setOnClickListener
            val secondOperand = currentInput.toDoubleOrNull() ?: 0.0
            val result = calculate(firstOperand, secondOperand, currentOperator)
            tvDisplay.text = if (result % 1.0 == 0.0) result.toLong().toString()
            else result.toString()

            firstOperand    = result
            currentInput    = ""
            currentOperator = ""
        }

        btnClear.setOnClickListener {
            currentInput    = ""
            firstOperand    = 0.0
            currentOperator = ""
            tvDisplay.text  = "0"
        }
    }

    private fun addNumbers(a: Double, b: Double): Double {
        return a + b
    }

    private fun calculate(a: Double, b: Double, operator: String): Double {
        return when (operator) {
            "+" -> a + b
            "-" -> a - b
            "*" -> a * b
            "/" -> if (b != 0.0) a / b else Double.NaN
            else -> b
        }
    }
}