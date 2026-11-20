package com.meidebolso.core.quote.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class PaidCountTest {
    @Test
    fun countsOnlyPaid() {
        val quotes = listOf(
            Quote("1", "c", "A", "s", "S", 1000, QuoteStatus.PAID),
            Quote("2", "c", "A", "s", "S", 1000, QuoteStatus.OPEN),
            Quote("3", "c", "A", "s", "S", 1000, QuoteStatus.PAID),
        )
        assertEquals(2, PaidCount.of(quotes))
    }
}
