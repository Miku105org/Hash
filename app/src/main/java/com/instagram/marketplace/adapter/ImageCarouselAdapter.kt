package com.instagram.marketplace.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.instagram.R

class ImageCarouselAdapter(private val images: List<String>)
    : RecyclerView.Adapter<ImageCarouselAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val image = view.findViewById<ImageView>(R.id.carouselImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_image_carousel, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        Glide.with(holder.image.context)
            .load(images[position])
            .centerCrop()
            .into(holder.image)
    }

    override fun getItemCount() = images.size
}
