package com.meidebolso.core.client.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class ClientNameFilterTest {
    private val clients = listOf(
        ClientSummary("1", "Ana Paula", "(11) 1", 1),
        ClientSummary("2", "Bruno Costa", "(11) 2", 0),
    )

    @Test
    fun emptyQueryReturnsAll() {
        assertEquals(2, ClientNameFilter.filter(clients, "  ").size)
    }

    @Test
    fun matchesIgnoreCase() {
        assertEquals(listOf(clients[0]), ClientNameFilter.filter(clients, "ana"))
    }
}
