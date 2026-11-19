package com.meidebolso.feature.provider.quotes

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.client.domain.ClientSummary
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
class QuoteDiscountCreateViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    @Before fun setUp() { Dispatchers.setMain(dispatcher) }
    @After fun tearDown() { Dispatchers.resetMain() }

    @Test
    fun createDiscountedFromService_usesNinetyPercentAmount() = runTest(dispatcher) {
        val repository = FakeQuoteRepository()
        val viewModel = QuoteListViewModel(repository)
        advanceUntilIdle()
        viewModel.createDiscountedFromService(
            ServiceItem("svc", "Instalação", 10_000, "serviço"),
            ClientSummary("cli", "Ana", "(11)", 0),
        )
        advanceUntilIdle()
        assertThat(repository.createdCount).isEqualTo(1)
        val state = viewModel.uiState.value as QuoteListUiState.Success
        assertThat(state.content.quotes.first().amountMinor).isEqualTo(9_000)
    }
}
