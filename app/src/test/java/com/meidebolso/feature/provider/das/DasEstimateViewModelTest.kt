package com.meidebolso.feature.provider.das

import com.google.common.truth.Truth.assertThat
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
class DasEstimateViewModelTest {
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
    fun init_ready_exposesEstimateFromReceipts() = runTest(dispatcher) {
        val viewModel = DasEstimateViewModel(
            FakeReceiptRepository(
                listResult = Result.success(
                    listOf(
                        Receipt("r1", "q1", "Ana", "Serviço", 10_000, 1L),
                        Receipt("r2", "q2", "Bruno", "Visita", 5_000, 2L),
                    ),
                ),
            ),
        )
        advanceUntilIdle()

        val state = viewModel.uiState.value as DasEstimateUiState.Ready
        assertThat(state.estimate.paidRevenue.amountMinor).isEqualTo(15_000)
        assertThat(state.estimate.dasDue.amountMinor).isEqualTo(900)
    }

    @Test
    fun init_failure_exposesRetryableError() = runTest(dispatcher) {
        val viewModel = DasEstimateViewModel(
            FakeReceiptRepository(listResult = Result.failure(IllegalStateException("boom"))),
        )
        advanceUntilIdle()

        val state = viewModel.uiState.value as DasEstimateUiState.Error
        assertThat(state.canRetry).isTrue()
    }
}
