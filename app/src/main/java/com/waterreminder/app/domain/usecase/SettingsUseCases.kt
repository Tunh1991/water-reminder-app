package com.waterreminder.app.domain.usecase

import com.waterreminder.app.domain.model.UserSettings
import com.waterreminder.app.domain.repository.SettingsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSettingsUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    operator fun invoke(): Flow<UserSettings> = settingsRepository.getSettingsFlow()
}

class UpdateSettingsUseCase @Inject constructor(
    private val settingsRepository: SettingsRepository
) {
    suspend operator fun invoke(settings: UserSettings): Result<Unit> {
        if (settings.dailyGoalMl <= 0 || settings.dailyGoalMl > 10000)
            return Result.failure(IllegalArgumentException("Daily goal must be between 1 and 10000 ml"))
        return settingsRepository.updateSettings(settings)
    }
}

