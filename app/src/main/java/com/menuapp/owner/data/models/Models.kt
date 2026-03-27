package com.menuapp.owner.data.models

import com.google.gson.annotations.SerializedName

// Auth
data class RegisterRequest(
    val name: String,
    val email: String,
    val phone: String,
    val password: String,
    @SerializedName("restaurant_name") val restaurantName: String,
    @SerializedName("restaurant_type") val restaurantType: String,
    val address: String,
    @SerializedName("table_count") val tableCount: Int = 10
)

data class LoginRequest(val email: String, val password: String)

data class AuthResponse(
    val tokens: Tokens,
    val owner: OwnerData,
    val restaurant: RestaurantData?
)

data class RegisterResponse(
    val message: String,
    val tokens: Tokens,
    val owner: OwnerData,
    @SerializedName("restaurant_id") val restaurantId: Int,
    @SerializedName("qr_token") val qrToken: String
)

data class Tokens(val access: String, val refresh: String)

data class OwnerData(val id: Int, val name: String, val email: String, val phone: String)

// Restaurant
data class RestaurantData(
    val id: Int,
    val name: String,
    @SerializedName("restaurant_type") val restaurantType: String = "",
    val address: String = "",
    val phone: String = "",
    val description: String = "",
    @SerializedName("logo_url") val logoUrl: String? = null,
    @SerializedName("qr_token") val qrToken: String = "",
    @SerializedName("table_count") val tableCount: Int = 10,
    @SerializedName("is_open") val isOpen: Boolean = true,
    @SerializedName("owner_name") val ownerName: String = "",
    @SerializedName("owner_email") val ownerEmail: String = "",
    @SerializedName("owner_phone") val ownerPhone: String = ""
)

// Menu Category
data class MenuCategory(
    val id: Int,
    val name: String,
    val icon: String = "🍽️",
    @SerializedName("sort_order") val sortOrder: Int = 0,
    @SerializedName("item_count") val itemCount: Int = 0
)

data class CreateCategoryRequest(val name: String, val icon: String, @SerializedName("sort_order") val sortOrder: Int = 0)

// Menu Item
data class MenuItem(
    val id: Int,
    val category: Int?,
    @SerializedName("category_name") val categoryName: String = "",
    val name: String,
    val description: String = "",
    val price: Double,
    @SerializedName("image_url") val imageUrl: String = "",
    @SerializedName("display_image") val displayImage: String = "",
    @SerializedName("is_available") val isAvailable: Boolean = true,
    @SerializedName("prep_time") val prepTime: String = "15 mins",
    @SerializedName("spice_level") val spiceLevel: String = "Medium",
    val state: String = "Solids",
    val tags: List<String> = emptyList(),
    @SerializedName("is_popular") val isPopular: Boolean = false,
    @SerializedName("discount_price") val discountPrice: Double? = null,
    @SerializedName("discount_until") val discountUntil: String? = null
)

// Order
data class Order(
    val id: Int,
    @SerializedName("table_number") val tableNumber: String = "",
    @SerializedName("qr_type") val qrType: String = "Table",
    @SerializedName("customer_name") val customerName: String = "",
    @SerializedName("customer_notes") val customerNotes: String = "",
    val subtotal: Double = 0.0,
    val tax: Double = 0.0,
    val total: Double = 0.0,
    @SerializedName("payment_method") val paymentMethod: String = "Counter",
    val status: String = "Received",
    @SerializedName("placed_at") val placedAt: String = "",
    @SerializedName("updated_at") val updatedAt: String = "",
    val items: List<OrderItem> = emptyList()
)

data class OrderItem(
    val id: Int,
    @SerializedName("menu_item") val menuItemId: Int?,
    val name: String,
    val price: Double,
    val quantity: Int,
    val notes: String = "",
    val subtotal: Double = 0.0
)

data class UpdateStatusRequest(val status: String)

// Analytics
data class DashboardStats(
    @SerializedName("total_orders_today") val totalOrdersToday: Int,
    @SerializedName("revenue_today") val revenueToday: Double,
    @SerializedName("active_orders") val activeOrders: Int,
    @SerializedName("trending_dish") val trendingDish: String,
    @SerializedName("hourly_data") val hourlyData: List<HourlyData>
)

data class HourlyData(val hour: String, val orders: Int)

data class SalesData(val date: String, val revenue: Double, val orders: Int)
data class SalesResponse(val data: List<SalesData>, val period: String)

data class PopularDish(val name: String, @SerializedName("total_orders") val totalOrders: Int, @SerializedName("total_revenue") val totalRevenue: Double?)
data class PopularResponse(val dishes: List<PopularDish>)

data class PeakHourData(val hour: String, val orders: Int)
data class PeakHoursResponse(@SerializedName("hourly_data") val hourlyData: List<PeakHourData>)

// QR Code
data class QRResponse(
    @SerializedName("menu_url") val menuUrl: String,
    @SerializedName("qr_token") val qrToken: String,
    @SerializedName("qr_image_base64") val qrImageBase64: String
)

// Change password
data class ChangePasswordRequest(
    @SerializedName("old_password") val oldPassword: String,
    @SerializedName("new_password") val newPassword: String
)

// Generic message response
data class MessageResponse(val message: String?, val error: String?)

// AI Insights
data class AIInsight(
    val type: String,
    val title: String,
    val impact: String,
    val description: String,
    val aiSuggestion: String,
    val actionLabel: String,
    val data: Map<String, Any?>? = null
)

data class AIInsightsResponse(val insights: List<AIInsight>)

// Notifications
data class OwnerNotification(
    val id: Int,
    @SerializedName("notification_type") val notificationType: String = "",
    val icon: String = "🔔",
    val title: String = "",
    val body: String = "",
    @SerializedName("is_read") val isRead: Boolean = false,
    @SerializedName("created_at") val createdAt: String = ""
)

data class NotificationSetting(
    @SerializedName("new_order_alerts") val newOrderAlerts: Boolean,
    @SerializedName("order_status_updates") val orderStatusUpdates: Boolean,
    @SerializedName("daily_sales_summary") val dailySalesSummary: Boolean,
    @SerializedName("ai_suggestions") val aiSuggestions: Boolean
)
