package com.waterreminder.app.data.repository;

import com.waterreminder.app.data.local.dao.DailySummaryDao;
import com.waterreminder.app.data.local.dao.WaterLogDao;
import com.waterreminder.app.data.remote.api.WaterApiService;
import com.waterreminder.app.domain.repository.AuthRepository;
import com.waterreminder.app.domain.repository.SettingsRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class WaterRepositoryImpl_Factory implements Factory<WaterRepositoryImpl> {
  private final Provider<WaterLogDao> waterLogDaoProvider;

  private final Provider<DailySummaryDao> dailySummaryDaoProvider;

  private final Provider<WaterApiService> apiServiceProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public WaterRepositoryImpl_Factory(Provider<WaterLogDao> waterLogDaoProvider,
      Provider<DailySummaryDao> dailySummaryDaoProvider,
      Provider<WaterApiService> apiServiceProvider, Provider<AuthRepository> authRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.waterLogDaoProvider = waterLogDaoProvider;
    this.dailySummaryDaoProvider = dailySummaryDaoProvider;
    this.apiServiceProvider = apiServiceProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public WaterRepositoryImpl get() {
    return newInstance(waterLogDaoProvider.get(), dailySummaryDaoProvider.get(), apiServiceProvider.get(), authRepositoryProvider.get(), settingsRepositoryProvider.get());
  }

  public static WaterRepositoryImpl_Factory create(Provider<WaterLogDao> waterLogDaoProvider,
      Provider<DailySummaryDao> dailySummaryDaoProvider,
      Provider<WaterApiService> apiServiceProvider, Provider<AuthRepository> authRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new WaterRepositoryImpl_Factory(waterLogDaoProvider, dailySummaryDaoProvider, apiServiceProvider, authRepositoryProvider, settingsRepositoryProvider);
  }

  public static WaterRepositoryImpl newInstance(WaterLogDao waterLogDao,
      DailySummaryDao dailySummaryDao, WaterApiService apiService, AuthRepository authRepository,
      SettingsRepository settingsRepository) {
    return new WaterRepositoryImpl(waterLogDao, dailySummaryDao, apiService, authRepository, settingsRepository);
  }
}
