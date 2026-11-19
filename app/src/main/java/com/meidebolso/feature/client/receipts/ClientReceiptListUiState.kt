package com.meidebolso.feature.client.receipts

import com.meidebolso.core.receipt.domain.Receipt

sealed interface ClientReceiptListUiState {
    data object Loading : ClientReceiptListUiState
    data object Empty : ClientReceiptListUiState
    data class Success(val receipts: List<Receipt>) : ClientReceiptListUiState
    data class Error(val canRetry: Boolean) : ClientReceiptListUiState
}
