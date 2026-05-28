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
public final class AddWaterLogUseCase_Factory implements Factory<AddWaterLogUseCase> {
  private final Provider<WaterRepository> waterRepositoryProvider;

  public AddWaterLogUseCase_Factory(Provider<WaterRepository> waterRepositoryProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
  }

  @Override
  public AddWaterLogUseCase get() {
    return newInstance(waterRepositoryProvider.get());
  }

  public static AddWaterLogUseCase_Factory create(
      Provider<WaterRepository> waterRepositoryProvider) {
    return new AddWaterLogUseCase_Factory(waterRepositoryProvider);
  }

  public static AddWaterLogUseCase newInstance(WaterRepository waterRepository) {
    return new AddWaterLogUseCase(waterRepository);
  }
}
