package com.menuapp.owner.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.menuapp.owner.R
import com.menuapp.owner.data.repository.AppRepository
import com.menuapp.owner.data.models.PopularDish
import com.menuapp.owner.databinding.FragmentAiRecommendationsBinding
import com.menuapp.owner.databinding.FragmentChangePasswordBinding
import com.menuapp.owner.databinding.FragmentEditRestaurantBinding
import com.menuapp.owner.databinding.FragmentMenuItemDetailBinding
import com.menuapp.owner.databinding.FragmentNotificationSettingsBinding
import com.menuapp.owner.databinding.FragmentRestaurantProfileBinding
import com.menuapp.owner.databinding.FragmentSettingsBinding
import kotlinx.coroutines.launch


// ─────────────── RESTAURANT PROFILE ──────────────────
class RestaurantProfileFragment : Fragment() {
    private var _b: FragmentRestaurantProfileBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentRestaurantProfileBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.btnEdit.setOnClickListener { findNavController().navigate(R.id.action_profile_to_editRestaurant) }
        loadProfile()
    }

    private fun loadProfile() {
        lifecycleScope.launch {
            try {
                val resp = repo.getRestaurant()
                if (resp.isSuccessful && resp.body() != null) {
                    val r = resp.body()!!
                    b.tvRestaurantName.text = r.name
                    b.tvRestaurantType.text = r.restaurantType
                    b.tvAddress.text = r.address.ifEmpty { "—" }
                    b.tvOwnerName.text = r.ownerName.ifEmpty { "—" }
                    b.tvOwnerEmail.text = r.ownerEmail.ifEmpty { "—" }
                    b.tvOwnerPhone.text = r.ownerPhone.ifEmpty { "—" }
                    b.tvTableCount.text = "${r.tableCount} tables"
                    b.tvQrToken.text = if (r.qrToken.length > 20) r.qrToken.take(20) + "..." else r.qrToken
                    if (!r.logoUrl.isNullOrEmpty()) {
                        Glide.with(requireContext()).load(r.logoUrl).circleCrop().into(b.ivLogo)
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Failed to load profile", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── EDIT RESTAURANT ─────────────────────
class EditRestaurantFragment : Fragment() {
    private var _b: FragmentEditRestaurantBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }
    private var logoFile: java.io.File? = null
    private var cameraUri: android.net.Uri? = null

    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let { handleLogoUri(it) }
    }
    private val cameraLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) cameraUri?.let { handleLogoUri(it) }
    }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentEditRestaurantBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        loadCurrentInfo()
        b.btnPickLogo.setOnClickListener { showImagePicker() }
        b.ivLogo.setOnClickListener { showImagePicker() }
        b.btnSave.setOnClickListener { saveInfo() }
    }

    private fun showImagePicker() {
        androidx.appcompat.app.AlertDialog.Builder(requireContext())
            .setTitle("Change Restaurant Logo")
            .setItems(arrayOf("📷 Take Photo", "🖼️ Choose from Gallery")) { _, which ->
                when (which) {
                    0 -> {
                        val values = android.content.ContentValues().apply {
                            put(android.provider.MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
                        }
                        cameraUri = requireContext().contentResolver.insert(
                            android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values
                        )
                        cameraUri?.let { cameraLauncher.launch(it) }
                    }
                    1 -> galleryLauncher.launch("image/*")
                }
            }.show()
    }

    private fun handleLogoUri(uri: android.net.Uri) {
        try {
            val inputStream = requireContext().contentResolver.openInputStream(uri)
            val file = java.io.File(requireContext().cacheDir, "logo_${System.currentTimeMillis()}.jpg")
            java.io.FileOutputStream(file).use { out -> inputStream?.copyTo(out) }
            logoFile = file
            Glide.with(requireContext()).load(uri).circleCrop().into(b.ivLogo)
        } catch (e: Exception) {
            Toast.makeText(requireContext(), "Failed to load image", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadCurrentInfo() {
        lifecycleScope.launch {
            try {
                val resp = repo.getRestaurant()
                if (resp.isSuccessful && resp.body() != null) {
                    val r = resp.body()!!
                    b.etRestaurantName.setText(r.name)
                    b.etRestaurantType.setText(r.restaurantType)
                    b.etAddress.setText(r.address)
                    b.etPhone.setText(r.phone)
                    b.etDescription.setText(r.description)
                    b.etOwnerName.setText(r.ownerName)
                    b.etOwnerPhone.setText(r.ownerPhone)
                    b.etTableCount.setText(r.tableCount.toString())
                    if (!r.logoUrl.isNullOrEmpty()) {
                        Glide.with(requireContext()).load(r.logoUrl).circleCrop().into(b.ivLogo)
                    }
                }
            } catch (e: Exception) {}
        }
    }

    private fun saveInfo() {
        b.btnSave.isEnabled = false; b.btnSave.text = "Saving..."
        val fields = mapOf(
            "name" to b.etRestaurantName.text.toString(),
            "restaurant_type" to b.etRestaurantType.text.toString(),
            "address" to b.etAddress.text.toString(),
            "phone" to b.etPhone.text.toString(),
            "description" to b.etDescription.text.toString(),
            "owner_name" to b.etOwnerName.text.toString(),
            "owner_phone" to b.etOwnerPhone.text.toString(),
            "table_count" to b.etTableCount.text.toString()
        )
        lifecycleScope.launch {
            try {
                val resp = repo.updateRestaurant(fields)
                if (resp.isSuccessful) {
                    // Also upload logo if changed
                    logoFile?.let { file ->
                        repo.uploadLogo(file)
                    }
                    NotificationHelper.save(requireContext(), "🏪", "Profile Updated", "Restaurant info saved successfully")
                    Toast.makeText(requireContext(), "Profile updated!", Toast.LENGTH_SHORT).show()
                    findNavController().navigateUp()
                } else {
                    Toast.makeText(requireContext(), "Failed to update: ${resp.errorBody()?.string()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally { b.btnSave.isEnabled = true; b.btnSave.text = "Save Changes" }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}


// ─────────────── SETTINGS ─────────────────────────
class SettingsFragment : Fragment() {
    private var _b: FragmentSettingsBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentSettingsBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.menuProfile.setOnClickListener { findNavController().navigate(R.id.action_settings_to_profile) }
        b.menuChangePassword.setOnClickListener { findNavController().navigate(R.id.action_settings_to_changePassword) }
        b.menuNotifications.setOnClickListener { findNavController().navigate(R.id.action_settings_to_notifications) }
        b.menuQr.setOnClickListener { findNavController().navigate(R.id.action_settings_to_generateQr) }
        b.btnLogout.setOnClickListener { logout() }
        b.tvVersion.text = "Version 1.0.0"
        b.tvOwnerName.text = repo.getOwnerName()
        b.tvRestaurantName.text = repo.getRestaurantName()
    }

    private fun logout() {
        repo.logout()
        findNavController().navigate(R.id.action_settings_to_welcome)
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── CHANGE PASSWORD ─────────────────
class ChangePasswordFragment : Fragment() {
    private var _b: FragmentChangePasswordBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentChangePasswordBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.btnChange.setOnClickListener {
            val oldPw = b.etOldPassword.text.toString()
            val newPw = b.etNewPassword.text.toString()
            val confirm = b.etConfirmPassword.text.toString()
            if (oldPw.isEmpty() || newPw.isEmpty()) {
                Toast.makeText(requireContext(), "Fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (newPw != confirm) {
                Toast.makeText(requireContext(), "New passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (newPw.length < 6) {
                Toast.makeText(requireContext(), "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            b.btnChange.isEnabled = false; b.btnChange.text = "Changing..."
            lifecycleScope.launch {
                try {
                    val resp = repo.changePassword(oldPw, newPw)
                    if (resp.isSuccessful) {
                        Toast.makeText(requireContext(), "Password changed successfully!", Toast.LENGTH_LONG).show()
                        findNavController().navigateUp()
                    } else {
                        Toast.makeText(requireContext(), "Current password incorrect", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                } finally {
                    b.btnChange.isEnabled = true; b.btnChange.text = "Change Password"
                }
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── NOTIFICATION SETTINGS ───────────────
class NotificationSettingsFragment : Fragment() {
    private var _b: FragmentNotificationSettingsBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentNotificationSettingsBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        val prefs = requireContext().getSharedPreferences("notif_prefs", android.content.Context.MODE_PRIVATE)
        b.switchNewOrder.isChecked = prefs.getBoolean("new_order", true)
        b.switchStatusUpdate.isChecked = prefs.getBoolean("status_update", true)
        b.switchDailySummary.isChecked = prefs.getBoolean("daily_summary", false)

        b.btnSave.setOnClickListener {
            prefs.edit()
                .putBoolean("new_order", b.switchNewOrder.isChecked)
                .putBoolean("status_update", b.switchStatusUpdate.isChecked)
                .putBoolean("daily_summary", b.switchDailySummary.isChecked)
                .apply()
            Toast.makeText(requireContext(), "Settings saved", Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── AI RECOMMENDATIONS ──────────────────
class AIRecommendationsFragment : Fragment() {
    private var _b: FragmentAiRecommendationsBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentAiRecommendationsBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        loadInsights()
    }

    private fun loadInsights() {
        lifecycleScope.launch {
            try {
                val popularResp = repo.getPopularDishes()
                val peakResp = repo.getPeakHours()
                val insights = mutableListOf<String>()

                if (popularResp.isSuccessful) {
                    val top = popularResp.body()?.dishes?.firstOrNull()
                    top?.let { insights.add("🏆 Your most popular dish is \"${it.name}\" with ${it.totalOrders} orders!") }
                    val low = popularResp.body()?.dishes?.lastOrNull()
                    low?.let {
                        if (it.totalOrders == 0) insights.add("⚠️ \"${it.name}\" has never been ordered — consider promoting or removing it.")
                    }
                }
                if (peakResp.isSuccessful) {
                    val peakHour = peakResp.body()?.hourlyData?.maxByOrNull { it.orders }
                    peakHour?.let { insights.add("⏰ Your busiest hour is ${it.hour} with ${it.orders} orders. Staff up accordingly!") }
                }
                insights.add("💡 Try adding combo deals during off-peak hours (2 PM – 5 PM) to boost sales.")
                insights.add("⭐ Mark your top 5 dishes as 'Popular' so they appear first for customers.")
                insights.add("📱 Share your QR code on social media to attract more dine-in customers.")

                b.rvInsights.layoutManager = LinearLayoutManager(requireContext())
                b.rvInsights.adapter = InsightsAdapter(insights)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Failed to load insights", Toast.LENGTH_SHORT).show()
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

class InsightsAdapter(private val insights: List<String>) : RecyclerView.Adapter<InsightsAdapter.VH>() {
    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvInsight: TextView = v.findViewById(R.id.tv_insight)
    }
    override fun onCreateViewHolder(parent: ViewGroup, vt: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_insight, parent, false))
    override fun getItemCount() = insights.size
    override fun onBindViewHolder(h: VH, pos: Int) { h.tvInsight.text = insights[pos] }
}

// ─────────────── MENU ITEM DETAIL ─────────────────────
class MenuItemDetailFragment : Fragment() {
    private var _b: FragmentMenuItemDetailBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentMenuItemDetailBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        val itemId = arguments?.getInt("item_id") ?: return
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.btnEdit.setOnClickListener {
            findNavController().navigate(
                R.id.action_menuItemDetail_to_addMenuItem,
                Bundle().apply { putInt("item_id", itemId) }
            )
        }
        lifecycleScope.launch {
            try {
                val resp = repo.getMenuItem(itemId)
                if (resp.isSuccessful && resp.body() != null) {
                    val item = resp.body()!!
                    b.tvName.text = item.name
                    b.tvCategory.text = item.categoryName.ifEmpty { "Uncategorized" }
                    b.tvPrice.text = "₹${item.price}"
                    b.tvDescription.text = item.description.ifEmpty { "No description" }
                    b.tvPrepTime.text = item.prepTime
                    b.tvSpiceLevel.text = item.spiceLevel
                    b.tvTags.text = item.tags.joinToString(", ").ifEmpty { "None" }
                    b.tvAvailability.text = if (item.isAvailable) "Available ✓" else "Unavailable ✗"
                    b.tvAvailability.setTextColor(
                        if (item.isAvailable) 0xFF1B5E20.toInt() else 0xFFB71C1C.toInt()
                    )
                    val img = item.displayImage.ifEmpty { item.imageUrl }
                    if (img.isNotEmpty()) {
                        Glide.with(requireContext()).load(img).into(b.ivImage)
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Failed to load item", Toast.LENGTH_SHORT).show()
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
