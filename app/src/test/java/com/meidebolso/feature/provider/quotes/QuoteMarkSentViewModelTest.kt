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
class QuoteMarkSentViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    @Before fun setUp() { Dispatchers.setMain(dispatcher) }
    @After fun tearDown() { Dispatchers.resetMain() }

    @Test
    fun markAsSent_updatesStatusToSent() = runTest(dispatcher) {
        val repository = FakeQuoteRepository(
            Result.success(
                listOf(
                    Quote("qt1", "cli", "Ana", "svc", "Serviço", 1000, QuoteStatus.OPEN),
                ),
            ),
        )
        val viewModel = QuoteListViewModel(repository)
        advanceUntilIdle()
        viewModel.markAsSent("qt1")
        advanceUntilIdle()
        assertThat(repository.lastUpdatedStatus).isEqualTo(QuoteStatus.SENT)
        val state = viewModel.uiState.value as QuoteListUiState.Success
        assertThat(state.content.quotes.single().status).isEqualTo(QuoteStatus.SENT)
    }
}
