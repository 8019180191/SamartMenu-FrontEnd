package com.menuapp.owner.data.models;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\tH\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\tH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006 "}, d2 = {"Lcom/menuapp/owner/data/models/RegisterResponse;", "", "message", "", "tokens", "Lcom/menuapp/owner/data/models/Tokens;", "owner", "Lcom/menuapp/owner/data/models/OwnerData;", "restaurantId", "", "qrToken", "(Ljava/lang/String;Lcom/menuapp/owner/data/models/Tokens;Lcom/menuapp/owner/data/models/OwnerData;ILjava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getOwner", "()Lcom/menuapp/owner/data/models/OwnerData;", "getQrToken", "getRestaurantId", "()I", "getTokens", "()Lcom/menuapp/owner/data/models/Tokens;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_debug"})
public final class RegisterResponse {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String message = null;
    @org.jetbrains.annotations.NotNull()
    private final com.menuapp.owner.data.models.Tokens tokens = null;
    @org.jetbrains.annotations.NotNull()
    private final com.menuapp.owner.data.models.OwnerData owner = null;
    @com.google.gson.annotations.SerializedName(value = "restaurant_id")
    private final int restaurantId = 0;
    @com.google.gson.annotations.SerializedName(value = "qr_token")
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String qrToken = null;
    
    public RegisterResponse(@org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.Tokens tokens, @org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.OwnerData owner, int restaurantId, @org.jetbrains.annotations.NotNull()
    java.lang.String qrToken) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getMessage() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.menuapp.owner.data.models.Tokens getTokens() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.menuapp.owner.data.models.OwnerData getOwner() {
        return null;
    }
    
    public final int getRestaurantId() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getQrToken() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.menuapp.owner.data.models.Tokens component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.menuapp.owner.data.models.OwnerData component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.menuapp.owner.data.models.RegisterResponse copy(@org.jetbrains.annotations.NotNull()
    java.lang.String message, @org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.Tokens tokens, @org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.OwnerData owner, int restaurantId, @org.jetbrains.annotations.NotNull()
    java.lang.String qrToken) {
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