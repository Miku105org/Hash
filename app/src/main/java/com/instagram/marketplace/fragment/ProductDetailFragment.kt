package com.instagram.marketplace.fragment

import android.os.Bundle
import android.view.*
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.snackbar.Snackbar
import com.instagram.R
import com.instagram.marketplace.adapter.ImageCarouselAdapter
import com.instagram.marketplace.data.Product
import com.instagram.marketplace.util.CartManager
import com.instagram.marketplace.viewmodel.ProductDetailViewModel

class ProductDetailFragment : Fragment() {

    private val vm: ProductDetailViewModel by viewModels()

    companion object {
        private const val ARG_PRODUCT = "product"

        fun newInstance(product: Product): ProductDetailFragment {
            val f = ProductDetailFragment()
            val b = Bundle()
            b.putParcelable(ARG_PRODUCT, product)
            f.arguments = b
            return f
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        vm.setProduct(requireArguments().getParcelable(ARG_PRODUCT)!!)
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_product_detail, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val vp = view.findViewById<ViewPager2>(R.id.vpImages)
        val title = view.findViewById<TextView>(R.id.tvProductTitle)
        val price = view.findViewById<TextView>(R.id.tvProductPrice)
        val btnAdd = view.findViewById<Button>(R.id.btnAddToCart)

        vm.product.observe(viewLifecycleOwner) { p ->
            title.text = p.title
            price.text = "₹${p.price}"
            vp.adapter = ImageCarouselAdapter(p.images)
        }

        btnAdd.setOnClickListener {
            CartManager.addToCart(vm.product.value!!)
            Snackbar.make(view, "Added to Cart", Snackbar.LENGTH_SHORT).show()
        }
    }
}
