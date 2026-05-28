package com.waterreminder.app.di;

import com.waterreminder.app.data.local.dao.DailySummaryDao;
import com.waterreminder.app.data.local.database.WaterDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideDailySummaryDaoFactory implements Factory<DailySummaryDao> {
  private final Provider<WaterDatabase> dbProvider;

  public AppModule_ProvideDailySummaryDaoFactory(Provider<WaterDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public DailySummaryDao get() {
    return provideDailySummaryDao(dbProvider.get());
  }

  public static AppModule_ProvideDailySummaryDaoFactory create(Provider<WaterDatabase> dbProvider) {
    return new AppModule_ProvideDailySummaryDaoFactory(dbProvider);
  }

  public static DailySummaryDao provideDailySummaryDao(WaterDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideDailySummaryDao(db));
  }
}
