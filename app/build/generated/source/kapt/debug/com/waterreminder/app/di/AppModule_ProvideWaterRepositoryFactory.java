package com.waterreminder.app.di;

import com.waterreminder.app.data.repository.WaterRepositoryImpl;
import com.waterreminder.app.domain.repository.WaterRepository;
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
public final class AppModule_ProvideWaterRepositoryFactory implements Factory<WaterRepository> {
  private final Provider<WaterRepositoryImpl> implProvider;

  public AppModule_ProvideWaterRepositoryFactory(Provider<WaterRepositoryImpl> implProvider) {
    this.implProvider = implProvider;
  }

  @Override
  public WaterRepository get() {
    return provideWaterRepository(implProvider.get());
  }

  public static AppModule_ProvideWaterRepositoryFactory create(
      Provider<WaterRepositoryImpl> implProvider) {
    return new AppModule_ProvideWaterRepositoryFactory(implProvider);
  }

  public static WaterRepository provideWaterRepository(WaterRepositoryImpl impl) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideWaterRepository(impl));
  }
}
