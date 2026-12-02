package com.example.firstprojectmobile.Ui.Seats

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.Data.Model.ShowTime
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.ItemTimePillBinding


class TimeAdapter(
    private val times: List<ShowTime>,
    private val onTimeSelected: (ShowTime) -> Unit
) : RecyclerView.Adapter<TimeAdapter.TimeViewHolder>() {

    private var selectedPosition = times.indexOfFirst { it.isSelected }.let { if (it >= 0) it else 0 }

    inner class TimeViewHolder(
        private val binding: ItemTimePillBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(time: ShowTime, isSelected: Boolean) {
            binding.tvTime.text = time.time

            val context = binding.root.context
            if (isSelected) {
                binding.tvTime.setBackgroundResource(R.drawable.bg_pill_selected)
                binding.tvTime.setTextColor(ContextCompat.getColor(context, R.color.color_text_primary))
            } else {
                binding.tvTime.setBackgroundResource(R.drawable.bg_pill_default)
                binding.tvTime.setTextColor(ContextCompat.getColor(context, R.color.color_text_secondary))
            }

            binding.tvTime.setOnClickListener {
                val newPos = bindingAdapterPosition
                if (newPos == RecyclerView.NO_ID.toInt() || newPos == selectedPosition) return@setOnClickListener

                val prevPos = selectedPosition
                selectedPosition = newPos

                notifyItemChanged(prevPos)
                notifyItemChanged(newPos)

                onTimeSelected(time)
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
        holder.bind(times[position], position == selectedPosition)
    }

    override fun getItemCount(): Int = times.size
}
