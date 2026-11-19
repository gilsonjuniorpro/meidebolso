package com.meidebolso.feature.provider.quotes

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteStatus
import com.meidebolso.core.quote.fakes.FakeQuoteRepository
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
class QuoteListViewModelTest {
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
    fun init_success_exposesQuotes() = runTest(dispatcher) {
        val viewModel = QuoteListViewModel(
            FakeQuoteRepository(
                Result.success(
                    listOf(
                        Quote(
                            id = "qt1",
                            clientId = "cli_ana",
                            clientName = "Ana",
                            serviceId = "svc_install",
                            serviceName = "Instalação",
                            amountMinor = 18000,
                            status = QuoteStatus.OPEN,
                        ),
                    ),
                ),
            ),
        )
        advanceUntilIdle()

        val state = viewModel.uiState.value as QuoteListUiState.Success
        assertThat(state.content.visibleQuotes).hasSize(1)
        assertThat(state.content.visibleQuotes.first().amountMinor).isEqualTo(18000)
    }

    @Test
    fun init_failure_exposesRetryableError() = runTest(dispatcher) {
        val viewModel = QuoteListViewModel(
            FakeQuoteRepository(Result.failure(IllegalStateException("boom"))),
        )
        advanceUntilIdle()

        val state = viewModel.uiState.value as QuoteListUiState.Error
        assertThat(state.canRetry).isTrue()
    }
}
