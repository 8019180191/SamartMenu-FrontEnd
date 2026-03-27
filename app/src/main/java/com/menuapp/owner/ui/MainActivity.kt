package com.menuapp.owner.ui

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.menuapp.owner.R
import com.menuapp.owner.data.repository.AppRepository
import com.menuapp.owner.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var repository: AppRepository

    // Fragments where bottom nav should be HIDDEN
    private val hideNavDestinations = setOf(
        R.id.splashFragment,
        R.id.welcomeFragment,
        R.id.loginFragment,
        R.id.forgotPasswordFragment,
        R.id.registerStep1Fragment,
        R.id.registerStep2Fragment,
        R.id.registerStep3Fragment,
        R.id.accountSuccessFragment,
        R.id.orderDetailFragment,
        R.id.menuItemDetailFragment,
        R.id.addMenuItemFragment,
        R.id.createCategoryFragment,
        R.id.generateQRFragment,
        R.id.changePasswordFragment,
        R.id.notificationSettingsFragment,
        R.id.editRestaurantFragment,
        R.id.notificationsFragment,
        R.id.peakHoursFragment,
        R.id.popularDishesFragment
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repository = AppRepository(this)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        // Standard setup: This handles all tab selection and destination sync automatically
        binding.bottomNav.setupWithNavController(navController)

        // Visibility and Home behavior
        navController.addOnDestinationChangedListener { _, destination, _ ->
            if (destination.id in hideNavDestinations) {
                binding.bottomNav.visibility = View.GONE
            } else {
                binding.bottomNav.visibility = View.VISIBLE
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
