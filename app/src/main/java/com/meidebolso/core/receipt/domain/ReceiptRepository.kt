package com.meidebolso.core.receipt.domain

interface ReceiptRepository {
    suspend fun listReceipts(): Result<List<Receipt>>
    suspend fun listReceiptsForClient(clientName: String): Result<List<Receipt>>
    suspend fun payApprovedQuote(quoteId: String): Result<Receipt>
}
