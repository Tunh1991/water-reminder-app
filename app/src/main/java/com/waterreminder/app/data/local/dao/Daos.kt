package com.waterreminder.app.data.local.dao

import androidx.room.*
import com.waterreminder.app.data.local.entity.WaterLogEntity
import com.waterreminder.app.data.local.entity.DailySummaryEntity
import com.waterreminder.app.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WaterLogDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(log: WaterLogEntity)

    @Query("SELECT * FROM water_logs WHERE userId = :userId AND date(loggedAt/1000, 'unixepoch', 'localtime') = date('now', 'localtime') ORDER BY loggedAt DESC")
    fun getTodayLogs(userId: String): Flow<List<WaterLogEntity>>

    @Query("SELECT COALESCE(SUM(amountMl), 0) FROM water_logs WHERE userId = :userId AND date(loggedAt/1000, 'unixepoch', 'localtime') = date('now', 'localtime')")
    fun getTodayTotalMl(userId: String): Flow<Int>

    @Query("SELECT * FROM water_logs WHERE syncStatus = 'PENDING' AND userId = :userId")
    suspend fun getPendingLogs(userId: String): List<WaterLogEntity>

    @Query("UPDATE water_logs SET syncStatus = :status WHERE id = :id")
    suspend fun updateSyncStatus(id: String, status: String)
}

@Dao
interface DailySummaryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(summary: DailySummaryEntity)

    @Query("SELECT * FROM daily_summaries WHERE userId = :userId ORDER BY date DESC LIMIT 7")
    fun getLast7Days(userId: String): Flow<List<DailySummaryEntity>>

    @Query("SELECT * FROM daily_summaries WHERE userId = :userId AND date BETWEEN :from AND :to ORDER BY date DESC")
    fun getByRange(userId: String, from: String, to: String): Flow<List<DailySummaryEntity>>

    @Query("SELECT * FROM daily_summaries WHERE userId = :userId AND date = :date LIMIT 1")
    suspend fun getByDate(userId: String, date: String): DailySummaryEntity?
}

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: UserEntity)

    @Query("SELECT * FROM users LIMIT 1")
    fun getUserFlow(): Flow<UserEntity?>

    @Query("SELECT * FROM users LIMIT 1")
    suspend fun getUser(): UserEntity?

    @Query("DELETE FROM users")
    suspend fun deleteAll()
}

