package com.meidebolso.core.receipt.data

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.demo.DemoNetworkSimulator
import com.meidebolso.core.quote.data.QuoteRepositoryImpl
import com.meidebolso.core.quote.data.mock.MockQuoteApi
import com.meidebolso.core.quote.domain.QuoteStatus
import com.meidebolso.core.receipt.data.mock.MockReceiptApi
import kotlinx.coroutines.test.runTest
import org.junit.Test

class ReceiptRepositoryImplTest {
    @Test
    fun listReceipts_returnsSeedInMinorUnits() = runTest {
        val network = DemoNetworkSimulator().apply { latencyMillis = 0 }
        val repository = ReceiptRepositoryImpl(
            dataSource = MockReceiptApi(network),
            quoteRepository = QuoteRepositoryImpl(MockQuoteApi(network)),
        )

        val receipts = repository.listReceipts().getOrThrow()

        assertThat(receipts.map { it.id }).contains("rcpt_bruno_paid")
        assertThat(receipts.first { it.id == "rcpt_bruno_paid" }.amountMinor).isEqualTo(8000)
    }

    @Test
    fun payApprovedQuote_marksPaidAndCreatesReceipt() = runTest {
        val network = DemoNetworkSimulator().apply { latencyMillis = 0 }
        val quoteRepository = QuoteRepositoryImpl(MockQuoteApi(network))
        val repository = ReceiptRepositoryImpl(
            dataSource = MockReceiptApi(network),
            quoteRepository = quoteRepository,
        )
        quoteRepository.updateStatus("qt_ana_install", QuoteStatus.APPROVED).getOrThrow()

        val receipt = repository.payApprovedQuote("qt_ana_install").getOrThrow()

        assertThat(receipt.quoteId).isEqualTo("qt_ana_install")
        assertThat(receipt.amountMinor).isEqualTo(18000)
        assertThat(
            quoteRepository.listQuotes().getOrThrow().first { it.id == "qt_ana_install" }.status,
        ).isEqualTo(QuoteStatus.PAID)
        assertThat(repository.listReceipts().getOrThrow().map { it.id }).contains(receipt.id)
    }
}
