package com.waterreminder.app.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class WaterReminderWorker_AssistedFactory_Impl implements WaterReminderWorker_AssistedFactory {
  private final WaterReminderWorker_Factory delegateFactory;

  WaterReminderWorker_AssistedFactory_Impl(WaterReminderWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public WaterReminderWorker create(Context arg0, WorkerParameters arg1) {
    return delegateFactory.get(arg0, arg1);
  }

  public static Provider<WaterReminderWorker_AssistedFactory> create(
      WaterReminderWorker_Factory delegateFactory) {
    return InstanceFactory.create(new WaterReminderWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<WaterReminderWorker_AssistedFactory> createFactoryProvider(
      WaterReminderWorker_Factory delegateFactory) {
    return InstanceFactory.create(new WaterReminderWorker_AssistedFactory_Impl(delegateFactory));
  }
}
