package com.donaldbarbato.photogallery

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

// Donald Barbato
// SDC 340 - 4.4 Performance Assessment: Photo Gallery
// 12/01/2026

/**
 * Adapter that binds each photo (GridViewModal) to a row_item card
 * so it can be displayed as a thumbnail in the GridView.
 */
internal class ImageAdapter(
    context: Context,
    private val imagesList: List<GridViewModal>
) : BaseAdapter() {

    private val layoutInflater: LayoutInflater = LayoutInflater.from(context)

    // Number of thumbnails in the grid
    override fun getCount(): Int = imagesList.size

    // The photo data at a given position
    override fun getItem(position: Int): GridViewModal = imagesList[position]

    // Use the position as the item ID
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val holder: ViewHolder

        // Reuse an existing card if one is available; otherwise inflate a new one
        if (convertView == null) {
            view = layoutInflater.inflate(R.layout.row_item, parent, false)
            holder = ViewHolder(
                view.findViewById(R.id.imgRowItem),
                view.findViewById(R.id.txtRowItem)
            )
            view.tag = holder
        } else {
            view = convertView
            holder = view.tag as ViewHolder
        }

        // Fill the card with this position's photo and caption
        val photo = getItem(position)
        holder.imageView.setImageResource(photo.imageId)
        holder.textView.text = photo.imageName

        return view
    }

    // Caches the card's views so findViewById isn't called on every scroll
    private class ViewHolder(
        val imageView: ImageView,
        val textView: TextView
    )
}