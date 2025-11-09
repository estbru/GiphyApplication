package com.example.giphyapplication.presentation.viewmodels

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.giphyapplication.R
import com.example.giphyapplication.domain.usecases.DownloadGifUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class DetailsUiState {
    object Idle : DetailsUiState()
    object DownloadLoading : DetailsUiState()
    object DownloadSuccess : DetailsUiState()
    data class DownloadError(val message: String) : DetailsUiState()
}

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val context: Application,
    private val downloadGifUseCase: DownloadGifUseCase
) : ViewModel() {

    var detailsUiState by mutableStateOf<DetailsUiState>(DetailsUiState.Idle)
        private set

    fun downloadGif(gifUrl: String?, onComplete: (Boolean) -> Unit) {
        if (gifUrl.isNullOrBlank()) {
            detailsUiState =
                DetailsUiState.DownloadError(context.getString(R.string.download_invalid_url))
            onComplete(false)
            return
        }

        detailsUiState = DetailsUiState.DownloadLoading
        viewModelScope.launch {
            try {
                val success = downloadGifUseCase(gifUrl)
                detailsUiState = if (success) {
                    DetailsUiState.DownloadSuccess
                } else {
                    DetailsUiState.DownloadError(context.getString(R.string.download_failed))
                }
                onComplete(success)
            } catch (e: Exception) {
                e.printStackTrace()
                detailsUiState =
                    DetailsUiState.DownloadError(context.getString(R.string.download_unknown))
                onComplete(false)
            }
        }
    }
}
