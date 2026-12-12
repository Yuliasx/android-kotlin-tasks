package com.example.calculator

import java.math.BigInteger

enum class Operation { ADD, SUBTRACT, MULTIPLY, DIVIDE }

sealed interface CalcResult {
    data class Value(val number: BigInteger) : CalcResult
    data object InputError : CalcResult
    data object DivByZero : CalcResult
}

object Calculator {

    fun calculate(first: String, second: String, operation: Operation): CalcResult {
        val a = first.toBigIntegerOrNull() ?: return CalcResult.InputError
        val b = second.toBigIntegerOrNull() ?: return CalcResult.InputError

        return when (operation) {
            Operation.ADD -> CalcResult.Value(a + b)
            Operation.SUBTRACT -> CalcResult.Value(a - b)
            Operation.MULTIPLY -> CalcResult.Value(a * b)
            Operation.DIVIDE ->
                if (b.signum() == 0) CalcResult.DivByZero else CalcResult.Value(a / b)
        }
    }
}
