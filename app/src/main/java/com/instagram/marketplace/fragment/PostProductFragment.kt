package com.instagram.marketplace.fragment

import android.net.Uri
import android.os.Bundle
import android.view.*
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.instagram.R
import com.instagram.marketplace.data.Product
import com.instagram.marketplace.util.LocalDataSource
import java.util.*

class PostProductFragment : Fragment() {

    private lateinit var llPicked: LinearLayout
    private lateinit var etTitle: EditText
    private lateinit var etPrice: EditText
    private lateinit var etDesc: EditText
    private lateinit var tvStatus: TextView

    private val pickedUris = mutableListOf<Uri>()

    private val pickImagesLauncher =
        registerForActivityResult(ActivityResultContracts.GetMultipleContents()) { uris ->
            pickedUris.clear()
            pickedUris.addAll(uris ?: emptyList())
            refreshImages()
        }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        return inflater.inflate(R.layout.fragment_post_product, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        llPicked = view.findViewById(R.id.llPicked)
        etTitle = view.findViewById(R.id.etTitle)
        etPrice = view.findViewById(R.id.etPrice)
        etDesc = view.findViewById(R.id.etDesc)
        tvStatus = view.findViewById(R.id.tvStatus)

        view.findViewById<Button>(R.id.btnPickImages).setOnClickListener {
            pickImagesLauncher.launch("image/*")
        }

        view.findViewById<Button>(R.id.btnSubmitProduct).setOnClickListener {
            submit()
        }
    }

    private fun refreshImages() {
        llPicked.removeAllViews()
        pickedUris.forEach { uri ->
            val img = ImageView(requireContext())
            img.layoutParams = LinearLayout.LayoutParams(220, 220).apply {
                setMargins(8, 8, 8, 8)
            }
            img.scaleType = ImageView.ScaleType.CENTER_CROP
            img.setImageURI(uri)
            llPicked.addView(img)
        }
    }

    private fun submit() {
        val title = etTitle.text.toString().trim()
        val price = etPrice.text.toString().toDoubleOrNull() ?: 0.0
        val desc = etDesc.text.toString().trim()

        if (title.isEmpty() || pickedUris.isEmpty()) {
            Toast.makeText(requireContext(), "Add title & images", Toast.LENGTH_SHORT).show()
            return
        }

        val new = Product(
            id = UUID.randomUUID().toString(),
            sellerId = "local_seller",
            title = title,
            description = desc,
            price = price,
            images = pickedUris.map { it.toString() },
            soldCount = 0
        )

        LocalDataSource.addProduct(new)

        tvStatus.isVisible = true
        tvStatus.text = "Product created locally!"
    }
}
