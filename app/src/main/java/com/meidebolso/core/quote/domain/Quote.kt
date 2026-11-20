package com.meidebolso.core.quote.domain

data class Quote(
    val id: String,
    val clientId: String,
    val clientName: String,
    val serviceId: String,
    val serviceName: String,
    val amountMinor: Long,
    val status: QuoteStatus,
    val notes: String = "",
)
