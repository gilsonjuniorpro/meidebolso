package com.meidebolso.core.demo.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class DemoLatencyLabelTest {
    @Test
    fun formatsPositiveLatency() {
        assertEquals("250 ms", DemoLatencyLabel.formatMillis(250))
    }

    @Test
    fun clampsNegativeToZero() {
        assertEquals("0 ms", DemoLatencyLabel.formatMillis(-10))
    }
}
