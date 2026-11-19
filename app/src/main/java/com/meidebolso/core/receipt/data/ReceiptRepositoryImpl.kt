package com.meidebolso.core.receipt.data

import com.meidebolso.core.quote.domain.QuoteRepository
import com.meidebolso.core.quote.domain.QuoteStatus
import com.meidebolso.core.receipt.data.dto.ReceiptDto
import com.meidebolso.core.receipt.domain.Receipt
import com.meidebolso.core.receipt.domain.ReceiptError
import com.meidebolso.core.receipt.domain.ReceiptRepository
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ReceiptRepositoryImpl @Inject constructor(
    private val dataSource: ReceiptDataSource,
    private val quoteRepository: QuoteRepository,
) : ReceiptRepository {
    override suspend fun listReceipts(): Result<List<Receipt>> = runCatching {
        dataSource.listReceipts().receipts.map(::toDomain)
    }.recoverCatching {
        throw ReceiptError.Unavailable(it.message ?: "Receipt catalog unavailable")
    }

    override suspend fun listReceiptsForClient(clientName: String): Result<List<Receipt>> =
        listReceipts().map { receipts -> receipts.filter { it.clientName == clientName } }

    override suspend fun payApprovedQuote(quoteId: String): Result<Receipt> = runCatching {
        val quote = quoteRepository.listQuotes().getOrThrow().firstOrNull { it.id == quoteId }
            ?: error("Quote not found: $quoteId")
        require(quote.status == QuoteStatus.APPROVED) {
            "Only approved quotes can be paid"
        }
        quoteRepository.updateStatus(quoteId, QuoteStatus.PAID).getOrThrow()
        val created = dataSource.createReceipt(
            ReceiptDto(
                id = "rcpt_${UUID.randomUUID().toString().take(8)}",
                quoteId = quote.id,
                clientName = quote.clientName,
                serviceName = quote.serviceName,
                amountMinor = quote.amountMinor,
                paidAtEpochMs = System.currentTimeMillis(),
            ),
        )
        toDomain(created)
    }.recoverCatching {
        throw ReceiptError.Unavailable(it.message ?: "Could not pay quote")
    }

    private fun toDomain(dto: ReceiptDto): Receipt = Receipt(
        id = dto.id,
        quoteId = dto.quoteId,
        clientName = dto.clientName,
        serviceName = dto.serviceName,
        amountMinor = dto.amountMinor,
        paidAtEpochMs = dto.paidAtEpochMs,
    )
}
