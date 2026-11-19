package com.meidebolso.core.quote.fakes

import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteRepository

class FakeQuoteRepository(
    private val listResult: Result<List<Quote>> = Result.success(emptyList()),
) : QuoteRepository {
    override suspend fun listQuotes(): Result<List<Quote>> = listResult
}
