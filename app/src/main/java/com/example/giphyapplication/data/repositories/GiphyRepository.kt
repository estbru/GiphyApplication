package com.example.giphyapplication.data.repositories

import com.example.giphyapplication.data.models.GiphyData

interface GiphyRepository {
    suspend fun getTrendingGifs(): GiphyData
    suspend fun searchGifs(query: String): GiphyData
}