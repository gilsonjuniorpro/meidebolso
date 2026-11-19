package com.meidebolso.core.receipt.fakes

import com.meidebolso.core.receipt.domain.Receipt
import com.meidebolso.core.receipt.domain.ReceiptRepository

class FakeReceiptRepository(
    private var listResult: Result<List<Receipt>> = Result.success(emptyList()),
    private val payResult: Result<Receipt>? = null,
) : ReceiptRepository {
    var paidQuoteIds: MutableList<String> = mutableListOf()
        private set

    override suspend fun listReceipts(): Result<List<Receipt>> = listResult

    override suspend fun listReceiptsForClient(clientName: String): Result<List<Receipt>> =
        listReceipts().map { receipts -> receipts.filter { it.clientName == clientName } }

    override suspend fun payApprovedQuote(quoteId: String): Result<Receipt> {
        paidQuoteIds += quoteId
        return payResult ?: Result.success(
            Receipt(
                id = "rcpt_new",
                quoteId = quoteId,
                clientName = "Ana",
                serviceName = "Serviço",
                amountMinor = 1000,
                paidAtEpochMs = 1L,
            ),
        )
    }
}
