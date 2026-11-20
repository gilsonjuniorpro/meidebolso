package com.meidebolso.core.quote.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class QuoteNotesTest {
    @Test
    fun defaultNotesAreEmpty() {
        val quote = Quote(
            id = "q1",
            clientId = "c1",
            clientName = "Ana",
            serviceId = "s1",
            serviceName = "Visita",
            amountMinor = 1000,
            status = QuoteStatus.OPEN,
        )
        assertEquals("", quote.notes)
    }

    @Test
    fun notesCanCarryDemoText() {
        val quote = Quote(
            id = "q1",
            clientId = "c1",
            clientName = "Ana",
            serviceId = "s1",
            serviceName = "Visita",
            amountMinor = 1000,
            status = QuoteStatus.OPEN,
            notes = "Inclui materiais",
        )
        assertTrue(quote.notes.contains("materiais"))
    }
}
