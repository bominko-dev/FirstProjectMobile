package com.example.firstprojectmobile.Ui.Seats

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.Data.Model.Seat
import com.example.firstprojectmobile.Data.Model.SeatState
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.ItemSeatBinding

class SeatAdapter(
    private val seats: List<Seat>,
    private val onSeatToggled: (Seat) -> Unit
) : RecyclerView.Adapter<SeatAdapter.SeatViewHolder>() {
    inner class SeatViewHolder(
        private val binding: ItemSeatBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(seat: Seat) {
            val iconRes = when (seat.state) {
                SeatState.AVAILABLE -> R.drawable.seat_avaliable
                SeatState.SELECTED  -> R.drawable.seat_selected
                SeatState.RESERVED  -> R.drawable.seat_reserved
            }
            binding.viewSeat.setImageResource(iconRes)
            binding.root.setOnClickListener {
                if (seat.state == SeatState.RESERVED) return@setOnClickListener
                seat.state = if (seat.state == SeatState.AVAILABLE) {
                    SeatState.SELECTED
                } else {
                    SeatState.AVAILABLE
                }
                notifyItemChanged(bindingAdapterPosition)
                onSeatToggled(seat)
            }
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SeatViewHolder {
        val binding = ItemSeatBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return SeatViewHolder(binding)
    }
    override fun onBindViewHolder(holder: SeatViewHolder, position: Int) {
        holder.bind(seats[position])
    }
    override fun getItemCount(): Int = seats.size
}