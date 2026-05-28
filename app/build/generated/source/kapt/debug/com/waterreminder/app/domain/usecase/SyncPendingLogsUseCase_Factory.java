package com.waterreminder.app.domain.usecase;

import com.waterreminder.app.domain.repository.WaterRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class SyncPendingLogsUseCase_Factory implements Factory<SyncPendingLogsUseCase> {
  private final Provider<WaterRepository> waterRepositoryProvider;

  public SyncPendingLogsUseCase_Factory(Provider<WaterRepository> waterRepositoryProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
  }

  @Override
  public SyncPendingLogsUseCase get() {
    return newInstance(waterRepositoryProvider.get());
  }

  public static SyncPendingLogsUseCase_Factory create(
      Provider<WaterRepository> waterRepositoryProvider) {
    return new SyncPendingLogsUseCase_Factory(waterRepositoryProvider);
  }

  public static SyncPendingLogsUseCase newInstance(WaterRepository waterRepository) {
    return new SyncPendingLogsUseCase(waterRepository);
  }
}
