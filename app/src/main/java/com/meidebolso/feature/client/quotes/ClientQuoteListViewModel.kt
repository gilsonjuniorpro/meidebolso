package com.meidebolso.feature.client.quotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.demo.domain.DemoClientIdentity
import com.meidebolso.core.quote.domain.QuoteRepository
import com.meidebolso.core.quote.domain.QuoteStatus
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class ClientQuoteListViewModel @Inject constructor(
    private val quoteRepository: QuoteRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<ClientQuoteListUiState>(ClientQuoteListUiState.Loading)
    val uiState: StateFlow<ClientQuoteListUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = ClientQuoteListUiState.Loading
            _uiState.value = quoteRepository.listQuotesForClient(DemoClientIdentity.CLIENT_ID).fold(
                onSuccess = {
                    if (it.isEmpty()) ClientQuoteListUiState.Empty
                    else ClientQuoteListUiState.Success(it)
                },
                onFailure = { ClientQuoteListUiState.Error(canRetry = true) },
            )
        }
    }

    fun approve(quoteId: String) = updateStatus(quoteId, QuoteStatus.APPROVED)

    fun reject(quoteId: String) = updateStatus(quoteId, QuoteStatus.REJECTED)

    private fun updateStatus(quoteId: String, status: QuoteStatus) {
        viewModelScope.launch {
            quoteRepository.updateStatus(quoteId, status)
            refresh()
        }
    }
}
