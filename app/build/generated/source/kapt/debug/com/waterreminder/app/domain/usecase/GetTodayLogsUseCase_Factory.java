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
public final class GetTodayLogsUseCase_Factory implements Factory<GetTodayLogsUseCase> {
  private final Provider<WaterRepository> waterRepositoryProvider;

  public GetTodayLogsUseCase_Factory(Provider<WaterRepository> waterRepositoryProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
  }

  @Override
  public GetTodayLogsUseCase get() {
    return newInstance(waterRepositoryProvider.get());
  }

  public static GetTodayLogsUseCase_Factory create(
      Provider<WaterRepository> waterRepositoryProvider) {
    return new GetTodayLogsUseCase_Factory(waterRepositoryProvider);
  }

  public static GetTodayLogsUseCase newInstance(WaterRepository waterRepository) {
    return new GetTodayLogsUseCase(waterRepository);
  }
}
