package com.meidebolso.feature.provider.clients

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.client.domain.ClientSummary
import com.meidebolso.core.client.fakes.FakeClientRepository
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
class ClientListFilterTest {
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
    fun onToggleOpenQuotesFilter_showsOnlyClientsWithOpenQuotes() = runTest(dispatcher) {
        val viewModel = ClientListViewModel(
            FakeClientRepository(
                Result.success(
                    listOf(
                        ClientSummary("1", "Ana", "(11) 1", openQuotes = 2),
                        ClientSummary("2", "Bruno", "(11) 2", openQuotes = 0),
                        ClientSummary("3", "Carla", "(11) 3", openQuotes = 1),
                    ),
                ),
            ),
        )
        advanceUntilIdle()

        viewModel.onToggleOpenQuotesFilter()
        advanceUntilIdle()

        val state = viewModel.uiState.value as ClientListUiState.Success
        assertThat(state.content.showOnlyOpenQuotes).isTrue()
        assertThat(state.content.visibleClients.map { it.id }).containsExactly("1", "3")
    }

    @Test
    fun onToggleOpenQuotesFilter_twice_restoresFullList() = runTest(dispatcher) {
        val viewModel = ClientListViewModel(
            FakeClientRepository(
                Result.success(
                    listOf(
                        ClientSummary("1", "Ana", "(11) 1", openQuotes = 2),
                        ClientSummary("2", "Bruno", "(11) 2", openQuotes = 0),
                    ),
                ),
            ),
        )
        advanceUntilIdle()

        viewModel.onToggleOpenQuotesFilter()
        viewModel.onToggleOpenQuotesFilter()
        advanceUntilIdle()

        val state = viewModel.uiState.value as ClientListUiState.Success
        assertThat(state.content.showOnlyOpenQuotes).isFalse()
        assertThat(state.content.visibleClients.map { it.id }).containsExactly("1", "2")
    }

    @Test
    fun clientListContent_filtersOpenQuotesDeterministically() {
        val content = ClientListContent(
            clients = listOf(
                ClientSummary("1", "Ana", "(11) 1", openQuotes = 0),
                ClientSummary("2", "Bruno", "(11) 2", openQuotes = 3),
            ),
            showOnlyOpenQuotes = true,
        )
        assertThat(content.visibleClients.map { it.id }).containsExactly("2")
    }

    @Test
    fun onNameQueryChange_filtersByDisplayName() = runTest(dispatcher) {
        val viewModel = ClientListViewModel(
            FakeClientRepository(
                Result.success(
                    listOf(
                        ClientSummary("1", "Ana Paula", "(11) 1", openQuotes = 2),
                        ClientSummary("2", "Bruno Costa", "(11) 2", openQuotes = 0),
                    ),
                ),
            ),
        )
        advanceUntilIdle()

        viewModel.onNameQueryChange("bru")
        advanceUntilIdle()

        val state = viewModel.uiState.value as ClientListUiState.Success
        assertThat(state.content.nameQuery).isEqualTo("bru")
        assertThat(state.content.visibleClients.map { it.id }).containsExactly("2")
    }
}
