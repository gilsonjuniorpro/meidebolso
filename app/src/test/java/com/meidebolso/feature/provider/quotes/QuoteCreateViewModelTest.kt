package com.meidebolso.feature.provider.quotes

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.client.domain.ClientSummary
import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteStatus
import com.meidebolso.core.quote.fakes.FakeQuoteRepository
import com.meidebolso.core.service.domain.ServiceItem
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
class QuoteCreateViewModelTest {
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
    fun createFromService_refreshesListWithNewQuote() = runTest(dispatcher) {
        val repository = FakeQuoteRepository(
            listResult = Result.success(
                listOf(
                    Quote(
                        id = "qt_old",
                        clientId = "cli_ana",
                        clientName = "Ana",
                        serviceId = "svc_visit",
                        serviceName = "Visita",
                        amountMinor = 8000,
                        status = QuoteStatus.OPEN,
                    ),
                ),
            ),
        )
        val viewModel = QuoteListViewModel(repository)
        advanceUntilIdle()

        viewModel.createFromService(
            service = ServiceItem("svc_install", "Instalação", 18000, "serviço"),
            client = ClientSummary("cli_ana", "Ana", "(11)", 1),
        )
        advanceUntilIdle()

        assertThat(repository.createdCount).isEqualTo(1)
        val state = viewModel.uiState.value as QuoteListUiState.Success
        assertThat(state.content.visibleQuotes.first().id).isEqualTo("qt_new")
        assertThat(state.content.visibleQuotes.first().amountMinor).isEqualTo(18000)
    }
}
