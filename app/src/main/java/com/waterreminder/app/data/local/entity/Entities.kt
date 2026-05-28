package com.waterreminder.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "water_logs")
data class WaterLogEntity(
    @PrimaryKey val id: String,
    val userId: String,
    val amountMl: Int,
    val loggedAt: Long,
    val source: String,
    val syncStatus: String   // PENDING / SYNCED / FAILED
)

@Entity(tableName = "daily_summaries")
data class DailySummaryEntity(
    @PrimaryKey val date: String,   // yyyy-MM-dd
    val userId: String,
    val totalMl: Int,
    val goalMl: Int,
    val completed: Boolean
)

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val userId: String,
    val displayName: String,
    val email: String,
    val avatarUrl: String?,
    val createdAt: Long,
    val updatedAt: Long
)

