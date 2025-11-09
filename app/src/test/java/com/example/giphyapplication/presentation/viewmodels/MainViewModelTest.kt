package com.example.giphyapplication.presentation.viewmodels

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.giphyapplication.data.MockData
import com.example.giphyapplication.data.models.GiphyData
import com.example.giphyapplication.domain.usecases.GetTrendingGifsUseCase
import com.example.giphyapplication.domain.usecases.SearchGifsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class MainViewModelTest {

    @get:Rule
    var instantExecutorRule = InstantTaskExecutorRule()

    private lateinit var mainViewModel: MainViewModel
    private lateinit var getTrendingGifsUseCase: GetTrendingGifsUseCase
    private lateinit var searchGifsUseCase: SearchGifsUseCase

    @Before
    fun setUp() {
        Dispatchers.setMain(StandardTestDispatcher())

        getTrendingGifsUseCase = mock(GetTrendingGifsUseCase::class.java)
        searchGifsUseCase = mock(SearchGifsUseCase::class.java)
        mainViewModel = MainViewModel(getTrendingGifsUseCase, searchGifsUseCase)
    }

    @Test
    fun `fetchTrendingGifs should update uiState to Success when gifs are fetched successfully`() =
        runTest {
            val mockGifs = MockData.mockGifs
            val giphyData = GiphyData(data = mockGifs)

            whenever(getTrendingGifsUseCase()).thenReturn(giphyData)

            mainViewModel.fetchTrendingGifs()

            advanceUntilIdle()

            assert(mainViewModel.uiState is GiphyUiState.Success)
            assert((mainViewModel.uiState as GiphyUiState.Success).gifs == mockGifs)
        }

    @Test
    fun `fetchTrendingGifs should update uiState to Error when an exception occurs`() = runTest {
        whenever(getTrendingGifsUseCase()).thenThrow(RuntimeException("Network error"))

        mainViewModel.fetchTrendingGifs()

        advanceUntilIdle()

        assert(mainViewModel.uiState is GiphyUiState.Error)
        val errorState = mainViewModel.uiState as GiphyUiState.Error
        assert(errorState.message == "An error occurred while fetching gifs.")
    }

    @Test
    fun `doSearchGifs should fetch gifs when query is not empty`() = runTest {
        val searchQuery = MockData.mockSearchQuery
        val mockGifs = MockData.mockGifs
        val giphyData = GiphyData(data = mockGifs)

        whenever(searchGifsUseCase(searchQuery)).thenReturn(giphyData)

        mainViewModel.doSearchGifs(searchQuery)

        advanceUntilIdle()

        assert(mainViewModel.uiState is GiphyUiState.Success)
        assert((mainViewModel.uiState as GiphyUiState.Success).gifs == mockGifs)
    }

    @Test
    fun `doSearchGifs should call fetchTrendingGifs when query is empty`() = runTest {
        mainViewModel.doSearchGifs("")

        advanceUntilIdle()

        verify(getTrendingGifsUseCase).invoke()
    }

    @Test
    fun `doSearchGifs should update uiState to Error on search failure`() = runTest {
        val searchQuery = MockData.mockSearchQuery

        whenever(searchGifsUseCase(searchQuery)).thenThrow(RuntimeException("Search error"))

        mainViewModel.doSearchGifs(searchQuery)

        advanceUntilIdle()

        assert(mainViewModel.uiState is GiphyUiState.Error)
        val errorState = mainViewModel.uiState as GiphyUiState.Error
        assert(errorState.message == "An error occurred while searching.")
    }
}
