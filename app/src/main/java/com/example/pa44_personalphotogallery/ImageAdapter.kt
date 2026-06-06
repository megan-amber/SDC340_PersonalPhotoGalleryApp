package com.example.pa44_personalphotogallery

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView


//Megan Gerth
//PA 4.4 Personal Photo Gallery
//6.5.2026

internal class ImageAdapter(
    private val context: Context,
    private val imagesList: List<GridViewModal>
) :
    BaseAdapter() {
    private var layoutInflater: LayoutInflater? = null
    private lateinit var imageView: ImageView
    private lateinit var textView: TextView
    override fun getCount(): Int {
        return imagesList.size
    }
    override fun getItem(position: Int): Any? {
        return null
    }
    override fun getItemId(position: Int): Long {
        return 0
    }
    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View? {
        var convertView = convertView
        if (layoutInflater == null) {
            layoutInflater = context.getSystemService(
                Context.LAYOUT_INFLATER_SERVICE
            ) as LayoutInflater
        }
        if (convertView == null) {
            convertView =
                layoutInflater!!.inflate(R.layout.row_item, null)
        }
        imageView = convertView!!.findViewById(R.id.imgRowItem)
        textView = convertView.findViewById(R.id.txtRowItem)
        imageView.setImageResource(imagesList.get(position).imageId)
        textView.setText(imagesList.get(position).imageName)
        return convertView
    }
}

