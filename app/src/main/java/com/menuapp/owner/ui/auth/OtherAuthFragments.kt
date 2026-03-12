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
                        Toast.makeText(requireContext(), "Password reset link sent to your email", Toast.LENGTH_LONG).show()
                        findNavController().navigateUp()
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
