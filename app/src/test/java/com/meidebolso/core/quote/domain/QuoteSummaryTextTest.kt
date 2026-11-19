package com.meidebolso.core.quote.domain

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class QuoteSummaryTextTest {
    @Test
    fun format_includesClientServiceAmountAndStatus() {
        val text = QuoteSummaryText.format(
            Quote("1", "cli", "Ana Paula", "svc", "Visita técnica", 8000, QuoteStatus.OPEN),
        )
        assertThat(text).isEqualTo("Ana Paula — Visita técnica: R$ 80,00 (open)")
    }
}
