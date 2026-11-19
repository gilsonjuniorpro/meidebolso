package com.meidebolso.feature.provider.services

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.service.domain.ServiceItem
import com.meidebolso.core.service.domain.ServiceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ServiceListViewModel @Inject constructor(
    private val serviceRepository: ServiceRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<ServiceListUiState>(ServiceListUiState.Loading)
    val uiState: StateFlow<ServiceListUiState> = _uiState.asStateFlow()

    private var query: String = ""
    private var unitFilter: String? = null
    private var cached: List<ServiceItem> = emptyList()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = ServiceListUiState.Loading
            _uiState.value = serviceRepository.listServices().fold(
                onSuccess = { services ->
                    cached = services
                    if (services.isEmpty()) {
                        ServiceListUiState.Empty
                    } else {
                        ServiceListUiState.Success(ServiceListContent(services, query, unitFilter))
                    }
                },
                onFailure = { ServiceListUiState.Error(canRetry = true) },
            )
        }
    }

    fun onQueryChange(value: String) {
        query = value
        publishContent()
    }

    fun onCycleUnitFilter() {
        val units = cached.map { it.unitLabel }.distinct().sorted()
        unitFilter = when (unitFilter) {
            null -> units.firstOrNull()
            units.lastOrNull() -> null
            else -> units.getOrNull(units.indexOf(unitFilter) + 1)
        }
        publishContent()
    }

    private fun publishContent() {
        val current = _uiState.value
        if (current is ServiceListUiState.Success || cached.isNotEmpty()) {
            _uiState.value = ServiceListUiState.Success(
                ServiceListContent(cached, query, unitFilter),
            )
        }
    }
}
