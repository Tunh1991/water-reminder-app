package com.waterreminder.app.presentation.addwater;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\rJ\u0006\u0010\u0011\u001a\u00020\rJ\u0006\u0010\u0012\u001a\u00020\rJ\u001a\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u0015H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2 = {"Lcom/waterreminder/app/presentation/addwater/AddWaterViewModel;", "Landroidx/lifecycle/ViewModel;", "addWaterLogUseCase", "Lcom/waterreminder/app/domain/usecase/AddWaterLogUseCase;", "(Lcom/waterreminder/app/domain/usecase/AddWaterLogUseCase;)V", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/waterreminder/app/presentation/addwater/AddWaterUiState;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "addWater", "", "amountMl", "", "cancelLargeAmount", "clearSuccess", "confirmLargeAmount", "doAddWater", "source", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class AddWaterViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.usecase.AddWaterLogUseCase addWaterLogUseCase = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.waterreminder.app.presentation.addwater.AddWaterUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.waterreminder.app.presentation.addwater.AddWaterUiState> uiState = null;
    
    @javax.inject.Inject()
    public AddWaterViewModel(@org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.usecase.AddWaterLogUseCase addWaterLogUseCase) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.waterreminder.app.presentation.addwater.AddWaterUiState> getUiState() {
        return null;
    }
    
    public final void addWater(int amountMl) {
    }
    
    public final void confirmLargeAmount() {
    }
    
    public final void cancelLargeAmount() {
    }
    
    private final void doAddWater(int amountMl, java.lang.String source) {
    }
    
    public final void clearSuccess() {
    }
}