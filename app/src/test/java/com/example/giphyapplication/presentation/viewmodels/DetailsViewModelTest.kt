package com.example.giphyapplication.presentation.viewmodels

import android.app.Application
import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.example.giphyapplication.R
import com.example.giphyapplication.data.MockData
import com.example.giphyapplication.domain.usecases.DownloadGifUseCase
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
import org.mockito.kotlin.whenever

@ExperimentalCoroutinesApi
class DetailsViewModelTest {

    @get:Rule
    var instantExecutorRule = InstantTaskExecutorRule()

    private lateinit var detailsViewModel: DetailsViewModel
    private lateinit var downloadGifUseCase: DownloadGifUseCase
    private lateinit var application: Application

    @Before
    fun setUp() {
        Dispatchers.setMain(StandardTestDispatcher())

        downloadGifUseCase = mock(DownloadGifUseCase::class.java)
        application = mock(Application::class.java)

        mockStrings()

        detailsViewModel = DetailsViewModel(application, downloadGifUseCase)
    }

    @Test
    fun `downloadGif should update uiState to DownloadSuccess when download is successful`() =
        runTest {
            val gifUrl = MockData.mockGifUrl
            whenever(downloadGifUseCase(gifUrl)).thenReturn(true)

            detailsViewModel.downloadGif(gifUrl) { success ->
                assert(success)
            }

            advanceUntilIdle()

            assert(detailsViewModel.detailsUiState is DetailsUiState.DownloadSuccess)
        }

    @Test
    fun `downloadGif should update uiState to DownloadError when download fails`() = runTest {
        val gifUrl = MockData.mockGifUrl
        whenever(downloadGifUseCase(gifUrl)).thenReturn(false)

        detailsViewModel.downloadGif(gifUrl) { success ->
            assert(!success)
        }

        advanceUntilIdle()

        assert(detailsViewModel.detailsUiState is DetailsUiState.DownloadError)
        assert((detailsViewModel.detailsUiState as DetailsUiState.DownloadError).message == MockData.downloadFailedMessage)
    }

    @Test
    fun `downloadGif should update uiState to DownloadError when gifUrl is null or blank`() =
        runTest {
            detailsViewModel.downloadGif(null) { success ->
                assert(!success)
            }

            advanceUntilIdle()

            assert(detailsViewModel.detailsUiState is DetailsUiState.DownloadError)
            assert((detailsViewModel.detailsUiState as DetailsUiState.DownloadError).message == MockData.downloadInvalidUrlMessage)
        }

    @Test
    fun `downloadGif should update uiState to DownloadError on exception`() = runTest {
        val gifUrl = MockData.mockGifUrl
        whenever(downloadGifUseCase(gifUrl)).thenThrow(RuntimeException("Download error"))

        detailsViewModel.downloadGif(gifUrl) { success ->
            assert(!success)
        }

        advanceUntilIdle()

        assert(detailsViewModel.detailsUiState is DetailsUiState.DownloadError)
        assert((detailsViewModel.detailsUiState as DetailsUiState.DownloadError).message == MockData.downloadUnknownMessage)
    }

    private fun mockStrings() {
        whenever(application.getString(R.string.download_invalid_url)).thenReturn(MockData.downloadInvalidUrlMessage)
        whenever(application.getString(R.string.download_failed)).thenReturn(MockData.downloadFailedMessage)
        whenever(application.getString(R.string.download_unknown)).thenReturn(MockData.downloadUnknownMessage)
    }
}
