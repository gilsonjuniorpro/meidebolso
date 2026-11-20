package com.meidebolso.feature.client.quotes

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.demo.domain.DemoClientIdentity
import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteStatus
import com.meidebolso.core.quote.fakes.FakeQuoteRepository
import com.meidebolso.core.receipt.fakes.FakeReceiptRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ClientQuoteListViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun init_loadsOnlyDemoClientQuotes() = runTest(dispatcher) {
        val viewModel = ClientQuoteListViewModel(
            FakeQuoteRepository(
                Result.success(
                    listOf(
                        Quote(
                            id = "qt_ana",
                            clientId = DemoClientIdentity.CLIENT_ID,
                            clientName = DemoClientIdentity.DISPLAY_NAME,
                            serviceId = "svc_install",
                            serviceName = "Instalação",
                            amountMinor = 18000,
                            status = QuoteStatus.OPEN,
                        ),
                        Quote(
                            id = "qt_carla",
                            clientId = "cli_carla",
                            clientName = "Carla",
                            serviceId = "svc_hour",
                            serviceName = "Hora",
                            amountMinor = 12000,
                            status = QuoteStatus.OPEN,
                        ),
                    ),
                ),
            ),
            FakeReceiptRepository(),
        )
        advanceUntilIdle()

        val state = viewModel.uiState.value as ClientQuoteListUiState.Success
        assertThat(state.content.visibleQuotes.map { it.id }).containsExactly("qt_ana")
    }

    @Test
    fun approve_updatesQuoteToApproved() = runTest(dispatcher) {
        val repository = FakeQuoteRepository(
            Result.success(
                listOf(
                    Quote(
                        id = "qt_ana",
                        clientId = DemoClientIdentity.CLIENT_ID,
                        clientName = DemoClientIdentity.DISPLAY_NAME,
                        serviceId = "svc_install",
                        serviceName = "Instalação",
                        amountMinor = 18000,
                        status = QuoteStatus.OPEN,
                    ),
                ),
            ),
        )
        val viewModel = ClientQuoteListViewModel(repository, FakeReceiptRepository())
        advanceUntilIdle()

        viewModel.approve("qt_ana")
        advanceUntilIdle()

        assertThat(repository.lastUpdatedStatus).isEqualTo(QuoteStatus.APPROVED)
        val state = viewModel.uiState.value as ClientQuoteListUiState.Success
        assertThat(state.content.visibleQuotes.single().status).isEqualTo(QuoteStatus.APPROVED)
    }

    @Test
    fun reject_updatesQuoteToRejected() = runTest(dispatcher) {
        val repository = FakeQuoteRepository(
            Result.success(
                listOf(
                    Quote(
                        id = "qt_ana",
                        clientId = DemoClientIdentity.CLIENT_ID,
                        clientName = DemoClientIdentity.DISPLAY_NAME,
                        serviceId = "svc_install",
                        serviceName = "Instalação",
                        amountMinor = 18000,
                        status = QuoteStatus.OPEN,
                    ),
                ),
            ),
        )
        val viewModel = ClientQuoteListViewModel(repository, FakeReceiptRepository())
        advanceUntilIdle()

        viewModel.reject("qt_ana")
        advanceUntilIdle()

        assertThat(repository.lastUpdatedStatus).isEqualTo(QuoteStatus.REJECTED)
    }
}
