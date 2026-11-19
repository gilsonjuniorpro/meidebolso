package com.meidebolso.feature.provider.quotes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.quote.domain.QuoteRepository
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

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = QuoteListUiState.Loading
            _uiState.value = quoteRepository.listQuotes().fold(
                onSuccess = {
                    if (it.isEmpty()) QuoteListUiState.Empty else QuoteListUiState.Success(it)
                },
                onFailure = { QuoteListUiState.Error(canRetry = true) },
            )
        }
    }
}
