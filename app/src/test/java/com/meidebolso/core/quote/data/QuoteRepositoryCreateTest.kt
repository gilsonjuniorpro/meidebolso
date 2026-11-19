package com.meidebolso.core.quote.data

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.demo.DemoNetworkSimulator
import com.meidebolso.core.quote.data.mock.MockQuoteApi
import com.meidebolso.core.quote.domain.QuoteStatus
import kotlinx.coroutines.test.runTest
import org.junit.Test

class QuoteRepositoryCreateTest {
    @Test
    fun createFromService_prependsOpenQuoteWithServicePrice() = runTest {
        val api = MockQuoteApi(DemoNetworkSimulator().apply { latencyMillis = 0 })
        val repository = QuoteRepositoryImpl(api)

        val created = repository.createFromService(
            serviceId = "svc_install",
            serviceName = "Instalação elétrica",
            amountMinor = 18000,
            clientId = "cli_ana",
            clientName = "Ana Paula",
        ).getOrThrow()

        assertThat(created.status).isEqualTo(QuoteStatus.OPEN)
        assertThat(created.amountMinor).isEqualTo(18000)
        assertThat(created.clientId).isEqualTo("cli_ana")
        assertThat(repository.listQuotes().getOrThrow().first().id).isEqualTo(created.id)
    }
}
