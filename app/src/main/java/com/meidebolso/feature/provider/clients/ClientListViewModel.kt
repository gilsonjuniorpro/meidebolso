package com.meidebolso.feature.provider.clients
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.client.domain.ClientRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class ClientListViewModel @Inject constructor(private val clientRepository: ClientRepository) : ViewModel() {
    private val _uiState = MutableStateFlow<ClientListUiState>(ClientListUiState.Loading)
    val uiState: StateFlow<ClientListUiState> = _uiState.asStateFlow()
    init { refresh() }
    fun refresh() {
        viewModelScope.launch {
            _uiState.value = ClientListUiState.Loading
            _uiState.value = clientRepository.listClients().fold(
                onSuccess = { if (it.isEmpty()) ClientListUiState.Empty else ClientListUiState.Success(it) },
                onFailure = { ClientListUiState.Error(true) },
            )
        }
    }
}
