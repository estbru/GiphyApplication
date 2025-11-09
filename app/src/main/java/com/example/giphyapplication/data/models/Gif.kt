package com.example.giphyapplication.data.models

import com.google.gson.annotations.SerializedName

data class Gif(
    @SerializedName("id")
    val id: String,

    @SerializedName("title")
    val title: String?,

    @SerializedName("images")
    val images: Images
)