package com.tambo360.app.feature.costs.presentation.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class NewCostViewModel @Inject constructor(

) : ViewModel() {
    private val _uiState = MutableStateFlow(NewCostUiState())
    val uiState: StateFlow<NewCostUiState> = _uiState.asStateFlow()
    fun onDateChange(value: String) {
        _uiState.update { it.copy(date = value) }
    }

    fun onTimeChange(value: String) {
        _uiState.update { it.copy(time = value) }
    }

    fun onCostTypeSelected(value: String) {
        _uiState.update { it.copy(costType = value) }
    }

    fun onAmountChange(value: String) {
        _uiState.update { it.copy(amount = value) }
    }

    fun onObservationsChange(value: String) {
        _uiState.update { it.copy(observations = value) }
    }
}
