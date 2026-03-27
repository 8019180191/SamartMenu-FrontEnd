package com.menuapp.owner.ui.auth

import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.menuapp.owner.R
import com.menuapp.owner.data.models.RegisterRequest
import com.menuapp.owner.data.repository.AppRepository
import com.menuapp.owner.databinding.FragmentRegisterStep3Binding
import kotlinx.coroutines.launch

// Step 1: Owner personal info
class RegisterStep1Fragment : Fragment() {
    private var _b: com.menuapp.owner.databinding.FragmentRegisterStep1Binding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        com.menuapp.owner.databinding.FragmentRegisterStep1Binding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.btnNext.setOnClickListener {
            val name = b.etName.text.toString().trim()
            val email = b.etEmail.text.toString().trim()
            val phone = b.etPhone.text.toString().trim()
            if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (phone.length != 10) {
                Toast.makeText(requireContext(), "Phone number must be exactly 10 digits", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(requireContext(), "Enter a valid email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val bundle = Bundle().apply {
                putString("name", name)
                putString("email", email)
                putString("phone", phone)
            }
            findNavController().navigate(R.id.action_registerStep1_to_registerStep2, bundle)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// Step 2: Restaurant info
class RegisterStep2Fragment : Fragment() {
    private var _b: com.menuapp.owner.databinding.FragmentRegisterStep2Binding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        com.menuapp.owner.databinding.FragmentRegisterStep2Binding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        
        val types = arrayOf("Indian", "Chinese", "Italian", "Fast Food", "Cafe", "Bakery", "Fine Dining", "Bar/Bistro", "Other")
        val adapter = android.widget.ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, types)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        b.spinnerRestaurantType.adapter = adapter

        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.btnNext.setOnClickListener {
            val restName = b.etRestaurantName.text.toString().trim()
            val restType = b.spinnerRestaurantType.selectedItem.toString()
            val address = b.etAddress.text.toString().trim()
            val tableCount = b.etTableCount.text.toString().toIntOrNull() ?: 10
            if (restName.isEmpty() || address.isEmpty()) {
                Toast.makeText(requireContext(), "Restaurant name and address are required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (tableCount > 50 || tableCount < 1) {
                Toast.makeText(requireContext(), "Number of tables must be between 1 and 50", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val bundle = Bundle(arguments).apply {
                putString("restaurant_name", restName)
                putString("restaurant_type", restType)
                putString("address", address)
                putInt("table_count", tableCount)
            }
            findNavController().navigate(R.id.action_registerStep2_to_registerStep3, bundle)
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// Step 3: Password + Submit
class RegisterStep3Fragment : Fragment() {
    private var _b: FragmentRegisterStep3Binding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentRegisterStep3Binding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, savedInstanceState: Bundle?) {
        super.onViewCreated(v, savedInstanceState)
        val repo = AppRepository(requireContext())
        b.btnBack.setOnClickListener { findNavController().navigateUp() }

        fun togglePasswordVisibility(et: android.widget.EditText, btn: android.widget.ImageButton) {
            val isVisible = et.inputType == InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            et.inputType = if (isVisible)
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            else
                InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            et.setSelection(et.text.length)
            btn.setImageResource(if (isVisible) R.drawable.ic_visibility_off else R.drawable.ic_visibility)
        }

        b.togglePassword.setOnClickListener { togglePasswordVisibility(b.etPassword, b.togglePassword) }
        b.toggleConfirmPassword.setOnClickListener { togglePasswordVisibility(b.etConfirmPassword, b.toggleConfirmPassword) }

        b.btnCreateAccount.setOnClickListener {
            val pw = b.etPassword.text.toString()
            val confirm = b.etConfirmPassword.text.toString()
            val passwordPattern = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!.?])(?=\\S+$).{8,}$".toRegex()
            if (!passwordPattern.matches(pw)) {
                Toast.makeText(requireContext(), "Password must be 8+ characters with uppercase, lowercase, number & symbol", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            if (pw != confirm) {
                Toast.makeText(requireContext(), "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val args = arguments ?: run {
                Toast.makeText(requireContext(), "Missing registration data", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val request = RegisterRequest(
                name = args.getString("name", ""),
                email = args.getString("email", ""),
                phone = args.getString("phone", ""),
                password = pw,
                restaurantName = args.getString("restaurant_name", ""),
                restaurantType = args.getString("restaurant_type", "Restaurant"),
                address = args.getString("address", ""),
                tableCount = args.getInt("table_count", 10)
            )

            b.btnCreateAccount.isEnabled = false
            b.btnCreateAccount.text = "Creating account..."
            lifecycleScope.launch {
                try {
                    val resp = repo.register(request)
                    if (resp.isSuccessful && resp.body() != null) {
                        val body = resp.body()!!
                        repo.saveTokens(body.tokens)
                        repo.saveOwnerInfo(body.owner, null)
                        findNavController().navigate(R.id.action_registerStep3_to_accountSuccess)
                    } else {
                    val errBody = resp.errorBody()?.string() ?: "Registration failed"
                    val cleanError = try {
                        val json = com.google.gson.Gson().fromJson(errBody, com.google.gson.JsonObject::class.java)
                        json.get("error")?.asString ?: errBody
                    } catch (e: Exception) { errBody }
                    Toast.makeText(requireContext(), cleanError, Toast.LENGTH_LONG).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Network error: ${e.message}", Toast.LENGTH_LONG).show()
                } finally {
                    b.btnCreateAccount.isEnabled = true
                    b.btnCreateAccount.text = "Create Account"
                }
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
