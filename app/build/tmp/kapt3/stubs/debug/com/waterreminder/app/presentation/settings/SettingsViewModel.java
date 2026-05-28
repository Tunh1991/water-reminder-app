package com.waterreminder.app.presentation.settings;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0006\u0010\u0010\u001a\u00020\u0011J\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0013\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u001cR\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "}, d2 = {"Lcom/waterreminder/app/presentation/settings/SettingsViewModel;", "Landroidx/lifecycle/ViewModel;", "getSettingsUseCase", "Lcom/waterreminder/app/domain/usecase/GetSettingsUseCase;", "updateSettingsUseCase", "Lcom/waterreminder/app/domain/usecase/UpdateSettingsUseCase;", "signOutUseCase", "Lcom/waterreminder/app/domain/usecase/SignOutUseCase;", "(Lcom/waterreminder/app/domain/usecase/GetSettingsUseCase;Lcom/waterreminder/app/domain/usecase/UpdateSettingsUseCase;Lcom/waterreminder/app/domain/usecase/SignOutUseCase;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/waterreminder/app/presentation/settings/SettingsUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "clearSaveSuccess", "", "logout", "saveSettings", "setEndTime", "time", "", "setReminderEnabled", "enabled", "", "setReminderInterval", "hours", "", "setStartTime", "updateGoal", "goalMl", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class SettingsViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.usecase.GetSettingsUseCase getSettingsUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.usecase.UpdateSettingsUseCase updateSettingsUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.usecase.SignOutUseCase signOutUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.waterreminder.app.presentation.settings.SettingsUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.waterreminder.app.presentation.settings.SettingsUiState> uiState = null;
    
    @javax.inject.Inject()
    public SettingsViewModel(@org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.usecase.GetSettingsUseCase getSettingsUseCase, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.usecase.UpdateSettingsUseCase updateSettingsUseCase, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.usecase.SignOutUseCase signOutUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.waterreminder.app.presentation.settings.SettingsUiState> getUiState() {
        return null;
    }
    
    public final void updateGoal(int goalMl) {
    }
    
    public final void setReminderEnabled(boolean enabled) {
    }
    
    public final void setReminderInterval(int hours) {
    }
    
    public final void setStartTime(@org.jetbrains.annotations.NotNull()
    java.lang.String time) {
    }
    
    public final void setEndTime(@org.jetbrains.annotations.NotNull()
    java.lang.String time) {
    }
    
    public final void saveSettings() {
    }
    
    public final void logout() {
    }
    
    public final void clearSaveSuccess() {
    }
}