package com.example.firstprojectmobile.presentation.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.ItemCategoryPillBinding

class CategoryAdapter(
    private val onCategorySelected: (String) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    private var categories: List<String> = emptyList()
    private var selectedCategory: String = "All"

    fun submitCategories(newCategories: List<String>, activeCategory: String) {
        val changed = categories != newCategories || selectedCategory != activeCategory
        if (!changed) return
        categories = newCategories
        selectedCategory = activeCategory
        notifyDataSetChanged()
    }

    inner class CategoryViewHolder(
        private val binding: ItemCategoryPillBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(category: String, isSelected: Boolean) {
            binding.tvCategory.text = category
            if (isSelected) {
                binding.tvCategory.setBackgroundResource(R.drawable.bg_pill_selected)
                binding.tvCategory.setTextColor(
                    ContextCompat.getColor(binding.root.context, R.color.color_text_primary)
                )
            } else {
                binding.tvCategory.setBackgroundResource(R.drawable.bg_pill_default)
                binding.tvCategory.setTextColor(
                    ContextCompat.getColor(binding.root.context, R.color.color_text_secondary)
                )
            }
            binding.tvCategory.setOnClickListener {
                if (category == selectedCategory) return@setOnClickListener
                selectedCategory = category
                notifyDataSetChanged()
                onCategorySelected(category)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryPillBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]
        holder.bind(category, category.equals(selectedCategory, ignoreCase = true))
    }

    override fun getItemCount(): Int = categories.size
}
