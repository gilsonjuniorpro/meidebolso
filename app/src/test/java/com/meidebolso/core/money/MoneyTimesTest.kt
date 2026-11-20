package com.meidebolso.core.money

import org.junit.Assert.assertEquals
import org.junit.Test

class MoneyTimesTest {
    @Test
    fun scalesMinorUnits() {
        assertEquals(3000L, Money(1500).times(2).amountMinor)
    }

    @Test
    fun zeroMultiplierYieldsZero() {
        assertEquals(0L, Money(1500).times(0).amountMinor)
    }
}
