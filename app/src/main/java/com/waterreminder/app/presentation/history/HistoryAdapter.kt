package com.waterreminder.app.presentation.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.waterreminder.app.databinding.ItemHistoryBinding
import com.waterreminder.app.domain.model.DailySummary

class HistoryAdapter : ListAdapter<DailySummary, HistoryAdapter.ViewHolder>(DiffCallback) {

    inner class ViewHolder(private val binding: ItemHistoryBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(item: DailySummary) {
            binding.tvDate.text = item.date
            binding.tvTotal.text = "${item.totalMl} / ${item.goalMl} ml"
            binding.tvStatus.text = if (item.completed) "✅ Đạt mục tiêu" else "⏳ Chưa đạt"
            val percent = if (item.goalMl > 0) (item.totalMl * 100 / item.goalMl).coerceAtMost(100) else 0
            binding.progressBar.progress = percent
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(getItem(position))

    object DiffCallback : DiffUtil.ItemCallback<DailySummary>() {
        override fun areItemsTheSame(a: DailySummary, b: DailySummary) = a.date == b.date
        override fun areContentsTheSame(a: DailySummary, b: DailySummary) = a == b
    }
}

