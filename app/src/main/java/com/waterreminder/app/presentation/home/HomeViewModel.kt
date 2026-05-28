package com.waterreminder.app.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.waterreminder.app.domain.model.UserSettings
import com.waterreminder.app.domain.model.WaterLog
import com.waterreminder.app.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val totalMl: Int = 0,
    val goalMl: Int = 2000,
    val progressPercent: Int = 0,
    val goalReached: Boolean = false,
    val recentLogs: List<WaterLog> = emptyList(),
    val reminderEnabled: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val addSuccess: Boolean = false
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val addWaterLogUseCase: AddWaterLogUseCase,
    private val getTodayTotalMlUseCase: GetTodayTotalMlUseCase,
    private val getTodayLogsUseCase: GetTodayLogsUseCase,
    private val getSettingsUseCase: GetSettingsUseCase,
    private val syncPendingLogsUseCase: SyncPendingLogsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        observeData()
        syncPendingLogs()
    }

    private fun observeData() {
        viewModelScope.launch {
            combine(
                getTodayTotalMlUseCase(),
                getSettingsUseCase(),
                getTodayLogsUseCase()
            ) { total, settings, logs ->
                val percent = if (settings.dailyGoalMl > 0)
                    (total * 100 / settings.dailyGoalMl).coerceAtMost(100) else 0
                HomeUiState(
                    totalMl = total,
                    goalMl = settings.dailyGoalMl,
                    progressPercent = percent,
                    goalReached = total >= settings.dailyGoalMl,
                    recentLogs = logs.take(5),
                    reminderEnabled = settings.reminderEnabled
                )
            }.collect { _uiState.value = it }
        }
    }

    fun addWater(amountMl: Int, source: String = "quick_add") {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null, addSuccess = false) }
            addWaterLogUseCase(amountMl, source)
                .onSuccess { _uiState.update { s -> s.copy(isLoading = false, addSuccess = true) } }
                .onFailure { e -> _uiState.update { s -> s.copy(isLoading = false, errorMessage = e.message) } }
        }
    }

    fun clearAddSuccess() = _uiState.update { it.copy(addSuccess = false) }

    private fun syncPendingLogs() {
        viewModelScope.launch { syncPendingLogsUseCase() }
    }
}

