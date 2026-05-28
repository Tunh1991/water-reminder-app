package com.waterreminder.app.presentation.home;

import com.waterreminder.app.domain.usecase.AddWaterLogUseCase;
import com.waterreminder.app.domain.usecase.GetSettingsUseCase;
import com.waterreminder.app.domain.usecase.GetTodayLogsUseCase;
import com.waterreminder.app.domain.usecase.GetTodayTotalMlUseCase;
import com.waterreminder.app.domain.usecase.SyncPendingLogsUseCase;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<AddWaterLogUseCase> addWaterLogUseCaseProvider;

  private final Provider<GetTodayTotalMlUseCase> getTodayTotalMlUseCaseProvider;

  private final Provider<GetTodayLogsUseCase> getTodayLogsUseCaseProvider;

  private final Provider<GetSettingsUseCase> getSettingsUseCaseProvider;

  private final Provider<SyncPendingLogsUseCase> syncPendingLogsUseCaseProvider;

  public HomeViewModel_Factory(Provider<AddWaterLogUseCase> addWaterLogUseCaseProvider,
      Provider<GetTodayTotalMlUseCase> getTodayTotalMlUseCaseProvider,
      Provider<GetTodayLogsUseCase> getTodayLogsUseCaseProvider,
      Provider<GetSettingsUseCase> getSettingsUseCaseProvider,
      Provider<SyncPendingLogsUseCase> syncPendingLogsUseCaseProvider) {
    this.addWaterLogUseCaseProvider = addWaterLogUseCaseProvider;
    this.getTodayTotalMlUseCaseProvider = getTodayTotalMlUseCaseProvider;
    this.getTodayLogsUseCaseProvider = getTodayLogsUseCaseProvider;
    this.getSettingsUseCaseProvider = getSettingsUseCaseProvider;
    this.syncPendingLogsUseCaseProvider = syncPendingLogsUseCaseProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(addWaterLogUseCaseProvider.get(), getTodayTotalMlUseCaseProvider.get(), getTodayLogsUseCaseProvider.get(), getSettingsUseCaseProvider.get(), syncPendingLogsUseCaseProvider.get());
  }

  public static HomeViewModel_Factory create(
      Provider<AddWaterLogUseCase> addWaterLogUseCaseProvider,
      Provider<GetTodayTotalMlUseCase> getTodayTotalMlUseCaseProvider,
      Provider<GetTodayLogsUseCase> getTodayLogsUseCaseProvider,
      Provider<GetSettingsUseCase> getSettingsUseCaseProvider,
      Provider<SyncPendingLogsUseCase> syncPendingLogsUseCaseProvider) {
    return new HomeViewModel_Factory(addWaterLogUseCaseProvider, getTodayTotalMlUseCaseProvider, getTodayLogsUseCaseProvider, getSettingsUseCaseProvider, syncPendingLogsUseCaseProvider);
  }

  public static HomeViewModel newInstance(AddWaterLogUseCase addWaterLogUseCase,
      GetTodayTotalMlUseCase getTodayTotalMlUseCase, GetTodayLogsUseCase getTodayLogsUseCase,
      GetSettingsUseCase getSettingsUseCase, SyncPendingLogsUseCase syncPendingLogsUseCase) {
    return new HomeViewModel(addWaterLogUseCase, getTodayTotalMlUseCase, getTodayLogsUseCase, getSettingsUseCase, syncPendingLogsUseCase);
  }
}
