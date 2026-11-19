package com.meidebolso.core.quote.fakes

import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteRepository
import com.meidebolso.core.quote.domain.QuoteStatus

class FakeQuoteRepository(
    private var listResult: Result<List<Quote>> = Result.success(emptyList()),
    private val createResult: Result<Quote>? = null,
) : QuoteRepository {
    var createdCount: Int = 0
        private set

    override suspend fun listQuotes(): Result<List<Quote>> = listResult

    override suspend fun createFromService(
        serviceId: String,
        serviceName: String,
        amountMinor: Long,
        clientId: String,
        clientName: String,
    ): Result<Quote> {
        createdCount += 1
        val created = createResult ?: Result.success(
            Quote(
                id = "qt_new",
                clientId = clientId,
                clientName = clientName,
                serviceId = serviceId,
                serviceName = serviceName,
                amountMinor = amountMinor,
                status = QuoteStatus.OPEN,
            ),
        )
        created.onSuccess { quote ->
            val current = listResult.getOrNull().orEmpty()
            listResult = Result.success(listOf(quote) + current)
        }
        return created
    }
}
