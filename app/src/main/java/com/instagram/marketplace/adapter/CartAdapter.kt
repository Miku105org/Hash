package com.instagram.marketplace.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.instagram.R
import com.instagram.marketplace.util.CartItem

class CartAdapter(
    private var items: MutableList<CartItem>,
    private val onRemove: (CartItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val title = view.findViewById<TextView>(R.id.tvCartTitle)
        val price = view.findViewById<TextView>(R.id.tvCartPrice)
        val remove = view.findViewById<Button>(R.id.btnRemoveCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_cart_row, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = items[position]
        holder.title.text = item.product.title
        holder.price.text = "₹${item.product.price} x ${item.qty}"

        holder.remove.setOnClickListener { onRemove(item) }
    }

    override fun getItemCount() = items.size

    fun setItems(newList: MutableList<CartItem>) {
        items = newList
        notifyDataSetChanged()
    }
}
