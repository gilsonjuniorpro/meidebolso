package com.meidebolso.feature.provider.services

import com.google.common.truth.Truth.assertThat
import com.meidebolso.core.service.domain.ServiceItem
import com.meidebolso.core.service.fakes.FakeServiceRepository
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
class ServiceListSearchTest {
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
    fun onQueryChange_filtersByServiceNameIgnoringCase() = runTest(dispatcher) {
        val viewModel = ServiceListViewModel(
            FakeServiceRepository(
                Result.success(
                    listOf(
                        ServiceItem("1", "Instalação elétrica", 18000, "serviço"),
                        ServiceItem("2", "Visita técnica", 8000, "visita"),
                        ServiceItem("3", "Hora técnica", 12000, "hora"),
                    ),
                ),
            ),
        )
        advanceUntilIdle()

        viewModel.onQueryChange("visita")
        advanceUntilIdle()

        val state = viewModel.uiState.value as ServiceListUiState.Success
        assertThat(state.content.query).isEqualTo("visita")
        assertThat(state.content.visibleServices.map { it.id }).containsExactly("2")
    }

    @Test
    fun serviceListContent_emptyQueryShowsAll() {
        val content = ServiceListContent(
            services = listOf(
                ServiceItem("1", "A", 1, "u"),
                ServiceItem("2", "B", 2, "u"),
            ),
            query = "   ",
        )
        assertThat(content.visibleServices).hasSize(2)
    }
}
