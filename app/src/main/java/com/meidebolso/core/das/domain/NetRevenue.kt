package com.meidebolso.core.das.domain

import com.meidebolso.core.money.Money

object NetRevenue {
    fun afterDas(paidRevenueMinor: Long): Money =
        DasBreakdown.from(DasEstimator.estimateFromPaidRevenue(paidRevenueMinor)).netAfterDas
}
