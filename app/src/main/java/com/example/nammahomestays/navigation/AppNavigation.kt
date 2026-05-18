package com.nammahomestays.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.nammahomestays.ui.screens.DailyMenuScreen
import com.nammahomestays.ui.screens.DashboardScreen
import com.nammahomestays.ui.screens.HomeProfileScreen
import com.nammahomestays.ui.screens.InquiryScreen
import com.nammahomestays.ui.screens.LocalGuideScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {

    NavHost(
        navController = navController,
        startDestination = "dashboard"
    ) {

        composable(route = "dashboard") {
            DashboardScreen(navController)
        }

        composable(route = "home_profile") {
            HomeProfileScreen(navController)
        }

        composable(route = "daily_menu") {
            DailyMenuScreen(navController)
        }

        composable(route = "inquiry") {
            InquiryScreen(navController)
        }

        composable(route = "local_guide") {
            LocalGuideScreen(navController)
        }
    }
}