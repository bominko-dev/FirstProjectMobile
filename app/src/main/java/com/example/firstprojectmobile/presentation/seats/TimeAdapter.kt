package com.example.firstprojectmobile.presentation.seats

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.ItemTimePillBinding
import com.example.firstprojectmobile.domain.model.ShowTime

class TimeAdapter(
    private val onTimeSelected: (ShowTime) -> Unit
) : ListAdapter<ShowTime, TimeAdapter.TimeViewHolder>(TimeDiffCallback()) {

    inner class TimeViewHolder(
        private val binding: ItemTimePillBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(time: ShowTime) {
            binding.tvTime.text = time.time

            val context = binding.root.context
            if (time.isSelected) {
                binding.tvTime.setBackgroundResource(R.drawable.bg_pill_selected)
                binding.tvTime.setTextColor(ContextCompat.getColor(context, R.color.color_text_primary))
            } else {
                binding.tvTime.setBackgroundResource(R.drawable.bg_pill_default)
                binding.tvTime.setTextColor(ContextCompat.getColor(context, R.color.color_text_secondary))
            }

            binding.tvTime.setOnClickListener {
                if (!time.isSelected) {
                    onTimeSelected(time)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TimeViewHolder {
        val binding = ItemTimePillBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TimeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TimeViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class TimeDiffCallback : DiffUtil.ItemCallback<ShowTime>() {
        override fun areItemsTheSame(oldItem: ShowTime, newItem: ShowTime) = oldItem.time == newItem.time
        override fun areContentsTheSame(oldItem: ShowTime, newItem: ShowTime) = oldItem == newItem
    }
}
