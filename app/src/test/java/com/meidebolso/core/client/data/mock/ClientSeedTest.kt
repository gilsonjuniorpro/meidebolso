package com.meidebolso.core.client.data.mock

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ClientSeedTest {
    @Test
    fun includesFourDemoClients() {
        assertEquals(4, ClientSeed.clients.size)
        assertTrue(ClientSeed.clients.any { it.id == "cli_diego" })
    }
}
