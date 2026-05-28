package com.waterreminder.app.presentation.addwater;

import com.waterreminder.app.domain.usecase.AddWaterLogUseCase;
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
public final class AddWaterViewModel_Factory implements Factory<AddWaterViewModel> {
  private final Provider<AddWaterLogUseCase> addWaterLogUseCaseProvider;

  public AddWaterViewModel_Factory(Provider<AddWaterLogUseCase> addWaterLogUseCaseProvider) {
    this.addWaterLogUseCaseProvider = addWaterLogUseCaseProvider;
  }

  @Override
  public AddWaterViewModel get() {
    return newInstance(addWaterLogUseCaseProvider.get());
  }

  public static AddWaterViewModel_Factory create(
      Provider<AddWaterLogUseCase> addWaterLogUseCaseProvider) {
    return new AddWaterViewModel_Factory(addWaterLogUseCaseProvider);
  }

  public static AddWaterViewModel newInstance(AddWaterLogUseCase addWaterLogUseCase) {
    return new AddWaterViewModel(addWaterLogUseCase);
  }
}
