package com.menuapp.owner.ui

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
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

    // Guard flag — prevents the destination-change listener from re-triggering navigation
    private var isNavigatingFromBottomNav = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repository = AppRepository(this)

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        // Bottom nav click → navigate
        binding.bottomNav.setOnItemSelectedListener { item ->
            if (isNavigatingFromBottomNav) return@setOnItemSelectedListener true
            isNavigatingFromBottomNav = true
            val destId = when (item.itemId) {
                R.id.nav_home     -> R.id.dashboardFragment
                R.id.nav_menu     -> R.id.menuListFragment
                R.id.nav_orders   -> R.id.ordersListFragment
                R.id.nav_analytics -> R.id.salesAnalyticsFragment
                R.id.nav_profile  -> R.id.restaurantProfileFragment
                else               -> null
            }
            if (destId != null && navController.currentDestination?.id != destId) {
                navController.navigate(destId)
            }
            isNavigatingFromBottomNav = false
            true
        }

        // Destination changed → update selected tab icon (WITHOUT calling setSelectedItemId)
        navController.addOnDestinationChangedListener { _, destination, _ ->
            if (destination.id in hideNavDestinations) {
                binding.bottomNav.visibility = View.GONE
            } else {
                binding.bottomNav.visibility = View.VISIBLE
                // Use isChecked directly so it doesn't re-trigger onItemSelectedListener
                val navItemId = when (destination.id) {
                    R.id.dashboardFragment                          -> R.id.nav_home
                    R.id.menuListFragment                           -> R.id.nav_menu
                    R.id.ordersListFragment, R.id.orderHistoryFragment -> R.id.nav_orders
                    R.id.salesAnalyticsFragment,
                    R.id.aiRecommendationsFragment                  -> R.id.nav_analytics
                    R.id.restaurantProfileFragment,
                    R.id.settingsFragment                           -> R.id.nav_profile
                    else                                            -> null
                }
                if (navItemId != null) {
                    // Silently check the right tab without triggering item-selected callback
                    binding.bottomNav.menu.findItem(navItemId)?.isChecked = true
                }
            }
        }

        // If already logged in, jump straight to dashboard
        if (repository.isLoggedIn()) {
            navController.navigate(R.id.action_splash_to_dashboard)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
