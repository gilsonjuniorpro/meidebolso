package com.meidebolso.core.receipt.domain

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class ReceiptSummaryTextTest {
    @Test
    fun format_includesIdClientServiceAndAmount() {
        val text = ReceiptSummaryText.format(
            Receipt("rcpt1", "qt1", "Ana Paula", "Visita técnica", 8000, 1L),
        )
        assertThat(text).isEqualTo("Recibo rcpt1: Ana Paula — Visita técnica: R$ 80,00")
    }
}
