package com.meidebolso.core.das.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class DasBreakdownTest {
    @Test
    fun netsAfterSixPercent() {
        val estimate = DasEstimator.estimateFromPaidRevenue(10_000L)
        val breakdown = DasBreakdown.from(estimate)
        assertEquals(10_000L, breakdown.paidRevenue.amountMinor)
        assertEquals(600L, breakdown.dasDue.amountMinor)
        assertEquals(9_400L, breakdown.netAfterDas.amountMinor)
    }
}
