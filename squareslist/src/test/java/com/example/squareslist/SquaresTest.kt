package com.example.squareslist

import org.junit.Assert.assertEquals
import org.junit.Test

class SquaresTest {

    @Test
    fun zeroGivesEmptyList() = assertEquals(emptyList<Int>(), squaresUpTo(0))

    @Test
    fun squaresGoInAscendingOrder() = assertEquals(listOf(1, 4, 9, 16, 25), squaresUpTo(5))

    @Test
    fun upperBoundIsIncluded() {
        assertEquals(20, squaresUpTo(20).size)
        assertEquals(400, squaresUpTo(20).last())
    }
}
