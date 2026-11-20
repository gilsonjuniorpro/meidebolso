package com.meidebolso.feature.provider.clients

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.client.domain.ClientRepository
import com.meidebolso.core.client.domain.ClientSummary
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ClientListViewModel @Inject constructor(
    private val clientRepository: ClientRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<ClientListUiState>(ClientListUiState.Loading)
    val uiState: StateFlow<ClientListUiState> = _uiState.asStateFlow()

    private var showOnlyOpenQuotes = false
    private var nameQuery = ""
    private var cached: List<ClientSummary> = emptyList()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = ClientListUiState.Loading
            _uiState.value = clientRepository.listClients().fold(
                onSuccess = { clients ->
                    cached = clients
                    if (clients.isEmpty()) {
                        ClientListUiState.Empty
                    } else {
                        ClientListUiState.Success(ClientListContent(clients, showOnlyOpenQuotes, nameQuery))
                    }
                },
                onFailure = { ClientListUiState.Error(canRetry = true) },
            )
        }
    }

    fun onToggleOpenQuotesFilter() {
        showOnlyOpenQuotes = !showOnlyOpenQuotes
        publishFilters()
    }

    fun onNameQueryChange(query: String) {
        nameQuery = query
        publishFilters()
    }

    private fun publishFilters() {
        val current = _uiState.value
        if (current is ClientListUiState.Success) {
            _uiState.value = ClientListUiState.Success(
                current.content.copy(
                    showOnlyOpenQuotes = showOnlyOpenQuotes,
                    nameQuery = nameQuery,
                ),
            )
        } else if (cached.isNotEmpty()) {
            _uiState.value = ClientListUiState.Success(
                ClientListContent(cached, showOnlyOpenQuotes, nameQuery),
            )
        }
    }
}
