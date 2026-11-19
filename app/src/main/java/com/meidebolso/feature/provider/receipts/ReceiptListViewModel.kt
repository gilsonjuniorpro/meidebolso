package com.meidebolso.feature.provider.receipts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.receipt.domain.ReceiptRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ReceiptListViewModel @Inject constructor(
    private val receiptRepository: ReceiptRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<ReceiptListUiState>(ReceiptListUiState.Loading)
    val uiState: StateFlow<ReceiptListUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = ReceiptListUiState.Loading
            _uiState.value = receiptRepository.listReceipts().fold(
                onSuccess = {
                    if (it.isEmpty()) ReceiptListUiState.Empty else ReceiptListUiState.Success(it)
                },
                onFailure = { ReceiptListUiState.Error(canRetry = true) },
            )
        }
    }
}
