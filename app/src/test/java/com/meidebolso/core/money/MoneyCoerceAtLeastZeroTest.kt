package com.meidebolso.core.money

import org.junit.Assert.assertEquals
import org.junit.Test

class MoneyCoerceAtLeastZeroTest {
    @Test
    fun negativeBecomesZero() {
        assertEquals(0L, Money(-500).coerceAtLeastZero().amountMinor)
    }

    @Test
    fun positiveUnchanged() {
        assertEquals(1500L, Money(1500).coerceAtLeastZero().amountMinor)
    }
}
