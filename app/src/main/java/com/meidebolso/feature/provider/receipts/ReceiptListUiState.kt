package com.meidebolso.feature.provider.receipts

import com.meidebolso.core.receipt.domain.Receipt

sealed interface ReceiptListUiState {
    data object Loading : ReceiptListUiState
    data object Empty : ReceiptListUiState
    data class Success(val receipts: List<Receipt>) : ReceiptListUiState
    data class Error(val canRetry: Boolean) : ReceiptListUiState
}
