package com.meidebolso.feature.provider.revenue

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
class PaidRevenueViewModelTest {
    private val dispatcher = StandardTestDispatcher()

    @Before fun setUp() { Dispatchers.setMain(dispatcher) }
    @After fun tearDown() { Dispatchers.resetMain() }

    @Test
    fun init_ready_sumsReceiptAmounts() = runTest(dispatcher) {
        val viewModel = PaidRevenueViewModel(
            FakeReceiptRepository(
                listResult = Result.success(
                    listOf(
                        Receipt("r1", "q1", "Ana", "A", 8000, 1L),
                        Receipt("r2", "q2", "Bruno", "B", 2000, 2L),
                    ),
                ),
            ),
        )
        advanceUntilIdle()
        val state = viewModel.uiState.value as PaidRevenueUiState.Ready
        assertThat(state.totalPaid.amountMinor).isEqualTo(10000)
        assertThat(state.receiptCount).isEqualTo(2)
    }
}
