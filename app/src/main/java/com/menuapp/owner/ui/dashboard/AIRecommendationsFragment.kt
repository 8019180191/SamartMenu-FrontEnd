package com.menuapp.owner.ui.dashboard

import android.content.res.ColorStateList
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.lifecycle.coroutineScope
import com.menuapp.owner.R
import com.menuapp.owner.data.models.AIInsight
import com.menuapp.owner.databinding.FragmentAiRecommendationsBinding
import com.menuapp.owner.databinding.ItemInsightBinding
import kotlinx.coroutines.launch

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle

class AIRecommendationsFragment : Fragment() {

    private var _binding: FragmentAiRecommendationsBinding? = null
    private val b get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAiRecommendationsBinding.inflate(inflater, container, false)
        return b.root
    }

    private lateinit var repository: com.menuapp.owner.data.repository.AppRepository

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        repository = com.menuapp.owner.data.repository.AppRepository(requireContext())
        
        b.btnBack.setOnClickListener { findNavController().navigateUp() }

        setupRecyclerView()
        loadInsights()
    }

    private fun setupRecyclerView() {
        b.rvInsights.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun loadInsights() {
        b.progressBar.visibility = View.VISIBLE
        b.layoutEmpty.visibility = View.GONE
        
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                try {
                    val response = repository.getAIInsights()
                    b.progressBar.visibility = View.GONE
                    
                    if (response.isSuccessful && response.body() != null) {
                        val insights = response.body()!!.insights
                        if (insights.isEmpty()) {
                            b.layoutEmpty.visibility = View.VISIBLE
                            b.rvInsights.adapter = null
                        } else {
                            b.layoutEmpty.visibility = View.GONE
                            b.rvInsights.adapter = InsightAdapter(insights)
                        }
                    } else {
                        b.layoutEmpty.visibility = View.VISIBLE
                    }
                } catch (e: Exception) {
                    b.progressBar.visibility = View.GONE
                    b.layoutEmpty.visibility = View.VISIBLE
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    inner class InsightAdapter(private var items: List<AIInsight>) : RecyclerView.Adapter<InsightAdapter.VH>() {
        inner class VH(val bi: ItemInsightBinding) : RecyclerView.ViewHolder(bi.root)

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
            val bi = ItemInsightBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            return VH(bi)
        }

        override fun onBindViewHolder(holder: VH, position: Int) {
            val item = items[position]
            val context = holder.itemView.context

            with(holder.bi) {
                tvInsightTitle.text = item.title
                tvImpactTag.text = item.impact
                tvInsightDesc.text = item.description
                tvAiRecommendation.text = item.aiSuggestion
                btnAction.text = item.actionLabel

                // Apply dynamic styling based on type
                when (item.type) {
                    "PRICE_OPTIMIZATION" -> {
                        viewAccent.setBackgroundColor(ContextCompat.getColor(context, R.color.blue_500))
                        ivInsightIcon.setImageResource(R.drawable.ic_insight_tag)
                        cardImpact.setCardBackgroundColor(ContextCompat.getColor(context, R.color.blue_50))
                        tvImpactTag.setTextColor(ContextCompat.getColor(context, R.color.blue_500))
                        btnAction.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(context, R.color.blue_500))
                    }
                    "PROMOTION" -> {
                        viewAccent.setBackgroundColor(ContextCompat.getColor(context, R.color.green_500))
                        ivInsightIcon.setImageResource(R.drawable.ic_insight_tag) // Reusing tag icon or use a star
                        cardImpact.setCardBackgroundColor(ContextCompat.getColor(context, R.color.green_50))
                        tvImpactTag.setTextColor(ContextCompat.getColor(context, R.color.green_500))
                        btnAction.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(context, R.color.green_500))
                    }
                    else -> { // COMBO_OPPORTUNITY or others
                        viewAccent.setBackgroundColor(ContextCompat.getColor(context, R.color.purple_500))
                        ivInsightIcon.setImageResource(R.drawable.ic_insight_combo)
                        cardImpact.setCardBackgroundColor(ContextCompat.getColor(context, R.color.purple_50))
                        tvImpactTag.setTextColor(ContextCompat.getColor(context, R.color.purple_500))
                        btnAction.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(context, R.color.purple_500))
                    }
                }

                btnAction.setOnClickListener {
                    when (item.type) {
                        "PRICE_OPTIMIZATION" -> {
                            val id = (item.data?.get("id") as? Number)?.toInt() ?: return@setOnClickListener
                            val suggestedPrice = (item.data?.get("suggested_price") as? Number)?.toDouble() ?: return@setOnClickListener
                            
                            viewLifecycleOwner.lifecycleScope.launch {
                                try {
                                    val res = repository.updateItemPrice(id, suggestedPrice)
                                    if (res.isSuccessful) {
                                        loadInsights() // Refresh list
                                    }
                                } catch (e: Exception) { e.printStackTrace() }
                            }
                        }
                        "COMBO_OPPORTUNITY" -> {
                            val itemA = (item.data?.get("item_a_id") as? Number)?.toInt() ?: return@setOnClickListener
                            val itemB = (item.data?.get("item_b_id") as? Number)?.toInt() ?: return@setOnClickListener
                            val price = (item.data?.get("suggested_combo_price") as? Number)?.toDouble() ?: return@setOnClickListener
                            
                            viewLifecycleOwner.lifecycleScope.launch {
                                try {
                                    val res = repository.createCombo(itemA, itemB, price)
                                    if (res.isSuccessful) {
                                        loadInsights() // Refresh list
                                    }
                                } catch (e: Exception) { e.printStackTrace() }
                            }
                        }
                        "PROMOTION" -> {
                            val id = (item.data?.get("id") as? Number)?.toInt() ?: return@setOnClickListener
                            val discountPrice = (item.data?.get("suggested_promo_price") as? Number)?.toDouble() ?: return@setOnClickListener
                            
                            viewLifecycleOwner.lifecycleScope.launch {
                                try {
                                    val res = repository.applyPromotion(id, discountPrice, 2) // Default 2 days
                                    if (res.isSuccessful) {
                                        loadInsights() // Refresh list
                                    }
                                } catch (e: Exception) { e.printStackTrace() }
                            }
                        }
                    }
                }

                tvDismiss.setOnClickListener {
                    // Just removing from list locally for now as there's no "dismiss" API
                    val newList = items.toMutableList()
                    newList.removeAt(holder.adapterPosition)
                    (b.rvInsights.adapter as? InsightAdapter)?.updateList(newList)
                }
            }
        }

        fun updateList(newList: List<AIInsight>) {
            items = newList
            notifyDataSetChanged()
        }

        override fun getItemCount() = items.size
    }
}
