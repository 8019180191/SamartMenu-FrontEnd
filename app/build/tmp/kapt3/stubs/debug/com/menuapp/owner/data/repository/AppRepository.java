package com.menuapp.owner.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u00e0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J8\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u0012J$\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0017J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J$\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\n2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0017JD\u0010\u001e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b0\n2\u0006\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u00102\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\fH\u0086@\u00a2\u0006\u0002\u0010\"Jr\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\n2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/H\u0086@\u00a2\u0006\u0002\u00100J\u001c\u00101\u001a\b\u0012\u0004\u0012\u0002020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u00103J\u001c\u00104\u001a\b\u0012\u0004\u0012\u0002020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u00103J\u001c\u00105\u001a\b\u0012\u0004\u0012\u0002020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u00103J\u001c\u00106\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\u0006\u00107\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u00108J\u0014\u00109\u001a\b\u0012\u0004\u0012\u00020:0\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0006\u0010=\u001a\u00020\fJ\u001a\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0?0\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u001c\u0010B\u001a\b\u0012\u0004\u0012\u00020$0\n2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u00103J&\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0?0\n2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u000eH\u0086@\u00a2\u0006\u0002\u0010DJ\u0014\u0010E\u001a\b\u0012\u0004\u0012\u00020F0\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u001a\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0?0\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u001c\u0010I\u001a\b\u0012\u0004\u0012\u00020J0\n2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u00103J\u001a\u0010K\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0?0\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u001a\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020J0?0\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0006\u0010M\u001a\u00020\fJ\u0014\u0010N\u001a\b\u0012\u0004\u0012\u00020O0\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0014\u0010P\u001a\b\u0012\u0004\u0012\u00020Q0\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0006\u0010R\u001a\u00020\fJ\u0014\u0010S\u001a\b\u0012\u0004\u0012\u00020T0\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u0006\u0010U\u001a\u00020\fJ\u001e\u0010V\u001a\b\u0012\u0004\u0012\u00020W0\n2\b\b\u0002\u0010X\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u00108J\u0006\u0010Y\u001a\u00020-J\u001c\u0010Z\u001a\b\u0012\u0004\u0012\u00020[0\n2\u0006\u0010\\\u001a\u00020]H\u0086@\u00a2\u0006\u0002\u0010^J\u0006\u0010_\u001a\u000202J\u0014\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00140\nH\u0086@\u00a2\u0006\u0002\u0010\u0019J\u001c\u0010a\u001a\b\u0012\u0004\u0012\u00020b0\n2\u0006\u0010\\\u001a\u00020cH\u0086@\u00a2\u0006\u0002\u0010dJ,\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\u0006\u00107\u001a\u00020\f2\u0006\u0010f\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010gJ\u0018\u0010h\u001a\u0002022\u0006\u0010i\u001a\u00020j2\b\u0010k\u001a\u0004\u0018\u00010TJ\u000e\u0010l\u001a\u0002022\u0006\u0010m\u001a\u00020nJ(\u0010o\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b0\n2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u00103J,\u0010p\u001a\b\u0012\u0004\u0012\u00020\u001b0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010qJ0\u0010r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u000b0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010sJz\u0010t\u001a\b\u0012\u0004\u0012\u00020$0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010%\u001a\u00020\f2\u0006\u0010!\u001a\u00020\f2\b\u0010&\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\f2\u0006\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/H\u0086@\u00a2\u0006\u0002\u0010uJ(\u0010v\u001a\b\u0012\u0004\u0012\u0002020\n2\u0012\u0010w\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020-0\u000bH\u0086@\u00a2\u0006\u0002\u0010xJ$\u0010y\u001a\b\u0012\u0004\u0012\u00020J0\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010z\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010{J(\u0010|\u001a\b\u0012\u0004\u0012\u00020T0\n2\u0012\u0010}\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000bH\u0086@\u00a2\u0006\u0002\u0010xJ\u001d\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\u0006\u0010\u007f\u001a\u00020/H\u0086@\u00a2\u0006\u0003\u0010\u0080\u0001J%\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\u0006\u00107\u001a\u00020\f2\u0006\u0010f\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0082\u0001"}, d2 = {"Lcom/menuapp/owner/data/repository/AppRepository;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "api", "Lcom/menuapp/owner/data/api/ApiService;", "prefs", "Landroid/content/SharedPreferences;", "applyPromotion", "Lretrofit2/Response;", "", "", "id", "", "discountPrice", "", "days", "(IDILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "changePassword", "Lcom/menuapp/owner/data/models/MessageResponse;", "oldPw", "newPw", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearAllNotifications", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCategory", "Lcom/menuapp/owner/data/models/MenuCategory;", "name", "icon", "createCombo", "itemA", "itemB", "price", "(IIDLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createMenuItem", "Lcom/menuapp/owner/data/models/MenuItem;", "description", "categoryId", "imageUrl", "prepTime", "spiceLevel", "state", "tags", "isAvailable", "", "imageFile", "Ljava/io/File;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCategory", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMenuItem", "deleteNotification", "forgotPassword", "email", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateQR", "Lcom/menuapp/owner/data/models/QRResponse;", "getAIInsights", "Lcom/menuapp/owner/data/models/AIInsightsResponse;", "getAuthHeader", "getCategories", "", "getDashboardStats", "Lcom/menuapp/owner/data/models/DashboardStats;", "getMenuItem", "getMenuItems", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNotificationSettings", "Lcom/menuapp/owner/data/models/NotificationSetting;", "getNotifications", "Lcom/menuapp/owner/data/models/OwnerNotification;", "getOrder", "Lcom/menuapp/owner/data/models/Order;", "getOrderHistory", "getOrders", "getOwnerName", "getPeakHours", "Lcom/menuapp/owner/data/models/PeakHoursResponse;", "getPopularDishes", "Lcom/menuapp/owner/data/models/PopularResponse;", "getQrToken", "getRestaurant", "Lcom/menuapp/owner/data/models/RestaurantData;", "getRestaurantName", "getSalesAnalytics", "Lcom/menuapp/owner/data/models/SalesResponse;", "period", "isLoggedIn", "login", "Lcom/menuapp/owner/data/models/AuthResponse;", "request", "Lcom/menuapp/owner/data/models/LoginRequest;", "(Lcom/menuapp/owner/data/models/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logout", "markAllRead", "register", "Lcom/menuapp/owner/data/models/RegisterResponse;", "Lcom/menuapp/owner/data/models/RegisterRequest;", "(Lcom/menuapp/owner/data/models/RegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetPassword", "otp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOwnerInfo", "owner", "Lcom/menuapp/owner/data/models/OwnerData;", "restaurant", "saveTokens", "tokens", "Lcom/menuapp/owner/data/models/Tokens;", "toggleMenuItem", "updateCategory", "(ILjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateItemPrice", "(IDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMenuItem", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateNotificationSettings", "settings", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOrderStatus", "status", "(ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRestaurant", "fields", "uploadLogo", "file", "(Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "verifyOTP", "app_debug"})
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
    public final java.lang.Object verifyOTP(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String otp, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MessageResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object resetPassword(@org.jetbrains.annotations.NotNull()
    java.lang.String email, @org.jetbrains.annotations.NotNull()
    java.lang.String otp, @org.jetbrains.annotations.NotNull()
    java.lang.String newPw, @org.jetbrains.annotations.NotNull()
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
    java.lang.String state, @org.jetbrains.annotations.NotNull()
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
    java.lang.String state, @org.jetbrains.annotations.NotNull()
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
    public final java.lang.Object getAIInsights(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.AIInsightsResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateItemPrice(int id, double price, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.Map<java.lang.String, java.lang.Object>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object createCombo(int itemA, int itemB, double price, @org.jetbrains.annotations.Nullable()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.Map<java.lang.String, java.lang.Object>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object applyPromotion(int id, double discountPrice, int days, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.Map<java.lang.String, java.lang.Object>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object generateQR(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.QRResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getNotifications(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.menuapp.owner.data.models.OwnerNotification>>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object markAllRead(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MessageResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object clearAllNotifications(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MessageResponse>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteNotification(int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getNotificationSettings(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.NotificationSetting>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateNotificationSettings(@org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.Boolean> settings, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion) {
        return null;
    }
}