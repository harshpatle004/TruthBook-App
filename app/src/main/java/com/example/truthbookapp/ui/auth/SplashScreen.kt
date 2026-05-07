package com.example.truthbookapp.ui.auth


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController

import com.airbnb.lottie.compose.*

import com.example.truthbookapp.R
import com.example.truthbookapp.datastore.TokenManager
import com.example.truthbookapp.navigation.Screen
import com.example.truthbookapp.viewModel.state.AuthState
import com.example.truthbookapp.viewModel.AuthViewModel
import com.example.truthbookapp.viewModel.factory.AuthViewModelFactory

import kotlinx.coroutines.delay



@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SplashScreenPreview() {
    SplashScreenContent()
}


@Composable
fun SplashScreen(navController: NavController) {

    val context = LocalContext.current

    val tokenManager = TokenManager(context)

    val viewModel: AuthViewModel = viewModel(
        factory = AuthViewModelFactory(tokenManager)
    )

    val authState = viewModel.authState.collectAsState()

    var splashFinished by remember {
        mutableStateOf(false)
    }

    LaunchedEffect(Unit) {
        delay(3000)
        splashFinished = true
    }

    LaunchedEffect(splashFinished, authState.value) {

        if (splashFinished) {

            when (authState.value) {

                AuthState.Authenticated -> {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) {
                            inclusive = true
                        }
                    }
                }

                AuthState.Unauthenticated -> {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) {
                            inclusive = true
                        }
                    }
                }

                else -> Unit
            }
        }
    }

    SplashScreenContent()
}




@Composable
fun SplashScreenContent() {

    val composition by rememberLottieComposition(
        LottieCompositionSpec.RawRes(R.raw.splashscreen)
    )

    val progress by animateLottieCompositionAsState(
        composition = composition,
        iterations = LottieConstants.IterateForever
    )

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            LottieAnimation(
                composition = composition,
                progress = { progress }
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "TruthBook",
                fontSize = 48.sp,
                color = colorResource(R.color.primary_blue),
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Cursive
            )
        }
    }
}