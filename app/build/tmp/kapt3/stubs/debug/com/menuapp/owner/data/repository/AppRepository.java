package com.menuapp.owner.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u00ca\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u000fJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u000fJj\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\n2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0086@\u00a2\u0006\u0002\u0010\"J\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\n2\u0006\u0010%\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010&J\u001c\u0010\'\u001a\b\u0012\u0004\u0012\u00020$0\n2\u0006\u0010%\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010&J\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010)\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010*J\u0014\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\nH\u0086@\u00a2\u0006\u0002\u0010-J\u0006\u0010.\u001a\u00020\rJ\u001a\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0011000\nH\u0086@\u00a2\u0006\u0002\u0010-J\u0014\u00101\u001a\b\u0012\u0004\u0012\u0002020\nH\u0086@\u00a2\u0006\u0002\u0010-J\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020\u00150\n2\u0006\u0010%\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010&J&\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0015000\n2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0086@\u00a2\u0006\u0002\u00105J\u001c\u00106\u001a\b\u0012\u0004\u0012\u0002070\n2\u0006\u0010%\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010&J\u001a\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000207000\nH\u0086@\u00a2\u0006\u0002\u0010-J\u001a\u00109\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000207000\nH\u0086@\u00a2\u0006\u0002\u0010-J\u0006\u0010:\u001a\u00020\rJ\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\nH\u0086@\u00a2\u0006\u0002\u0010-J\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\nH\u0086@\u00a2\u0006\u0002\u0010-J\u0006\u0010?\u001a\u00020\rJ\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\nH\u0086@\u00a2\u0006\u0002\u0010-J\u0006\u0010B\u001a\u00020\rJ\u001e\u0010C\u001a\b\u0012\u0004\u0012\u00020D0\n2\b\b\u0002\u0010E\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010*J\u0006\u0010F\u001a\u00020\u001fJ\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020H0\n2\u0006\u0010I\u001a\u00020JH\u0086@\u00a2\u0006\u0002\u0010KJ\u0006\u0010L\u001a\u00020$J\u001c\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\n2\u0006\u0010I\u001a\u00020OH\u0086@\u00a2\u0006\u0002\u0010PJ$\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010R\u001a\u00020\r2\u0006\u0010S\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010T\u001a\u00020$2\u0006\u0010U\u001a\u00020V2\b\u0010W\u001a\u0004\u0018\u00010AJ\u000e\u0010X\u001a\u00020$2\u0006\u0010Y\u001a\u00020ZJ(\u0010[\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00010\\0\n2\u0006\u0010%\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010&J,\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010%\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010^Jr\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00150\n2\u0006\u0010%\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0086@\u00a2\u0006\u0002\u0010`J$\u0010a\u001a\b\u0012\u0004\u0012\u0002070\n2\u0006\u0010%\u001a\u00020\u00192\u0006\u0010b\u001a\u00020\rH\u0086@\u00a2\u0006\u0002\u0010cJ(\u0010d\u001a\b\u0012\u0004\u0012\u00020A0\n2\u0012\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\\H\u0086@\u00a2\u0006\u0002\u0010fJ\u001c\u0010g\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010h\u001a\u00020!H\u0086@\u00a2\u0006\u0002\u0010iR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006j"}, d2 = {"Lcom/menuapp/owner/data/repository/AppRepository;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "api", "Lcom/menuapp/owner/data/api/ApiService;", "prefs", "Landroid/content/SharedPreferences;", "changePassword", "Lretrofit2/Response;", "Lcom/menuapp/owner/data/models/MessageResponse;", "oldPw", "", "newPw", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCategory", "Lcom/menuapp/owner/data/models/MenuCategory;", "name", "icon", "createMenuItem", "Lcom/menuapp/owner/data/models/MenuItem;", "description", "price", "categoryId", "", "imageUrl", "prepTime", "spiceLevel", "tags", "isAvailable", "", "imageFile", "Ljava/io/File;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCategory", "", "id", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMenuItem", "forgotPassword", "email", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateQR", "Lcom/menuapp/owner/data/models/QRResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAuthHeader", "getCategories", "", "getDashboardStats", "Lcom/menuapp/owner/data/models/DashboardStats;", "getMenuItem", "getMenuItems", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrder", "Lcom/menuapp/owner/data/models/Order;", "getOrderHistory", "getOrders", "getOwnerName", "getPeakHours", "Lcom/menuapp/owner/data/models/PeakHoursResponse;", "getPopularDishes", "Lcom/menuapp/owner/data/models/PopularResponse;", "getQrToken", "getRestaurant", "Lcom/menuapp/owner/data/models/RestaurantData;", "getRestaurantName", "getSalesAnalytics", "Lcom/menuapp/owner/data/models/SalesResponse;", "period", "isLoggedIn", "login", "Lcom/menuapp/owner/data/models/AuthResponse;", "request", "Lcom/menuapp/owner/data/models/LoginRequest;", "(Lcom/menuapp/owner/data/models/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "register", "Lcom/menuapp/owner/data/models/RegisterResponse;", "Lcom/menuapp/owner/data/models/RegisterRequest;", "(Lcom/menuapp/owner/data/models/RegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetPassword", "token", "newPassword", "saveOwnerInfo", "owner", "Lcom/menuapp/owner/data/models/OwnerData;", "restaurant", "saveTokens", "tokens", "Lcom/menuapp/owner/data/models/Tokens;", "toggleMenuItem", "", "updateCategory", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMenuItem", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOrderStatus", "status", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRestaurant", "fields", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadLogo", "file", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class AppRepository {
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final com.menuapp.owner.data.api.ApiService api = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.SharedPreferences prefs = null;
    
    public AppRepository(@org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getAuthHeader() {
        return null;
    }
    
    public final void saveTokens(@org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.Tokens tokens) {
    }
    
    public final void saveOwnerInfo(@org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.OwnerData owner, @org.jetbrains.annotations.Nullable()
    com.menuapp.owner.data.models.RestaurantData restaurant) {
    }
    
    public final boolean isLoggedIn() {
        return false;
    }
    
    public final void logout() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getOwnerName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getRestaurantName() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getQrToken() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object register(@org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.RegisterRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.RegisterResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object login(@org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.LoginRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.AuthResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object forgotPassword(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MessageResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object resetPassword(@org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    java.lang.String newPassword, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MessageResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object changePassword(@org.jetbrains.annotations.NotNull()
    java.lang.String oldPw, @org.jetbrains.annotations.NotNull()
    java.lang.String newPw, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MessageResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getRestaurant(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.RestaurantData>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateRestaurant(@org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> fields, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.RestaurantData>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object uploadLogo(@org.jetbrains.annotations.NotNull()
    java.io.File file, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MessageResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getCategories(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.menuapp.owner.data.models.MenuCategory>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object createCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String icon, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MenuCategory>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateCategory(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String icon, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MenuCategory>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteCategory(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMenuItems(@org.jetbrains.annotations.Nullable()
    java.lang.Integer categoryId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.menuapp.owner.data.models.MenuItem>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object createMenuItem(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String description, @org.jetbrains.annotations.NotNull()
    java.lang.String price, @org.jetbrains.annotations.Nullable()
    java.lang.Integer categoryId, @org.jetbrains.annotations.NotNull()
    java.lang.String imageUrl, @org.jetbrains.annotations.NotNull()
    java.lang.String prepTime, @org.jetbrains.annotations.NotNull()
    java.lang.String spiceLevel, @org.jetbrains.annotations.NotNull()
    java.lang.String tags, boolean isAvailable, @org.jetbrains.annotations.Nullable()
    java.io.File imageFile, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MenuItem>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getMenuItem(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MenuItem>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteMenuItem(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object toggleMenuItem(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.Map<java.lang.String, java.lang.Object>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateMenuItem(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    java.lang.String description, @org.jetbrains.annotations.NotNull()
    java.lang.String price, @org.jetbrains.annotations.Nullable()
    java.lang.Integer categoryId, @org.jetbrains.annotations.NotNull()
    java.lang.String imageUrl, @org.jetbrains.annotations.NotNull()
    java.lang.String prepTime, @org.jetbrains.annotations.NotNull()
    java.lang.String spiceLevel, @org.jetbrains.annotations.NotNull()
    java.lang.String tags, boolean isAvailable, @org.jetbrains.annotations.Nullable()
    java.io.File imageFile, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MenuItem>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getOrders(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.menuapp.owner.data.models.Order>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getOrderHistory(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.menuapp.owner.data.models.Order>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getOrder(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.Order>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateOrderStatus(int id, @org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.Order>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getDashboardStats(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.DashboardStats>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getSalesAnalytics(@org.jetbrains.annotations.NotNull()
    java.lang.String period, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.SalesResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getPopularDishes(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.PopularResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getPeakHours(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.PeakHoursResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object generateQR(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.QRResponse>> $completion) {
        return null;
    }
}