package com.example.firstprojectmobile.presentation.detail

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.databinding.ItemCastMemberBinding
import com.example.firstprojectmobile.domain.model.CastMember
import com.example.firstprojectmobile.presentation.common.loadCastAvatar

class CastAdapter : ListAdapter<CastMember, CastAdapter.CastViewHolder>(CastDiffCallback()) {

    inner class CastViewHolder(
        private val binding: ItemCastMemberBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(cast: CastMember) {
            binding.ivCastPhoto.loadCastAvatar(cast.profileUrl)
            binding.tvCastName.text = cast.name
            binding.tvCastRole.text = cast.role
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CastViewHolder {
        val binding = ItemCastMemberBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CastViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CastViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class CastDiffCallback : DiffUtil.ItemCallback<CastMember>() {
        override fun areItemsTheSame(oldItem: CastMember, newItem: CastMember) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: CastMember, newItem: CastMember) = oldItem == newItem
    }
}
