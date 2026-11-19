package com.meidebolso.feature.provider.services

import com.meidebolso.core.service.domain.ServiceItem
import java.util.Locale

data class ServiceListContent(
    val services: List<ServiceItem>,
    val query: String = "",
    val unitFilter: String? = null,
) {
    val visibleServices: List<ServiceItem>
        get() {
            val normalized = query.trim().lowercase(Locale.ROOT)
            return services.filter { service ->
                val matchesQuery = normalized.isEmpty() ||
                    service.name.lowercase(Locale.ROOT).contains(normalized)
                val matchesUnit = unitFilter == null || service.unitLabel == unitFilter
                matchesQuery && matchesUnit
            }
        }
}

sealed interface ServiceListUiState {
    data object Loading : ServiceListUiState
    data object Empty : ServiceListUiState
    data class Success(val content: ServiceListContent) : ServiceListUiState
    data class Error(val canRetry: Boolean) : ServiceListUiState
}
