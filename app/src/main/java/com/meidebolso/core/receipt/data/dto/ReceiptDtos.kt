package com.meidebolso.core.receipt.data.dto

data class ListReceiptsResponseDto(
    val receipts: List<ReceiptDto>,
)

data class ReceiptDto(
    val id: String,
    val quoteId: String,
    val clientName: String,
    val serviceName: String,
    val amountMinor: Long,
    val paidAtEpochMs: Long,
)
