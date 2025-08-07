package com.example.ebookadminb3.ui.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ebookadminb3.ui.screens.AddBooksScreen
import com.example.ebookadminb3.ui.screens.DeleteBooksScreen

@Composable
fun NavApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.DeleteBooksScreen) {
        composable<Routes.DeleteBooksScreen> {
            DeleteBooksScreen(navController = navController)
        }
        composable<Routes.AddBooksScreen> {
            AddBooksScreen(navController = navController)
        }
    }
}
