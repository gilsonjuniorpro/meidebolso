package com.meidebolso.feature.profileselection

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.demo.DemoNetworkSimulator
import com.meidebolso.core.demo.domain.DemoProfile
import com.meidebolso.core.demo.domain.DemoSessionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class ProfileSelectionViewModel @Inject constructor(
    private val demoSessionRepository: DemoSessionRepository,
    private val networkSimulator: DemoNetworkSimulator,
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        ProfileSelectionUiState(
            forceFailure = networkSimulator.forceFailure,
            latencyMillis = networkSimulator.latencyMillis,
        ),
    )
    val uiState: StateFlow<ProfileSelectionUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            demoSessionRepository.activeProfile.collect { profile ->
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        selectedProfile = profile,
                    )
                }
            }
        }
    }

    fun onProfileSelected(profile: DemoProfile) {
        viewModelScope.launch {
            demoSessionRepository.selectProfile(profile)
        }
    }

    fun onResetDemo() {
        viewModelScope.launch {
            demoSessionRepository.resetDemo()
            _uiState.update {
                it.copy(
                    forceFailure = networkSimulator.forceFailure,
                    latencyMillis = networkSimulator.latencyMillis,
                )
            }
        }
    }

    fun onToggleForceFailure() {
        networkSimulator.forceFailure = !networkSimulator.forceFailure
        _uiState.update { it.copy(forceFailure = networkSimulator.forceFailure) }
    }

    fun onToggleHighLatency() {
        networkSimulator.latencyMillis =
            if (networkSimulator.latencyMillis >= 2_000L) {
                DemoNetworkSimulator.DEFAULT_LATENCY_MILLIS
            } else {
                2_000L
            }
        _uiState.update { it.copy(latencyMillis = networkSimulator.latencyMillis) }
    }
}
