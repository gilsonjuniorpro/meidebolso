package com.meidebolso.feature.provider.clients
import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.client.domain.ClientSummary
import com.meidebolso.core.client.fakes.FakeClientRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.*
import org.junit.*
@OptIn(ExperimentalCoroutinesApi::class)
class ClientListViewModelTest {
  private val dispatcher = StandardTestDispatcher()
  @Before fun setUp() { Dispatchers.setMain(dispatcher) }
  @After fun tearDown() { Dispatchers.resetMain() }
  @Test fun init_success() = runTest(dispatcher) {
    val vm = ClientListViewModel(FakeClientRepository(Result.success(listOf(ClientSummary("1","Ana","(11)",1)))))
    advanceUntilIdle()
    val state = vm.uiState.value as ClientListUiState.Success
    assertThat(state.content.visibleClients).hasSize(1)
  }
}
