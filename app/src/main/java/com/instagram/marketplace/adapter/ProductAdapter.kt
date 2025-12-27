package com.instagram.marketplace.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.instagram.R
import com.instagram.marketplace.data.Product

class ProductAdapter(
    private val items: MutableList<Product>,
    private val onClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val img = view.findViewById<ImageView>(R.id.imgThumbnail)
        val title = view.findViewById<TextView>(R.id.tvTitle)
        val price = view.findViewById<TextView>(R.id.tvPrice)
        val sold = view.findViewById<TextView>(R.id.tvSold)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_product_card, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val p = items[position]
        holder.title.text = p.title
        holder.price.text = "${p.currency}${p.price}"
        holder.sold.text = "${p.soldCount} sold"

        Glide.with(holder.img.context)
            .load(p.images.firstOrNull())
            .centerCrop()
            .into(holder.img)

        holder.itemView.setOnClickListener { onClick(p) }
    }

    override fun getItemCount() = items.size

    fun setItems(list: List<Product>) {
        items.clear()
        items.addAll(list)
        notifyDataSetChanged()
    }
}
