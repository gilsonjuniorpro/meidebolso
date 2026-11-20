package com.meidebolso.core.das.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class NetRevenueTest {
    @Test
    fun appliesSixPercentDemoRate() {
        assertEquals(9400L, NetRevenue.afterDas(10_000L).amountMinor)
    }

    @Test
    fun zeroRevenueStaysZero() {
        assertEquals(0L, NetRevenue.afterDas(0L).amountMinor)
    }
}
