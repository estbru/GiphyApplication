package com.example.giphyapplication.data.repositories

import com.example.giphyapplication.data.models.GiphyData
import com.example.giphyapplication.data.remote.GiphyApi
import javax.inject.Inject

class GiphyRepositoryImpl @Inject constructor(
    private val api: GiphyApi
) : GiphyRepository {

    override suspend fun getTrendingGifs(): GiphyData {
        return api.getTrendingGifs()
    }

    override suspend fun searchGifs(query: String): GiphyData {
        return api.searchGifs(query = query)
    }
}
