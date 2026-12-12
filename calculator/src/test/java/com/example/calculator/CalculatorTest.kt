package com.example.calculator

import org.junit.Assert.assertEquals
import org.junit.Test

class CalculatorTest {

    private fun assertValue(expected: String, a: String, b: String, operation: Operation) =
        assertEquals(CalcResult.Value(expected.toBigInteger()), Calculator.calculate(a, b, operation))

    @Test
    fun matchesIntArithmetic() {
        for (a in -30..30) for (b in -30..30) {
            assertValue("${a + b}", "$a", "$b", Operation.ADD)
            assertValue("${a - b}", "$a", "$b", Operation.SUBTRACT)
            assertValue("${a * b}", "$a", "$b", Operation.MULTIPLY)
            if (b != 0) assertValue("${a / b}", "$a", "$b", Operation.DIVIDE)
        }
    }

    @Test
    fun bigNumbersDoNotOverflow() {
        assertValue("2147483648", "2147483647", "1", Operation.ADD)
        assertValue("9223372036854775808", "9223372036854775807", "1", Operation.ADD)
    }

    @Test
    fun divisionByZero() {
        assertEquals(CalcResult.DivByZero, Calculator.calculate("12", "0", Operation.DIVIDE))
        assertEquals(CalcResult.DivByZero, Calculator.calculate("0", "0", Operation.DIVIDE))
    }

    @Test
    fun invalidInputForEveryOperation() {
        for (operation in Operation.entries) for (bad in listOf("", " ", "-", "12r", "1.5", "abc")) {
            assertEquals(CalcResult.InputError, Calculator.calculate(bad, "1", operation))
            assertEquals(CalcResult.InputError, Calculator.calculate("1", bad, operation))
        }
    }

    @Test
    fun inputErrorHasPriorityOverDivisionByZero() =
        assertEquals(CalcResult.InputError, Calculator.calculate("12r", "0", Operation.DIVIDE))
}
