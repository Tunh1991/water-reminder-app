package com.waterreminder.app.data.repository;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ,\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0014\u0010\u0015J2\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u000e2\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0013H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\u0014\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u001eH\u0016J\u0014\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00170\u001eH\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u001eH\u0016J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u000eH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b#\u0010$J\b\u0010%\u001a\u00020\u0013H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006&"}, d2 = {"Lcom/waterreminder/app/data/repository/WaterRepositoryImpl;", "Lcom/waterreminder/app/domain/repository/WaterRepository;", "waterLogDao", "Lcom/waterreminder/app/data/local/dao/WaterLogDao;", "dailySummaryDao", "Lcom/waterreminder/app/data/local/dao/DailySummaryDao;", "apiService", "Lcom/waterreminder/app/data/remote/api/WaterApiService;", "authRepository", "Lcom/waterreminder/app/domain/repository/AuthRepository;", "settingsRepository", "Lcom/waterreminder/app/domain/repository/SettingsRepository;", "(Lcom/waterreminder/app/data/local/dao/WaterLogDao;Lcom/waterreminder/app/data/local/dao/DailySummaryDao;Lcom/waterreminder/app/data/remote/api/WaterApiService;Lcom/waterreminder/app/domain/repository/AuthRepository;Lcom/waterreminder/app/domain/repository/SettingsRepository;)V", "addWaterLog", "Lkotlin/Result;", "Lcom/waterreminder/app/domain/model/WaterLog;", "amountMl", "", "source", "", "addWaterLog-0E7RQCE", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHistory", "", "Lcom/waterreminder/app/domain/model/DailySummary;", "from", "to", "getHistory-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHistoryFlow", "Lkotlinx/coroutines/flow/Flow;", "getTodayLogs", "getTodayTotalMl", "syncPendingLogs", "", "syncPendingLogs-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "today", "app_debug"})
public final class WaterRepositoryImpl implements com.waterreminder.app.domain.repository.WaterRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.data.local.dao.WaterLogDao waterLogDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.data.local.dao.DailySummaryDao dailySummaryDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.data.remote.api.WaterApiService apiService = null;
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.repository.SettingsRepository settingsRepository = null;
    
    @javax.inject.Inject()
    public WaterRepositoryImpl(@org.jetbrains.annotations.NotNull()
    com.waterreminder.app.data.local.dao.WaterLogDao waterLogDao, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.data.local.dao.DailySummaryDao dailySummaryDao, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.data.remote.api.WaterApiService apiService, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.repository.SettingsRepository settingsRepository) {
        super();
    }
    
    private final java.lang.String today() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.waterreminder.app.domain.model.WaterLog>> getTodayLogs() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.lang.Integer> getTodayTotalMl() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.waterreminder.app.domain.model.DailySummary>> getHistoryFlow() {
        return null;
    }
}