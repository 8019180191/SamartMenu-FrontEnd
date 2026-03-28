package com.menuapp.owner.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.github.dhaval2404.imagepicker.ImagePicker
import com.menuapp.owner.R
import com.menuapp.owner.data.repository.AppRepository
import com.menuapp.owner.databinding.FragmentChangePasswordBinding
import com.menuapp.owner.databinding.FragmentEditRestaurantBinding
import com.menuapp.owner.databinding.FragmentNotificationSettingsBinding
import com.menuapp.owner.databinding.FragmentPaymentConfirmationBinding
import com.menuapp.owner.databinding.FragmentPaymentMethodsBinding
import com.menuapp.owner.databinding.FragmentRestaurantProfileBinding
import com.menuapp.owner.databinding.FragmentSettingsBinding
import com.menuapp.owner.databinding.FragmentSubscriptionPlansBinding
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

    private val imageLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val resultCode = result.resultCode
        val data = result.data
        if (resultCode == android.app.Activity.RESULT_OK) {
            val fileUri = data?.data!!
            handleLogoUri(fileUri)
        } else if (resultCode == ImagePicker.RESULT_ERROR) {
            Toast.makeText(requireContext(), ImagePicker.getError(data), Toast.LENGTH_SHORT).show()
        }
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
        ImagePicker.with(this)
            .crop(1f, 1f)	    			
            .compress(1024)			
            .maxResultSize(1080, 1080)	
            .createIntent { intent ->
                imageLauncher.launch(intent)
            }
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
            "owner_name" to b.etOwnerName.text.toString(),
            "owner_phone" to b.etOwnerPhone.text.toString(),
            "table_count" to b.etTableCount.text.toString()
        )
        lifecycleScope.launch {
            try {
                val resp = repo.updateRestaurant(fields)
                if (resp.isSuccessful) {
                    logoFile?.let { file ->
                        repo.uploadLogo(file)
                    }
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
        b.menuSubscription.setOnClickListener { findNavController().navigate(R.id.action_settings_to_subscriptionPlans) }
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
        val repo = AppRepository(requireContext())
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        
        // Load settings from backend
        lifecycleScope.launch {
            try {
                val resp = repo.getNotificationSettings()
                if (resp.isSuccessful && resp.body() != null) {
                    val settings = resp.body()!!
                    b.switchNewOrder.isChecked = settings.newOrderAlerts
                    b.switchStatusUpdate.isChecked = settings.orderStatusUpdates
                    b.switchDailySummary.isChecked = settings.dailySalesSummary
                    b.switchAiSuggestions.isChecked = settings.aiSuggestions
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Failed to load settings", Toast.LENGTH_SHORT).show()
            }
        }

        b.btnSave.setOnClickListener {
            val settingsMap = mapOf(
                "new_order_alerts" to b.switchNewOrder.isChecked,
                "order_status_updates" to b.switchStatusUpdate.isChecked,
                "daily_sales_summary" to b.switchDailySummary.isChecked,
                "ai_suggestions" to b.switchAiSuggestions.isChecked
            )
            
            lifecycleScope.launch {
                try {
                    val resp = repo.updateNotificationSettings(settingsMap)
                    if (resp.isSuccessful) {
                        Toast.makeText(requireContext(), "Settings saved to server", Toast.LENGTH_SHORT).show()
                        findNavController().navigateUp()
                    } else {
                        Toast.makeText(requireContext(), "Failed to save settings", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── SUBSCRIPTION PLANS ─────────────────
class SubscriptionPlansFragment : Fragment() {
    private var _b: FragmentSubscriptionPlansBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentSubscriptionPlansBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        
        b.btnChooseBasic.setOnClickListener { navigateToPayment("Basic", "₹499") }
        b.btnChoosePremium.setOnClickListener { navigateToPayment("Premium", "₹999") }
        b.btnChooseEnterprise.setOnClickListener { navigateToPayment("Enterprise", "₹1999") }
    }

    private fun navigateToPayment(plan: String, price: String) {
        val bundle = Bundle().apply {
            putString("planName", plan)
            putString("price", price)
        }
        findNavController().navigate(R.id.action_plans_to_paymentMethods, bundle)
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── PAYMENT METHODS ───────────────────
class PaymentMethodsFragment : Fragment() {
    private var _b: FragmentPaymentMethodsBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentPaymentMethodsBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        val plan = arguments?.getString("planName") ?: "Premium"
        val price = arguments?.getString("price") ?: "₹999"
        
        b.tvOrderSummary.text = "Plan: $plan ($price/month)"
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        
        b.methodUpi.setOnClickListener { b.rbUpi.isChecked = true; b.rbCard.isChecked = false; b.rbNb.isChecked = false }
        b.methodCard.setOnClickListener { b.rbUpi.isChecked = false; b.rbCard.isChecked = true; b.rbNb.isChecked = false }
        b.methodNb.setOnClickListener { b.rbUpi.isChecked = false; b.rbCard.isChecked = false; b.rbNb.isChecked = true }

        b.btnPay.setOnClickListener {
            b.btnPay.isEnabled = false
            b.btnPay.text = "Processing..."
            v.postDelayed({
                findNavController().navigate(R.id.action_paymentMethods_to_confirmation)
            }, 1500)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── PAYMENT CONFIRMATION ──────────────
class PaymentConfirmationFragment : Fragment() {
    private var _b: FragmentPaymentConfirmationBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentPaymentConfirmationBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnDone.setOnClickListener {
            findNavController().popBackStack(R.id.settingsFragment, false)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
