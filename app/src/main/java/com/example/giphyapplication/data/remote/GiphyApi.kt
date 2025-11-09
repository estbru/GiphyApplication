package com.example.giphyapplication.data.remote

import com.example.giphyapplication.BuildConfig
import com.example.giphyapplication.data.models.GiphyData
import retrofit2.http.GET
import retrofit2.http.Query

interface GiphyApi {
    @GET("gifs/trending")
    suspend fun getTrendingGifs(
        @Query("api_key") apiKey: String = BuildConfig.API_KEY,
        @Query("limit") limit: Int = 200
    ): GiphyData

    @GET("gifs/search")
    suspend fun searchGifs(
        @Query("api_key") apiKey: String = BuildConfig.API_KEY,
        @Query("q") query: String,
        @Query("limit") limit: Int = 200
    ): GiphyData
}
