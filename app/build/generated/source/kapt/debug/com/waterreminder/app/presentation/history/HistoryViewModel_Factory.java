package com.waterreminder.app.presentation.history;

import com.waterreminder.app.domain.usecase.GetHistoryUseCase;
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
public final class HistoryViewModel_Factory implements Factory<HistoryViewModel> {
  private final Provider<GetHistoryUseCase> getHistoryUseCaseProvider;

  public HistoryViewModel_Factory(Provider<GetHistoryUseCase> getHistoryUseCaseProvider) {
    this.getHistoryUseCaseProvider = getHistoryUseCaseProvider;
  }

  @Override
  public HistoryViewModel get() {
    return newInstance(getHistoryUseCaseProvider.get());
  }

  public static HistoryViewModel_Factory create(
      Provider<GetHistoryUseCase> getHistoryUseCaseProvider) {
    return new HistoryViewModel_Factory(getHistoryUseCaseProvider);
  }

  public static HistoryViewModel newInstance(GetHistoryUseCase getHistoryUseCase) {
    return new HistoryViewModel(getHistoryUseCase);
  }
}
