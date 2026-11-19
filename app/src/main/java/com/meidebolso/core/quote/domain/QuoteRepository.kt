package com.meidebolso.core.quote.domain

interface QuoteRepository {
    suspend fun listQuotes(): Result<List<Quote>>
}
