package com.example.giphyapplication.domain.usecases

import com.example.giphyapplication.data.repositories.GiphyRepository
import javax.inject.Inject

class SearchGifsUseCase @Inject constructor(private val repository: GiphyRepository) {
    suspend operator fun invoke(query: String) =
        repository.searchGifs(query)
}