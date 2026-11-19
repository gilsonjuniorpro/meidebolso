package com.meidebolso.feature.provider.das

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.das.domain.DasEstimator
import com.meidebolso.core.receipt.domain.ReceiptRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class DasEstimateViewModel @Inject constructor(
    private val receiptRepository: ReceiptRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<DasEstimateUiState>(DasEstimateUiState.Loading)
    val uiState: StateFlow<DasEstimateUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = DasEstimateUiState.Loading
            _uiState.value = receiptRepository.listReceipts().fold(
                onSuccess = { receipts ->
                    val paidRevenue = receipts.sumOf { it.amountMinor }
                    DasEstimateUiState.Ready(DasEstimator.estimateFromPaidRevenue(paidRevenue))
                },
                onFailure = { DasEstimateUiState.Error(canRetry = true) },
            )
        }
    }
}
