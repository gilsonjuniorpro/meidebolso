package com.meidebolso.feature.provider.revenue

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.money.Money
import com.meidebolso.core.quote.domain.AverageTicket
import com.meidebolso.core.receipt.domain.ReceiptRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class PaidRevenueViewModel @Inject constructor(
    private val receiptRepository: ReceiptRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<PaidRevenueUiState>(PaidRevenueUiState.Loading)
    val uiState: StateFlow<PaidRevenueUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            _uiState.value = PaidRevenueUiState.Loading
            _uiState.value = receiptRepository.listReceipts().fold(
                onSuccess = { receipts ->
                    PaidRevenueUiState.Ready(
                        totalPaid = Money(receipts.sumOf { it.amountMinor }),
                        receiptCount = receipts.size,
                        averageTicket = Money(AverageTicket.ofAmounts(receipts.map { it.amountMinor })),
                    )
                },
                onFailure = { PaidRevenueUiState.Error(canRetry = true) },
            )
        }
    }
}
