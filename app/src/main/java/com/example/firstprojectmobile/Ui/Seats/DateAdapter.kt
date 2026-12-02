package com.example.firstprojectmobile.Ui.Seats

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.Data.Model.ShowDate
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.ItemDatePillBinding



class DateAdapter(
    private val dates: List<ShowDate>,
    private val onDateSelected: (ShowDate) -> Unit
) : RecyclerView.Adapter<DateAdapter.DateViewHolder>() {

    private var selectedPosition = dates.indexOfFirst { it.isSelected }.let { if (it >= 0) it else 0 }

    inner class DateViewHolder(
        private val binding: ItemDatePillBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(date: ShowDate, isSelected: Boolean) {
            binding.tvDayOfWeek.text = date.dayOfWeek
            binding.tvDayNumber.text = date.dayNumber.toString()
            binding.tvMonth.text = date.month

            val context = binding.root.context
            if (isSelected) {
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
                val newPos = bindingAdapterPosition
                if (newPos == RecyclerView.NO_ID.toInt() || newPos == selectedPosition) return@setOnClickListener

                val prevPos = selectedPosition
                selectedPosition = newPos

                notifyItemChanged(prevPos)
                notifyItemChanged(newPos)

                onDateSelected(date)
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
        holder.bind(dates[position], position == selectedPosition)
    }

    override fun getItemCount(): Int = dates.size
}
