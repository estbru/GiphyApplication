package com.example.giphyapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.giphyapplication.presentation.screens.GifDetailsScreen
import com.example.giphyapplication.presentation.screens.MainScreen
import com.example.giphyapplication.presentation.viewmodels.DetailsViewModel
import com.example.giphyapplication.presentation.viewmodels.MainViewModel
import com.example.giphyapplication.presentation.viewmodels.SharedViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val mainViewModel: MainViewModel by viewModels()
    private val detailsViewModel: DetailsViewModel by viewModels()
    private val sharedViewModel: SharedViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface {
                    SetupNavGraph(mainViewModel, detailsViewModel, sharedViewModel)
                }
            }
        }
    }
}

@Composable
fun SetupNavGraph(
    mainViewModel: MainViewModel,
    detailsViewModel: DetailsViewModel,
    sharedViewModel: SharedViewModel
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = NavigationConstants.MAIN_SCREEN) {
        composable(NavigationConstants.MAIN_SCREEN) {
            MainScreen(mainViewModel, sharedViewModel, navController)
        }
        composable(
            NavigationConstants.GIF_DETAILS_SCREEN,
            arguments = listOf(navArgument(NavigationConstants.ARG_ID) {
                type = NavType.StringType
            })
        ) { backStackEntry ->
            val gifId = backStackEntry.arguments?.getString(NavigationConstants.ARG_ID)
            GifDetailsScreen(gifId, detailsViewModel, sharedViewModel)
        }
    }
}
