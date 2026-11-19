package com.meidebolso.core.receipt.data

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.demo.DemoNetworkSimulator
import com.meidebolso.core.quote.data.QuoteRepositoryImpl
import com.meidebolso.core.quote.data.mock.MockQuoteApi
import com.meidebolso.core.receipt.data.mock.MockReceiptApi
import kotlinx.coroutines.test.runTest
import org.junit.Test

class ReceiptRepositoryClientFilterTest {
    @Test
    fun listReceiptsForClient_filtersByClientName() = runTest {
        val network = DemoNetworkSimulator().apply { latencyMillis = 0 }
        val repository = ReceiptRepositoryImpl(
            MockReceiptApi(network),
            QuoteRepositoryImpl(MockQuoteApi(network)),
        )
        val ana = repository.listReceiptsForClient("Ana Paula").getOrThrow()
        val bruno = repository.listReceiptsForClient("Bruno Costa").getOrThrow()
        assertThat(ana).isEmpty()
        assertThat(bruno.map { it.id }).containsExactly("rcpt_bruno_paid")
    }
}
