package com.meidebolso.core.quote.domain

interface QuoteRepository {
    suspend fun listQuotes(): Result<List<Quote>>
    suspend fun listQuotesForClient(clientId: String): Result<List<Quote>>
    suspend fun createFromService(
        serviceId: String,
        serviceName: String,
        amountMinor: Long,
        clientId: String,
        clientName: String,
    ): Result<Quote>
    suspend fun updateStatus(quoteId: String, status: QuoteStatus): Result<Quote>
}
