package com.example.giphyapplication.presentation.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.giphyapplication.data.models.Gif
import com.example.giphyapplication.domain.usecases.GetTrendingGifsUseCase
import com.example.giphyapplication.domain.usecases.SearchGifsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class GiphyUiState {
    object Loading : GiphyUiState()
    data class Success(val gifs: List<Gif>) : GiphyUiState()
    data class Error(val message: String) : GiphyUiState()
}

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getTrendingGifsUseCase: GetTrendingGifsUseCase,
    private val searchGifsUseCase: SearchGifsUseCase
) : ViewModel() {

    var uiState by mutableStateOf<GiphyUiState>(GiphyUiState.Loading)
        private set

    fun fetchTrendingGifs() {
        viewModelScope.launch {
            uiState = GiphyUiState.Loading
            try {
                val result = getTrendingGifsUseCase()
                uiState = GiphyUiState.Success(result.data)
            } catch (e: Exception) {
                uiState = GiphyUiState.Error("An error occurred while fetching gifs.")
            }
        }
    }

    fun doSearchGifs(query: String) {
        if (query.isEmpty()) {
            fetchTrendingGifs()
            return
        }
        viewModelScope.launch {
            uiState = GiphyUiState.Loading
            try {
                val result = searchGifsUseCase(query)
                uiState = GiphyUiState.Success(result.data)
            } catch (e: Exception) {
                uiState = GiphyUiState.Error("An error occurred while searching.")
            }
        }
    }
}
