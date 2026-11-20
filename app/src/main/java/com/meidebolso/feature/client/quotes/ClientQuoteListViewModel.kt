package com.meidebolso.feature.client.quotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.demo.domain.DemoClientIdentity
import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteRepository
import com.meidebolso.core.quote.domain.QuoteStatus
import com.meidebolso.core.receipt.domain.ReceiptRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ClientQuoteListViewModel @Inject constructor(
    private val quoteRepository: QuoteRepository,
    private val receiptRepository: ReceiptRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<ClientQuoteListUiState>(ClientQuoteListUiState.Loading)
    val uiState: StateFlow<ClientQuoteListUiState> = _uiState.asStateFlow()

    private var statusFilter = ClientQuoteStatusFilter.ALL
    private var cached: List<Quote> = emptyList()

    init { refresh() }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = ClientQuoteListUiState.Loading
            _uiState.value = quoteRepository.listQuotesForClient(DemoClientIdentity.CLIENT_ID).fold(
                onSuccess = { quotes ->
                    cached = quotes
                    if (quotes.isEmpty()) ClientQuoteListUiState.Empty
                    else ClientQuoteListUiState.Success(ClientQuoteListContent(quotes, statusFilter))
                },
                onFailure = { ClientQuoteListUiState.Error(canRetry = true) },
            )
        }
    }

    fun onCycleStatusFilter() {
        statusFilter = when (statusFilter) {
            ClientQuoteStatusFilter.ALL -> ClientQuoteStatusFilter.ACTIONABLE
            ClientQuoteStatusFilter.ACTIONABLE -> ClientQuoteStatusFilter.PAID
            ClientQuoteStatusFilter.PAID -> ClientQuoteStatusFilter.ALL
        }
        val current = _uiState.value
        if (current is ClientQuoteListUiState.Success) {
            _uiState.value = ClientQuoteListUiState.Success(current.content.copy(statusFilter = statusFilter))
        } else if (cached.isNotEmpty()) {
            _uiState.value = ClientQuoteListUiState.Success(ClientQuoteListContent(cached, statusFilter))
        }
    }

    fun approve(quoteId: String) = updateStatus(quoteId, QuoteStatus.APPROVED)
    fun reject(quoteId: String) = updateStatus(quoteId, QuoteStatus.REJECTED)

    fun pay(quoteId: String) {
        viewModelScope.launch {
            receiptRepository.payApprovedQuote(quoteId)
            refresh()
        }
    }

    private fun updateStatus(quoteId: String, status: QuoteStatus) {
        viewModelScope.launch {
            quoteRepository.updateStatus(quoteId, status)
            refresh()
        }
    }
}
