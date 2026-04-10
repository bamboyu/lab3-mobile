package com.example.myapplication

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import coil.load

class GalleryAdapter : PagingDataAdapter<ProcessedImage, GalleryAdapter.ImageViewHolder>(COMPARATOR) {

    class ImageViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imageView: ImageView = view.findViewById(R.id.imageView)
        val aiTagsText: TextView = view.findViewById(R.id.aiTagsText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_gallery, parent, false)
        return ImageViewHolder(view)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        val item = getItem(position)
        if (item != null) {
            holder.imageView.load(item.imageItem.webformatURL) {
                crossfade(true)
                placeholder(android.R.drawable.ic_menu_gallery)
            }
            val tagsString = if (item.aiTags.isNotEmpty()){
                item.aiTags.joinToString(",")
            } else{
                "The object has not been identified."
            }

            holder.aiTagsText.text = "Guest: $tagsString"
        }
    }

    companion object {
        private val COMPARATOR = object : DiffUtil.ItemCallback<ProcessedImage>() {
            override fun areItemsTheSame(oldItem: ProcessedImage, newItem: ProcessedImage) = oldItem.imageItem.id == newItem.imageItem.id
            override fun areContentsTheSame(oldItem: ProcessedImage, newItem: ProcessedImage) = oldItem == newItem
        }
    }
}