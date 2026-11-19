package com.meidebolso.feature.provider.clients

import com.meidebolso.core.client.domain.ClientSummary

data class ClientListContent(
    val clients: List<ClientSummary>,
    val showOnlyOpenQuotes: Boolean = false,
) {
    val visibleClients: List<ClientSummary>
        get() = if (showOnlyOpenQuotes) clients.filter { it.openQuotes > 0 } else clients
}

sealed interface ClientListUiState {
    data object Loading : ClientListUiState
    data object Empty : ClientListUiState
    data class Success(val content: ClientListContent) : ClientListUiState
    data class Error(val canRetry: Boolean) : ClientListUiState
}
