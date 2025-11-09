package com.example.giphyapplication.presentation.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import coil3.compose.AsyncImage
import com.example.giphyapplication.R
import com.example.giphyapplication.presentation.viewmodels.DetailsUiState
import com.example.giphyapplication.presentation.viewmodels.DetailsViewModel
import com.example.giphyapplication.presentation.viewmodels.SharedViewModel
import kotlinx.coroutines.launch

@Composable
fun GifDetailsScreen(
    gifId: String?,
    detailsViewModel: DetailsViewModel,
    sharedViewModel: SharedViewModel = hiltViewModel()
) {
    val gif by sharedViewModel.selectedGif.observeAsState()
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(R.dimen.sixteen))
            .padding(top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        if (gif == null) {
            CircularProgressIndicator()
        } else {
            gifId?.let {
                Text(
                    text = it,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = dimensionResource(R.dimen.eight))
                )
            }

            Text(
                text = gif?.title ?: "Untitled",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(bottom = dimensionResource(R.dimen.eight))
            )

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.sixteen)))

            AsyncImage(
                model = gif?.images?.downsizedLarge?.url,
                contentDescription = gif?.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.gif_size_details))
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.sixteen)))

            Button(
                onClick = {
                    coroutineScope.launch {
                        detailsViewModel.downloadGif(gif?.images?.downsizedLarge?.url) { success ->
                            val message = when (val state = detailsViewModel.detailsUiState) {
                                is DetailsUiState.DownloadSuccess -> context.getString(R.string.download_success)
                                is DetailsUiState.DownloadError -> context.getString(R.string.download_failed)
                                else -> ""
                            }
                            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = when (detailsViewModel.detailsUiState) {
                        is DetailsUiState.DownloadLoading -> stringResource(R.string.downloading)
                        else -> stringResource(R.string.download_label)
                    }
                )
            }
        }
    }
}
