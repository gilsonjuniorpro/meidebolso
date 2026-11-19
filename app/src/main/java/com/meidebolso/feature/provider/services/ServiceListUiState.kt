package com.meidebolso.feature.provider.services

import com.meidebolso.core.service.domain.ServiceItem
import java.util.Locale

data class ServiceListContent(
    val services: List<ServiceItem>,
    val query: String = "",
) {
    val visibleServices: List<ServiceItem>
        get() {
            val normalized = query.trim().lowercase(Locale.ROOT)
            if (normalized.isEmpty()) return services
            return services.filter { it.name.lowercase(Locale.ROOT).contains(normalized) }
        }
}

sealed interface ServiceListUiState {
    data object Loading : ServiceListUiState
    data object Empty : ServiceListUiState
    data class Success(val content: ServiceListContent) : ServiceListUiState
    data class Error(val canRetry: Boolean) : ServiceListUiState
}
