package com.waterreminder.app.di;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0012\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0007J\u0016\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0013H\u0007J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\t\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\t\u001a\u00020!H\u0007\u00a8\u0006\""}, d2 = {"Lcom/waterreminder/app/di/AppModule;", "", "()V", "provideApiService", "Lcom/waterreminder/app/data/remote/api/WaterApiService;", "retrofit", "Lretrofit2/Retrofit;", "provideAuthRepository", "Lcom/waterreminder/app/domain/repository/AuthRepository;", "impl", "Lcom/waterreminder/app/data/repository/AuthRepositoryImpl;", "provideDailySummaryDao", "Lcom/waterreminder/app/data/local/dao/DailySummaryDao;", "db", "Lcom/waterreminder/app/data/local/database/WaterDatabase;", "provideDatabase", "context", "Landroid/content/Context;", "provideOkHttpClient", "Lokhttp3/OkHttpClient;", "authRepository", "Ldagger/Lazy;", "provideRetrofit", "okHttpClient", "provideSettingsRepository", "Lcom/waterreminder/app/domain/repository/SettingsRepository;", "Lcom/waterreminder/app/data/repository/SettingsRepositoryImpl;", "provideUserDao", "Lcom/waterreminder/app/data/local/dao/UserDao;", "provideWaterLogDao", "Lcom/waterreminder/app/data/local/dao/WaterLogDao;", "provideWaterRepository", "Lcom/waterreminder/app/domain/repository/WaterRepository;", "Lcom/waterreminder/app/data/repository/WaterRepositoryImpl;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class AppModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.waterreminder.app.di.AppModule INSTANCE = null;
    
    private AppModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.data.local.database.WaterDatabase provideDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.data.local.dao.WaterLogDao provideWaterLogDao(@org.jetbrains.annotations.NotNull()
    com.waterreminder.app.data.local.database.WaterDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.data.local.dao.DailySummaryDao provideDailySummaryDao(@org.jetbrains.annotations.NotNull()
    com.waterreminder.app.data.local.database.WaterDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.data.local.dao.UserDao provideUserDao(@org.jetbrains.annotations.NotNull()
    com.waterreminder.app.data.local.database.WaterDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final okhttp3.OkHttpClient provideOkHttpClient(@org.jetbrains.annotations.NotNull()
    dagger.Lazy<com.waterreminder.app.domain.repository.AuthRepository> authRepository) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final retrofit2.Retrofit provideRetrofit(@org.jetbrains.annotations.NotNull()
    okhttp3.OkHttpClient okHttpClient) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.data.remote.api.WaterApiService provideApiService(@org.jetbrains.annotations.NotNull()
    retrofit2.Retrofit retrofit) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.domain.repository.AuthRepository provideAuthRepository(@org.jetbrains.annotations.NotNull()
    com.waterreminder.app.data.repository.AuthRepositoryImpl impl) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.domain.repository.SettingsRepository provideSettingsRepository(@org.jetbrains.annotations.NotNull()
    com.waterreminder.app.data.repository.SettingsRepositoryImpl impl) {
        return null;
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.domain.repository.WaterRepository provideWaterRepository(@org.jetbrains.annotations.NotNull()
    com.waterreminder.app.data.repository.WaterRepositoryImpl impl) {
        return null;
    }
}