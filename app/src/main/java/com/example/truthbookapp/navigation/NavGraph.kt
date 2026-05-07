package com.example.truthbookapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import com.example.truthbookapp.ui.auth.LoginScreen
import com.example.truthbookapp.ui.auth.SignUpScreen
import com.example.truthbookapp.ui.auth.SplashScreen
import com.example.truthbookapp.ui.home.HomeScreen

@Composable
fun NavGraph(navController: NavHostController){

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {

            SplashScreen(navController)
        }

        composable("login") {
            LoginScreen(navController)

        }

        composable("signup") {

            SignUpScreen()

        }
        composable("home") {
            HomeScreen()

        }
    }

}