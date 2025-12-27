package com.instagram.marketplace.fragment

import android.os.Bundle
import android.view.*
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import com.instagram.R
import com.instagram.marketplace.adapter.CartAdapter
import com.instagram.marketplace.util.CartManager

class CartFragment : Fragment() {

    private lateinit var rv: RecyclerView
    private lateinit var total: TextView
    private lateinit var btn: Button
    private lateinit var adapter: CartAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_cart, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        rv = view.findViewById(R.id.rvCart)
        total = view.findViewById(R.id.tvCartTotal)
        btn = view.findViewById(R.id.btnCheckout)

        adapter = CartAdapter(CartManager.getItems().toMutableList()) {
            CartManager.removeItem(it)
            refresh()
        }
        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = adapter

        btn.setOnClickListener {
            val bill = CartManager.getTotal()
            CartManager.clear()
            refresh()
            Snackbar.make(view, "Checked out ₹$bill (mock)", Snackbar.LENGTH_LONG).show()
        }

        refresh()
    }

    private fun refresh() {
        adapter.setItems(CartManager.getItems().toMutableList())
        total.text = "Total: ₹${CartManager.getTotal()}"
    }
}
