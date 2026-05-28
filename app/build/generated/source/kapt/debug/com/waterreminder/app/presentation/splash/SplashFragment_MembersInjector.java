package com.waterreminder.app.presentation.splash;

import com.waterreminder.app.domain.repository.AuthRepository;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class SplashFragment_MembersInjector implements MembersInjector<SplashFragment> {
  private final Provider<AuthRepository> authRepositoryProvider;

  public SplashFragment_MembersInjector(Provider<AuthRepository> authRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
  }

  public static MembersInjector<SplashFragment> create(
      Provider<AuthRepository> authRepositoryProvider) {
    return new SplashFragment_MembersInjector(authRepositoryProvider);
  }

  @Override
  public void injectMembers(SplashFragment instance) {
    injectAuthRepository(instance, authRepositoryProvider.get());
  }

  @InjectedFieldSignature("com.waterreminder.app.presentation.splash.SplashFragment.authRepository")
  public static void injectAuthRepository(SplashFragment instance, AuthRepository authRepository) {
    instance.authRepository = authRepository;
  }
}
