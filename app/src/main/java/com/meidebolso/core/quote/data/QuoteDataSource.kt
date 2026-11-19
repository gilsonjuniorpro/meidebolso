package com.meidebolso.core.quote.data

import com.meidebolso.core.quote.data.dto.ListQuotesResponseDto

interface QuoteDataSource {
    suspend fun listQuotes(): ListQuotesResponseDto
}
