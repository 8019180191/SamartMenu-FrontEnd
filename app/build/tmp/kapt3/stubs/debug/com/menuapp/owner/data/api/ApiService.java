package com.menuapp.owner.data.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u00b0\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010\rJE\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0019\b\u0001\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\t\u0012\u00070\u0012\u00a2\u0006\u0002\b\u00130\u00112\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u00a7@\u00a2\u0006\u0002\u0010\u0016J(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u001aH\u00a7@\u00a2\u0006\u0002\u0010\u001bJ(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u001aH\u00a7@\u00a2\u0006\u0002\u0010\u001bJ*\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0001\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\"J$\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0$0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\"J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\"J(\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u001aH\u00a7@\u00a2\u0006\u0002\u0010\u001bJ0\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0$0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u001aH\u00a7@\u00a2\u0006\u0002\u0010*J(\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u001aH\u00a7@\u00a2\u0006\u0002\u0010\u001bJ$\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0$0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\"J$\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0$0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\"J\u001e\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\"J\u001e\u00101\u001a\b\u0012\u0004\u0012\u0002020\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\"J\u001e\u00103\u001a\b\u0012\u0004\u0012\u0002040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\"J(\u00105\u001a\b\u0012\u0004\u0012\u0002060\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u00107\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u00108J\u001e\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u00032\b\b\u0001\u0010\u0007\u001a\u00020;H\u00a7@\u00a2\u0006\u0002\u0010<J\u001e\u0010=\u001a\b\u0012\u0004\u0012\u00020>0\u00032\b\b\u0001\u0010\u0007\u001a\u00020?H\u00a7@\u00a2\u0006\u0002\u0010@J*\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0014\b\u0001\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0011H\u00a7@\u00a2\u0006\u0002\u0010\u001fJ4\u0010B\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u00110\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u001aH\u00a7@\u00a2\u0006\u0002\u0010\u001bJ2\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u001a2\b\b\u0001\u0010\u0007\u001a\u00020\fH\u00a7@\u00a2\u0006\u0002\u0010DJO\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u001a2\u0019\b\u0001\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\t\u0012\u00070\u0012\u00a2\u0006\u0002\b\u00130\u00112\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u00a7@\u00a2\u0006\u0002\u0010FJ2\u0010G\u001a\b\u0012\u0004\u0012\u00020,0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0019\u001a\u00020\u001a2\b\b\u0001\u0010\u0007\u001a\u00020HH\u00a7@\u00a2\u0006\u0002\u0010IJ4\u0010J\u001a\b\u0012\u0004\u0012\u0002040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\u0014\b\u0001\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0011H\u00a7@\u00a2\u0006\u0002\u0010KJ(\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010M\u001a\u00020\u0015H\u00a7@\u00a2\u0006\u0002\u0010N\u00a8\u0006O"}, d2 = {"Lcom/menuapp/owner/data/api/ApiService;", "", "changePassword", "Lretrofit2/Response;", "Lcom/menuapp/owner/data/models/MessageResponse;", "token", "", "request", "Lcom/menuapp/owner/data/models/ChangePasswordRequest;", "(Ljava/lang/String;Lcom/menuapp/owner/data/models/ChangePasswordRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createCategory", "Lcom/menuapp/owner/data/models/MenuCategory;", "Lcom/menuapp/owner/data/models/CreateCategoryRequest;", "(Ljava/lang/String;Lcom/menuapp/owner/data/models/CreateCategoryRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createMenuItem", "Lcom/menuapp/owner/data/models/MenuItem;", "fields", "", "Lokhttp3/RequestBody;", "Lkotlin/jvm/JvmSuppressWildcards;", "image", "Lokhttp3/MultipartBody$Part;", "(Ljava/lang/String;Ljava/util/Map;Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCategory", "", "id", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMenuItem", "forgotPassword", "body", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateQR", "Lcom/menuapp/owner/data/models/QRResponse;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCategories", "", "getDashboardStats", "Lcom/menuapp/owner/data/models/DashboardStats;", "getMenuItem", "getMenuItems", "categoryId", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrder", "Lcom/menuapp/owner/data/models/Order;", "getOrderHistory", "getOrders", "getPeakHours", "Lcom/menuapp/owner/data/models/PeakHoursResponse;", "getPopularDishes", "Lcom/menuapp/owner/data/models/PopularResponse;", "getRestaurant", "Lcom/menuapp/owner/data/models/RestaurantData;", "getSalesAnalytics", "Lcom/menuapp/owner/data/models/SalesResponse;", "period", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/menuapp/owner/data/models/AuthResponse;", "Lcom/menuapp/owner/data/models/LoginRequest;", "(Lcom/menuapp/owner/data/models/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", "Lcom/menuapp/owner/data/models/RegisterResponse;", "Lcom/menuapp/owner/data/models/RegisterRequest;", "(Lcom/menuapp/owner/data/models/RegisterRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetPassword", "toggleMenuItem", "updateCategory", "(Ljava/lang/String;ILcom/menuapp/owner/data/models/CreateCategoryRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMenuItem", "(Ljava/lang/String;ILjava/util/Map;Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOrderStatus", "Lcom/menuapp/owner/data/models/UpdateStatusRequest;", "(Ljava/lang/String;ILcom/menuapp/owner/data/models/UpdateStatusRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRestaurant", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadLogo", "logo", "(Ljava/lang/String;Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface ApiService {
    
    @retrofit2.http.POST(value = "api/auth/register/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object register(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.RegisterRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.RegisterResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/auth/login/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object login(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.LoginRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.AuthResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/auth/forgot-password/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object forgotPassword(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MessageResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/auth/reset-password/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object resetPassword(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MessageResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/auth/change-password/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object changePassword(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.ChangePasswordRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MessageResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/restaurant/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getRestaurant(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.RestaurantData>> $completion);
    
    @retrofit2.http.PUT(value = "api/restaurant/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateRestaurant(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, java.lang.String> body, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.RestaurantData>> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "api/restaurant/logo/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object uploadLogo(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part logo, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MessageResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/categories/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getCategories(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.menuapp.owner.data.models.MenuCategory>>> $completion);
    
    @retrofit2.http.POST(value = "api/categories/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createCategory(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.CreateCategoryRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MenuCategory>> $completion);
    
    @retrofit2.http.PUT(value = "api/categories/{id}/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateCategory(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "id")
    int id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.CreateCategoryRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MenuCategory>> $completion);
    
    @retrofit2.http.DELETE(value = "api/categories/{id}/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteCategory(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion);
    
    @retrofit2.http.GET(value = "api/menu-items/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMenuItems(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Query(value = "category")
    @org.jetbrains.annotations.Nullable()
    java.lang.Integer categoryId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.menuapp.owner.data.models.MenuItem>>> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "api/menu-items/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createMenuItem(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.PartMap()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, okhttp3.RequestBody> fields, @retrofit2.http.Part()
    @org.jetbrains.annotations.Nullable()
    okhttp3.MultipartBody.Part image, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MenuItem>> $completion);
    
    @retrofit2.http.GET(value = "api/menu-items/{id}/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getMenuItem(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MenuItem>> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.PUT(value = "api/menu-items/{id}/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateMenuItem(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "id")
    int id, @retrofit2.http.PartMap()
    @org.jetbrains.annotations.NotNull()
    java.util.Map<java.lang.String, okhttp3.RequestBody> fields, @retrofit2.http.Part()
    @org.jetbrains.annotations.Nullable()
    okhttp3.MultipartBody.Part image, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.MenuItem>> $completion);
    
    @retrofit2.http.DELETE(value = "api/menu-items/{id}/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteMenuItem(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<kotlin.Unit>> $completion);
    
    @retrofit2.http.PATCH(value = "api/menu-items/{id}/toggle/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object toggleMenuItem(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.Map<java.lang.String, java.lang.Object>>> $completion);
    
    @retrofit2.http.GET(value = "api/orders/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOrders(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.menuapp.owner.data.models.Order>>> $completion);
    
    @retrofit2.http.GET(value = "api/orders/history/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOrderHistory(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<java.util.List<com.menuapp.owner.data.models.Order>>> $completion);
    
    @retrofit2.http.GET(value = "api/orders/{id}/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getOrder(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "id")
    int id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.Order>> $completion);
    
    @retrofit2.http.PATCH(value = "api/orders/{id}/status/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object updateOrderStatus(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Path(value = "id")
    int id, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.menuapp.owner.data.models.UpdateStatusRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.Order>> $completion);
    
    @retrofit2.http.GET(value = "api/analytics/dashboard/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getDashboardStats(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.DashboardStats>> $completion);
    
    @retrofit2.http.GET(value = "api/analytics/sales/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getSalesAnalytics(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @retrofit2.http.Query(value = "period")
    @org.jetbrains.annotations.NotNull()
    java.lang.String period, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.SalesResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/analytics/popular/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPopularDishes(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.PopularResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/analytics/peak-hours/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPeakHours(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.PeakHoursResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/qr/generate/")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object generateQR(@retrofit2.http.Header(value = "Authorization")
    @org.jetbrains.annotations.NotNull()
    java.lang.String token, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.menuapp.owner.data.models.QRResponse>> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}