package com.example.lostfound.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.lostfound.databinding.ItemLostItemBinding
import com.example.lostfound.database.LostItem

class LostItemAdapter(
    private val onItemClick: (LostItem) -> Unit
) : ListAdapter<LostItem, LostItemAdapter.LostItemViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LostItemViewHolder {
        val binding = ItemLostItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LostItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LostItemViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class LostItemViewHolder(
        private val binding: ItemLostItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(item: LostItem) {
            binding.tvItemName.text = item.itemName
            binding.tvDescription.text = item.description
            binding.tvLocation.text = "Location: ${item.location}"
            binding.tvDate.text = "Date Lost: ${item.dateLost}"
            binding.tvReporter.text = "Reported by: ${item.reporterName}"
            binding.tvCategory.text = "Category: ${item.category}"

            // Set status indicator
            if (item.isFound) {
                binding.tvStatus.text = "FOUND"
                binding.tvStatus.setBackgroundColor(binding.root.context.getColor(android.R.color.holo_green_light))
            } else {
                binding.tvStatus.text = "LOST"
                binding.tvStatus.setBackgroundColor(binding.root.context.getColor(android.R.color.holo_red_light))
            }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<LostItem>() {
        override fun areItemsTheSame(oldItem: LostItem, newItem: LostItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: LostItem, newItem: LostItem): Boolean {
            return oldItem == newItem
        }
    }
}