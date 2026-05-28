package com.waterreminder.app.data.repository

import android.content.Context
import androidx.datastore.preferences.core.*
import com.waterreminder.app.domain.model.ReminderType
import com.waterreminder.app.domain.model.UserSettings
import com.waterreminder.app.domain.repository.SettingsRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : SettingsRepository {

    companion object {
        val DAILY_GOAL = intPreferencesKey("daily_goal_ml")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_TYPE = stringPreferencesKey("reminder_type")
        val REMINDER_INTERVAL = intPreferencesKey("reminder_interval_hour")
        val START_TIME = stringPreferencesKey("start_time")
        val END_TIME = stringPreferencesKey("end_time")
        val UPDATED_AT = longPreferencesKey("settings_updated_at")
    }

    override fun getSettingsFlow(): Flow<UserSettings> = context.dataStore.data.map { prefs ->
        UserSettings(
            userId = "local",
            dailyGoalMl = prefs[DAILY_GOAL] ?: 2000,
            reminderEnabled = prefs[REMINDER_ENABLED] ?: false,
            reminderType = ReminderType.valueOf(prefs[REMINDER_TYPE] ?: "INTERVAL"),
            reminderIntervalHour = prefs[REMINDER_INTERVAL] ?: 2,
            startTime = prefs[START_TIME] ?: "08:00",
            endTime = prefs[END_TIME] ?: "22:00",
            updatedAt = prefs[UPDATED_AT] ?: System.currentTimeMillis()
        )
    }

    override suspend fun getSettings(): UserSettings = getSettingsFlow().first()

    override suspend fun updateSettings(settings: UserSettings): Result<Unit> {
        return try {
            context.dataStore.edit { prefs ->
                prefs[DAILY_GOAL] = settings.dailyGoalMl
                prefs[REMINDER_ENABLED] = settings.reminderEnabled
                prefs[REMINDER_TYPE] = settings.reminderType.name
                prefs[REMINDER_INTERVAL] = settings.reminderIntervalHour
                prefs[START_TIME] = settings.startTime
                prefs[END_TIME] = settings.endTime
                prefs[UPDATED_AT] = System.currentTimeMillis()
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

