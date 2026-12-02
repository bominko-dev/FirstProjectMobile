package com.example.firstprojectmobile.Ui.Home
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.ItemCategoryPillBinding
class CategoryAdapter(
    private val categories: List<String>,
    private val onCategorySelected: (String) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {
    private var selectedPosition = 0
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
                val newPos = bindingAdapterPosition
                if (newPos == RecyclerView.NO_ID.toInt()) return@setOnClickListener
                val previousPos = selectedPosition
                if (newPos == previousPos) return@setOnClickListener
                selectedPosition = newPos
                notifyItemChanged(previousPos)
                notifyItemChanged(newPos)
                onCategorySelected(category)
            }
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryPillBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CategoryViewHolder(binding)
    }
    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(categories[position], position == selectedPosition)
    }
    override fun getItemCount(): Int = categories.size
}