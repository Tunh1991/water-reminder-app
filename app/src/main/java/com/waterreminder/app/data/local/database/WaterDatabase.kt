package com.waterreminder.app.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.waterreminder.app.data.local.dao.DailySummaryDao
import com.waterreminder.app.data.local.dao.UserDao
import com.waterreminder.app.data.local.dao.WaterLogDao
import com.waterreminder.app.data.local.entity.DailySummaryEntity
import com.waterreminder.app.data.local.entity.UserEntity
import com.waterreminder.app.data.local.entity.WaterLogEntity

@Database(
    entities = [WaterLogEntity::class, DailySummaryEntity::class, UserEntity::class],
    version = 1,
    exportSchema = false
)
abstract class WaterDatabase : RoomDatabase() {
    abstract fun waterLogDao(): WaterLogDao
    abstract fun dailySummaryDao(): DailySummaryDao
    abstract fun userDao(): UserDao
}

