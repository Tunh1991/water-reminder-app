package com.waterreminder.app.data.local.database;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&\u00a8\u0006\t"}, d2 = {"Lcom/waterreminder/app/data/local/database/WaterDatabase;", "Landroidx/room/RoomDatabase;", "()V", "dailySummaryDao", "Lcom/waterreminder/app/data/local/dao/DailySummaryDao;", "userDao", "Lcom/waterreminder/app/data/local/dao/UserDao;", "waterLogDao", "Lcom/waterreminder/app/data/local/dao/WaterLogDao;", "app_debug"})
@androidx.room.Database(entities = {com.waterreminder.app.data.local.entity.WaterLogEntity.class, com.waterreminder.app.data.local.entity.DailySummaryEntity.class, com.waterreminder.app.data.local.entity.UserEntity.class}, version = 1, exportSchema = false)
public abstract class WaterDatabase extends androidx.room.RoomDatabase {
    
    public WaterDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.waterreminder.app.data.local.dao.WaterLogDao waterLogDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.waterreminder.app.data.local.dao.DailySummaryDao dailySummaryDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.waterreminder.app.data.local.dao.UserDao userDao();
}