package com.example.firstprojectmobile.presentation.seats

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.ItemSeatBinding
import com.example.firstprojectmobile.domain.model.Seat
import com.example.firstprojectmobile.domain.model.SeatState

class SeatAdapter(
    private val onSeatClicked: (Seat) -> Unit
) : ListAdapter<Seat, SeatAdapter.SeatViewHolder>(SeatDiffCallback()) {

    inner class SeatViewHolder(
        private val binding: ItemSeatBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(seat: Seat) {
            val iconRes = when (seat.state) {
                SeatState.AVAILABLE -> R.drawable.seat_avaliable
                SeatState.SELECTED -> R.drawable.seat_selected
                SeatState.RESERVED -> R.drawable.seat_reserved
            }
            binding.viewSeat.setImageResource(iconRes)
            binding.root.setOnClickListener {
                if (seat.state != SeatState.RESERVED) {
                    onSeatClicked(seat)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SeatViewHolder {
        val binding = ItemSeatBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SeatViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SeatViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class SeatDiffCallback : DiffUtil.ItemCallback<Seat>() {
        override fun areItemsTheSame(oldItem: Seat, newItem: Seat) =
            oldItem.row == newItem.row && oldItem.col == newItem.col

        override fun areContentsTheSame(oldItem: Seat, newItem: Seat) = oldItem == newItem
    }
}
