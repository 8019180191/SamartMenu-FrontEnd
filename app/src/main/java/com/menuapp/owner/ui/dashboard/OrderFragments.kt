package com.menuapp.owner.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.menuapp.owner.R
import com.menuapp.owner.data.models.Order
import com.menuapp.owner.data.models.OrderItem
import com.menuapp.owner.data.repository.AppRepository
import com.menuapp.owner.databinding.FragmentOrderDetailBinding
import com.menuapp.owner.databinding.FragmentOrderHistoryBinding
import com.menuapp.owner.databinding.FragmentOrdersListBinding
import kotlinx.coroutines.launch

// ─────────────── ORDERS LIST ────────────────────────
class OrdersListFragment : Fragment() {
    private var _b: FragmentOrdersListBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentOrdersListBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.btnHistory.setOnClickListener { findNavController().navigate(R.id.action_ordersList_to_orderHistory) }
        b.rvOrders.layoutManager = LinearLayoutManager(requireContext())
        b.swipeRefresh.setOnRefreshListener { loadOrders() }
        loadOrders()
    }

    private fun loadOrders() {
        lifecycleScope.launch {
            try {
                val resp = repo.getOrders()
                if (resp.isSuccessful) {
                    val orders = resp.body() ?: emptyList()
                    b.tvEmpty.visibility = if (orders.isEmpty()) View.VISIBLE else View.GONE
                    b.rvOrders.adapter = OrdersAdapter(orders) { order ->
                        findNavController().navigate(
                            R.id.action_ordersList_to_orderDetail,
                            Bundle().apply { putInt("order_id", order.id) }
                        )
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Failed to load orders", Toast.LENGTH_SHORT).show()
            } finally {
                b.swipeRefresh.isRefreshing = false
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── ORDERS ADAPTER ─────────────────────
class OrdersAdapter(
    private val orders: List<Order>,
    private val onClick: (Order) -> Unit
) : RecyclerView.Adapter<OrdersAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvOrderId: TextView = v.findViewById(R.id.tv_order_id)
        val tvTable: TextView = v.findViewById(R.id.tv_table)
        val tvItems: TextView = v.findViewById(R.id.tv_items)
        val tvTotal: TextView = v.findViewById(R.id.tv_total)
        val tvStatus: TextView = v.findViewById(R.id.tv_status)
        val tvTime: TextView = v.findViewById(R.id.tv_time)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_order, parent, false))

    override fun getItemCount() = orders.size

    override fun onBindViewHolder(holder: VH, pos: Int) {
        val o = orders[pos]
        holder.tvOrderId.text = "#${o.id}"
        holder.tvTable.text = "Table ${o.tableNumber}"
        holder.tvItems.text = o.items.take(3).joinToString(", ") { "${it.quantity}× ${it.name}" }
        holder.tvTotal.text = "₹${String.format("%.0f", o.total)}"
        holder.tvStatus.text = o.status
        val bgColor = when (o.status) {
            "Received" -> R.color.status_received_bg
            "Preparing" -> R.color.status_preparing_bg
            "Ready" -> R.color.status_ready_bg
            "Served" -> R.color.status_served_bg
            "Cancelled" -> R.color.status_cancelled_bg
            else -> R.color.status_completed_bg
        }
        holder.tvStatus.setBackgroundResource(bgColor)
        val parts = o.placedAt.split("T")
        holder.tvTime.text = if (parts.size >= 2) parts[1].take(5) else o.placedAt
        holder.itemView.setOnClickListener { onClick(o) }
    }
}

// ─────────────── ORDER DETAIL ─────────────────────
class OrderDetailFragment : Fragment() {
    private var _b: FragmentOrderDetailBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentOrderDetailBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        val orderId = arguments?.getInt("order_id") ?: return
        loadOrder(orderId)
    }

    private fun loadOrder(id: Int) {
        b.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val resp = repo.getOrder(id)
                if (resp.isSuccessful && resp.body() != null) {
                    val order = resp.body()!!
                    b.tvOrderId.text = "Order #${order.id}"
                    b.tvTable.text = "Table ${order.tableNumber} · ${order.qrType}"
                    b.tvStatus.text = order.status
                    b.tvTotal.text = "₹${String.format("%.0f", order.total)}"
                    b.tvPayment.text = order.paymentMethod
                    if (order.customerNotes.isNotEmpty()) {
                        b.tvNotes.text = "📝 ${order.customerNotes}"
                        b.tvNotes.visibility = View.VISIBLE
                    }
                    b.layoutOrderItems.removeAllViews()
                    order.items.forEach { item ->
                        b.layoutOrderItems.addView(createItemRow(item))
                    }
                    setupStatusButtons(order)
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Failed to load order", Toast.LENGTH_SHORT).show()
            } finally {
                b.progressBar.visibility = View.GONE
            }
        }
    }

    private fun createItemRow(item: OrderItem): View {
        return TextView(requireContext()).apply {
            text = "${item.quantity}× ${item.name}  →  ₹${String.format("%.0f", item.subtotal)}"
            textSize = 14f
            setPadding(0, 8, 0, 8)
        }
    }

    private fun setupStatusButtons(order: Order) {
        val statuses = listOf("Received", "Preparing", "Ready", "Served", "Completed")
        val idx = statuses.indexOf(order.status)
        val nextStatus = if (idx in 0 until statuses.size - 1) statuses[idx + 1] else null

        b.btnUpdateStatus.visibility = if (nextStatus != null) View.VISIBLE else View.GONE
        nextStatus?.let { next ->
            b.btnUpdateStatus.text = "Mark as $next"
            b.btnUpdateStatus.setOnClickListener {
                lifecycleScope.launch {
                    try {
                        val resp = repo.updateOrderStatus(order.id, next)
                        if (resp.isSuccessful) {
                            Toast.makeText(requireContext(), "Status updated to $next", Toast.LENGTH_SHORT).show()
                            findNavController().navigateUp()
                        }
                    } catch (e: Exception) {
                        Toast.makeText(requireContext(), "Failed to update status", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        b.btnCancel.visibility = if (order.status == "Completed" || order.status == "Cancelled") View.GONE else View.VISIBLE
        b.btnCancel.setOnClickListener {
            lifecycleScope.launch {
                try {
                    val resp = repo.updateOrderStatus(order.id, "Cancelled")
                    if (resp.isSuccessful) {
                        Toast.makeText(requireContext(), "Order cancelled", Toast.LENGTH_SHORT).show()
                        findNavController().navigateUp()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Failed to cancel", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── ORDER HISTORY ─────────────────────
class OrderHistoryFragment : Fragment() {
    private var _b: FragmentOrderHistoryBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentOrderHistoryBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.rvOrders.layoutManager = LinearLayoutManager(requireContext())
        lifecycleScope.launch {
            try {
                val resp = repo.getOrderHistory()
                if (resp.isSuccessful) {
                    val orders = resp.body() ?: emptyList()
                    b.tvEmpty.visibility = if (orders.isEmpty()) View.VISIBLE else View.GONE
                    b.rvOrders.adapter = OrdersAdapter(orders) { _ -> }
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Failed to load history", Toast.LENGTH_SHORT).show()
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
