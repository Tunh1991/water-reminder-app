package com.waterreminder.app.presentation.home;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0015J\b\u0010\u001b\u001a\u00020\u0015H\u0002J\b\u0010\u001c\u001a\u00020\u0015H\u0002R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001d"}, d2 = {"Lcom/waterreminder/app/presentation/home/HomeViewModel;", "Landroidx/lifecycle/ViewModel;", "addWaterLogUseCase", "Lcom/waterreminder/app/domain/usecase/AddWaterLogUseCase;", "getTodayTotalMlUseCase", "Lcom/waterreminder/app/domain/usecase/GetTodayTotalMlUseCase;", "getTodayLogsUseCase", "Lcom/waterreminder/app/domain/usecase/GetTodayLogsUseCase;", "getSettingsUseCase", "Lcom/waterreminder/app/domain/usecase/GetSettingsUseCase;", "syncPendingLogsUseCase", "Lcom/waterreminder/app/domain/usecase/SyncPendingLogsUseCase;", "(Lcom/waterreminder/app/domain/usecase/AddWaterLogUseCase;Lcom/waterreminder/app/domain/usecase/GetTodayTotalMlUseCase;Lcom/waterreminder/app/domain/usecase/GetTodayLogsUseCase;Lcom/waterreminder/app/domain/usecase/GetSettingsUseCase;Lcom/waterreminder/app/domain/usecase/SyncPendingLogsUseCase;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/waterreminder/app/presentation/home/HomeUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "addWater", "", "amountMl", "", "source", "", "clearAddSuccess", "observeData", "syncPendingLogs", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class HomeViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.usecase.AddWaterLogUseCase addWaterLogUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.usecase.GetTodayTotalMlUseCase getTodayTotalMlUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.usecase.GetTodayLogsUseCase getTodayLogsUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.usecase.GetSettingsUseCase getSettingsUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.usecase.SyncPendingLogsUseCase syncPendingLogsUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.waterreminder.app.presentation.home.HomeUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.waterreminder.app.presentation.home.HomeUiState> uiState = null;
    
    @javax.inject.Inject()
    public HomeViewModel(@org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.usecase.AddWaterLogUseCase addWaterLogUseCase, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.usecase.GetTodayTotalMlUseCase getTodayTotalMlUseCase, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.usecase.GetTodayLogsUseCase getTodayLogsUseCase, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.usecase.GetSettingsUseCase getSettingsUseCase, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.usecase.SyncPendingLogsUseCase syncPendingLogsUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.waterreminder.app.presentation.home.HomeUiState> getUiState() {
        return null;
    }
    
    private final void observeData() {
    }
    
    public final void addWater(int amountMl, @org.jetbrains.annotations.NotNull()
    java.lang.String source) {
    }
    
    public final void clearAddSuccess() {
    }
    
    private final void syncPendingLogs() {
    }
}