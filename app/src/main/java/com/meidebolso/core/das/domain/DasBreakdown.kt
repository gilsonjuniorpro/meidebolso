package com.meidebolso.core.das.domain

import com.meidebolso.core.money.Money

data class DasBreakdown(
    val paidRevenue: Money,
    val dasDue: Money,
    val netAfterDas: Money,
) {
    companion object {
        fun from(estimate: DasEstimate): DasBreakdown = DasBreakdown(
            paidRevenue = estimate.paidRevenue,
            dasDue = estimate.dasDue,
            netAfterDas = (estimate.paidRevenue - estimate.dasDue).coerceAtLeastZero(),
        )
    }
}
