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
class ClientQuotePayViewModelTest {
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
    fun pay_delegatesToReceiptRepository() = runTest(dispatcher) {
        val receipts = FakeReceiptRepository()
        val quotes = FakeQuoteRepository(
            Result.success(
                listOf(
                    Quote(
                        id = "qt_ana",
                        clientId = DemoClientIdentity.CLIENT_ID,
                        clientName = DemoClientIdentity.DISPLAY_NAME,
                        serviceId = "svc_install",
                        serviceName = "Instalação",
                        amountMinor = 18000,
                        status = QuoteStatus.APPROVED,
                    ),
                ),
            ),
        )
        val viewModel = ClientQuoteListViewModel(quotes, receipts)
        advanceUntilIdle()

        viewModel.pay("qt_ana")
        advanceUntilIdle()

        assertThat(receipts.paidQuoteIds).containsExactly("qt_ana")
    }
}
