package com.meidebolso.core.money

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class MoneyPercentOfTest {
    @Test
    fun percentOf_scalesMinorUnits() {
        assertThat(Money(10_000).percentOf(90).amountMinor).isEqualTo(9_000)
        assertThat(Money(100).percentOf(50).amountMinor).isEqualTo(50)
    }

    @Test
    fun percentOf_zeroStaysZero() {
        assertThat(Money.ZERO.percentOf(90).isZero()).isTrue()
    }
}
