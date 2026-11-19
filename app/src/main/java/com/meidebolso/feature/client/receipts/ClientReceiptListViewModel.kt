package com.meidebolso.feature.client.receipts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.demo.domain.DemoClientIdentity
import com.meidebolso.core.receipt.domain.ReceiptRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ClientReceiptListViewModel @Inject constructor(
    private val receiptRepository: ReceiptRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<ClientReceiptListUiState>(ClientReceiptListUiState.Loading)
    val uiState: StateFlow<ClientReceiptListUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = ClientReceiptListUiState.Loading
            _uiState.value = receiptRepository
                .listReceiptsForClient(DemoClientIdentity.DISPLAY_NAME)
                .fold(
                    onSuccess = {
                        if (it.isEmpty()) ClientReceiptListUiState.Empty
                        else ClientReceiptListUiState.Success(it)
                    },
                    onFailure = { ClientReceiptListUiState.Error(canRetry = true) },
                )
        }
    }
}
