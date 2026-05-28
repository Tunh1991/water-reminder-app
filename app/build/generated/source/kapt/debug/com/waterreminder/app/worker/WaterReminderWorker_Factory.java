package com.waterreminder.app.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.waterreminder.app.domain.repository.SettingsRepository;
import com.waterreminder.app.domain.repository.WaterRepository;
import dagger.internal.DaggerGenerated;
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
public final class WaterReminderWorker_Factory {
  private final Provider<WaterRepository> waterRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public WaterReminderWorker_Factory(Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.waterRepositoryProvider = waterRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  public WaterReminderWorker get(Context context, WorkerParameters workerParams) {
    return newInstance(context, workerParams, waterRepositoryProvider.get(), settingsRepositoryProvider.get());
  }

  public static WaterReminderWorker_Factory create(
      Provider<WaterRepository> waterRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new WaterReminderWorker_Factory(waterRepositoryProvider, settingsRepositoryProvider);
  }

  public static WaterReminderWorker newInstance(Context context, WorkerParameters workerParams,
      WaterRepository waterRepository, SettingsRepository settingsRepository) {
    return new WaterReminderWorker(context, workerParams, waterRepository, settingsRepository);
  }
}
