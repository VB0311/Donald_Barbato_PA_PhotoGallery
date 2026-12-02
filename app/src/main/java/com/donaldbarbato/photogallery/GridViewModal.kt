package com.donaldbarbato.photogallery

// Donald Barbato
// SDC 340 - 4.4 Performance Assessment: Photo Gallery
// 12/01/2026

/**
 * Holds the data for one photo in the gallery.
 *
 * @property imageName caption shown under the thumbnail and the enlarged image
 * @property imageId   drawable resource ID of the photo (e.g. R.drawable.campfire)
 */
data class GridViewModal(
    val imageName: String,
    val imageId: Int
)