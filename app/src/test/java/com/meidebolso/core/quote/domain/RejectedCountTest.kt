package com.meidebolso.core.quote.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class RejectedCountTest {
    @Test
    fun countsOnlyRejected() {
        val quotes = listOf(
            Quote("1", "c", "A", "s", "S", 1000, QuoteStatus.REJECTED),
            Quote("2", "c", "A", "s", "S", 1000, QuoteStatus.OPEN),
        )
        assertEquals(1, RejectedCount.of(quotes))
    }
}
