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

    override suspend fun createQuote(quote: QuoteDto): QuoteDto = networkSimulator.run {
        quotes.add(0, quote)
        quote
    }

    override suspend fun updateQuoteStatus(quoteId: String, status: String): QuoteDto =
        networkSimulator.run {
            val index = quotes.indexOfFirst { it.id == quoteId }
            require(index >= 0) { "Quote not found: $quoteId" }
            val updated = quotes[index].copy(status = status)
            quotes[index] = updated
            updated
        }

    fun resetToSeed() {
        quotes.clear()
        quotes.addAll(QuoteSeed.quotes)
    }
}
