package com.meidebolso.core.das.domain

import com.meidebolso.core.money.Money

/**
 * Simplified demo DAS estimate: fixed rate over paid revenue in minor units.
 * Not a tax engine — only for offline presentation.
 */
object DasEstimator {
    /** 6.00% expressed in basis points. */
    const val RATE_BPS: Long = 600L

    fun estimateFromPaidRevenue(paidRevenueMinor: Long): DasEstimate {
        val safeRevenue = paidRevenueMinor.coerceAtLeast(0L)
        val dasMinor = (safeRevenue * RATE_BPS) / 10_000L
        return DasEstimate(
            paidRevenue = Money(safeRevenue),
            dasDue = Money(dasMinor),
            rateBps = RATE_BPS,
        )
    }
}

data class DasEstimate(
    val paidRevenue: Money,
    val dasDue: Money,
    val rateBps: Long,
)
