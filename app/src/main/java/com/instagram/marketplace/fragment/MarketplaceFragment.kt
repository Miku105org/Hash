package com.instagram.marketplace.fragment

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.instagram.R
import com.instagram.marketplace.adapter.ProductAdapter
import com.instagram.marketplace.viewmodel.MarketplaceViewModel

class MarketplaceFragment : Fragment() {

    private val vm: MarketplaceViewModel by viewModels()
    private lateinit var rv: RecyclerView
    private lateinit var adapter: ProductAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_marketplace, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        rv = view.findViewById(R.id.rvProducts)
        rv.layoutManager = GridLayoutManager(requireContext(), 2)
        adapter = ProductAdapter(mutableListOf()) { product ->
            parentFragmentManager.beginTransaction()
                .replace(R.id.frame, ProductDetailFragment.newInstance(product))
                .addToBackStack(null)
                .commit()
        }
        rv.adapter = adapter

        vm.products.observe(viewLifecycleOwner) { list ->
            adapter.setItems(list)
        }

        vm.loadInitial()
    }
}
