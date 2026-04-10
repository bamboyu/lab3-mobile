package com.example.myapplication

data class PixabayResponse(
    val total: Int,
    val totalHits: Int,
    val hits: List<ImageItem>
)

data class ImageItem(
    val id: Int,
    val webformatURL: String,
    val tags: String
)

data class ProcessedImage(
    val imageItem: ImageItem,
    val aiTags: List<String>
)