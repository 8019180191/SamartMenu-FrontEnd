package com.menuapp.owner.ui.auth

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.menuapp.owner.R
import com.menuapp.owner.data.repository.AppRepository
import com.menuapp.owner.databinding.FragmentAccountSuccessBinding
import com.menuapp.owner.databinding.FragmentForgotPasswordBinding
import com.menuapp.owner.databinding.FragmentWelcomeBinding
import com.menuapp.owner.databinding.FragmentVerifyOtpBinding
import com.menuapp.owner.databinding.FragmentResetPasswordBinding
import android.text.InputType
import kotlinx.coroutines.launch

class WelcomeFragment : Fragment() {
    private var _b: FragmentWelcomeBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentWelcomeBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnLogin.setOnClickListener { findNavController().navigate(R.id.action_welcome_to_login) }
        b.btnGetStarted.setOnClickListener { findNavController().navigate(R.id.action_welcome_to_registerStep1) }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

class ForgotPasswordFragment : Fragment() {
    private var _b: FragmentForgotPasswordBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentForgotPasswordBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        val repo = AppRepository(requireContext())
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.btnSend.setOnClickListener {
            val email = b.etEmail.text.toString().trim()
            if (email.isEmpty()) {
                Toast.makeText(requireContext(), "Enter your email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            b.btnSend.isEnabled = false
            b.btnSend.text = "Sending..."
            lifecycleScope.launch {
                try {
                    val resp = repo.forgotPassword(email)
                    if (resp.isSuccessful) {
                        Toast.makeText(requireContext(), "OTP sent to your email", Toast.LENGTH_LONG).show()
                        findNavController().navigate(
                            R.id.action_forgotPassword_to_verifyOTP,
                            Bundle().apply { putString("email", email) }
                        )
                    } else {
                        Toast.makeText(requireContext(), "No account found with this email", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Network error: ${e.message}", Toast.LENGTH_LONG).show()
                } finally {
                    b.btnSend.isEnabled = true
                    b.btnSend.text = "Send Reset Link"
                }
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

class VerifyOTPFragment : Fragment() {
    private var _b: FragmentVerifyOtpBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentVerifyOtpBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        val email = arguments?.getString("email") ?: ""
        val repo = AppRepository(requireContext())
        
        b.tvSubtitle.text = "Enter the 6-digit code sent to $email"
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        
        b.btnVerify.setOnClickListener {
            val otp = b.etOtp.text.toString().trim()
            if (otp.length != 6) {
                Toast.makeText(requireContext(), "Enter valid 6-digit OTP", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            b.btnVerify.isEnabled = false
            b.btnVerify.text = "Verifying..."
            
            lifecycleScope.launch {
                try {
                    val resp = repo.verifyOTP(email, otp)
                    if (resp.isSuccessful) {
                        findNavController().navigate(
                            R.id.action_verifyOTP_to_resetPassword,
                            Bundle().apply { 
                                putString("email", email)
                                putString("otp", otp)
                            }
                        )
                    } else {
                        Toast.makeText(requireContext(), "Invalid or expired OTP", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                } finally {
                    b.btnVerify.isEnabled = true
                    b.btnVerify.text = "Verify OTP"
                }
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

class ResetPasswordFragment : Fragment() {
    private var _b: FragmentResetPasswordBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentResetPasswordBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        val email = arguments?.getString("email") ?: ""
        val otp = arguments?.getString("otp") ?: ""
        val repo = AppRepository(requireContext())
        
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        
        var showNew = false
        b.toggleNewPassword.setOnClickListener {
            showNew = !showNew
            b.etNewPassword.inputType = if (showNew) InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD else (InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD)
            b.toggleNewPassword.setImageResource(if (showNew) R.drawable.ic_visibility_off else R.drawable.ic_visibility)
            b.etNewPassword.setSelection(b.etNewPassword.text.length)
        }
        
        var showConfirm = false
        b.toggleConfirmPassword.setOnClickListener {
            showConfirm = !showConfirm
            b.etConfirmPassword.inputType = if (showConfirm) InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD else (InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD)
            b.toggleConfirmPassword.setImageResource(if (showConfirm) R.drawable.ic_visibility_off else R.drawable.ic_visibility)
            b.etConfirmPassword.setSelection(b.etConfirmPassword.text.length)
        }
        
        b.btnChangePassword.setOnClickListener {
            val pw = b.etNewPassword.text.toString()
            val cpw = b.etConfirmPassword.text.toString()
            
            if (pw.length < 6) {
                Toast.makeText(requireContext(), "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (pw != cpw) {
                Toast.makeText(requireContext(), "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            b.btnChangePassword.isEnabled = false
            b.btnChangePassword.text = "Updating..."
            
            lifecycleScope.launch {
                try {
                    val resp = repo.resetPassword(email, otp, pw)
                    if (resp.isSuccessful) {
                        Toast.makeText(requireContext(), "Password reset successfully. Please login.", Toast.LENGTH_LONG).show()
                        findNavController().navigate(R.id.action_resetPassword_to_login)
                    } else {
                        Toast.makeText(requireContext(), "Failed to reset password", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                } finally {
                    b.btnChangePassword.isEnabled = true
                    b.btnChangePassword.text = "Change Password"
                }
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

class AccountSuccessFragment : Fragment() {
    private var _b: FragmentAccountSuccessBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentAccountSuccessBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnGoToDashboard.setOnClickListener {
            findNavController().navigate(R.id.action_accountSuccess_to_dashboard)
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
