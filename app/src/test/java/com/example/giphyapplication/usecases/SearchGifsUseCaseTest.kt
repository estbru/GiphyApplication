package com.example.giphyapplication.usecases

import com.example.giphyapplication.data.MockData
import com.example.giphyapplication.data.repositories.GiphyRepository
import com.example.giphyapplication.domain.usecases.SearchGifsUseCase
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class SearchGifsUseCaseTest {

    private lateinit var repository: GiphyRepository
    private lateinit var searchGifsUseCase: SearchGifsUseCase

    @Before
    fun setUp() {
        repository = mock()
        searchGifsUseCase = SearchGifsUseCase(repository)
    }

    @Test
    fun `invoke returns correct search results`() = runTest {
        val searchQuery = MockData.mockSearchQuery
        whenever(repository.searchGifs(searchQuery)).thenReturn(MockData.mockGiphyData)

        val result = searchGifsUseCase(searchQuery)

        assertThat(result.data).isEqualTo(MockData.mockGiphyData.data)
    }
}
