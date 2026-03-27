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
import com.menuapp.owner.data.models.OwnerNotification
import com.menuapp.owner.data.repository.AppRepository
import com.menuapp.owner.databinding.FragmentNotificationsBinding
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

class NotificationsFragment : Fragment() {
    private var _b: FragmentNotificationsBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }
    private val notifications = mutableListOf<OwnerNotification>()

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentNotificationsBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }

        b.btnClearAll.setOnClickListener {
            lifecycleScope.launch {
                try {
                    val resp = repo.clearAllNotifications()
                    if (resp.isSuccessful) {
                        notifications.clear()
                        updateUI()
                        Toast.makeText(requireContext(), "All notifications cleared", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: Exception) {
                    Toast.makeText(requireContext(), "Failed to clear", Toast.LENGTH_SHORT).show()
                }
            }
        }

        loadNotifications()
    }

    private fun loadNotifications() {
        lifecycleScope.launch {
            try {
                val resp = repo.getNotifications()
                if (resp.isSuccessful && resp.body() != null) {
                    notifications.clear()
                    notifications.addAll(resp.body()!!)
                    updateUI()
                    // Mark all as read
                    if (notifications.any { !it.isRead }) {
                        repo.markAllRead()
                    }
                } else {
                    val errorMsg = resp.errorBody()?.string() ?: "Unknown error"
                    Toast.makeText(requireContext(), "Error: $errorMsg", Toast.LENGTH_LONG).show()
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Connection error: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun updateUI() {
        if (notifications.isEmpty()) {
            b.layoutEmpty.visibility = View.VISIBLE
            b.rvNotifications.visibility = View.GONE
            b.btnClearAll.visibility = View.GONE
        } else {
            b.layoutEmpty.visibility = View.GONE
            b.rvNotifications.visibility = View.VISIBLE
            b.btnClearAll.visibility = View.VISIBLE
            b.rvNotifications.layoutManager = LinearLayoutManager(requireContext())
            b.rvNotifications.adapter = NotificationsAdapter(notifications) { id, position ->
                deleteNotification(id, position)
            }
        }
    }

    private fun deleteNotification(id: Int, position: Int) {
        lifecycleScope.launch {
            try {
                val resp = repo.deleteNotification(id)
                if (resp.isSuccessful) {
                    notifications.removeAt(position)
                    b.rvNotifications.adapter?.notifyItemRemoved(position)
                    if (notifications.isEmpty()) updateUI()
                }
            } catch (_: Exception) {}
        }
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

class NotificationsAdapter(
    private val list: MutableList<OwnerNotification>,
    private val onDelete: (Int, Int) -> Unit
) : RecyclerView.Adapter<NotificationsAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvIcon: TextView = v.findViewById(R.id.tv_icon)
        val tvTitle: TextView = v.findViewById(R.id.tv_title)
        val tvBody: TextView = v.findViewById(R.id.tv_body)
        val tvTime: TextView = v.findViewById(R.id.tv_time)
        val viewUnread: View = v.findViewById(R.id.view_unread)
        val btnDelete: View = v.findViewById(R.id.btn_delete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, vt: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_notification, parent, false))

    override fun getItemCount() = list.size

    override fun onBindViewHolder(h: VH, pos: Int) {
        val n = list[pos]
        h.tvIcon.text = n.icon
        h.tvTitle.text = n.title
        h.tvBody.text = n.body
        h.tvTime.text = formatTime(n.createdAt)
        h.viewUnread.visibility = if (n.isRead) View.GONE else View.VISIBLE

        h.btnDelete.setOnClickListener {
            val currentPos = h.adapterPosition
            if (currentPos != RecyclerView.NO_POSITION) {
                onDelete(n.id, currentPos)
            }
        }
    }

    private fun formatTime(isoString: String): String {
        return try {
            val sdf = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
            sdf.timeZone = TimeZone.getTimeZone("UTC")
            val date = sdf.parse(isoString.take(19)) ?: return isoString
            val now = System.currentTimeMillis()
            val diff = now - date.time
            when {
                diff < 60_000 -> "Just now"
                diff < 3_600_000 -> "${diff / 60_000} min ago"
                diff < 86_400_000 -> "${diff / 3_600_000}h ago"
                else -> SimpleDateFormat("dd MMM", Locale.getDefault()).format(date)
            }
        } catch (_: Exception) {
            isoString
        }
    }
}

object NotificationHelper {
    fun save(context: android.content.Context, icon: String, title: String, body: String) {
        // No longer needed — notifications are now created server-side.
        // Kept as a no-op for backward compatibility if referenced elsewhere.
    }
}
