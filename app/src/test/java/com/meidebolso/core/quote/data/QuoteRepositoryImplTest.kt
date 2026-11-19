package com.meidebolso.core.quote.data

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.demo.DemoNetworkSimulator
import com.meidebolso.core.quote.data.mock.MockQuoteApi
import com.meidebolso.core.quote.domain.QuoteStatus
import kotlinx.coroutines.test.runTest
import org.junit.Test

class QuoteRepositoryImplTest {
    @Test
    fun listQuotes_returnsSeedWithOpenAndPaid() = runTest {
        val repository = QuoteRepositoryImpl(
            MockQuoteApi(DemoNetworkSimulator().apply { latencyMillis = 0 }),
        )

        val quotes = repository.listQuotes().getOrThrow()

        assertThat(quotes.map { it.id }).containsAtLeast(
            "qt_ana_install",
            "qt_carla_hour",
            "qt_bruno_paid",
        )
        assertThat(quotes.first { it.id == "qt_bruno_paid" }.status).isEqualTo(QuoteStatus.PAID)
        assertThat(quotes.first { it.id == "qt_ana_install" }.amountMinor).isEqualTo(18000)
    }
}
