package com.meidebolso.core.quote.data

import com.meidebolso.core.quote.data.dto.ListQuotesResponseDto
import com.meidebolso.core.quote.data.dto.QuoteDto

interface QuoteDataSource {
    suspend fun listQuotes(): ListQuotesResponseDto
    suspend fun createQuote(quote: QuoteDto): QuoteDto
    suspend fun updateQuoteStatus(quoteId: String, status: String): QuoteDto
}
