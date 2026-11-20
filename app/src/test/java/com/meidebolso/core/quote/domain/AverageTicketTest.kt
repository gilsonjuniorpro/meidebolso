package com.meidebolso.core.quote.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class AverageTicketTest {
    @Test
    fun emptyAmountsYieldZero() {
        assertEquals(0L, AverageTicket.ofAmounts(emptyList()))
    }

    @Test
    fun averagesPaidQuotes() {
        val quotes = listOf(
            Quote("1", "c", "A", "s", "S", 10000, QuoteStatus.PAID),
            Quote("2", "c", "A", "s", "S", 20000, QuoteStatus.PAID),
            Quote("3", "c", "A", "s", "S", 90000, QuoteStatus.OPEN),
        )
        assertEquals(15000L, AverageTicket.ofPaidQuotes(quotes))
    }
}
