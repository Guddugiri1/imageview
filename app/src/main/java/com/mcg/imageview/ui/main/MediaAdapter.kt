package com.mcg.imageview.ui.main

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.mcg.imageview.data.model.MediaItem
import com.mcg.imageview.databinding.ItemMediaBinding
import com.mcg.imageview.util.MediaType

class MediaAdapter(
    private val onClick: (MediaItem) -> Unit
) : RecyclerView.Adapter<MediaAdapter.MediaViewHolder>() {

    private var items: List<MediaItem> = emptyList()

    fun submitList(newItems: List<MediaItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MediaViewHolder {
        val binding = ItemMediaBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MediaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MediaViewHolder, position: Int) {
        holder.bind(items[position], onClick)
    }

    override fun getItemCount(): Int = items.size

    class MediaViewHolder(
        private val binding: ItemMediaBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: MediaItem, onClick: (MediaItem) -> Unit) {
            binding.root.setOnClickListener { onClick(item) }

            binding.mediaThumbnail.setImageResource(item.resourceId)

            binding.mediaThumbnail.scaleType = android.widget.ImageView.ScaleType.CENTER_CROP

            binding.mediaTypeIcon.visibility =
                if (item.type == MediaType.VIDEO) View.VISIBLE else View.GONE
        }
    }
}