package com.waterreminder.app.domain.model

data class User(
    val userId: String,
    val displayName: String,
    val email: String,
    val avatarUrl: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

data class UserSettings(
    val userId: String,
    val dailyGoalMl: Int = 2000,
    val reminderEnabled: Boolean = false,
    val reminderType: ReminderType = ReminderType.INTERVAL,
    val reminderIntervalHour: Int = 2,
    val startTime: String = "08:00",
    val endTime: String = "22:00",
    val updatedAt: Long = System.currentTimeMillis()
)

enum class ReminderType { INTERVAL, FIXED_SCHEDULE }

data class WaterLog(
    val id: String,
    val userId: String,
    val amountMl: Int,
    val loggedAt: Long = System.currentTimeMillis(),
    val source: LogSource = LogSource.QUICK_ADD,
    val syncStatus: SyncStatus = SyncStatus.PENDING
)

enum class LogSource { QUICK_ADD, CUSTOM, NOTIFICATION_ACTION }
enum class SyncStatus { PENDING, SYNCED, FAILED }

data class DailySummary(
    val date: String,           // yyyy-MM-dd
    val userId: String,
    val totalMl: Int,
    val goalMl: Int,
    val completed: Boolean
)

