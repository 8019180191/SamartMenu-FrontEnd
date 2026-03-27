package com.menuapp.owner.ui.dashboard

import android.graphics.BitmapFactory
import android.os.Bundle
import android.util.Base64
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter
import com.menuapp.owner.R
import com.menuapp.owner.data.repository.AppRepository
import com.menuapp.owner.databinding.FragmentGenerateQrBinding
import com.menuapp.owner.databinding.FragmentPeakHoursBinding
import com.menuapp.owner.databinding.FragmentPopularDishesBinding
import com.menuapp.owner.databinding.FragmentSalesAnalyticsBinding
import kotlinx.coroutines.launch

// ─────────────── GENERATE QR ─────────────────────
class GenerateQRFragment : Fragment() {
    private var _b: FragmentGenerateQrBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentGenerateQrBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val resp = repo.generateQR()
                if (resp.isSuccessful && resp.body() != null) {
                    val data = resp.body()!!
                    b.tvMenuUrl.text = data.menuUrl
                    val base64 = data.qrImageBase64.removePrefix("data:image/png;base64,")
                    val bytes = Base64.decode(base64, Base64.DEFAULT)
                    val bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
                    b.ivQrCode.setImageBitmap(bitmap)

                    b.btnCopyUrl.setOnClickListener {
                        val clipboard = requireContext().getSystemService(android.content.Context.CLIPBOARD_SERVICE)
                                as android.content.ClipboardManager
                        clipboard.setPrimaryClip(android.content.ClipData.newPlainText("Menu URL", data.menuUrl))
                        Toast.makeText(requireContext(), "URL copied!", Toast.LENGTH_SHORT).show()
                    }
                    b.btnShare.setOnClickListener {
                        val intent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(android.content.Intent.EXTRA_TEXT, "Scan to view our menu: ${data.menuUrl}")
                        }
                        startActivity(android.content.Intent.createChooser(intent, "Share Menu URL"))
                    }
                } else {
                    Toast.makeText(requireContext(), "Failed to generate QR", Toast.LENGTH_SHORT).show()
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Error: ${e.message}", Toast.LENGTH_LONG).show()
            } finally {
                b.progressBar.visibility = View.GONE
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── SALES ANALYTICS ─────────────────
class SalesAnalyticsFragment : Fragment() {
    private var _b: FragmentSalesAnalyticsBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentSalesAnalyticsBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        b.btnPopularDishes.setOnClickListener { findNavController().navigate(R.id.action_salesAnalytics_to_popularDishes) }
        b.btnPeakHours.setOnClickListener { findNavController().navigate(R.id.action_salesAnalytics_to_peakHours) }

        var period = "week"
        b.btnWeek.setOnClickListener { period = "week"; loadAnalytics(period) }
        b.btnMonth.setOnClickListener { period = "month"; loadAnalytics(period) }
        loadAnalytics(period)
    }

    private fun loadAnalytics(period: String) {
        b.progressBar.visibility = View.VISIBLE
        lifecycleScope.launch {
            try {
                val resp = repo.getSalesAnalytics(period)
                if (resp.isSuccessful && resp.body() != null) {
                    val salesData = resp.body()!!.data
                    val entries = salesData.mapIndexed { idx, d -> Entry(idx.toFloat(), d.revenue.toFloat()) }
                    val labels = salesData.map { it.date }
                    val totalRev = salesData.sumOf { it.revenue }
                    val totalOrd = salesData.sumOf { it.orders }
                    b.tvTotalRevenue.text = "₹${String.format("%.0f", totalRev)}"
                    b.tvTotalOrders.text = "$totalOrd orders"

                    val lineDataSet = LineDataSet(entries, "Revenue (₹)").apply {
                        color = resources.getColor(R.color.red_primary, null)
                        setCircleColor(resources.getColor(R.color.red_primary, null))
                        lineWidth = 2.5f
                        circleRadius = 4f
                        setDrawFilled(true)
                        fillColor = resources.getColor(R.color.red_light, null)
                        mode = LineDataSet.Mode.CUBIC_BEZIER
                    }
                    b.lineChart.apply {
                        data = LineData(lineDataSet)
                        xAxis.apply {
                            valueFormatter = IndexAxisValueFormatter(labels)
                            position = XAxis.XAxisPosition.BOTTOM
                            granularity = 1f
                            setDrawGridLines(false)
                            labelRotationAngle = -30f
                        }
                        axisRight.isEnabled = false
                        description.isEnabled = false
                        animateX(800)
                        invalidate()
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Failed to load analytics", Toast.LENGTH_SHORT).show()
            } finally {
                b.progressBar.visibility = View.GONE
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── POPULAR DISHES ──────────────────
class PopularDishesFragment : Fragment() {
    private var _b: FragmentPopularDishesBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentPopularDishesBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        lifecycleScope.launch {
            try {
                val resp = repo.getPopularDishes()
                if (resp.isSuccessful && resp.body() != null) {
                    val allDishes = resp.body()!!.dishes
                    if (allDishes.isEmpty()) {
                        Toast.makeText(requireContext(), "No order data yet", Toast.LENGTH_SHORT).show()
                        return@launch
                    }
                    // Show only top 5 dishes for a clean look
                    val dishes = allDishes.take(5)
                    val entries = dishes.mapIndexed { idx, d -> BarEntry(idx.toFloat(), d.totalOrders.toFloat()) }
                    val labels = dishes.map {
                        if (it.name.length > 10) it.name.take(10) + "…" else it.name
                    }
                    val dataSet = BarDataSet(entries, "").apply {
                        color = resources.getColor(R.color.red_primary, null)
                        valueTextSize = 12f
                        valueFormatter = object : com.github.mikephil.charting.formatter.ValueFormatter() {
                            override fun getFormattedValue(value: Float): String {
                                return value.toInt().toString()
                            }
                        }
                    }
                    b.barChart.apply {
                        data = BarData(dataSet).apply {
                            barWidth = 0.5f
                        }
                        xAxis.apply {
                            valueFormatter = IndexAxisValueFormatter(labels)
                            position = XAxis.XAxisPosition.BOTTOM
                            setDrawGridLines(false)
                            setDrawAxisLine(false)
                            granularity = 1f
                            labelRotationAngle = 0f
                            textSize = 11f
                            yOffset = 8f
                            labelCount = dishes.size
                        }
                        axisLeft.apply {
                            setDrawGridLines(false)
                            setDrawAxisLine(false)
                            setDrawLabels(false)
                            axisMinimum = 0f
                        }
                        axisRight.isEnabled = false
                        description.isEnabled = false
                        legend.isEnabled = false
                        setFitBars(true)
                        setTouchEnabled(false)
                        setExtraOffsets(8f, 16f, 8f, 16f)
                        animateY(800)
                        invalidate()
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Failed to load dishes", Toast.LENGTH_SHORT).show()
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}

// ─────────────── PEAK HOURS ──────────────────────
class PeakHoursFragment : Fragment() {
    private var _b: FragmentPeakHoursBinding? = null
    private val b get() = _b!!
    private val repo by lazy { AppRepository(requireContext()) }

    override fun onCreateView(i: LayoutInflater, c: ViewGroup?, s: Bundle?) =
        FragmentPeakHoursBinding.inflate(i, c, false).also { _b = it }.root

    override fun onViewCreated(v: View, s: Bundle?) {
        super.onViewCreated(v, s)
        b.btnBack.setOnClickListener { findNavController().navigateUp() }
        lifecycleScope.launch {
            try {
                val resp = repo.getPeakHours()
                if (resp.isSuccessful && resp.body() != null) {
                    val hourly = resp.body()!!.hourlyData
                    val entries = hourly.mapIndexed { idx, h -> BarEntry(idx.toFloat(), h.orders.toFloat()) }
                    val labels = hourly.map { it.hour }
                    val dataSet = BarDataSet(entries, "Orders by Hour").apply {
                        color = resources.getColor(R.color.orange_accent, null)
                    }
                    b.barChart.apply {
                        data = BarData(dataSet)
                        xAxis.apply {
                            valueFormatter = IndexAxisValueFormatter(labels)
                            position = XAxis.XAxisPosition.BOTTOM
                            setDrawGridLines(false)
                            granularity = 1f
                            labelRotationAngle = -45f
                        }
                        axisRight.isEnabled = false
                        description.isEnabled = false
                        animateY(800)
                        invalidate()
                    }
                }
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Failed to load peak hours", Toast.LENGTH_SHORT).show()
            }
        }
    }
    override fun onDestroyView() { super.onDestroyView(); _b = null }
}
