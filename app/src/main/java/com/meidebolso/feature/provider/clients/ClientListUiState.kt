package com.meidebolso.feature.provider.clients

import com.meidebolso.core.client.domain.ClientNameFilter
import com.meidebolso.core.client.domain.ClientSummary

data class ClientListContent(
    val clients: List<ClientSummary>,
    val showOnlyOpenQuotes: Boolean = false,
    val nameQuery: String = "",
) {
    val visibleClients: List<ClientSummary>
        get() {
            val byName = ClientNameFilter.filter(clients, nameQuery)
            return if (showOnlyOpenQuotes) byName.filter { it.openQuotes > 0 } else byName
        }
}

sealed interface ClientListUiState {
    data object Loading : ClientListUiState
    data object Empty : ClientListUiState
    data class Success(val content: ClientListContent) : ClientListUiState
    data class Error(val canRetry: Boolean) : ClientListUiState
}
