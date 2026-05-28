package com.waterreminder.app.domain.repository

import com.waterreminder.app.domain.model.User
import com.waterreminder.app.domain.model.UserSettings
import com.waterreminder.app.domain.model.WaterLog
import com.waterreminder.app.domain.model.DailySummary
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun signInWithGoogle(idToken: String): Result<User>
    suspend fun signOut()
    fun getCurrentUser(): User?
    fun isLoggedIn(): Boolean
}

interface UserRepository {
    suspend fun getProfile(): Result<User>
    suspend fun saveUserLocally(user: User)
    fun getUserFlow(): Flow<User?>
}

interface SettingsRepository {
    suspend fun getSettings(): UserSettings
    suspend fun updateSettings(settings: UserSettings): Result<Unit>
    fun getSettingsFlow(): Flow<UserSettings>
}

interface WaterRepository {
    suspend fun addWaterLog(amountMl: Int, source: String = "quick_add"): Result<WaterLog>
    fun getTodayLogs(): Flow<List<WaterLog>>
    fun getTodayTotalMl(): Flow<Int>
    suspend fun getHistory(from: String, to: String): Result<List<DailySummary>>
    fun getHistoryFlow(): Flow<List<DailySummary>>
    suspend fun syncPendingLogs(): Result<Unit>
}

