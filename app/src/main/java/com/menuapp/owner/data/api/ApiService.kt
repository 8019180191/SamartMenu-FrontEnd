package com.menuapp.owner.data.api

import com.menuapp.owner.data.models.*
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    // ─── AUTH ───────────────────────────────
    @POST("api/auth/register/")
    suspend fun register(@Body request: RegisterRequest): Response<RegisterResponse>

    @POST("api/auth/login/")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>

    @POST("api/auth/forgot-password/")
    suspend fun forgotPassword(@Body body: Map<String, String>): Response<MessageResponse>

    @POST("api/auth/verify-otp/")
    suspend fun verifyOTP(@Body body: Map<String, String>): Response<MessageResponse>

    @POST("api/auth/reset-password/")
    suspend fun resetPassword(@Body body: Map<String, String>): Response<MessageResponse>

    @POST("api/auth/change-password/")
    suspend fun changePassword(
        @Header("Authorization") token: String,
        @Body request: ChangePasswordRequest
    ): Response<MessageResponse>

    // ─── RESTAURANT ─────────────────────────
    @GET("api/restaurant/")
    suspend fun getRestaurant(@Header("Authorization") token: String): Response<RestaurantData>

    @PUT("api/restaurant/")
    suspend fun updateRestaurant(
        @Header("Authorization") token: String,
        @Body body: Map<String, String>
    ): Response<RestaurantData>

    @Multipart
    @POST("api/restaurant/logo/")
    suspend fun uploadLogo(
        @Header("Authorization") token: String,
        @Part logo: MultipartBody.Part
    ): Response<MessageResponse>

    // ─── CATEGORIES ─────────────────────────
    @GET("api/categories/")
    suspend fun getCategories(@Header("Authorization") token: String): Response<List<MenuCategory>>

    @POST("api/categories/")
    suspend fun createCategory(
        @Header("Authorization") token: String,
        @Body request: CreateCategoryRequest
    ): Response<MenuCategory>

    @PUT("api/categories/{id}/")
    suspend fun updateCategory(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: CreateCategoryRequest
    ): Response<MenuCategory>

    @DELETE("api/categories/{id}/")
    suspend fun deleteCategory(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<Unit>

    // ─── MENU ITEMS ─────────────────────────
    @GET("api/menu-items/")
    suspend fun getMenuItems(
        @Header("Authorization") token: String,
        @Query("category") categoryId: Int? = null
    ): Response<List<MenuItem>>

    @Multipart
    @POST("api/menu-items/")
    suspend fun createMenuItem(
        @Header("Authorization") token: String,
        @PartMap fields: Map<String, @JvmSuppressWildcards RequestBody>,
        @Part image: MultipartBody.Part? = null
    ): Response<MenuItem>

    @GET("api/menu-items/{id}/")
    suspend fun getMenuItem(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<MenuItem>

    @Multipart
    @PUT("api/menu-items/{id}/")
    suspend fun updateMenuItem(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @PartMap fields: Map<String, @JvmSuppressWildcards RequestBody>,
        @Part image: MultipartBody.Part? = null
    ): Response<MenuItem>

    @DELETE("api/menu-items/{id}/")
    suspend fun deleteMenuItem(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<Unit>

    @PATCH("api/menu-items/{id}/toggle/")
    suspend fun toggleMenuItem(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<Map<String, Any>>

    // ─── ORDERS ─────────────────────────────
    @GET("api/orders/")
    suspend fun getOrders(@Header("Authorization") token: String): Response<List<Order>>

    @GET("api/orders/history/")
    suspend fun getOrderHistory(@Header("Authorization") token: String): Response<List<Order>>

    @GET("api/orders/{id}/")
    suspend fun getOrder(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<Order>

    @PATCH("api/orders/{id}/status/")
    suspend fun updateOrderStatus(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: UpdateStatusRequest
    ): Response<Order>

    // ─── ANALYTICS ──────────────────────────
    @GET("api/analytics/dashboard/")
    suspend fun getDashboardStats(@Header("Authorization") token: String): Response<DashboardStats>

    @GET("api/analytics/sales/")
    suspend fun getSalesAnalytics(
        @Header("Authorization") token: String,
        @Query("period") period: String = "week"
    ): Response<SalesResponse>

    @GET("api/analytics/popular/")
    suspend fun getPopularDishes(@Header("Authorization") token: String): Response<PopularResponse>

    @GET("api/analytics/peak-hours/")
    suspend fun getPeakHours(@Header("Authorization") token: String): Response<PeakHoursResponse>

    @GET("api/analytics/insights/")
    suspend fun getAIInsights(@Header("Authorization") token: String): Response<AIInsightsResponse>

    @POST("api/ai/update-price/{id}/")
    suspend fun updateItemPrice(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body body: Map<String, @JvmSuppressWildcards Any>
    ): Response<Map<String, Any>>

    @POST("api/ai/create-combo/")
    suspend fun createCombo(
        @Header("Authorization") token: String,
        @Body body: Map<String, @JvmSuppressWildcards Any>
    ): Response<Map<String, Any>>

    @POST("api/ai/apply-promotion/{id}/")
    suspend fun applyPromotion(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body body: Map<String, @JvmSuppressWildcards Any>
    ): Response<Map<String, Any>>

    // ─── QR CODE ────────────────────────────
    @GET("api/qr/generate/")
    suspend fun generateQR(@Header("Authorization") token: String): Response<QRResponse>

    // ─── NOTIFICATIONS ─────────────────────
    @GET("api/notifications/")
    suspend fun getNotifications(@Header("Authorization") token: String): Response<List<OwnerNotification>>

    @POST("api/notifications/")
    suspend fun notificationAction(
        @Header("Authorization") token: String,
        @Body body: Map<String, String>
    ): Response<MessageResponse>

    @DELETE("api/notifications/{id}/")
    suspend fun deleteNotification(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<Unit>

    @GET("api/notifications/settings/")
    suspend fun getNotificationSettings(@Header("Authorization") token: String): Response<NotificationSetting>

    @POST("api/notifications/settings/")
    suspend fun updateNotificationSettings(@Header("Authorization") token: String, @Body settings: Map<String, Boolean>): Response<Unit>
}
