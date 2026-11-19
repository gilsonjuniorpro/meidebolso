package com.meidebolso.core.receipt.domain

data class Receipt(
    val id: String,
    val quoteId: String,
    val clientName: String,
    val serviceName: String,
    val amountMinor: Long,
    val paidAtEpochMs: Long,
)
