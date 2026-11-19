package com.meidebolso.core.money

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class MoneyIsZeroTest {
    @Test
    fun isZero_trueForZeroMinorUnits() {
        assertThat(Money.ZERO.isZero()).isTrue()
        assertThat(Money(1).isZero()).isFalse()
    }
}
