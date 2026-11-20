package com.meidebolso.feature.provider.revenue

import com.meidebolso.core.money.Money

sealed interface PaidRevenueUiState {
    data object Loading : PaidRevenueUiState
    data class Ready(
        val totalPaid: Money,
        val receiptCount: Int,
        val averageTicket: Money = Money.ZERO,
    ) : PaidRevenueUiState
    data class Error(val canRetry: Boolean) : PaidRevenueUiState
}
