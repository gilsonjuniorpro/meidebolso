package com.meidebolso

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PackageSmokeInstrumentedTest {
    @Test
    fun appContextUsesExpectedPackage() {
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.meidebolso", appContext.packageName)
        assertTrue(appContext.packageManager.getLaunchIntentForPackage("com.meidebolso") != null)
    }
}
