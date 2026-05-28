package com.waterreminder.app.di;

import com.waterreminder.app.domain.repository.AuthRepository;
import dagger.Lazy;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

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
public final class AppModule_ProvideOkHttpClientFactory implements Factory<OkHttpClient> {
  private final Provider<AuthRepository> authRepositoryProvider;

  public AppModule_ProvideOkHttpClientFactory(Provider<AuthRepository> authRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public OkHttpClient get() {
    return provideOkHttpClient(DoubleCheck.lazy(authRepositoryProvider));
  }

  public static AppModule_ProvideOkHttpClientFactory create(
      Provider<AuthRepository> authRepositoryProvider) {
    return new AppModule_ProvideOkHttpClientFactory(authRepositoryProvider);
  }

  public static OkHttpClient provideOkHttpClient(Lazy<AuthRepository> authRepository) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideOkHttpClient(authRepository));
  }
}
