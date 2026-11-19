package com.meidebolso.core.money
import com.google.common.truth.Truth.assertThat
import org.junit.Test
class MoneyTest {
  @Test fun formatBrl_formatsMinorUnits() {
    assertThat(Money(18000).formatBrl()).isEqualTo("R$ 180,00")
  }
}
