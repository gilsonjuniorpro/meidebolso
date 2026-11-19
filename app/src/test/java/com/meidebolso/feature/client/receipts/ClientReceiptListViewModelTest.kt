package com.meidebolso.feature.client.receipts

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.demo.domain.DemoClientIdentity
import com.meidebolso.core.receipt.domain.Receipt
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
class ClientReceiptListViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    @Before fun setUp() { Dispatchers.setMain(dispatcher) }
    @After fun tearDown() { Dispatchers.resetMain() }

    @Test
    fun init_loadsOnlyDemoClientReceipts() = runTest(dispatcher) {
        val viewModel = ClientReceiptListViewModel(
            FakeReceiptRepository(
                listResult = Result.success(
                    listOf(
                        Receipt("r1", "q1", DemoClientIdentity.DISPLAY_NAME, "Instalação", 18000, 1L),
                        Receipt("r2", "q2", "Bruno Costa", "Visita", 8000, 2L),
                    ),
                ),
            ),
        )
        advanceUntilIdle()
        val state = viewModel.uiState.value as ClientReceiptListUiState.Success
        assertThat(state.receipts.map { it.id }).containsExactly("r1")
    }
}
