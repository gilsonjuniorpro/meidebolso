package com.meidebolso.core.money

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class MoneyArithmeticTest {
    @Test
    fun plus_sumsMinorUnits() {
        assertThat((Money(150) + Money(50)).amountMinor).isEqualTo(200)
    }

    @Test
    fun minus_subtractsMinorUnits() {
        assertThat((Money(200) - Money(50)).amountMinor).isEqualTo(150)
    }

    @Test
    fun fromReais_buildsMinorUnits() {
        assertThat(Money.fromReais(180, 50).amountMinor).isEqualTo(18050)
        assertThat(Money.fromReais(180, 50).formatBrl()).isEqualTo("R$ 180,50")
    }
}
