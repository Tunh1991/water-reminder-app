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
public final class GetHistoryUseCase_Factory implements Factory<GetHistoryUseCase> {
  private final Provider<WaterRepository> waterRepositoryProvider;

  public GetHistoryUseCase_Factory(Provider<WaterRepository> waterRepositoryProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
  }

  @Override
  public GetHistoryUseCase get() {
    return newInstance(waterRepositoryProvider.get());
  }

  public static GetHistoryUseCase_Factory create(
      Provider<WaterRepository> waterRepositoryProvider) {
    return new GetHistoryUseCase_Factory(waterRepositoryProvider);
  }

  public static GetHistoryUseCase newInstance(WaterRepository waterRepository) {
    return new GetHistoryUseCase(waterRepository);
  }
}
