package com.meidebolso.core.quote.data.dto

data class ListQuotesResponseDto(
    val quotes: List<QuoteDto>,
)

data class QuoteDto(
    val id: String,
    val clientId: String,
    val clientName: String,
    val serviceId: String,
    val serviceName: String,
    val amountMinor: Long,
    val status: String,
    val notes: String = "",
)
