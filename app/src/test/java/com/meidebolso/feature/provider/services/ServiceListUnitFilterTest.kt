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
class ServiceListUnitFilterTest {
    private val dispatcher = StandardTestDispatcher()
    @Before fun setUp() { Dispatchers.setMain(dispatcher) }
    @After fun tearDown() { Dispatchers.resetMain() }

    @Test
    fun onCycleUnitFilter_filtersByUnitLabel() = runTest(dispatcher) {
        val viewModel = ServiceListViewModel(
            FakeServiceRepository(
                Result.success(
                    listOf(
                        ServiceItem("1", "Instalação", 1, "serviço"),
                        ServiceItem("2", "Visita", 2, "visita"),
                        ServiceItem("3", "Hora", 3, "hora"),
                    ),
                ),
            ),
        )
        advanceUntilIdle()
        viewModel.onCycleUnitFilter()
        advanceUntilIdle()
        val state = viewModel.uiState.value as ServiceListUiState.Success
        assertThat(state.content.unitFilter).isEqualTo("hora")
        assertThat(state.content.visibleServices.map { it.id }).containsExactly("3")
    }
}
