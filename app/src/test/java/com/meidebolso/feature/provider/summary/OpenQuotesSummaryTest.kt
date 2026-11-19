package com.meidebolso.feature.provider.summary

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteStatus
import org.junit.Test

class OpenQuotesSummaryTest {
    @Test
    fun from_countsOpenAndSentAmounts() {
        val summary = OpenQuotesSummary.from(
            listOf(
                Quote("1", "c", "A", "s", "S", 1000, QuoteStatus.OPEN),
                Quote("2", "c", "A", "s", "S", 2000, QuoteStatus.OPEN),
                Quote("3", "c", "A", "s", "S", 500, QuoteStatus.SENT),
                Quote("4", "c", "A", "s", "S", 9000, QuoteStatus.PAID),
            ),
        )
        assertThat(summary.openCount).isEqualTo(2)
        assertThat(summary.sentCount).isEqualTo(1)
        assertThat(summary.openAmountMinor).isEqualTo(3000)
    }
}
