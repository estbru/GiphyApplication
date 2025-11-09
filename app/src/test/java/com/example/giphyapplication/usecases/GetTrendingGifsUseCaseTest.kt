package com.example.giphyapplication.usecases

import com.example.giphyapplication.data.MockData
import com.example.giphyapplication.data.repositories.GiphyRepository
import com.example.giphyapplication.domain.usecases.GetTrendingGifsUseCase
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock
import org.mockito.kotlin.whenever

class GetTrendingGifsUseCaseTest {

    private lateinit var repository: GiphyRepository
    private lateinit var getTrendingGifsUseCase: GetTrendingGifsUseCase

    @Before
    fun setUp() {
        repository = mock()
        getTrendingGifsUseCase = GetTrendingGifsUseCase(repository)
    }

    @Test
    fun `invoke returns correct trending gifs`() = runTest {
        whenever(repository.getTrendingGifs()).thenReturn(MockData.mockGiphyData)

        val result = getTrendingGifsUseCase()

        assertThat(result).isEqualTo(MockData.mockGiphyData)
    }
}
