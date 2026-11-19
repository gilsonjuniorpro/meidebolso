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
class QuoteListStatusFilterTest {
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
    fun onCycleStatusFilter_showsOnlyOpenThenSent() = runTest(dispatcher) {
        val viewModel = QuoteListViewModel(
            FakeQuoteRepository(
                Result.success(
                    listOf(
                        quote("1", QuoteStatus.OPEN),
                        quote("2", QuoteStatus.SENT),
                        quote("3", QuoteStatus.APPROVED),
                        quote("4", QuoteStatus.PAID),
                    ),
                ),
            ),
        )
        advanceUntilIdle()

        viewModel.onCycleStatusFilter()
        advanceUntilIdle()
        var state = viewModel.uiState.value as QuoteListUiState.Success
        assertThat(state.content.statusFilter).isEqualTo(QuoteStatusFilter.OPEN)
        assertThat(state.content.visibleQuotes.map { it.id }).containsExactly("1")

        viewModel.onCycleStatusFilter()
        advanceUntilIdle()
        state = viewModel.uiState.value as QuoteListUiState.Success
        assertThat(state.content.statusFilter).isEqualTo(QuoteStatusFilter.SENT)
        assertThat(state.content.visibleQuotes.map { it.id }).containsExactly("2")
    }

    @Test
    fun quoteListContent_filtersPaidDeterministically() {
        val content = QuoteListContent(
            quotes = listOf(quote("1", QuoteStatus.OPEN), quote("2", QuoteStatus.PAID)),
            statusFilter = QuoteStatusFilter.PAID,
        )
        assertThat(content.visibleQuotes.map { it.id }).containsExactly("2")
    }

    private fun quote(id: String, status: QuoteStatus) = Quote(
        id = id,
        clientId = "cli",
        clientName = "Cliente",
        serviceId = "svc",
        serviceName = "Serviço",
        amountMinor = 1000,
        status = status,
    )
}
