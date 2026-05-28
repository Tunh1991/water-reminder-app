package com.waterreminder.app.data.repository

import com.waterreminder.app.data.local.dao.DailySummaryDao
import com.waterreminder.app.data.local.dao.WaterLogDao
import com.waterreminder.app.data.local.entity.DailySummaryEntity
import com.waterreminder.app.data.local.entity.WaterLogEntity
import com.waterreminder.app.data.remote.api.WaterApiService
import com.waterreminder.app.data.remote.dto.BatchSyncRequest
import com.waterreminder.app.data.remote.dto.CreateWaterLogRequest
import com.waterreminder.app.data.remote.dto.WaterLogDto
import com.waterreminder.app.domain.model.DailySummary
import com.waterreminder.app.domain.model.LogSource
import com.waterreminder.app.domain.model.SyncStatus
import com.waterreminder.app.domain.model.WaterLog
import com.waterreminder.app.domain.repository.AuthRepository
import com.waterreminder.app.domain.repository.SettingsRepository
import com.waterreminder.app.domain.repository.WaterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WaterRepositoryImpl @Inject constructor(
    private val waterLogDao: WaterLogDao,
    private val dailySummaryDao: DailySummaryDao,
    private val apiService: WaterApiService,
    private val authRepository: AuthRepository,
    private val settingsRepository: SettingsRepository
) : WaterRepository {

    private fun today(): String = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

    override suspend fun addWaterLog(amountMl: Int, source: String): Result<WaterLog> {
        return try {
            val userId = (authRepository as? AuthRepositoryImpl)?.getUserId() ?: "local"
            val logId = UUID.randomUUID().toString()
            val now = System.currentTimeMillis()
            val entity = WaterLogEntity(
                id = logId, userId = userId,
                amountMl = amountMl, loggedAt = now,
                source = source, syncStatus = "PENDING"
            )
            waterLogDao.insert(entity)
            // Try to sync immediately if online
            try {
                apiService.createWaterLog(CreateWaterLogRequest(amountMl, now, source))
                waterLogDao.updateSyncStatus(logId, "SYNCED")
            } catch (_: Exception) { /* offline – keep PENDING */ }

            // Update daily summary
            val settings = settingsRepository.getSettings()
            val current = dailySummaryDao.getByDate(userId, today())
            val newTotal = (current?.totalMl ?: 0) + amountMl
            dailySummaryDao.insert(
                DailySummaryEntity(
                    date = today(), userId = userId,
                    totalMl = newTotal, goalMl = settings.dailyGoalMl,
                    completed = newTotal >= settings.dailyGoalMl
                )
            )
            Result.success(entity.toDomain())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getTodayLogs(): Flow<List<WaterLog>> =
        waterLogDao.getTodayLogs("local").map { list -> list.map { it.toDomain() } }

    override fun getTodayTotalMl(): Flow<Int> = waterLogDao.getTodayTotalMl("local")

    override suspend fun getHistory(from: String, to: String): Result<List<DailySummary>> {
        return try {
            val list = apiService.getHistory(from, to)
            list.forEach { dto ->
                dailySummaryDao.insert(DailySummaryEntity(
                    date = dto.date, userId = dto.userId,
                    totalMl = dto.totalMl, goalMl = dto.goalMl, completed = dto.completed
                ))
            }
            Result.success(list.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getHistoryFlow(): Flow<List<DailySummary>> =
        dailySummaryDao.getLast7Days("local").map { list -> list.map { it.toDomain() } }

    override suspend fun syncPendingLogs(): Result<Unit> {
        return try {
            val pending = waterLogDao.getPendingLogs("local")
            if (pending.isEmpty()) return Result.success(Unit)
            val dtos = pending.map {
                WaterLogDto(it.id, it.userId, it.amountMl, it.loggedAt, it.source)
            }
            val response = apiService.batchSync(BatchSyncRequest(dtos))
            pending.forEach { log ->
                val status = if (response.failedIds.contains(log.id)) "FAILED" else "SYNCED"
                waterLogDao.updateSyncStatus(log.id, status)
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

fun WaterLogEntity.toDomain() = WaterLog(
    id = id, userId = userId, amountMl = amountMl, loggedAt = loggedAt,
    source = LogSource.valueOf(source.uppercase()),
    syncStatus = SyncStatus.valueOf(syncStatus)
)

fun DailySummaryEntity.toDomain() = DailySummary(
    date = date, userId = userId, totalMl = totalMl, goalMl = goalMl, completed = completed
)

fun com.waterreminder.app.data.remote.dto.DailySummaryDto.toDomain() = DailySummary(
    date = date, userId = userId, totalMl = totalMl, goalMl = goalMl, completed = completed
)

