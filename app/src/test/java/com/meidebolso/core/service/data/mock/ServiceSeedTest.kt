package com.meidebolso.core.service.data.mock

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ServiceSeedTest {
    @Test
    fun includesFourDemoServices() {
        assertEquals(4, ServiceSeed.services.size)
        assertTrue(ServiceSeed.services.any { it.id == "svc_emergency" })
    }
}
