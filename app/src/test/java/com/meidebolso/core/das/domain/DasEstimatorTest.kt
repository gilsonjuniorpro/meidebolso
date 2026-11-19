package com.meidebolso.core.das.domain

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class DasEstimatorTest {
    @Test
    fun estimateFromPaidRevenue_appliesSixPercentInMinorUnits() {
        val estimate = DasEstimator.estimateFromPaidRevenue(8000)

        assertThat(estimate.paidRevenue.amountMinor).isEqualTo(8000)
        assertThat(estimate.dasDue.amountMinor).isEqualTo(480)
        assertThat(estimate.rateBps).isEqualTo(600)
    }

    @Test
    fun estimateFromPaidRevenue_clampsNegativeToZero() {
        val estimate = DasEstimator.estimateFromPaidRevenue(-100)

        assertThat(estimate.paidRevenue.amountMinor).isEqualTo(0)
        assertThat(estimate.dasDue.amountMinor).isEqualTo(0)
    }
}
