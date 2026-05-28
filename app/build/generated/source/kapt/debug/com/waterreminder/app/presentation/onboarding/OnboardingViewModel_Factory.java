package com.waterreminder.app.presentation.onboarding;

import com.waterreminder.app.domain.usecase.SignInWithGoogleUseCase;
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
public final class OnboardingViewModel_Factory implements Factory<OnboardingViewModel> {
  private final Provider<SignInWithGoogleUseCase> signInWithGoogleUseCaseProvider;

  public OnboardingViewModel_Factory(
      Provider<SignInWithGoogleUseCase> signInWithGoogleUseCaseProvider) {
    this.signInWithGoogleUseCaseProvider = signInWithGoogleUseCaseProvider;
  }

  @Override
  public OnboardingViewModel get() {
    return newInstance(signInWithGoogleUseCaseProvider.get());
  }

  public static OnboardingViewModel_Factory create(
      Provider<SignInWithGoogleUseCase> signInWithGoogleUseCaseProvider) {
    return new OnboardingViewModel_Factory(signInWithGoogleUseCaseProvider);
  }

  public static OnboardingViewModel newInstance(SignInWithGoogleUseCase signInWithGoogleUseCase) {
    return new OnboardingViewModel(signInWithGoogleUseCase);
  }
}
