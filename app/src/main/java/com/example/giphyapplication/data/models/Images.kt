package com.example.giphyapplication.data.models

import com.google.gson.annotations.SerializedName

data class Images(
    @SerializedName("fixed_height")
    val fixedHeight: ImageData,

    @SerializedName("fixed_width")
    val fixedWidth: ImageData,

    @SerializedName("original")
    val original: ImageData,

    @SerializedName("downsized_large")
    val downsizedLarge: ImageData
)
