package com.meidebolso.core.quote.data.mock

import com.meidebolso.core.demo.DemoNetworkSimulator
import com.meidebolso.core.quote.data.QuoteDataSource
import com.meidebolso.core.quote.data.dto.ListQuotesResponseDto
import com.meidebolso.core.quote.data.dto.QuoteDto
import java.util.concurrent.CopyOnWriteArrayList
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class MockQuoteApi @Inject constructor(
    private val networkSimulator: DemoNetworkSimulator,
) : QuoteDataSource {
    private val quotes = CopyOnWriteArrayList(QuoteSeed.quotes)

    override suspend fun listQuotes(): ListQuotesResponseDto = networkSimulator.run {
        ListQuotesResponseDto(quotes = quotes.toList())
    }

    internal fun replaceAll(next: List<QuoteDto>) {
        quotes.clear()
        quotes.addAll(next)
    }
}
