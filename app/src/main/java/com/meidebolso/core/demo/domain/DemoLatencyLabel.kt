package com.meidebolso.core.demo.domain

object DemoLatencyLabel {
    fun formatMillis(latencyMillis: Long): String = "${latencyMillis.coerceAtLeast(0L)} ms"
}
