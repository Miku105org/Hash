package com.instagram.fragment

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView

/**
 * Simple item decoration that adds horizontal spacing between items in a horizontal RecyclerView.
 * Pass space in pixels.
 */
class HorizontalSpacingItemDecoration(private val space: Int) : RecyclerView.ItemDecoration() {

    override fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: RecyclerView.State) {
        val position = parent.getChildAdapterPosition(view)
        if (position == RecyclerView.NO_POSITION) return

        // add left spacing except for first item
        outRect.left = if (position == 0) 0 else space
        // optional right spacing for last item so there's breathing room
        if (position == parent.adapter?.itemCount?.minus(1)) {
            outRect.right = space
        }
    }
}
