package com.example.giphyapplication.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import com.example.giphyapplication.NavigationConstants
import com.example.giphyapplication.R
import com.example.giphyapplication.data.models.Gif
import com.example.giphyapplication.presentation.viewmodels.GiphyUiState
import com.example.giphyapplication.presentation.viewmodels.MainViewModel
import com.example.giphyapplication.presentation.viewmodels.SharedViewModel

@Composable
fun MainScreen(
    mainViewModel: MainViewModel,
    sharedViewModel: SharedViewModel,
    navController: NavHostController
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }

    // Fetch trending GIFs when the screen is first entered
    LaunchedEffect(Unit) {
        mainViewModel.fetchTrendingGifs()
    }

    when (val state = mainViewModel.uiState) {
        is GiphyUiState.Loading -> {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        is GiphyUiState.Success -> {
            Box(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(
                            top = WindowInsets.statusBars.asPaddingValues().calculateTopPadding()
                        )
                ) {
                    TextField(
                        value = searchQuery,
                        onValueChange = { newValue ->
                            searchQuery = newValue
                            mainViewModel.doSearchGifs(searchQuery)
                        },
                        label = { Text(stringResource(R.string.search_textfield_label)) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    // GIF List
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(dimensionResource(R.dimen.sixteen))
                    ) {
                        items(state.gifs) { gif ->
                            GifItem(gif) {
                                sharedViewModel.setSelectedGif(gif)
                                navController.navigate("${NavigationConstants.GIF_DETAILS_PATH}/${gif.id}")
                            }
                        }
                    }
                }
            }

        }

        is GiphyUiState.Error -> {
            Box(
                modifier = Modifier
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = state.message,
                    color = Color.Red,
                    modifier = Modifier.padding(dimensionResource(R.dimen.sixteen))
                )
            }
        }
    }
}

@Composable
fun GifItem(gif: Gif, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .padding(dimensionResource(R.dimen.eight))
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(dimensionResource(R.dimen.eight)),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.sixteen))
        ) {
            // Title
            Text(
                text = gif.title ?: "Untitled",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = dimensionResource(R.dimen.eight))
            )

            // GIF Image
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(gif.images.downsizedLarge.url)
                    .build(),
                contentDescription = gif.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.gif_size))
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )
        }
    }
}
