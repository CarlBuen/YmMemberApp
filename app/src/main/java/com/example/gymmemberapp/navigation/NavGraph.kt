package com.example.gymmemberapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.gymmemberapp.screens.HomeScreen
import com.example.gymmemberapp.screens.LoginScreen
import com.example.gymmemberapp.screens.OnboardingScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "onboarding" // 👈 Start with the onboarding screen
    ) {
        composable("onboarding") {
            OnboardingScreen(navController)
        }
        composable("login") {
            LoginScreen(navController)
        }
        composable("home") {
            HomeScreen()
        }
    }
}
