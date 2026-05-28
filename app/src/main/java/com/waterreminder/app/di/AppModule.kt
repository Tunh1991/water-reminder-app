package com.waterreminder.app.di

import android.content.Context
import androidx.room.Room
import com.waterreminder.app.data.local.dao.DailySummaryDao
import com.waterreminder.app.data.local.dao.UserDao
import com.waterreminder.app.data.local.dao.WaterLogDao
import com.waterreminder.app.data.local.database.WaterDatabase
import com.waterreminder.app.data.remote.api.WaterApiService
import com.waterreminder.app.data.repository.*
import com.waterreminder.app.domain.repository.*
import dagger.Lazy
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides @Singleton
    fun provideDatabase(@ApplicationContext context: Context): WaterDatabase =
        Room.databaseBuilder(context, WaterDatabase::class.java, "water_db").build()

    @Provides @Singleton fun provideWaterLogDao(db: WaterDatabase): WaterLogDao = db.waterLogDao()
    @Provides @Singleton fun provideDailySummaryDao(db: WaterDatabase): DailySummaryDao = db.dailySummaryDao()
    @Provides @Singleton fun provideUserDao(db: WaterDatabase): UserDao = db.userDao()

    @Provides @Singleton
    fun provideOkHttpClient(authRepository: Lazy<AuthRepository>): OkHttpClient =
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY })
            .addInterceptor { chain ->
                val token = runCatching {
                    kotlinx.coroutines.runBlocking {
                        (authRepository.get() as? AuthRepositoryImpl)?.getAccessToken()
                    }
                }.getOrNull()
                val req = if (token != null)
                    chain.request().newBuilder().addHeader("Authorization", "Bearer $token").build()
                else chain.request()
                chain.proceed(req)
            }
            .build()

    @Provides @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit =
        Retrofit.Builder()
            .baseUrl("https://your-backend-api.com/api/v1/")   // TODO: replace with real URL or .env
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    @Provides @Singleton
    fun provideApiService(retrofit: Retrofit): WaterApiService =
        retrofit.create(WaterApiService::class.java)

    @Provides @Singleton
    fun provideAuthRepository(impl: AuthRepositoryImpl): AuthRepository = impl

    @Provides @Singleton
    fun provideSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository = impl

    @Provides @Singleton
    fun provideWaterRepository(impl: WaterRepositoryImpl): WaterRepository = impl
}
