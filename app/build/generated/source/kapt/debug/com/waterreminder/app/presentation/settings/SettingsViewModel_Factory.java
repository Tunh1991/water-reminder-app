package com.waterreminder.app.presentation.settings;

import com.waterreminder.app.domain.usecase.GetSettingsUseCase;
import com.waterreminder.app.domain.usecase.SignOutUseCase;
import com.waterreminder.app.domain.usecase.UpdateSettingsUseCase;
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<GetSettingsUseCase> getSettingsUseCaseProvider;

  private final Provider<UpdateSettingsUseCase> updateSettingsUseCaseProvider;

  private final Provider<SignOutUseCase> signOutUseCaseProvider;

  public SettingsViewModel_Factory(Provider<GetSettingsUseCase> getSettingsUseCaseProvider,
      Provider<UpdateSettingsUseCase> updateSettingsUseCaseProvider,
      Provider<SignOutUseCase> signOutUseCaseProvider) {
    this.getSettingsUseCaseProvider = getSettingsUseCaseProvider;
    this.updateSettingsUseCaseProvider = updateSettingsUseCaseProvider;
    this.signOutUseCaseProvider = signOutUseCaseProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(getSettingsUseCaseProvider.get(), updateSettingsUseCaseProvider.get(), signOutUseCaseProvider.get());
  }

  public static SettingsViewModel_Factory create(
      Provider<GetSettingsUseCase> getSettingsUseCaseProvider,
      Provider<UpdateSettingsUseCase> updateSettingsUseCaseProvider,
      Provider<SignOutUseCase> signOutUseCaseProvider) {
    return new SettingsViewModel_Factory(getSettingsUseCaseProvider, updateSettingsUseCaseProvider, signOutUseCaseProvider);
  }

  public static SettingsViewModel newInstance(GetSettingsUseCase getSettingsUseCase,
      UpdateSettingsUseCase updateSettingsUseCase, SignOutUseCase signOutUseCase) {
    return new SettingsViewModel(getSettingsUseCase, updateSettingsUseCase, signOutUseCase);
  }
}
