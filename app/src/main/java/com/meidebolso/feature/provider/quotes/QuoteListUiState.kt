package com.meidebolso.feature.provider.quotes

import com.meidebolso.core.quote.domain.Quote

sealed interface QuoteListUiState {
    data object Loading : QuoteListUiState
    data object Empty : QuoteListUiState
    data class Success(val quotes: List<Quote>) : QuoteListUiState
    data class Error(val canRetry: Boolean) : QuoteListUiState
}
