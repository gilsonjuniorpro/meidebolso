package com.meidebolso.feature.provider.clients
import com.meidebolso.core.client.domain.ClientSummary
sealed interface ClientListUiState {
    data object Loading : ClientListUiState
    data object Empty : ClientListUiState
    data class Success(val clients: List<ClientSummary>) : ClientListUiState
    data class Error(val canRetry: Boolean) : ClientListUiState
}
