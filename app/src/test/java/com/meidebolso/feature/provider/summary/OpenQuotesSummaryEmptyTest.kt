package com.meidebolso.feature.provider.summary

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class OpenQuotesSummaryEmptyTest {
    @Test
    fun from_emptyList_returnsZeros() {
        val summary = OpenQuotesSummary.from(emptyList())
        assertThat(summary.openCount).isEqualTo(0)
        assertThat(summary.sentCount).isEqualTo(0)
        assertThat(summary.openAmountMinor).isEqualTo(0)
    }
}
