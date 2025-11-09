package com.example.giphyapplication.data

import com.example.giphyapplication.data.models.Gif
import com.example.giphyapplication.data.models.GiphyData
import com.example.giphyapplication.data.models.ImageData
import com.example.giphyapplication.data.models.Images

object MockData {
    val mockFixedHeightImage = ImageData(
        url = "https://example.com/fixed_height.gif"
    )

    val mockFixedWidthImage = ImageData(
        url = "https://example.com/fixed_width.gif"
    )

    val mockOriginalImage = ImageData(
        url = "https://example.com/original.gif"
    )

    val mockDownsizedLargeImage = ImageData(
        url = "https://example.com/downsized_large.gif"
    )

    val mockImages = Images(
        fixedHeight = mockFixedHeightImage,
        fixedWidth = mockFixedWidthImage,
        original = mockOriginalImage,
        downsizedLarge = mockDownsizedLargeImage
    )

    val mockGifs = listOf(
        Gif("1", "Funny Cat", mockImages),
        Gif("2", "Dancing Dog", mockImages),
        Gif("3", "Funny Meme", mockImages)
    )

    val mockGiphyData = GiphyData(data = mockGifs)

    val mockSearchQuery = "funny"

    const val mockGifUrl = "http://example.com/gif"
    const val downloadInvalidUrlMessage = "Invalid URL"
    const val downloadFailedMessage = "Download failed"
    const val downloadUnknownMessage = "Unknown error occurred"
}
