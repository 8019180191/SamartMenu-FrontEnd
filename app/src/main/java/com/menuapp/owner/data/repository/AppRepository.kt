package com.menuapp.owner.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.menuapp.owner.data.api.ApiClient
import com.menuapp.owner.data.api.ApiService
import com.menuapp.owner.data.models.*
import com.menuapp.owner.utils.Constants
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.Response
import java.io.File

class AppRepository(private val context: Context) {

    private val api: ApiService = ApiClient.retrofit
    private val prefs: SharedPreferences = context.getSharedPreferences(Constants.PREFS_NAME, Context.MODE_PRIVATE)

    // ─── TOKEN HELPERS ────────────────────────
    fun getAuthHeader(): String = "Bearer ${prefs.getString(Constants.TOKEN_KEY, "") ?: ""}"

    fun saveTokens(tokens: Tokens) {
        prefs.edit()
            .putString(Constants.TOKEN_KEY, tokens.access)
            .putString(Constants.REFRESH_TOKEN_KEY, tokens.refresh)
            .apply()
    }

    fun saveOwnerInfo(owner: OwnerData, restaurant: RestaurantData?) {
        prefs.edit()
            .putString(Constants.OWNER_NAME_KEY, owner.name)
            .putString(Constants.OWNER_EMAIL_KEY, owner.email)
            .also { ed ->
                restaurant?.let {
                    ed.putString(Constants.RESTAURANT_NAME_KEY, it.name)
                    ed.putString(Constants.QR_TOKEN_KEY, it.qrToken)
                    ed.putInt(Constants.RESTAURANT_ID_KEY, it.id)
                }
            }
            .apply()
    }

    fun isLoggedIn(): Boolean = !prefs.getString(Constants.TOKEN_KEY, "").isNullOrEmpty()

    fun logout() {
        prefs.edit().clear().apply()
    }

    fun getOwnerName(): String = prefs.getString(Constants.OWNER_NAME_KEY, "") ?: ""
    fun getRestaurantName(): String = prefs.getString(Constants.RESTAURANT_NAME_KEY, "") ?: ""
    fun getQrToken(): String = prefs.getString(Constants.QR_TOKEN_KEY, "") ?: ""

    // ─── AUTH ─────────────────────────────────
    suspend fun register(request: RegisterRequest): Response<RegisterResponse> = api.register(request)
    suspend fun login(request: LoginRequest): Response<AuthResponse> = api.login(request)
    suspend fun forgotPassword(email: String): Response<MessageResponse> = api.forgotPassword(mapOf("email" to email))

    suspend fun verifyOTP(email: String, otp: String): Response<MessageResponse> =
        api.verifyOTP(mapOf("email" to email, "otp" to otp))

    suspend fun resetPassword(email: String, otp: String, newPw: String): Response<MessageResponse> =
        api.resetPassword(mapOf("email" to email, "otp" to otp, "new_password" to newPw))
    suspend fun changePassword(oldPw: String, newPw: String): Response<MessageResponse> =
        api.changePassword(getAuthHeader(), ChangePasswordRequest(oldPw, newPw))

    // ─── RESTAURANT ───────────────────────────
    suspend fun getRestaurant(): Response<RestaurantData> = api.getRestaurant(getAuthHeader())
    suspend fun updateRestaurant(fields: Map<String, String>): Response<RestaurantData> =
        api.updateRestaurant(getAuthHeader(), fields)

    suspend fun uploadLogo(file: File): Response<MessageResponse> {
        val reqFile = file.asRequestBody("image/*".toMediaType())
        val part = MultipartBody.Part.createFormData("logo", file.name, reqFile)
        return api.uploadLogo(getAuthHeader(), part)
    }

    // ─── CATEGORIES ───────────────────────────
    suspend fun getCategories(): Response<List<MenuCategory>> = api.getCategories(getAuthHeader())
    suspend fun createCategory(name: String, icon: String): Response<MenuCategory> =
        api.createCategory(getAuthHeader(), CreateCategoryRequest(name, icon))
    suspend fun updateCategory(id: Int, name: String, icon: String): Response<MenuCategory> =
        api.updateCategory(getAuthHeader(), id, CreateCategoryRequest(name, icon))
    suspend fun deleteCategory(id: Int): Response<Unit> = api.deleteCategory(getAuthHeader(), id)

    // ─── MENU ITEMS ───────────────────────────
    suspend fun getMenuItems(categoryId: Int? = null): Response<List<MenuItem>> = api.getMenuItems(getAuthHeader(), categoryId)

    suspend fun createMenuItem(
        name: String, description: String, price: String, categoryId: Int?,
        imageUrl: String, prepTime: String, spiceLevel: String, state: String, tags: String, isAvailable: Boolean,
        imageFile: File? = null
    ): Response<MenuItem> {
        val fields = mutableMapOf<String, RequestBody>()
        fun str(v: String) = v.toRequestBody("text/plain".toMediaType())
        fields["name"] = str(name)
        fields["description"] = str(description)
        fields["price"] = str(price)
        fields["image_url"] = str(imageUrl)
        fields["prep_time"] = str(prepTime)
        fields["spice_level"] = str(spiceLevel)
        fields["state"] = str(state)
        fields["tags"] = str(tags)
        fields["is_available"] = str(if (isAvailable) "true" else "false")
        categoryId?.let { fields["category"] = str(it.toString()) }

        val imagePart = imageFile?.let {
            val reqFile = it.asRequestBody("image/*".toMediaType())
            MultipartBody.Part.createFormData("image", it.name, reqFile)
        }
        return api.createMenuItem(getAuthHeader(), fields, imagePart)
    }

    suspend fun getMenuItem(id: Int): Response<MenuItem> = api.getMenuItem(getAuthHeader(), id)
    suspend fun deleteMenuItem(id: Int): Response<Unit> = api.deleteMenuItem(getAuthHeader(), id)
    suspend fun toggleMenuItem(id: Int): Response<Map<String, Any>> = api.toggleMenuItem(getAuthHeader(), id)

    suspend fun updateMenuItem(
        id: Int, name: String, description: String, price: String, categoryId: Int?,
        imageUrl: String, prepTime: String, spiceLevel: String, state: String, tags: String, isAvailable: Boolean,
        imageFile: File? = null
    ): Response<MenuItem> {
        val fields = mutableMapOf<String, RequestBody>()
        fun str(v: String) = v.toRequestBody("text/plain".toMediaType())
        fields["name"] = str(name)
        fields["description"] = str(description)
        fields["price"] = str(price)
        fields["image_url"] = str(imageUrl)
        fields["prep_time"] = str(prepTime)
        fields["spice_level"] = str(spiceLevel)
        fields["state"] = str(state)
        fields["tags"] = str(tags)
        fields["is_available"] = str(if (isAvailable) "true" else "false")
        categoryId?.let { fields["category"] = str(it.toString()) }

        val imagePart = imageFile?.let {
            val reqFile = it.asRequestBody("image/*".toMediaType())
            MultipartBody.Part.createFormData("image", it.name, reqFile)
        }
        return api.updateMenuItem(getAuthHeader(), id, fields, imagePart)
    }

    // ─── ORDERS ───────────────────────────────
    suspend fun getOrders(): Response<List<Order>> = api.getOrders(getAuthHeader())
    suspend fun getOrderHistory(): Response<List<Order>> = api.getOrderHistory(getAuthHeader())
    suspend fun getOrder(id: Int): Response<Order> = api.getOrder(getAuthHeader(), id)
    suspend fun updateOrderStatus(id: Int, status: String): Response<Order> =
        api.updateOrderStatus(getAuthHeader(), id, UpdateStatusRequest(status))

    // ─── ANALYTICS ────────────────────────────
    suspend fun getDashboardStats(): Response<DashboardStats> = api.getDashboardStats(getAuthHeader())
    suspend fun getSalesAnalytics(period: String = "week"): Response<SalesResponse> = api.getSalesAnalytics(getAuthHeader(), period)
    suspend fun getPopularDishes(): Response<PopularResponse> = api.getPopularDishes(getAuthHeader())
    suspend fun getPeakHours(): Response<PeakHoursResponse> = api.getPeakHours(getAuthHeader())

    suspend fun getAIInsights(): Response<AIInsightsResponse> = api.getAIInsights(getAuthHeader())

    suspend fun updateItemPrice(id: Int, price: Double): Response<Map<String, Any>> =
        api.updateItemPrice(getAuthHeader(), id, mapOf("price" to price))

    suspend fun createCombo(itemA: Int, itemB: Int, price: Double, name: String? = null): Response<Map<String, Any>> {
        val body = mutableMapOf<String, Any>(
            "item_a_id" to itemA,
            "item_b_id" to itemB,
            "combo_price" to price
        )
        name?.let { body["name"] = it }
        return api.createCombo(getAuthHeader(), body)
    }

    suspend fun applyPromotion(id: Int, discountPrice: Double, days: Int): Response<Map<String, Any>> =
        api.applyPromotion(getAuthHeader(), id, mapOf("discount_price" to discountPrice, "days" to days))

    // ─── QR CODE ──────────────────────────────
    suspend fun generateQR(): Response<QRResponse> = api.generateQR(getAuthHeader())

    // ─── NOTIFICATIONS ───────────────────────
    suspend fun getNotifications(): Response<List<OwnerNotification>> = api.getNotifications(getAuthHeader())
    suspend fun markAllRead(): Response<MessageResponse> =
        api.notificationAction(getAuthHeader(), mapOf("action" to "mark_all_read"))
    suspend fun clearAllNotifications(): Response<MessageResponse> =
        api.notificationAction(getAuthHeader(), mapOf("action" to "clear_all"))
    suspend fun deleteNotification(id: Int): Response<Unit> =
        api.deleteNotification(getAuthHeader(), id)

    suspend fun getNotificationSettings(): Response<NotificationSetting> = 
        api.getNotificationSettings(getAuthHeader())

    suspend fun updateNotificationSettings(settings: Map<String, Boolean>): Response<Unit> = 
        api.updateNotificationSettings(getAuthHeader(), settings)
}
