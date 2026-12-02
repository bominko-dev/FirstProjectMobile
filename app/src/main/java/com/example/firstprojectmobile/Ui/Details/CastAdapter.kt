package com.example.firstprojectmobile.Ui.Details

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.Data.Model.Cast
import com.example.firstprojectmobile.databinding.ItemCastMemberBinding

class CastAdapter(
    private val castList: List<Cast>
) : RecyclerView.Adapter<CastAdapter.CastViewHolder>() {
    inner class CastViewHolder(
        private val binding: ItemCastMemberBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(cast: Cast) {
            binding.ivCastPhoto.setImageResource(cast.photoRes)
            binding.tvCastName.text = cast.name
            binding.tvCastRole.text = cast.role
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CastViewHolder {
        val binding = ItemCastMemberBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CastViewHolder(binding)
    }
    override fun onBindViewHolder(holder: CastViewHolder, position: Int) {
        holder.bind(castList[position])
    }
    override fun getItemCount(): Int = castList.size
}