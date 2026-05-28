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
public final class GetTodayTotalMlUseCase_Factory implements Factory<GetTodayTotalMlUseCase> {
  private final Provider<WaterRepository> waterRepositoryProvider;

  public GetTodayTotalMlUseCase_Factory(Provider<WaterRepository> waterRepositoryProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
  }

  @Override
  public GetTodayTotalMlUseCase get() {
    return newInstance(waterRepositoryProvider.get());
  }

  public static GetTodayTotalMlUseCase_Factory create(
      Provider<WaterRepository> waterRepositoryProvider) {
    return new GetTodayTotalMlUseCase_Factory(waterRepositoryProvider);
  }

  public static GetTodayTotalMlUseCase newInstance(WaterRepository waterRepository) {
    return new GetTodayTotalMlUseCase(waterRepository);
  }
}
