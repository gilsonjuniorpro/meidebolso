package com.meidebolso.feature.provider.services
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.meidebolso.core.service.domain.ServiceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel class ServiceListViewModel @Inject constructor(private val repo:ServiceRepository):ViewModel(){private val _uiState=MutableStateFlow<ServiceListUiState>(ServiceListUiState.Loading); val uiState:StateFlow<ServiceListUiState>=_uiState.asStateFlow(); init{refresh()}; fun refresh(){viewModelScope.launch{_uiState.value=ServiceListUiState.Loading; _uiState.value=repo.listServices().fold({if(it.isEmpty())ServiceListUiState.Empty else ServiceListUiState.Success(it)},{ServiceListUiState.Error(true)})}}}
