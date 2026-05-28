package com.waterreminder.app.domain.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\fH\u00c6\u0003JE\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020\u0006H\u00d6\u0001J\t\u0010$\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011\u00a8\u0006%"}, d2 = {"Lcom/waterreminder/app/domain/model/WaterLog;", "", "id", "", "userId", "amountMl", "", "loggedAt", "", "source", "Lcom/waterreminder/app/domain/model/LogSource;", "syncStatus", "Lcom/waterreminder/app/domain/model/SyncStatus;", "(Ljava/lang/String;Ljava/lang/String;IJLcom/waterreminder/app/domain/model/LogSource;Lcom/waterreminder/app/domain/model/SyncStatus;)V", "getAmountMl", "()I", "getId", "()Ljava/lang/String;", "getLoggedAt", "()J", "getSource", "()Lcom/waterreminder/app/domain/model/LogSource;", "getSyncStatus", "()Lcom/waterreminder/app/domain/model/SyncStatus;", "getUserId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class WaterLog {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String userId = null;
    private final int amountMl = 0;
    private final long loggedAt = 0L;
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.model.LogSource source = null;
    @org.jetbrains.annotations.NotNull()
    private final com.waterreminder.app.domain.model.SyncStatus syncStatus = null;
    
    public WaterLog(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String userId, int amountMl, long loggedAt, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.model.LogSource source, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.model.SyncStatus syncStatus) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getUserId() {
        return null;
    }
    
    public final int getAmountMl() {
        return 0;
    }
    
    public final long getLoggedAt() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.domain.model.LogSource getSource() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.domain.model.SyncStatus getSyncStatus() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    public final int component3() {
        return 0;
    }
    
    public final long component4() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.domain.model.LogSource component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.domain.model.SyncStatus component6() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.waterreminder.app.domain.model.WaterLog copy(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String userId, int amountMl, long loggedAt, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.model.LogSource source, @org.jetbrains.annotations.NotNull()
    com.waterreminder.app.domain.model.SyncStatus syncStatus) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}