package com.waterreminder.app.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.waterreminder.app.domain.model.ReminderType
import com.waterreminder.app.domain.model.UserSettings
import com.waterreminder.app.domain.usecase.GetSettingsUseCase
import com.waterreminder.app.domain.usecase.UpdateSettingsUseCase
import com.waterreminder.app.domain.usecase.SignOutUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val settings: UserSettings = UserSettings(""),
    val isSaving: Boolean = false,
    val saveSuccess: Boolean = false,
    val errorMessage: String? = null,
    val loggedOut: Boolean = false
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val getSettingsUseCase: GetSettingsUseCase,
    private val updateSettingsUseCase: UpdateSettingsUseCase,
    private val signOutUseCase: SignOutUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getSettingsUseCase().collect { settings ->
                _uiState.update { it.copy(settings = settings) }
            }
        }
    }

    fun updateGoal(goalMl: Int) {
        _uiState.update { it.copy(settings = it.settings.copy(dailyGoalMl = goalMl)) }
    }

    fun setReminderEnabled(enabled: Boolean) {
        _uiState.update { it.copy(settings = it.settings.copy(reminderEnabled = enabled)) }
    }

    fun setReminderInterval(hours: Int) {
        _uiState.update { it.copy(settings = it.settings.copy(reminderIntervalHour = hours)) }
    }

    fun setStartTime(time: String) {
        _uiState.update { it.copy(settings = it.settings.copy(startTime = time)) }
    }

    fun setEndTime(time: String) {
        _uiState.update { it.copy(settings = it.settings.copy(endTime = time)) }
    }

    fun saveSettings() {
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, errorMessage = null) }
            updateSettingsUseCase(_uiState.value.settings)
                .onSuccess { _uiState.update { s -> s.copy(isSaving = false, saveSuccess = true) } }
                .onFailure { e -> _uiState.update { s -> s.copy(isSaving = false, errorMessage = e.message) } }
        }
    }

    fun logout() {
        viewModelScope.launch {
            signOutUseCase()
            _uiState.update { it.copy(loggedOut = true) }
        }
    }

    fun clearSaveSuccess() = _uiState.update { it.copy(saveSuccess = false) }
}

