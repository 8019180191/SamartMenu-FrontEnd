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
import com.menuapp.owner.data.models.LoginRequest
import com.menuapp.owner.data.repository.AppRepository
import com.menuapp.owner.databinding.FragmentLoginBinding
import kotlinx.coroutines.launch

class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?): View {
        _binding = FragmentLoginBinding.inflate(i, c, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val repo = AppRepository(requireContext())

        binding.btnBack.setOnClickListener { findNavController().navigateUp() }
        binding.tvForgotPassword.setOnClickListener { findNavController().navigate(R.id.action_login_to_forgotPassword) }
        binding.tvSignUp.setOnClickListener { findNavController().navigate(R.id.action_login_to_registerStep1) }

        binding.togglePassword.setOnClickListener {
            val et = binding.etPassword
            val isVisible = et.inputType == InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            et.inputType = if (isVisible)
                InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
            else
                InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            et.setSelection(et.text.length)
            binding.togglePassword.setImageResource(
                if (isVisible) R.drawable.ic_visibility_off else R.drawable.ic_visibility
            )
        }

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString()
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            binding.btnLogin.isEnabled = false
            binding.btnLogin.text = "Logging in..."
            lifecycleScope.launch {
                try {
                    val resp = repo.login(LoginRequest(email, password))
                    if (resp.isSuccessful && resp.body() != null) {
                        val body = resp.body()!!
                        repo.saveTokens(body.tokens)
                        repo.saveOwnerInfo(body.owner, body.restaurant)
                        findNavController().navigate(R.id.action_login_to_dashboard)
                    } else {
                        Toast.makeText(requireContext(), "Invalid email or password", Toast.LENGTH_LONG).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Network error: Check your server IP in Constants.kt", Toast.LENGTH_LONG).show()
                } finally {
                    binding.btnLogin.isEnabled = true
                    binding.btnLogin.text = "Login"
                }
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}
