package com.meidebolso.feature.client.quotes

import com.meidebolso.core.quote.domain.Quote

sealed interface ClientQuoteListUiState {
    data object Loading : ClientQuoteListUiState
    data object Empty : ClientQuoteListUiState
    data class Success(val quotes: List<Quote>) : ClientQuoteListUiState
    data class Error(val canRetry: Boolean) : ClientQuoteListUiState
}
