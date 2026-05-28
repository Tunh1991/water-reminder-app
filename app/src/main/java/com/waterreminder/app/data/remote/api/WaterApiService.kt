package com.waterreminder.app.data.remote.api

import com.waterreminder.app.data.remote.dto.*
import retrofit2.http.*

interface WaterApiService {

    @POST("auth/google")
    suspend fun signInWithGoogle(@Body request: GoogleAuthRequest): AuthResponse

    @GET("users/me")
    suspend fun getProfile(): UserProfileDto

    @PUT("users/settings")
    suspend fun updateSettings(@Body request: UpdateSettingsRequest): UserSettingsDto

    @POST("water-logs")
    suspend fun createWaterLog(@Body request: CreateWaterLogRequest): WaterLogDto

    @GET("water-logs")
    suspend fun getDailyLogs(@Query("date") date: String): List<WaterLogDto>

    @GET("water-history")
    suspend fun getHistory(
        @Query("from") from: String,
        @Query("to") to: String
    ): List<DailySummaryDto>

    @POST("water-logs/batch-sync")
    suspend fun batchSync(@Body request: BatchSyncRequest): BatchSyncResponse
}

