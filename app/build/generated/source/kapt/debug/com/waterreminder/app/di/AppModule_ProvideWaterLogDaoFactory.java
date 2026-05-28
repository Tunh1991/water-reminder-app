package com.waterreminder.app.di;

import com.waterreminder.app.data.local.dao.WaterLogDao;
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
public final class AppModule_ProvideWaterLogDaoFactory implements Factory<WaterLogDao> {
  private final Provider<WaterDatabase> dbProvider;

  public AppModule_ProvideWaterLogDaoFactory(Provider<WaterDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public WaterLogDao get() {
    return provideWaterLogDao(dbProvider.get());
  }

  public static AppModule_ProvideWaterLogDaoFactory create(Provider<WaterDatabase> dbProvider) {
    return new AppModule_ProvideWaterLogDaoFactory(dbProvider);
  }

  public static WaterLogDao provideWaterLogDao(WaterDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideWaterLogDao(db));
  }
}
