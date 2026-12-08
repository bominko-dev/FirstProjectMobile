package com.example.firstprojectmobile.presentation.seats

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.ItemDatePillBinding
import com.example.firstprojectmobile.domain.model.ShowDate

class DateAdapter(
    private val onDateSelected: (ShowDate) -> Unit
) : ListAdapter<ShowDate, DateAdapter.DateViewHolder>(DateDiffCallback()) {

    inner class DateViewHolder(
        private val binding: ItemDatePillBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(date: ShowDate) {
            binding.tvDayOfWeek.text = date.dayOfWeek
            binding.tvDayNumber.text = date.dayNumber.toString()
            binding.tvMonth.text = date.month

            val context = binding.root.context
            if (date.isSelected) {
                binding.layoutDatePill.setBackgroundResource(R.drawable.bg_pill_selected)
                binding.tvDayOfWeek.setTextColor(ContextCompat.getColor(context, R.color.color_text_primary))
                binding.tvDayNumber.setTextColor(ContextCompat.getColor(context, R.color.color_text_primary))
                binding.tvMonth.setTextColor(ContextCompat.getColor(context, R.color.color_text_primary))
            } else {
                binding.layoutDatePill.setBackgroundResource(R.drawable.bg_pill_default)
                binding.tvDayOfWeek.setTextColor(ContextCompat.getColor(context, R.color.color_text_secondary))
                binding.tvDayNumber.setTextColor(ContextCompat.getColor(context, R.color.color_text_primary))
                binding.tvMonth.setTextColor(ContextCompat.getColor(context, R.color.color_text_secondary))
            }

            binding.layoutDatePill.setOnClickListener {
                if (!date.isSelected) {
                    onDateSelected(date)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DateViewHolder {
        val binding = ItemDatePillBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return DateViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DateViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class DateDiffCallback : DiffUtil.ItemCallback<ShowDate>() {
        override fun areItemsTheSame(oldItem: ShowDate, newItem: ShowDate) = oldItem.key == newItem.key
        override fun areContentsTheSame(oldItem: ShowDate, newItem: ShowDate) = oldItem == newItem
    }
}
