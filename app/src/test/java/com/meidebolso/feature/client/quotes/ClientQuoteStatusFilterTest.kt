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
class ClientQuoteStatusFilterTest {
    private val dispatcher = StandardTestDispatcher()
    @Before fun setUp() { Dispatchers.setMain(dispatcher) }
    @After fun tearDown() { Dispatchers.resetMain() }

    @Test
    fun onCycleStatusFilter_showsActionableThenPaid() = runTest(dispatcher) {
        val vm = ClientQuoteListViewModel(
            FakeQuoteRepository(
                Result.success(
                    listOf(
                        q("1", QuoteStatus.OPEN),
                        q("2", QuoteStatus.PAID),
                        q("3", QuoteStatus.SENT),
                    ),
                ),
            ),
            FakeReceiptRepository(),
        )
        advanceUntilIdle()
        vm.onCycleStatusFilter()
        advanceUntilIdle()
        var state = vm.uiState.value as ClientQuoteListUiState.Success
        assertThat(state.content.statusFilter).isEqualTo(ClientQuoteStatusFilter.ACTIONABLE)
        assertThat(state.content.visibleQuotes.map { it.id }).containsExactly("1", "3")
        vm.onCycleStatusFilter()
        advanceUntilIdle()
        state = vm.uiState.value as ClientQuoteListUiState.Success
        assertThat(state.content.visibleQuotes.map { it.id }).containsExactly("2")
    }

    private fun q(id: String, status: QuoteStatus) = Quote(
        id, DemoClientIdentity.CLIENT_ID, DemoClientIdentity.DISPLAY_NAME, "svc", "Serviço", 1000, status,
    )
}
