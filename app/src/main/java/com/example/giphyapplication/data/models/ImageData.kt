package com.example.giphyapplication.data.models

import com.google.gson.annotations.SerializedName

data class ImageData(
    @SerializedName("url")
    val url: String
)