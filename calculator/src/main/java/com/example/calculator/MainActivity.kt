package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val buttons = mapOf(
            R.id.add to Operation.ADD,
            R.id.subtr to Operation.SUBTRACT,
            R.id.mul to Operation.MULTIPLY,
            R.id.divide to Operation.DIVIDE
        )
        buttons.forEach { (id, operation) ->
            findViewById<Button>(id).setOnClickListener { showAnswer(operation) }
        }
    }

    private fun showAnswer(operation: Operation) {
        val first = findViewById<EditText>(R.id.arg1).text.toString()
        val second = findViewById<EditText>(R.id.arg2).text.toString()

        findViewById<TextView>(R.id.answer).text =
            when (val result = Calculator.calculate(first, second, operation)) {
                is CalcResult.Value -> result.number.toString()
                CalcResult.InputError -> getString(R.string.input_error)
                CalcResult.DivByZero -> getString(R.string.div_by_zero)
            }
    }
}
