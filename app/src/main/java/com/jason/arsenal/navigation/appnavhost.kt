package com.jason.arsenal.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jason.arsenal.ui.theme.screens.homescreen.HomeScreen
import com.jason.arsenal.ui.theme.screens.loginscreen.LoginScreen
import com.jason.arsenal.ui.theme.screens.registerscreen.RegisterScreen
import com.jason.arsenal.ui.theme.screens.splashscreen.SplashScreen

@Composable
fun Appnavhost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH,
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = startDestination,
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(navController)
        }
        composable(ROUTE_HOME) {
            HomeScreen(navController)
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(navController)
        }
        composable(ROUTE_REGISTER) {
            RegisterScreen(navController)
        }
        // Add other routes as needed. Placeholders for now.
        composable(ROUTE_DASHBOARD) { /* DashboardScreen(navController) */ }
        composable(ROUTE_ADD_PRODUCT) { /* AddProductsScreen(navController) */ }
        composable(ROUTE_VIEW_PRODUCT) { /* ViewProductsScreen(navController) */ }
    }
}
