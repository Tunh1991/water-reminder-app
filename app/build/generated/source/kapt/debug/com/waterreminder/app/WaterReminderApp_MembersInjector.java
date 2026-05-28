package com.waterreminder.app;

import androidx.hilt.work.HiltWorkerFactory;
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
public final class WaterReminderApp_MembersInjector implements MembersInjector<WaterReminderApp> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public WaterReminderApp_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<WaterReminderApp> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new WaterReminderApp_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(WaterReminderApp instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.waterreminder.app.WaterReminderApp.workerFactory")
  public static void injectWorkerFactory(WaterReminderApp instance,
      HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
