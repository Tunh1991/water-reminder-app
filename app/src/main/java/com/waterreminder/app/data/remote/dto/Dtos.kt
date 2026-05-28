package com.waterreminder.app.data.remote.dto

import com.google.gson.annotations.SerializedName

data class GoogleAuthRequest(
    @SerializedName("googleIdToken") val googleIdToken: String
)

data class AuthResponse(
    @SerializedName("accessToken") val accessToken: String,
    @SerializedName("refreshToken") val refreshToken: String,
    @SerializedName("user") val user: UserProfileDto
)

data class UserProfileDto(
    @SerializedName("userId") val userId: String,
    @SerializedName("displayName") val displayName: String,
    @SerializedName("email") val email: String,
    @SerializedName("avatarUrl") val avatarUrl: String?,
    @SerializedName("createdAt") val createdAt: Long,
    @SerializedName("updatedAt") val updatedAt: Long
)

data class UserSettingsDto(
    @SerializedName("dailyGoalMl") val dailyGoalMl: Int,
    @SerializedName("reminderEnabled") val reminderEnabled: Boolean,
    @SerializedName("reminderType") val reminderType: String,
    @SerializedName("reminderIntervalHour") val reminderIntervalHour: Int?,
    @SerializedName("startTime") val startTime: String?,
    @SerializedName("endTime") val endTime: String?,
    @SerializedName("updatedAt") val updatedAt: Long
)

data class UpdateSettingsRequest(
    @SerializedName("dailyGoalMl") val dailyGoalMl: Int,
    @SerializedName("reminderEnabled") val reminderEnabled: Boolean,
    @SerializedName("reminderType") val reminderType: String,
    @SerializedName("reminderIntervalHour") val reminderIntervalHour: Int?,
    @SerializedName("startTime") val startTime: String?,
    @SerializedName("endTime") val endTime: String?
)

data class CreateWaterLogRequest(
    @SerializedName("amountMl") val amountMl: Int,
    @SerializedName("loggedAt") val loggedAt: Long,
    @SerializedName("source") val source: String
)

data class WaterLogDto(
    @SerializedName("id") val id: String,
    @SerializedName("userId") val userId: String,
    @SerializedName("amountMl") val amountMl: Int,
    @SerializedName("loggedAt") val loggedAt: Long,
    @SerializedName("source") val source: String
)

data class DailySummaryDto(
    @SerializedName("date") val date: String,
    @SerializedName("userId") val userId: String,
    @SerializedName("totalMl") val totalMl: Int,
    @SerializedName("goalMl") val goalMl: Int,
    @SerializedName("completed") val completed: Boolean
)

data class BatchSyncRequest(
    @SerializedName("logs") val logs: List<WaterLogDto>
)

data class BatchSyncResponse(
    @SerializedName("syncedCount") val syncedCount: Int,
    @SerializedName("failedIds") val failedIds: List<String>
)

