package com.meidebolso.core.quote.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class OpenAmountTotalTest {
    @Test
    fun sumsOpenAndSentOnly() {
        val quotes = listOf(
            Quote("1", "c", "A", "s", "S", 1000, QuoteStatus.OPEN),
            Quote("2", "c", "A", "s", "S", 2000, QuoteStatus.SENT),
            Quote("3", "c", "A", "s", "S", 9000, QuoteStatus.PAID),
        )
        assertEquals(3000L, OpenAmountTotal.of(quotes))
    }
}
