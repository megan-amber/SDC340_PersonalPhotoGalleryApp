package com.example.pa44_personalphotogallery

import androidx.appcompat.app.AppCompatActivity
import android.app.Dialog
import android.os.Bundle
import android.widget.AdapterView
import android.widget.GridView
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
//Megan Gerth
//PA 4.4
//6.5.2026
class MainActivity2 : AppCompatActivity() {
    lateinit var imgGrid: GridView
    lateinit var imagesList: List<GridViewModal>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.imagesGrid)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        imgGrid = findViewById(R.id.imagesGrid)
        //Add the images and titles to the list
        imagesList = ArrayList<GridViewModal>()
        imagesList = imagesList + GridViewModal(
            getString(R.string.txt_beetlejuice), R.drawable.img_beetlejuice)
        imagesList = imagesList + GridViewModal(
            getString(R.string.txt_aries), R.drawable.img_aries)
        imagesList = imagesList + GridViewModal(
            getString(R.string.txt_redriding), R.drawable.img_redriding)
        imagesList = imagesList + GridViewModal(
            getString(R.string.txt_batwing), R.drawable.img_batwing)
        imagesList = imagesList + GridViewModal(
            getString(R.string.txt_lover), R.drawable.img_lover)
        imagesList = imagesList + GridViewModal(
            getString(R.string.txt_painter), R.drawable.img_painter)
        val imgAdapter =
            ImageAdapter(this@MainActivity2, imagesList)
        imgGrid.adapter = imgAdapter
        imgGrid.onItemClickListener =
            AdapterView.OnItemClickListener { _, _, position, _ ->
                val dialog = Dialog(this@MainActivity2)
                dialog.setContentView(R.layout.dialog_image_detail)

                val dialogImg = dialog.findViewById<ImageView>(R.id.dialogImage)
                val dialogTxt = dialog.findViewById<TextView>(R.id.dialogText)

                val item = imagesList[position]
                dialogImg.setImageResource(item.imageId)
                dialogTxt.text = item.imageName

                dialog.show()
            }
    }
}
