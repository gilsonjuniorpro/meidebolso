package com.meidebolso.feature.provider.quotes

import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteStatus
import com.meidebolso.feature.provider.summary.OpenQuotesSummary

enum class QuoteStatusFilter {
    ALL,
    OPEN,
    SENT,
    APPROVED,
    PAID,
}

data class QuoteListContent(
    val quotes: List<Quote>,
    val statusFilter: QuoteStatusFilter = QuoteStatusFilter.ALL,
) {
    val summary: OpenQuotesSummary
        get() = OpenQuotesSummary.from(quotes)

    val visibleQuotes: List<Quote>
        get() = when (statusFilter) {
            QuoteStatusFilter.ALL -> quotes
            QuoteStatusFilter.OPEN -> quotes.filter { it.status == QuoteStatus.OPEN }
            QuoteStatusFilter.SENT -> quotes.filter { it.status == QuoteStatus.SENT }
            QuoteStatusFilter.APPROVED -> quotes.filter { it.status == QuoteStatus.APPROVED }
            QuoteStatusFilter.PAID -> quotes.filter { it.status == QuoteStatus.PAID }
        }
}

sealed interface QuoteListUiState {
    data object Loading : QuoteListUiState
    data object Empty : QuoteListUiState
    data class Success(val content: QuoteListContent) : QuoteListUiState
    data class Error(val canRetry: Boolean) : QuoteListUiState
}
