package com.meidebolso.feature.provider.quotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.client.domain.ClientSummary
import com.meidebolso.core.money.Money
import com.meidebolso.core.quote.domain.Quote
import com.meidebolso.core.quote.domain.QuoteRepository
import com.meidebolso.core.quote.domain.QuoteStatus
import com.meidebolso.core.service.domain.ServiceItem
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class QuoteListViewModel @Inject constructor(
    private val quoteRepository: QuoteRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<QuoteListUiState>(QuoteListUiState.Loading)
    val uiState: StateFlow<QuoteListUiState> = _uiState.asStateFlow()

    private var statusFilter: QuoteStatusFilter = QuoteStatusFilter.ALL
    private var cached: List<Quote> = emptyList()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = QuoteListUiState.Loading
            _uiState.value = quoteRepository.listQuotes().fold(
                onSuccess = { quotes ->
                    cached = quotes
                    if (quotes.isEmpty()) {
                        QuoteListUiState.Empty
                    } else {
                        QuoteListUiState.Success(QuoteListContent(quotes, statusFilter))
                    }
                },
                onFailure = { QuoteListUiState.Error(canRetry = true) },
            )
        }
    }

    fun onCycleStatusFilter() {
        statusFilter = when (statusFilter) {
            QuoteStatusFilter.ALL -> QuoteStatusFilter.OPEN
            QuoteStatusFilter.OPEN -> QuoteStatusFilter.SENT
            QuoteStatusFilter.SENT -> QuoteStatusFilter.APPROVED
            QuoteStatusFilter.APPROVED -> QuoteStatusFilter.PAID
            QuoteStatusFilter.PAID -> QuoteStatusFilter.ALL
        }
        val current = _uiState.value
        if (current is QuoteListUiState.Success) {
            _uiState.value = QuoteListUiState.Success(
                current.content.copy(statusFilter = statusFilter),
            )
        } else if (cached.isNotEmpty()) {
            _uiState.value = QuoteListUiState.Success(QuoteListContent(cached, statusFilter))
        }
    }

    fun createFromService(service: ServiceItem, client: ClientSummary) {
        createFromService(service, client, amountMinor = service.priceMinor)
    }

    fun createDiscountedFromService(service: ServiceItem, client: ClientSummary) {
        val discounted = Money(service.priceMinor).percentOf(90).amountMinor
        createFromService(service, client, amountMinor = discounted)
    }

    private fun createFromService(
        service: ServiceItem,
        client: ClientSummary,
        amountMinor: Long,
    ) {
        viewModelScope.launch {
            quoteRepository.createFromService(
                serviceId = service.id,
                serviceName = service.name,
                amountMinor = amountMinor,
                clientId = client.id,
                clientName = client.displayName,
            )
            refresh()
        }
    }

    fun markAsSent(quoteId: String) {
        viewModelScope.launch {
            quoteRepository.updateStatus(quoteId, QuoteStatus.SENT)
            refresh()
        }
    }
}
