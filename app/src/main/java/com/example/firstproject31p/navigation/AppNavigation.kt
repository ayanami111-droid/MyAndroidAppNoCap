package com.example.firstproject31p.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.firstproject31p.screens.BalanceScreen
import com.example.firstproject31p.screens.GalleryScreen
import com.example.firstproject31p.screens.HomeScreen
import com.example.firstproject31p.screens.ProfileScreen
import com.example.firstproject31p.screens.SplashScreen


@Composable
fun AppNavigation(navController: NavHostController) {

    NavHost(navController = navController, startDestination = Screen.Splash.route) {
        composable(Screen.Home.route) {
            HomeScreen()
        }
        composable(Screen.Profile.route) {
            ProfileScreen()
        }
        composable(Screen.Balance.route) {
            BalanceScreen()
        }
        composable(Screen.Gallery.route) {
            GalleryScreen(
                onBack = { navController.navigateUp() }
            )
        }
        composable(Screen.Splash.route) {
            SplashScreen(
                {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) {
                            inclusive = true
                        }

                    }
                }
            )
        }
    }
}