package com.meidebolso.feature.provider.das

import com.meidebolso.core.das.domain.DasEstimate

sealed interface DasEstimateUiState {
    data object Loading : DasEstimateUiState
    data class Ready(val estimate: DasEstimate) : DasEstimateUiState
    data class Error(val canRetry: Boolean) : DasEstimateUiState
}
