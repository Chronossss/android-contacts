package com.practicum.playlist_maker_android_gizzatullinartur

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun PlaylistHost(
    navController: NavHostController = rememberNavController()
) {

    fun navigateToSearch() {
        navController.navigate(Screen.SEARCH.route)
    }

    fun navigateToSettings() {
        navController.navigate(Screen.SETTINGS.route)
    }

    fun navigateToMain() {
        navController.navigate(Screen.MAIN.route) {
            popUpTo(Screen.MAIN.route) {
                inclusive = false
            }
            launchSingleTop = true
        }
    }

    NavHost(
        navController = navController,
        startDestination = Screen.MAIN.route
    ) {

        composable(Screen.MAIN.route) {
            MainScreen { name ->
                when (name) {
                    "Поиск" -> navigateToSearch()
                    "Настройки" -> navigateToSettings()
                }
            }
        }

        composable(Screen.SEARCH.route) {
            SearchScreen(
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.SETTINGS.route) {
            SettingsScreen()
        }
    }
}