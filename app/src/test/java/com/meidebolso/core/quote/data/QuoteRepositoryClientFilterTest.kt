package com.meidebolso.core.quote.data

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.demo.DemoNetworkSimulator
import com.meidebolso.core.demo.domain.DemoClientIdentity
import com.meidebolso.core.quote.data.mock.MockQuoteApi
import com.meidebolso.core.quote.domain.QuoteStatus
import kotlinx.coroutines.test.runTest
import org.junit.Test

class QuoteRepositoryClientFilterTest {
    @Test
    fun listQuotesForClient_returnsOnlyMatchingClient() = runTest {
        val repository = QuoteRepositoryImpl(
            MockQuoteApi(DemoNetworkSimulator().apply { latencyMillis = 0 }),
        )

        val quotes = repository.listQuotesForClient(DemoClientIdentity.CLIENT_ID).getOrThrow()

        assertThat(quotes.map { it.clientId }.toSet()).containsExactly(DemoClientIdentity.CLIENT_ID)
        assertThat(quotes).isNotEmpty()
    }

    @Test
    fun updateStatus_persistsApproved() = runTest {
        val repository = QuoteRepositoryImpl(
            MockQuoteApi(DemoNetworkSimulator().apply { latencyMillis = 0 }),
        )

        val updated = repository.updateStatus("qt_ana_install", QuoteStatus.APPROVED).getOrThrow()

        assertThat(updated.status).isEqualTo(QuoteStatus.APPROVED)
        assertThat(
            repository.listQuotes().getOrThrow().first { it.id == "qt_ana_install" }.status,
        ).isEqualTo(QuoteStatus.APPROVED)
    }
}
