package com.menuapp.owner.ui.dashboard

import android.app.Activity
import android.content.ContentValues
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.menuapp.owner.R
import com.menuapp.owner.data.models.MenuCategory
import com.menuapp.owner.data.models.MenuItem
import com.menuapp.owner.data.repository.AppRepository
import com.menuapp.owner.databinding.FragmentAddMenuItemBinding
import com.menuapp.owner.databinding.FragmentCreateCategoryBinding
import com.menuapp.owner.databinding.FragmentDashboardBinding
import com.menuapp.owner.databinding.FragmentMenuListBinding
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream

// ─────────────── DASHBOARD OVERVIEW ───────────────
class DashboardFragment : Fragment() {
    private var _b: FragmentDashboardBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentDashboardBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        val repo = AppRepository(requireContext())
        b.tvRestaurantName.text = repo.getRestaurantName().ifEmpty { "My Restaurant" }
        b.tvOwnerName.text = "Welcome, ${repo.getOwnerName()}"

        b.cardMenu.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_menuList) }
        b.cardOrders.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_ordersList) }
        b.cardQr.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_generateQr) }
        b.cardAnalytics.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_salesAnalytics) }
        b.cardAi.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_aiRecommendations) }
        b.cardSettings.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_settings) }
        b.ivProfile.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_profile) }
        // Bell icon → Notifications page (not settings)
        b.btnNotifications.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_notifications) }

        loadStats(repo)
    }

    private fun loadStats(repo: AppRepository) {
        b.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val resp = repo.getDashboardStats()
                if (resp.isSuccessful && resp.body() != null) {
                    val stats = resp.body()!!
                    b.tvTotalOrders.text = stats.totalOrdersToday.toString()
                    b.tvRevenue.text = "₹${String.format("%.0f", stats.revenueToday)}"
                    b.tvActiveOrders.text = stats.activeOrders.toString()
                    b.tvTrendingDish.text = stats.trendingDish
                }
            } catch (e: Exception) {
                // Defaults shown on network error
            } finally {
                b.progressBar.visibility = View.GONE
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── MENU LIST ────────────────────────
class MenuListFragment : Fragment() {
    private var _b: FragmentMenuListBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }
    private var allItems = listOf<MenuItem>()

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentMenuListBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.fabAddItem.setOnClickListener { findNavController().navigate(R.id.action_menuList_to_addMenuItem) }
        b.btnAddCategory.setOnClickListener { findNavController().navigate(R.id.action_menuList_to_createCategory) }
        b.rvMenuItems.layoutManager = LinearLayoutManager(requireContext())
        loadData()
    }

    override fun onResume() { super.onResume(); loadData() }

    private fun loadData() {
        b.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val itemsResp = repo.getMenuItems()
                if (itemsResp.isSuccessful) {
                    allItems = itemsResp.body() ?: emptyList()
                    renderItems(allItems)
                } else {
                    Toast.makeText(requireContext(), "Error ${itemsResp.code()}: ${itemsResp.message()}", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Failed to load menu: ${e.message}", Toast.LENGTH_SHORT).show()
            } finally { b.progressBar.visibility = View.GONE }
        }
    }

    private fun renderItems(items: List<MenuItem>) {
        b.tvEmptyMenu.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        b.rvMenuItems.adapter = MenuItemsAdapter(
            items,
            onItemClick = { item ->
                findNavController().navigate(
                    R.id.action_menuList_to_menuItemDetail,
                    Bundle().apply { putInt("item_id", item.id) }
                )
            },
            onToggle = { item -> toggleItem(item) }
        )
    }

    private fun toggleItem(item: MenuItem) {
        lifecycleScope.launch {
            try {
                repo.toggleMenuItem(item.id)
                NotificationHelper.save(requireContext(), "🔄", "Menu Updated", "${item.name} availability changed")
                loadData()
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Failed to toggle", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── MENU ITEMS ADAPTER ──────────────
class MenuItemsAdapter(
    private val items: List<MenuItem>,
    private val onItemClick: (MenuItem) -> Unit,
    private val onToggle: (MenuItem) -> Unit
) : RecyclerView.Adapter<MenuItemsAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tv_item_name)
        val tvPrice: TextView = view.findViewById(R.id.tv_item_price)
        val tvCategory: TextView = view.findViewById(R.id.tv_item_category)
        val switchAvailable: Switch = view.findViewById(R.id.switch_available)
        val ivImage: ImageView = view.findViewById(R.id.iv_item_image)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_menu_item, parent, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.tvName.text = item.name
        holder.tvPrice.text = "₹${item.price}"
        holder.tvCategory.text = item.categoryName.ifEmpty { "No category" }
        holder.switchAvailable.isChecked = item.isAvailable
        holder.itemView.setOnClickListener { onItemClick(item) }
        holder.switchAvailable.setOnCheckedChangeListener { _, _ -> onToggle(item) }
        val imageUrl = item.displayImage.ifEmpty { item.imageUrl }
        if (imageUrl.isNotEmpty()) {
            Glide.with(holder.itemView.context).load(imageUrl)
                .placeholder(R.drawable.ic_food_placeholder).into(holder.ivImage)
        } else {
            holder.ivImage.setImageResource(R.drawable.ic_food_placeholder)
        }
    }
}

// ─────────────── CREATE CATEGORY ─────────────────
class CreateCategoryFragment : Fragment() {
    private var _b: FragmentCreateCategoryBinding? = null
    private val b get() = _b!!
    private val icons = listOf("🍽️","🥗","🍛","🍖","🍹","🍰","🫓","🍿","🍜","🥤","☕","🍕")

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentCreateCategoryBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        val repo = AppRepository(requireContext())
        b.btnBack.setOnClickListener { findNavController().navigateUp() }

        var selectedIcon = "🍽️"
        icons.forEachIndexed { idx, icon ->
            val chip = com.google.android.material.chip.Chip(requireContext()).apply {
                text = icon; isCheckable = true; if (idx == 0) isChecked = true
                setOnCheckedChangeListener { _, checked -> if (checked) selectedIcon = icon }
            }
            b.chipGroupIcons.addView(chip)
        }

        b.btnCreate.setOnClickListener {
            val name = b.etCategoryName.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(requireContext(), "Enter category name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            b.btnCreate.isEnabled = false; b.btnCreate.text = "Creating..."
            lifecycleScope.launch {
                try {
                    val resp = repo.createCategory(name, selectedIcon)
                    if (resp.isSuccessful) {
                        NotificationHelper.save(requireContext(), "📂", "Category Created", "New category \"$name\" added")
                        Toast.makeText(requireContext(), "Category created!", Toast.LENGTH_SHORT).show()
                        findNavController().navigateUp()
                    } else {
                        Toast.makeText(requireContext(), "Failed: ${resp.errorBody()?.string()}", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                } finally { b.btnCreate.isEnabled = true; b.btnCreate.text = "Create Category" }
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── ADD / EDIT MENU ITEM ────────────────────
class AddMenuItemFragment : Fragment() {
    private var _b: FragmentAddMenuItemBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }
    private var categories = listOf<MenuCategory>()
    private var imageFile: File? = null
    private var cameraImageUri: Uri? = null

    // Gallery picker
    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let { handleImageUri(it) }
    }

    // Camera picker
    private val cameraLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) cameraImageUri?.let { handleImageUri(it) }
    }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentAddMenuItemBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }

        // Image picker button
        b.btnPickImage.setOnClickListener { showImagePicker() }
        b.ivItemPreview.setOnClickListener { showImagePicker() }

        // Load categories
        lifecycleScope.launch {
            try {
                val resp = repo.getCategories()
                if (resp.isSuccessful) {
                    categories = resp.body() ?: emptyList()
                    val names = categories.map { it.name }.toMutableList()
                    if (names.isEmpty()) names.add("No categories — create one first")
                    b.spinnerCategory.adapter = ArrayAdapter(
                        requireContext(), android.R.layout.simple_spinner_dropdown_item, names
                    )
                }
            } catch (e: Exception) {}
        }

        // Edit mode — pre-fill fields
        val editItemId = arguments?.getInt("item_id", -1).takeIf { it != null && it != -1 }
        if (editItemId != null) {
            lifecycleScope.launch {
                try {
                    val resp = repo.getMenuItem(editItemId)
                    if (resp.isSuccessful && resp.body() != null) {
                        val item = resp.body()!!
                        b.etName.setText(item.name)
                        b.etDescription.setText(item.description)
                        b.etPrice.setText(item.price.toString())
                        b.etPrepTime.setText(item.prepTime)
                        b.etTags.setText(item.tags.joinToString(", "))
                        b.switchAvailable.isChecked = item.isAvailable
                        val img = item.displayImage.ifEmpty { item.imageUrl }
                        if (img.isNotEmpty()) {
                            Glide.with(requireContext()).load(img).into(b.ivItemPreview)
                            b.tvImageHint.text = "Image loaded"
                        }
                    }
                } catch (e: Exception) {}
            }
        }

        b.btnSave.setOnClickListener {
            val name = b.etName.text.toString().trim()
            val price = b.etPrice.text.toString().trim()
            if (name.isEmpty()) {
                Toast.makeText(requireContext(), "Item name is required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (price.isEmpty()) {
                Toast.makeText(requireContext(), "Price is required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            price.toDoubleOrNull() ?: run {
                Toast.makeText(requireContext(), "Enter a valid price (e.g. 150)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val desc = b.etDescription.text.toString().trim()
            val catId = categories.getOrNull(b.spinnerCategory.selectedItemPosition)?.id
            val tags = b.etTags.text.toString().trim()
            val spice = b.spinnerSpice.selectedItem?.toString() ?: "Medium"
            val prepTime = b.etPrepTime.text.toString().trim().ifEmpty { "15 mins" }
            val isAvailable = b.switchAvailable.isChecked

            b.btnSave.isEnabled = false; b.btnSave.text = "Saving..."
            lifecycleScope.launch {
                try {
                    val resp = repo.createMenuItem(
                        name, desc, price, catId, "", prepTime, spice, tags, isAvailable, imageFile
                    )
                    if (resp.isSuccessful) {
                        NotificationHelper.save(requireContext(), "🍽️", "Menu Updated", "Item \"$name\" added to menu")
                        Toast.makeText(requireContext(), "✅ Item saved!", Toast.LENGTH_SHORT).show()
                        findNavController().navigateUp()
                    } else {
                        val errBody = resp.errorBody()?.string() ?: "Unknown error"
                        Toast.makeText(requireContext(), "Failed (${resp.code()}): $errBody", Toast.LENGTH_LONG).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Network error: ${e.message}", Toast.LENGTH_LONG).show()
                } finally { b.btnSave.isEnabled = true; b.btnSave.text = "Save Item" }
            }
        }
    }

    private fun showImagePicker() {
        AlertDialog.Builder(requireContext())
            .setTitle("Select Image")
            .setItems(arrayOf("📷 Take Photo", "🖼️ Choose from Gallery")) { _, which ->
                when (which) {
                    0 -> launchCamera()
                    1 -> galleryLauncher.launch("image/*")
                }
            }
            .show()
    }

    private fun launchCamera() {
        val values = ContentValues().apply {
            put(MediaStore.Images.Media.MIME_TYPE, "image/jpeg")
        }
        cameraImageUri = requireContext().contentResolver.insert(
            MediaStore.Images.Media.EXTERNAL_CONTENT_URI, values
        )
        cameraImageUri?.let { cameraLauncher.launch(it) }
    }

    private fun handleImageUri(uri: Uri) {
        try {
            val inputStream = requireContext().contentResolver.openInputStream(uri)
            val file = File(requireContext().cacheDir, "menu_item_${System.currentTimeMillis()}.jpg")
            FileOutputStream(file).use { out -> inputStream?.copyTo(out) }
            imageFile = file
            Glide.with(this).load(uri).centerCrop().into(b.ivItemPreview)
            b.tvImageHint.text = "Image selected ✓"
        } catch (e: Exception) {
            Toast.makeText(requireContext(), "Failed to load image: ${e.message}", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
