package com.meidebolso.core.demo.data

import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.demo.DemoNetworkSimulator
import com.meidebolso.core.demo.domain.DemoProfile
import com.meidebolso.core.quote.data.QuoteRepositoryImpl
import com.meidebolso.core.quote.data.mock.MockQuoteApi
import com.meidebolso.core.quote.domain.QuoteStatus
import com.meidebolso.core.receipt.data.ReceiptRepositoryImpl
import com.meidebolso.core.receipt.data.mock.MockReceiptApi
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder

@OptIn(ExperimentalCoroutinesApi::class)
class DemoResetTest {
    @get:Rule
    val temporaryFolder = TemporaryFolder()

    @Test
    fun resetDemo_restoresQuoteSeedAndClearsProfile() = runTest {
        val network = DemoNetworkSimulator().apply { latencyMillis = 0 }
        val quoteApi = MockQuoteApi(network)
        val receiptApi = MockReceiptApi(network)
        val dataStore = PreferenceDataStoreFactory.create(
            scope = backgroundScope,
            produceFile = {
                temporaryFolder.newFile("demo_reset_${System.nanoTime()}.preferences_pb")
            },
        )
        val session = DemoSessionRepositoryImpl(
            dataSource = DemoSessionPreferencesDataSource(dataStore),
            quoteApi = quoteApi,
            receiptApi = receiptApi,
            networkSimulator = network,
        )
        val quotes = QuoteRepositoryImpl(quoteApi)
        quotes.createFromService(
            serviceId = "svc_install",
            serviceName = "Instalação",
            amountMinor = 18000,
            clientId = "cli_ana",
            clientName = "Ana",
        ).getOrThrow()
        network.latencyMillis = 2_000L
        network.forceFailure = true
        session.selectProfile(DemoProfile.PROVIDER)

        session.resetDemo()

        assertThat(session.activeProfile.first()).isNull()
        assertThat(network.forceFailure).isFalse()
        assertThat(network.latencyMillis).isEqualTo(DemoNetworkSimulator.DEFAULT_LATENCY_MILLIS)
        assertThat(quotes.listQuotes().getOrThrow().map { it.id })
            .containsExactlyElementsIn(
                listOf("qt_ana_install", "qt_ana_visit", "qt_carla_hour", "qt_bruno_paid"),
            )
            .inOrder()
        assertThat(
            ReceiptRepositoryImpl(receiptApi, quotes).listReceipts().getOrThrow().map { it.id },
        ).containsExactly("rcpt_bruno_paid")
        assertThat(quotes.listQuotes().getOrThrow().count { it.status == QuoteStatus.OPEN })
            .isEqualTo(3)
    }
}
