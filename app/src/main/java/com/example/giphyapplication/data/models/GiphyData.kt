package com.example.giphyapplication.data.models

import com.google.gson.annotations.SerializedName

data class GiphyData(
    @SerializedName("data")
    val data: List<Gif>
)