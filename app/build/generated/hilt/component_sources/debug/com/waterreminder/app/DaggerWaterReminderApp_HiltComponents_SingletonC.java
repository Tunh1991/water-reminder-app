package com.waterreminder.app;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.hilt.work.WorkerAssistedFactory;
import androidx.hilt.work.WorkerFactoryModule_ProvideFactoryFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.waterreminder.app.data.local.dao.DailySummaryDao;
import com.waterreminder.app.data.local.dao.UserDao;
import com.waterreminder.app.data.local.dao.WaterLogDao;
import com.waterreminder.app.data.local.database.WaterDatabase;
import com.waterreminder.app.data.remote.api.WaterApiService;
import com.waterreminder.app.data.repository.AuthRepositoryImpl;
import com.waterreminder.app.data.repository.SettingsRepositoryImpl;
import com.waterreminder.app.data.repository.WaterRepositoryImpl;
import com.waterreminder.app.di.AppModule_ProvideApiServiceFactory;
import com.waterreminder.app.di.AppModule_ProvideAuthRepositoryFactory;
import com.waterreminder.app.di.AppModule_ProvideDailySummaryDaoFactory;
import com.waterreminder.app.di.AppModule_ProvideDatabaseFactory;
import com.waterreminder.app.di.AppModule_ProvideOkHttpClientFactory;
import com.waterreminder.app.di.AppModule_ProvideRetrofitFactory;
import com.waterreminder.app.di.AppModule_ProvideSettingsRepositoryFactory;
import com.waterreminder.app.di.AppModule_ProvideUserDaoFactory;
import com.waterreminder.app.di.AppModule_ProvideWaterLogDaoFactory;
import com.waterreminder.app.di.AppModule_ProvideWaterRepositoryFactory;
import com.waterreminder.app.domain.repository.AuthRepository;
import com.waterreminder.app.domain.repository.SettingsRepository;
import com.waterreminder.app.domain.repository.WaterRepository;
import com.waterreminder.app.domain.usecase.AddWaterLogUseCase;
import com.waterreminder.app.domain.usecase.GetHistoryUseCase;
import com.waterreminder.app.domain.usecase.GetSettingsUseCase;
import com.waterreminder.app.domain.usecase.GetTodayLogsUseCase;
import com.waterreminder.app.domain.usecase.GetTodayTotalMlUseCase;
import com.waterreminder.app.domain.usecase.SignInWithGoogleUseCase;
import com.waterreminder.app.domain.usecase.SignOutUseCase;
import com.waterreminder.app.domain.usecase.SyncPendingLogsUseCase;
import com.waterreminder.app.domain.usecase.UpdateSettingsUseCase;
import com.waterreminder.app.presentation.MainActivity;
import com.waterreminder.app.presentation.addwater.AddWaterFragment;
import com.waterreminder.app.presentation.addwater.AddWaterViewModel;
import com.waterreminder.app.presentation.addwater.AddWaterViewModel_HiltModules;
import com.waterreminder.app.presentation.history.HistoryFragment;
import com.waterreminder.app.presentation.history.HistoryViewModel;
import com.waterreminder.app.presentation.history.HistoryViewModel_HiltModules;
import com.waterreminder.app.presentation.home.HomeFragment;
import com.waterreminder.app.presentation.home.HomeViewModel;
import com.waterreminder.app.presentation.home.HomeViewModel_HiltModules;
import com.waterreminder.app.presentation.onboarding.OnboardingFragment;
import com.waterreminder.app.presentation.onboarding.OnboardingViewModel;
import com.waterreminder.app.presentation.onboarding.OnboardingViewModel_HiltModules;
import com.waterreminder.app.presentation.settings.SettingsFragment;
import com.waterreminder.app.presentation.settings.SettingsViewModel;
import com.waterreminder.app.presentation.settings.SettingsViewModel_HiltModules;
import com.waterreminder.app.presentation.splash.SplashFragment;
import com.waterreminder.app.presentation.splash.SplashFragment_MembersInjector;
import com.waterreminder.app.worker.WaterReminderWorker;
import com.waterreminder.app.worker.WaterReminderWorker_AssistedFactory;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DelegateFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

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
public final class DaggerWaterReminderApp_HiltComponents_SingletonC {
  private DaggerWaterReminderApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public WaterReminderApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements WaterReminderApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public WaterReminderApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements WaterReminderApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public WaterReminderApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements WaterReminderApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public WaterReminderApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements WaterReminderApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public WaterReminderApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements WaterReminderApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public WaterReminderApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements WaterReminderApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public WaterReminderApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements WaterReminderApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public WaterReminderApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends WaterReminderApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends WaterReminderApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public void injectAddWaterFragment(AddWaterFragment addWaterFragment) {
    }

    @Override
    public void injectHistoryFragment(HistoryFragment historyFragment) {
    }

    @Override
    public void injectHomeFragment(HomeFragment homeFragment) {
    }

    @Override
    public void injectOnboardingFragment(OnboardingFragment onboardingFragment) {
    }

    @Override
    public void injectSettingsFragment(SettingsFragment settingsFragment) {
    }

    @Override
    public void injectSplashFragment(SplashFragment splashFragment) {
      injectSplashFragment2(splashFragment);
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }

    @CanIgnoreReturnValue
    private SplashFragment injectSplashFragment2(SplashFragment instance) {
      SplashFragment_MembersInjector.injectAuthRepository(instance, singletonCImpl.provideAuthRepositoryProvider.get());
      return instance;
    }
  }

  private static final class ViewCImpl extends WaterReminderApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends WaterReminderApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>of(LazyClassKeyProvider.com_waterreminder_app_presentation_addwater_AddWaterViewModel, AddWaterViewModel_HiltModules.KeyModule.provide(), LazyClassKeyProvider.com_waterreminder_app_presentation_history_HistoryViewModel, HistoryViewModel_HiltModules.KeyModule.provide(), LazyClassKeyProvider.com_waterreminder_app_presentation_home_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide(), LazyClassKeyProvider.com_waterreminder_app_presentation_onboarding_OnboardingViewModel, OnboardingViewModel_HiltModules.KeyModule.provide(), LazyClassKeyProvider.com_waterreminder_app_presentation_settings_SettingsViewModel, SettingsViewModel_HiltModules.KeyModule.provide()));
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_waterreminder_app_presentation_home_HomeViewModel = "com.waterreminder.app.presentation.home.HomeViewModel";

      static String com_waterreminder_app_presentation_history_HistoryViewModel = "com.waterreminder.app.presentation.history.HistoryViewModel";

      static String com_waterreminder_app_presentation_onboarding_OnboardingViewModel = "com.waterreminder.app.presentation.onboarding.OnboardingViewModel";

      static String com_waterreminder_app_presentation_addwater_AddWaterViewModel = "com.waterreminder.app.presentation.addwater.AddWaterViewModel";

      static String com_waterreminder_app_presentation_settings_SettingsViewModel = "com.waterreminder.app.presentation.settings.SettingsViewModel";

      @KeepFieldType
      HomeViewModel com_waterreminder_app_presentation_home_HomeViewModel2;

      @KeepFieldType
      HistoryViewModel com_waterreminder_app_presentation_history_HistoryViewModel2;

      @KeepFieldType
      OnboardingViewModel com_waterreminder_app_presentation_onboarding_OnboardingViewModel2;

      @KeepFieldType
      AddWaterViewModel com_waterreminder_app_presentation_addwater_AddWaterViewModel2;

      @KeepFieldType
      SettingsViewModel com_waterreminder_app_presentation_settings_SettingsViewModel2;
    }
  }

  private static final class ViewModelCImpl extends WaterReminderApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AddWaterViewModel> addWaterViewModelProvider;

    private Provider<HistoryViewModel> historyViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<OnboardingViewModel> onboardingViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private AddWaterLogUseCase addWaterLogUseCase() {
      return new AddWaterLogUseCase(singletonCImpl.provideWaterRepositoryProvider.get());
    }

    private GetHistoryUseCase getHistoryUseCase() {
      return new GetHistoryUseCase(singletonCImpl.provideWaterRepositoryProvider.get());
    }

    private GetTodayTotalMlUseCase getTodayTotalMlUseCase() {
      return new GetTodayTotalMlUseCase(singletonCImpl.provideWaterRepositoryProvider.get());
    }

    private GetTodayLogsUseCase getTodayLogsUseCase() {
      return new GetTodayLogsUseCase(singletonCImpl.provideWaterRepositoryProvider.get());
    }

    private GetSettingsUseCase getSettingsUseCase() {
      return new GetSettingsUseCase(singletonCImpl.provideSettingsRepositoryProvider.get());
    }

    private SyncPendingLogsUseCase syncPendingLogsUseCase() {
      return new SyncPendingLogsUseCase(singletonCImpl.provideWaterRepositoryProvider.get());
    }

    private SignInWithGoogleUseCase signInWithGoogleUseCase() {
      return new SignInWithGoogleUseCase(singletonCImpl.provideAuthRepositoryProvider.get());
    }

    private UpdateSettingsUseCase updateSettingsUseCase() {
      return new UpdateSettingsUseCase(singletonCImpl.provideSettingsRepositoryProvider.get());
    }

    private SignOutUseCase signOutUseCase() {
      return new SignOutUseCase(singletonCImpl.provideAuthRepositoryProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.addWaterViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.historyViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.onboardingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>of(LazyClassKeyProvider.com_waterreminder_app_presentation_addwater_AddWaterViewModel, ((Provider) addWaterViewModelProvider), LazyClassKeyProvider.com_waterreminder_app_presentation_history_HistoryViewModel, ((Provider) historyViewModelProvider), LazyClassKeyProvider.com_waterreminder_app_presentation_home_HomeViewModel, ((Provider) homeViewModelProvider), LazyClassKeyProvider.com_waterreminder_app_presentation_onboarding_OnboardingViewModel, ((Provider) onboardingViewModelProvider), LazyClassKeyProvider.com_waterreminder_app_presentation_settings_SettingsViewModel, ((Provider) settingsViewModelProvider)));
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_waterreminder_app_presentation_history_HistoryViewModel = "com.waterreminder.app.presentation.history.HistoryViewModel";

      static String com_waterreminder_app_presentation_addwater_AddWaterViewModel = "com.waterreminder.app.presentation.addwater.AddWaterViewModel";

      static String com_waterreminder_app_presentation_settings_SettingsViewModel = "com.waterreminder.app.presentation.settings.SettingsViewModel";

      static String com_waterreminder_app_presentation_home_HomeViewModel = "com.waterreminder.app.presentation.home.HomeViewModel";

      static String com_waterreminder_app_presentation_onboarding_OnboardingViewModel = "com.waterreminder.app.presentation.onboarding.OnboardingViewModel";

      @KeepFieldType
      HistoryViewModel com_waterreminder_app_presentation_history_HistoryViewModel2;

      @KeepFieldType
      AddWaterViewModel com_waterreminder_app_presentation_addwater_AddWaterViewModel2;

      @KeepFieldType
      SettingsViewModel com_waterreminder_app_presentation_settings_SettingsViewModel2;

      @KeepFieldType
      HomeViewModel com_waterreminder_app_presentation_home_HomeViewModel2;

      @KeepFieldType
      OnboardingViewModel com_waterreminder_app_presentation_onboarding_OnboardingViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.waterreminder.app.presentation.addwater.AddWaterViewModel 
          return (T) new AddWaterViewModel(viewModelCImpl.addWaterLogUseCase());

          case 1: // com.waterreminder.app.presentation.history.HistoryViewModel 
          return (T) new HistoryViewModel(viewModelCImpl.getHistoryUseCase());

          case 2: // com.waterreminder.app.presentation.home.HomeViewModel 
          return (T) new HomeViewModel(viewModelCImpl.addWaterLogUseCase(), viewModelCImpl.getTodayTotalMlUseCase(), viewModelCImpl.getTodayLogsUseCase(), viewModelCImpl.getSettingsUseCase(), viewModelCImpl.syncPendingLogsUseCase());

          case 3: // com.waterreminder.app.presentation.onboarding.OnboardingViewModel 
          return (T) new OnboardingViewModel(viewModelCImpl.signInWithGoogleUseCase());

          case 4: // com.waterreminder.app.presentation.settings.SettingsViewModel 
          return (T) new SettingsViewModel(viewModelCImpl.getSettingsUseCase(), viewModelCImpl.updateSettingsUseCase(), viewModelCImpl.signOutUseCase());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends WaterReminderApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends WaterReminderApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends WaterReminderApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<WaterDatabase> provideDatabaseProvider;

    private Provider<WaterLogDao> provideWaterLogDaoProvider;

    private Provider<DailySummaryDao> provideDailySummaryDaoProvider;

    private Provider<WaterApiService> provideApiServiceProvider;

    private Provider<UserDao> provideUserDaoProvider;

    private Provider<AuthRepositoryImpl> authRepositoryImplProvider;

    private Provider<AuthRepository> provideAuthRepositoryProvider;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<SettingsRepositoryImpl> settingsRepositoryImplProvider;

    private Provider<SettingsRepository> provideSettingsRepositoryProvider;

    private Provider<WaterRepositoryImpl> waterRepositoryImplProvider;

    private Provider<WaterRepository> provideWaterRepositoryProvider;

    private Provider<WaterReminderWorker_AssistedFactory> waterReminderWorker_AssistedFactoryProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private Map<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>> mapOfStringAndProviderOfWorkerAssistedFactoryOf(
        ) {
      return ImmutableMap.<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>>of("com.waterreminder.app.worker.WaterReminderWorker", ((Provider) waterReminderWorker_AssistedFactoryProvider));
    }

    private HiltWorkerFactory hiltWorkerFactory() {
      return WorkerFactoryModule_ProvideFactoryFactory.provideFactory(mapOfStringAndProviderOfWorkerAssistedFactoryOf());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<WaterDatabase>(singletonCImpl, 4));
      this.provideWaterLogDaoProvider = DoubleCheck.provider(new SwitchingProvider<WaterLogDao>(singletonCImpl, 3));
      this.provideDailySummaryDaoProvider = DoubleCheck.provider(new SwitchingProvider<DailySummaryDao>(singletonCImpl, 5));
      this.provideApiServiceProvider = new DelegateFactory<>();
      this.provideUserDaoProvider = DoubleCheck.provider(new SwitchingProvider<UserDao>(singletonCImpl, 11));
      this.authRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepositoryImpl>(singletonCImpl, 10));
      this.provideAuthRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepository>(singletonCImpl, 9));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 8));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 7));
      DelegateFactory.setDelegate(provideApiServiceProvider, DoubleCheck.provider(new SwitchingProvider<WaterApiService>(singletonCImpl, 6)));
      this.settingsRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<SettingsRepositoryImpl>(singletonCImpl, 13));
      this.provideSettingsRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<SettingsRepository>(singletonCImpl, 12));
      this.waterRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<WaterRepositoryImpl>(singletonCImpl, 2));
      this.provideWaterRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<WaterRepository>(singletonCImpl, 1));
      this.waterReminderWorker_AssistedFactoryProvider = SingleCheck.provider(new SwitchingProvider<WaterReminderWorker_AssistedFactory>(singletonCImpl, 0));
    }

    @Override
    public void injectWaterReminderApp(WaterReminderApp waterReminderApp) {
      injectWaterReminderApp2(waterReminderApp);
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    @CanIgnoreReturnValue
    private WaterReminderApp injectWaterReminderApp2(WaterReminderApp instance) {
      WaterReminderApp_MembersInjector.injectWorkerFactory(instance, hiltWorkerFactory());
      return instance;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.waterreminder.app.worker.WaterReminderWorker_AssistedFactory 
          return (T) new WaterReminderWorker_AssistedFactory() {
            @Override
            public WaterReminderWorker create(Context context, WorkerParameters workerParams) {
              return new WaterReminderWorker(context, workerParams, singletonCImpl.provideWaterRepositoryProvider.get(), singletonCImpl.provideSettingsRepositoryProvider.get());
            }
          };

          case 1: // com.waterreminder.app.domain.repository.WaterRepository 
          return (T) AppModule_ProvideWaterRepositoryFactory.provideWaterRepository(singletonCImpl.waterRepositoryImplProvider.get());

          case 2: // com.waterreminder.app.data.repository.WaterRepositoryImpl 
          return (T) new WaterRepositoryImpl(singletonCImpl.provideWaterLogDaoProvider.get(), singletonCImpl.provideDailySummaryDaoProvider.get(), singletonCImpl.provideApiServiceProvider.get(), singletonCImpl.provideAuthRepositoryProvider.get(), singletonCImpl.provideSettingsRepositoryProvider.get());

          case 3: // com.waterreminder.app.data.local.dao.WaterLogDao 
          return (T) AppModule_ProvideWaterLogDaoFactory.provideWaterLogDao(singletonCImpl.provideDatabaseProvider.get());

          case 4: // com.waterreminder.app.data.local.database.WaterDatabase 
          return (T) AppModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 5: // com.waterreminder.app.data.local.dao.DailySummaryDao 
          return (T) AppModule_ProvideDailySummaryDaoFactory.provideDailySummaryDao(singletonCImpl.provideDatabaseProvider.get());

          case 6: // com.waterreminder.app.data.remote.api.WaterApiService 
          return (T) AppModule_ProvideApiServiceFactory.provideApiService(singletonCImpl.provideRetrofitProvider.get());

          case 7: // retrofit2.Retrofit 
          return (T) AppModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get());

          case 8: // okhttp3.OkHttpClient 
          return (T) AppModule_ProvideOkHttpClientFactory.provideOkHttpClient(DoubleCheck.lazy(singletonCImpl.provideAuthRepositoryProvider));

          case 9: // com.waterreminder.app.domain.repository.AuthRepository 
          return (T) AppModule_ProvideAuthRepositoryFactory.provideAuthRepository(singletonCImpl.authRepositoryImplProvider.get());

          case 10: // com.waterreminder.app.data.repository.AuthRepositoryImpl 
          return (T) new AuthRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideApiServiceProvider.get(), singletonCImpl.provideUserDaoProvider.get());

          case 11: // com.waterreminder.app.data.local.dao.UserDao 
          return (T) AppModule_ProvideUserDaoFactory.provideUserDao(singletonCImpl.provideDatabaseProvider.get());

          case 12: // com.waterreminder.app.domain.repository.SettingsRepository 
          return (T) AppModule_ProvideSettingsRepositoryFactory.provideSettingsRepository(singletonCImpl.settingsRepositoryImplProvider.get());

          case 13: // com.waterreminder.app.data.repository.SettingsRepositoryImpl 
          return (T) new SettingsRepositoryImpl(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
