package com.menuapp.owner.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.menuapp.owner.R
import com.menuapp.owner.databinding.FragmentNotificationsBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class AppNotification(
    val id: Long,
    val icon: String,
    val title: String,
    val body: String,
    val timestamp: Long,
    var isRead: Boolean = false
)

class NotificationsFragment : Fragment() {
    private var _b: FragmentNotificationsBinding? = null
    private val b get() = _b!!

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentNotificationsBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }

        // Load notifications from SharedPreferences
        val prefs = requireContext().getSharedPreferences("notifications", android.content.Context.MODE_PRIVATE)
        val stored = prefs.getStringSet("notif_list", emptySet())?.toMutableList() ?: mutableListOf()

        // Also add some example system notifications if none exist
        val notifications = mutableListOf<AppNotification>()

        // Parse stored notifications (format: id|icon|title|body|timestamp|read)
        stored.forEach { raw ->
            val parts = raw.split("|")
            if (parts.size >= 6) {
                notifications.add(AppNotification(
                    id = parts[0].toLongOrNull() ?: 0,
                    icon = parts[1],
                    title = parts[2],
                    body = parts[3],
                    timestamp = parts[4].toLongOrNull() ?: 0,
                    isRead = parts[5] == "true"
                ))
            }
        }
        notifications.sortByDescending { it.timestamp }

        if (notifications.isEmpty()) {
            b.layoutEmpty.visibility = View.VISIBLE
            b.rvNotifications.visibility = View.GONE
            b.btnClearAll.visibility = View.GONE
        } else {
            b.layoutEmpty.visibility = View.GONE
            b.rvNotifications.visibility = View.VISIBLE
            b.rvNotifications.layoutManager = LinearLayoutManager(requireContext())
            b.rvNotifications.adapter = NotificationsAdapter(notifications)

            b.btnClearAll.setOnClickListener {
                prefs.edit().remove("notif_list").apply()
                notifications.clear()
                b.layoutEmpty.visibility = View.VISIBLE
                b.rvNotifications.visibility = View.GONE
                b.btnClearAll.visibility = View.GONE
                Toast.makeText(requireContext(), "All notifications cleared", Toast.LENGTH_SHORT).show()
            }
        }

        // Mark all as read
        val updated = mutableSetOf<String>()
        notifications.forEach { n ->
            n.isRead = true
            updated.add("${n.id}|${n.icon}|${n.title}|${n.body}|${n.timestamp}|true")
        }
        if (updated.isNotEmpty()) prefs.edit().putStringSet("notif_list", updated).apply()
    }

    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

class NotificationsAdapter(private val list: MutableList<AppNotification>) :
    RecyclerView.Adapter<NotificationsAdapter.VH>() {

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val tvIcon: TextView = v.findViewById(R.id.tv_icon)
        val tvTitle: TextView = v.findViewById(R.id.tv_title)
        val tvBody: TextView = v.findViewById(R.id.tv_body)
        val tvTime: TextView = v.findViewById(R.id.tv_time)
        val viewUnread: View = v.findViewById(R.id.view_unread)
    }

    override fun onCreateViewHolder(parent: ViewGroup, vt: Int): VH =
        VH(LayoutInflater.from(parent.context).inflate(R.layout.item_notification, parent, false))

    override fun getItemCount() = list.size

    override fun onBindViewHolder(h: VH, pos: Int) {
        val n = list[pos]
        h.tvIcon.text = n.icon
        h.tvTitle.text = n.title
        h.tvBody.text = n.body
        h.tvTime.text = formatTime(n.timestamp)
        h.viewUnread.visibility = if (n.isRead) View.GONE else View.VISIBLE
    }

    private fun formatTime(ts: Long): String {
        val now = System.currentTimeMillis()
        val diff = now - ts
        return when {
            diff < 60_000 -> "Just now"
            diff < 3_600_000 -> "${diff / 60_000} min ago"
            diff < 86_400_000 -> "${diff / 3_600_000}h ago"
            else -> SimpleDateFormat("dd MMM", Locale.getDefault()).format(Date(ts))
        }
    }
}

// Helper to save a notification (call this from anywhere when something notable happens)
object NotificationHelper {
    fun save(context: android.content.Context, icon: String, title: String, body: String) {
        val prefs = context.getSharedPreferences("notifications", android.content.Context.MODE_PRIVATE)
        val stored = prefs.getStringSet("notif_list", emptySet())?.toMutableSet() ?: mutableSetOf()
        val id = System.currentTimeMillis()
        stored.add("$id|$icon|$title|$body|$id|false")
        prefs.edit().putStringSet("notif_list", stored).apply()
    }
}
