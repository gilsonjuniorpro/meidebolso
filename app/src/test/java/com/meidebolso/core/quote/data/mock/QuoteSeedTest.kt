package com.meidebolso.core.quote.data.mock

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class QuoteSeedTest {
    @Test
    fun includesDiegoEmergencyQuote() {
        assertEquals(5, QuoteSeed.quotes.size)
        assertTrue(QuoteSeed.quotes.any { it.id == "qt_diego_emergency" })
    }
}
