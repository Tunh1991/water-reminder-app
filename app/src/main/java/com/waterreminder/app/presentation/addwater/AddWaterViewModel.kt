package com.waterreminder.app.presentation.addwater

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.waterreminder.app.domain.usecase.AddWaterLogUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddWaterUiState(
    val isLoading: Boolean = false,
    val success: Boolean = false,
    val errorMessage: String? = null,
    val showLargeAmountWarning: Boolean = false,
    val pendingAmount: Int = 0
)

@HiltViewModel
class AddWaterViewModel @Inject constructor(
    private val addWaterLogUseCase: AddWaterLogUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddWaterUiState())
    val uiState: StateFlow<AddWaterUiState> = _uiState.asStateFlow()

    fun addWater(amountMl: Int) {
        if (amountMl <= 0) {
            _uiState.value = _uiState.value.copy(errorMessage = "Vui lòng nhập lượng nước hợp lệ (> 0ml)")
            return
        }
        // Warn if unusually large amount
        if (amountMl > 2000) {
            _uiState.value = _uiState.value.copy(showLargeAmountWarning = true, pendingAmount = amountMl)
            return
        }
        doAddWater(amountMl)
    }

    fun confirmLargeAmount() {
        val amount = _uiState.value.pendingAmount
        _uiState.value = _uiState.value.copy(showLargeAmountWarning = false, pendingAmount = 0)
        doAddWater(amount, "custom")
    }

    fun cancelLargeAmount() {
        _uiState.value = _uiState.value.copy(showLargeAmountWarning = false, pendingAmount = 0)
    }

    private fun doAddWater(amountMl: Int, source: String = "custom") {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = null)
            addWaterLogUseCase(amountMl, source)
                .onSuccess { _uiState.value = _uiState.value.copy(isLoading = false, success = true) }
                .onFailure { e -> _uiState.value = _uiState.value.copy(isLoading = false, errorMessage = e.message) }
        }
    }

    fun clearSuccess() { _uiState.value = _uiState.value.copy(success = false) }
}

