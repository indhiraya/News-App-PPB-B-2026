package com.example.newsapp.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.newsapp.ui.screens.DetailScreen
import com.example.newsapp.ui.screens.HomeScreen
import com.example.newsapp.viewmodel.NewsViewModel

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val newsViewModel: NewsViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                viewModel = newsViewModel
            ) { article ->
                newsViewModel.selectedArticle = article
                navController.navigate("detail")
            }
        }

        composable("detail") {
            val article = newsViewModel.selectedArticle

            if (article != null) {
                DetailScreen(
                    article = article,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}