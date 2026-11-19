package com.meidebolso.core.quote.data

import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteError
import com.meidebolso.core.quote.domain.QuoteRepository
import com.meidebolso.core.quote.domain.QuoteStatus
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuoteRepositoryImpl @Inject constructor(
    private val dataSource: QuoteDataSource,
) : QuoteRepository {
    override suspend fun listQuotes(): Result<List<Quote>> = runCatching {
        dataSource.listQuotes().quotes.map { dto ->
            Quote(
                id = dto.id,
                clientId = dto.clientId,
                clientName = dto.clientName,
                serviceId = dto.serviceId,
                serviceName = dto.serviceName,
                amountMinor = dto.amountMinor,
                status = QuoteStatus.valueOf(dto.status),
            )
        }
    }.recoverCatching {
        throw QuoteError.Unavailable(it.message ?: "Quote catalog unavailable")
    }
}
