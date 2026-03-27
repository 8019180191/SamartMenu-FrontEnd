package com.menuapp.owner.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.menuapp.owner.R
import com.menuapp.owner.data.models.MenuCategory
import com.menuapp.owner.data.models.MenuItem
import com.menuapp.owner.data.repository.AppRepository
import com.menuapp.owner.databinding.FragmentAddMenuItemBinding
import com.menuapp.owner.databinding.FragmentCreateCategoryBinding
import com.menuapp.owner.databinding.FragmentDashboardBinding
import com.menuapp.owner.databinding.FragmentMenuListBinding
import com.menuapp.owner.databinding.FragmentMenuItemDetailBinding
import android.widget.Switch
import android.widget.TextView
import android.widget.ImageView
import android.widget.ArrayAdapter
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import com.bumptech.glide.Glide
import com.github.dhaval2404.imagepicker.ImagePicker
import androidx.activity.result.ActivityResult
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import com.google.gson.Gson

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

        // Navigation
        b.cardMenu.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_menuList) }
        b.cardOrders.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_ordersList) }
        b.cardQr.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_generateQr) }
        b.cardAnalytics.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_salesAnalytics) }
        b.cardAi.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_aiRecommendations) }
        b.cardSettings.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_settings) }
        b.ivProfile.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_profile) }
        b.btnNotifications.setOnClickListener { findNavController().navigate(R.id.action_dashboard_to_notifications) }

        loadStats(repo)

        // Load restaurant logo
        lifecycleScope.launch {
            try {
                val resp = repo.getRestaurant()
                if (resp.isSuccessful && resp.body() != null) {
                    val restaurant = resp.body()!!
                    if (!restaurant.logoUrl.isNullOrEmpty()) {
                        Glide.with(this@DashboardFragment).load(restaurant.logoUrl)
                             .placeholder(R.drawable.ic_person)
                             .circleCrop()
                             .into(b.ivProfile)
                        b.ivProfile.setPadding(0, 0, 0, 0)
                        b.ivProfile.scaleType = ImageView.ScaleType.CENTER_CROP
                    }
                }
            } catch (e: Exception) {}
        }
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
    private var selectedCategoryId: Int? = null

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentMenuListBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.fabAddItem.setOnClickListener { findNavController().navigate(R.id.action_menuList_to_addMenuItem) }
        b.btnAddCategory.setOnClickListener { findNavController().navigate(R.id.action_menuList_to_createCategory) }
        b.rvMenuItems.layoutManager = LinearLayoutManager(requireContext())
        loadCategories()
        loadData()
    }

    private fun loadCategories() {
        lifecycleScope.launch {
            try {
                val resp = repo.getCategories()
                if (resp.isSuccessful) {
                    val categories = resp.body() ?: emptyList()
                    b.cgCategories.removeAllViews()
                    
                    val allChip = com.google.android.material.chip.Chip(requireContext()).apply {
                        text = "All"; isCheckable = true; isChecked = selectedCategoryId == null
                        setOnCheckedChangeListener { _, checked -> 
                            if (checked && selectedCategoryId != null) { 
                                selectedCategoryId = null
                                loadData() 
                            } 
                        }
                    }
                    b.cgCategories.addView(allChip)

                    categories.forEach { cat ->
                        val chip = com.google.android.material.chip.Chip(requireContext()).apply {
                            text = cat.name; isCheckable = true; isChecked = selectedCategoryId == cat.id
                            setOnCheckedChangeListener { _, checked -> 
                                if (checked && selectedCategoryId != cat.id) { 
                                    selectedCategoryId = cat.id
                                    loadData() 
                                } 
                            }
                            setOnLongClickListener {
                                findNavController().navigate(
                                    R.id.action_menuList_to_createCategory,
                                    Bundle().apply {
                                        putInt("category_id", cat.id)
                                        putString("category_name", cat.name)
                                        putString("category_icon", cat.icon)
                                    }
                                )
                                true
                            }
                        }
                        b.cgCategories.addView(chip)
                    }
                }
            } catch (e: Exception) {}
        }
    }

    override fun onResume() { super.onResume(); loadData() }

    private fun loadData() {
        b.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val itemsResp = repo.getMenuItems(selectedCategoryId)
                if (itemsResp.isSuccessful) {
                    allItems = itemsResp.body() ?: emptyList()
                    renderItems(allItems)
                }
            } catch (e: Exception) {
            } finally { b.progressBar.visibility = View.GONE }
        }
    }

    private fun renderItems(items: List<MenuItem>) {
        b.tvEmptyMenu.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        b.rvMenuItems.adapter = MenuItemsAdapter(
            items,
            onItemClick = { item ->
                findNavController().navigate(
                    R.id.action_menuList_to_addMenuItem,
                    Bundle().apply { putInt("item_id", item.id) }
                )
            },
            onToggle = { item -> toggleItem(item) },
            onDelete = { item -> confirmDelete(item) }
        )
    }

    private fun confirmDelete(item: MenuItem) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Item")
            .setMessage("Are you sure you want to delete \"${item.name}\"?")
            .setPositiveButton("Delete") { _, _ -> deleteItem(item) }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun deleteItem(item: MenuItem) {
        lifecycleScope.launch {
            try {
                val resp = repo.deleteMenuItem(item.id)
                if (resp.isSuccessful) {
                    Toast.makeText(requireContext(), "Item deleted successfully", Toast.LENGTH_SHORT).show()
                    loadData()
                } else {
                    val error = resp.errorBody()?.string() ?: "Unknown error"
                    Toast.makeText(requireContext(), "Failed to delete: $error", Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun toggleItem(item: MenuItem) {
        lifecycleScope.launch {
            try {
                repo.toggleMenuItem(item.id)
                loadData()
            } catch (e: Exception) {}
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── MENU ITEMS ADAPTER ──────────────
class MenuItemsAdapter(
    private val items: List<MenuItem>,
    private val onItemClick: (MenuItem) -> Unit,
    private val onToggle: (MenuItem) -> Unit,
    private val onDelete: (MenuItem) -> Unit
) : RecyclerView.Adapter<MenuItemsAdapter.VH>() {

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvName: TextView = view.findViewById(R.id.tv_item_name)
        val tvPrice: TextView = view.findViewById(R.id.tv_item_price)
        val tvOriginalPrice: TextView = view.findViewById(R.id.tv_original_price)
        val tvDiscountTag: TextView = view.findViewById(R.id.tv_discount_tag)
        val tvCategory: TextView = view.findViewById(R.id.tv_item_category)
        val switchAvailable: Switch = view.findViewById(R.id.switch_available)
        val ivImage: ImageView = view.findViewById(R.id.iv_item_image)
        val btnDelete: View = view.findViewById(R.id.btn_delete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_menu_item, parent, false))

    override fun getItemCount() = items.size

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.tvName.text = item.name
        
        if (item.discountPrice != null && item.discountPrice > 0) {
            holder.tvPrice.text = "₹${item.discountPrice}"
            holder.tvOriginalPrice.apply {
                visibility = View.VISIBLE
                text = "₹${item.price}"
                paintFlags = paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
            }
            val pct = (((item.price.toDouble() - item.discountPrice) / item.price.toDouble()) * 100).toInt()
            holder.tvDiscountTag.apply {
                visibility = View.VISIBLE
                text = "$pct% OFF"
            }
        } else {
            holder.tvPrice.text = "₹${item.price}"
            holder.tvOriginalPrice.visibility = View.GONE
            holder.tvDiscountTag.visibility = View.GONE
        }
        
        holder.tvCategory.text = item.categoryName.ifEmpty { "No category" }
        holder.switchAvailable.isChecked = item.isAvailable
        holder.itemView.setOnClickListener { onItemClick(item) }
        holder.switchAvailable.setOnClickListener { onToggle(item) }
        holder.btnDelete.setOnClickListener { onDelete(item) }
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
    private val repo by lazy { AppRepository(requireContext()) }
    private val icons = listOf("🍽️","🥗","🍛","🍖","🍹","🍰","🫓","🍿","🍜","🥤","☕","🍕")
    private var categoryId: Int = -1

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentCreateCategoryBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        categoryId = arguments?.getInt("category_id") ?: -1
        val initialName = arguments?.getString("category_name") ?: ""
        val initialIcon = arguments?.getString("category_icon") ?: "🍽️"
        
        b.btnBack.setOnClickListener { findNavController().navigateUp() }

        if (categoryId != -1) {
            b.tvTitle.text = "Edit Category"
            b.btnCreate.text = "Update Category"
            b.etCategoryName.setText(initialName)
            b.btnDelete.visibility = View.VISIBLE
            b.btnDelete.setOnClickListener {
                AlertDialog.Builder(requireContext())
                    .setTitle("Delete Category")
                    .setMessage("Are you sure you want to delete \"$initialName\"? Items in this category will remain but may lose their grouping.")
                    .setPositiveButton("Delete") { _, _ ->
                        lifecycleScope.launch {
                            try {
                                val resp = repo.deleteCategory(categoryId)
                                if (resp.isSuccessful) findNavController().navigateUp()
                            } catch (e: Exception) {}
                        }
                    }
                    .setNegativeButton("Cancel", null)
                    .show()
            }
        }

        var selectedIcon = initialIcon
        icons.forEach { icon ->
            val chip = com.google.android.material.chip.Chip(requireContext()).apply {
                text = icon; isCheckable = true; isChecked = (icon == initialIcon)
                setOnCheckedChangeListener { _, checked -> if (checked) selectedIcon = icon }
            }
            b.chipGroupIcons.addView(chip)
        }

        b.btnCreate.setOnClickListener {
            val name = b.etCategoryName.text.toString().trim()
            if (name.isEmpty()) return@setOnClickListener
            lifecycleScope.launch {
                try {
                    val resp = if (categoryId == -1) repo.createCategory(name, selectedIcon) else repo.updateCategory(categoryId, name, selectedIcon)
                    if (resp.isSuccessful) findNavController().navigateUp()
                } catch (e: Exception) {}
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

    private val imageLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val resultCode = result.resultCode
        val data = result.data
        if (resultCode == android.app.Activity.RESULT_OK) {
            val fileUri = data?.data!!
            handleImageUri(fileUri)
        } else if (resultCode == ImagePicker.RESULT_ERROR) {
            Toast.makeText(requireContext(), ImagePicker.getError(data), Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentAddMenuItemBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.btnPickImage.setOnClickListener { 
            ImagePicker.with(this)
                .crop(4f, 3f)
                .compress(1024)
                .maxResultSize(1080, 1080)
                .createIntent { intent ->
                    imageLauncher.launch(intent)
                }
        }

        val editItemId = arguments?.getInt("item_id", -1).takeIf { it != null && it != -1 }
        
        lifecycleScope.launch {
            try {
                val resp = repo.getCategories()
                if (resp.isSuccessful) {
                    categories = resp.body() ?: emptyList()
                    val names = categories.map { it.name }
                    b.spinnerCategory.adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, names)
                    
                    // If editing, set selection now
                    if (editItemId != null) {
                        lifecycleScope.launch {
                            val itemResp = repo.getMenuItem(editItemId)
                            if (itemResp.isSuccessful && itemResp.body() != null) {
                                val catId = itemResp.body()!!.category
                                val index = categories.indexOfFirst { it.id == catId }
                                if (index != -1) b.spinnerCategory.setSelection(index)
                            }
                        }
                    }
                }
            } catch (e: Exception) {}
        }

        if (editItemId != null) {
            b.tvTitle.text = "Edit Menu Item"
            b.btnSave.text = "Update Item"
            lifecycleScope.launch {
                try {
                    val resp = repo.getMenuItem(editItemId)
                    if (resp.isSuccessful && resp.body() != null) {
                        val item = resp.body()!!
                        b.etName.setText(item.name)
                        b.etPrice.setText(item.price.toString())
                        b.etDescription.setText(item.description)
                        b.etPrepTime.setText(item.prepTime)
                        b.etTags.setText(item.tags.joinToString(", "))
                        b.switchAvailable.isChecked = item.isAvailable
                        
                        // Set spice level
                        val spiceLevels = resources.getStringArray(R.array.spice_levels)
                        val spiceIndex = spiceLevels.indexOf(item.spiceLevel)
                        if (spiceIndex != -1) b.spinnerSpice.setSelection(spiceIndex)

                        // Set item state
                        val stateLevels = resources.getStringArray(R.array.item_states)
                        val stateIndex = stateLevels.indexOf(item.state)
                        if (stateIndex != -1) b.spinnerState.setSelection(stateIndex)

                        // Set category (wait for categories to load if needed)
                        if (categories.isNotEmpty()) {
                            val catIndex = categories.indexOfFirst { it.id == item.category }
                            if (catIndex != -1) b.spinnerCategory.setSelection(catIndex)
                        }

                        // Load image
                        val imageUrl = item.displayImage.ifEmpty { item.imageUrl }
                        if (imageUrl.isNotEmpty()) {
                            Glide.with(this@AddMenuItemFragment).load(imageUrl)
                                .placeholder(R.drawable.ic_food_placeholder).into(b.ivItemPreview)
                        }
                    }
                } catch (e: Exception) {}
            }
        }

        b.btnSave.setOnClickListener {
            val name = b.etName.text.toString()
            val price = b.etPrice.text.toString().toDoubleOrNull() ?: 0.0
            val catId = categories.getOrNull(b.spinnerCategory.selectedItemPosition)?.id
            lifecycleScope.launch {
                try {
                    val prepTime = b.etPrepTime.text.toString().ifEmpty { "15 mins" }
                    val spice = resources.getStringArray(R.array.spice_levels)[b.spinnerSpice.selectedItemPosition]
                    val state = resources.getStringArray(R.array.item_states)[b.spinnerState.selectedItemPosition]
                    val tags = b.etTags.text.toString()
                    val tagsList = tags.split(",").map { it.trim() }.filter { it.isNotEmpty() }
                    val tagsJson = Gson().toJson(tagsList)
                    
                    val resp = if (editItemId != null) {
                        repo.updateMenuItem(editItemId, name, b.etDescription.text.toString(), price.toString(), catId, "", prepTime, spice, state, tagsJson, b.switchAvailable.isChecked, imageFile)
                    } else {
                        repo.createMenuItem(name, b.etDescription.text.toString(), price.toString(), catId, "", prepTime, spice, state, tagsJson, b.switchAvailable.isChecked, imageFile)
                    }
                    if (resp.isSuccessful) {
                        val msg = if (editItemId != null) "Item updated successfully" else "Item created successfully"
                        Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                        findNavController().navigateUp()
                    } else {
                        val errorBody = resp.errorBody()?.string() ?: "Unknown error"
                        Toast.makeText(requireContext(), "Failed: $errorBody", Toast.LENGTH_LONG).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun handleImageUri(uri: android.net.Uri) {
        val inputStream = requireContext().contentResolver.openInputStream(uri)
        val file = File(requireContext().cacheDir, "menu_${System.currentTimeMillis()}.jpg")
        FileOutputStream(file).use { out -> inputStream?.copyTo(out) }
        imageFile = file
        b.ivItemPreview.setImageURI(uri)
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
