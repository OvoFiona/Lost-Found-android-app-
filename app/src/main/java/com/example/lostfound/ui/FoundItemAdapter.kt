package com.example.lostfound.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.lostfound.databinding.ItemFoundItemBinding
import com.example.lostfound.database.FoundItem

class FoundItemAdapter(
    private val onItemClick: (FoundItem) -> Unit
) : ListAdapter<FoundItem, FoundItemAdapter.FoundItemViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoundItemViewHolder {
        val binding = ItemFoundItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FoundItemViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoundItemViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class FoundItemViewHolder(
        private val binding: ItemFoundItemBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(getItem(position))
                }
            }
        }

        fun bind(item: FoundItem) {
            binding.tvItemName.text = item.itemName
            binding.tvDescription.text = item.description
            binding.tvLocation.text = "Found at: ${item.locationFound}"
            binding.tvDate.text = "Date Found: ${item.dateFound}"
            binding.Finder.text = "Found by: ${item.foundByName}"
            binding.tvCategory.text = "Category: ${item.category}"
            binding.StorageLocation.text = "Storage: ${item.storageLocation}"

            // Set claim status indicator
            if (item.isClaimed) {
                binding.tvStatus.text = "CLAIMED"
                binding.tvStatus.setBackgroundColor(binding.root.context.getColor(android.R.color.holo_green_light))
            } else {
                binding.tvStatus.text = "UNCLAIMED"
                binding.tvStatus.setBackgroundColor(binding.root.context.getColor(android.R.color.holo_orange_light))
            }
        }
    }

    companion object DiffCallback : DiffUtil.ItemCallback<FoundItem>() {
        override fun areItemsTheSame(oldItem: FoundItem, newItem: FoundItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: FoundItem, newItem: FoundItem): Boolean {
            return oldItem == newItem
        }
    }
}