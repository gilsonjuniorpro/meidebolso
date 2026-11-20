package com.meidebolso.feature.client.quotes

import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteStatus

enum class ClientQuoteStatusFilter {
    ALL,
    ACTIONABLE,
    PAID,
}

data class ClientQuoteListContent(
    val quotes: List<Quote>,
    val statusFilter: ClientQuoteStatusFilter = ClientQuoteStatusFilter.ALL,
) {
    val visibleQuotes: List<Quote>
        get() = when (statusFilter) {
            ClientQuoteStatusFilter.ALL -> quotes
            ClientQuoteStatusFilter.ACTIONABLE -> quotes.filter {
                it.status == QuoteStatus.OPEN || it.status == QuoteStatus.SENT || it.status == QuoteStatus.APPROVED
            }
            ClientQuoteStatusFilter.PAID -> quotes.filter { it.status == QuoteStatus.PAID }
        }
}

sealed interface ClientQuoteListUiState {
    data object Loading : ClientQuoteListUiState
    data object Empty : ClientQuoteListUiState
    data class Success(val content: ClientQuoteListContent) : ClientQuoteListUiState
    data class Error(val canRetry: Boolean) : ClientQuoteListUiState
}
