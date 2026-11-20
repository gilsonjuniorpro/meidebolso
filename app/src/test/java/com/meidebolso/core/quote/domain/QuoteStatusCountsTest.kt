package com.meidebolso.core.quote.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class QuoteStatusCountsTest {
    @Test
    fun aggregatesEachStatus() {
        val quotes = listOf(
            Quote("1", "c", "A", "s", "S", 1000, QuoteStatus.OPEN),
            Quote("2", "c", "A", "s", "S", 1000, QuoteStatus.SENT),
            Quote("3", "c", "A", "s", "S", 1000, QuoteStatus.PAID),
            Quote("4", "c", "A", "s", "S", 1000, QuoteStatus.PAID),
        )
        val counts = QuoteStatusCounts.from(quotes)
        assertEquals(1, counts.open)
        assertEquals(1, counts.sent)
        assertEquals(0, counts.approved)
        assertEquals(0, counts.rejected)
        assertEquals(2, counts.paid)
        assertEquals(4, counts.total)
    }
}
