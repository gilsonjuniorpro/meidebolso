package com.meidebolso.core.quote.data

import com.meidebolso.core.quote.data.dto.QuoteDto
import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteError
import com.meidebolso.core.quote.domain.QuoteRepository
import com.meidebolso.core.quote.domain.QuoteStatus
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuoteRepositoryImpl @Inject constructor(
    private val dataSource: QuoteDataSource,
) : QuoteRepository {
    override suspend fun listQuotes(): Result<List<Quote>> = runCatching {
        dataSource.listQuotes().quotes.map(::toDomain)
    }.recoverCatching {
        throw QuoteError.Unavailable(it.message ?: "Quote catalog unavailable")
    }

    override suspend fun listQuotesForClient(clientId: String): Result<List<Quote>> =
        listQuotes().map { quotes -> quotes.filter { it.clientId == clientId } }

    override suspend fun createFromService(
        serviceId: String,
        serviceName: String,
        amountMinor: Long,
        clientId: String,
        clientName: String,
    ): Result<Quote> = runCatching {
        val created = dataSource.createQuote(
            QuoteDto(
                id = "qt_${UUID.randomUUID().toString().take(8)}",
                clientId = clientId,
                clientName = clientName,
                serviceId = serviceId,
                serviceName = serviceName,
                amountMinor = amountMinor,
                status = QuoteStatus.OPEN.name,
                notes = "",
            ),
        )
        toDomain(created)
    }.recoverCatching {
        throw QuoteError.Unavailable(it.message ?: "Could not create quote")
    }

    override suspend fun updateStatus(quoteId: String, status: QuoteStatus): Result<Quote> =
        runCatching {
            toDomain(dataSource.updateQuoteStatus(quoteId, status.name))
        }.recoverCatching {
            throw QuoteError.Unavailable(it.message ?: "Could not update quote")
        }

    private fun toDomain(dto: QuoteDto): Quote = Quote(
        id = dto.id,
        clientId = dto.clientId,
        clientName = dto.clientName,
        serviceId = dto.serviceId,
        serviceName = dto.serviceName,
        amountMinor = dto.amountMinor,
        status = QuoteStatus.valueOf(dto.status),
        notes = dto.notes,
    )
}
