package com.donaldbarbato.photogallery

import android.os.Bundle
import android.widget.GridView
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// Donald Barbato
// SDC 340 - 4.4 Performance Assessment: Photo Gallery
// 12/01/2026

/**
 * Main gallery screen.
 * Shows the app title and logo in the action bar, a grid of 6 photo thumbnails,
 * and an enlarged view of whichever thumbnail the user taps.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var imgGrid: GridView
    private lateinit var imgLarge: ImageView
    private lateinit var txtLargeCaption: TextView
    private lateinit var imagesList: List<GridViewModal>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setUpActionBar()

        // Connect to the views in activity_main.xml
        imgGrid = findViewById(R.id.imagesGrid)
        imgLarge = findViewById(R.id.imgLarge)
        txtLargeCaption = findViewById(R.id.txtLargeCaption)

        // Build the list of photos (caption + drawable) shown in the grid
        imagesList = listOf(
            GridViewModal(getString(R.string.txt_tent_night), R.drawable.tent_night),
            GridViewModal(getString(R.string.txt_campfire), R.drawable.campfire),
            GridViewModal(getString(R.string.txt_mountain_lake), R.drawable.mountain_lake),
            GridViewModal(getString(R.string.txt_forest_camp), R.drawable.forest_camp),
            GridViewModal(getString(R.string.txt_sunset_ridge), R.drawable.sunset_ridge),
            GridViewModal(getString(R.string.txt_forest_hammock), R.drawable.forest_hammock)
        )

        // Attach the adapter so each photo appears as a thumbnail card
        imgGrid.adapter = ImageAdapter(this, imagesList)

        // When a thumbnail is tapped, show it enlarged at the top of the screen
        imgGrid.setOnItemClickListener { _, _, position, _ ->
            showLargeImage(imagesList[position])
        }
    }

    // Shows the app icon next to the title ("Donald Barbato - Photo Gallery") in the action bar
    private fun setUpActionBar() {
        supportActionBar?.apply {
            setDisplayShowHomeEnabled(true)
            setDisplayUseLogoEnabled(true)
            setLogo(R.drawable.ic_action_logo)
            title = getString(R.string.app_name)
        }
    }

    // Displays the selected photo and its caption in the enlarged viewer
    private fun showLargeImage(photo: GridViewModal) {
        imgLarge.setImageResource(photo.imageId)
        imgLarge.scaleType = ImageView.ScaleType.CENTER_CROP
        txtLargeCaption.text = photo.imageName

        Toast.makeText(this, "You selected: ${photo.imageName}", Toast.LENGTH_SHORT).show()
    }
}