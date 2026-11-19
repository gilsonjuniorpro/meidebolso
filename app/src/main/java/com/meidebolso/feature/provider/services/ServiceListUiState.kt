package com.meidebolso.feature.provider.services

import com.meidebolso.core.service.domain.ServiceItem

sealed interface ServiceListUiState {
    data object Loading : ServiceListUiState
    data object Empty : ServiceListUiState
    data class Success(val services: List<ServiceItem>) : ServiceListUiState
    data class Error(val canRetry: Boolean) : ServiceListUiState
}
