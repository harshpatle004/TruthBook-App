package com.example.truthbookapp.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.text.ClickableText
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.truthbookapp.R
import com.example.truthbookapp.viewModel.LoginViewModel
import com.example.truthbookapp.viewModel.state.LoginState


@Composable
fun LoginScreen(navController: NavHostController) {


val viewModel : LoginViewModel = viewModel()





    val state by viewModel.state.collectAsState()

    LaunchedEffect(state.isLoggedIn) {
        if (state.isLoggedIn) {
            navController.navigate("home") {
                popUpTo("login") { inclusive = true }
            }
        }
    }

    LoginContent(
        navController = navController,
        state = state,
        onIdentifierChange = viewModel::onIdentifierChange,
        onPasswordChange = viewModel::onPasswordChange,
        onLoginClick = viewModel::login
    )


}

@Composable
fun LoginContent(
    state: LoginState,

    onIdentifierChange: (String) -> Unit,

    onPasswordChange: (String) -> Unit,

    navController: NavHostController?,

    onLoginClick: () -> Unit,) {



    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier.fillMaxSize()
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(450.dp)
                    .clip(
                        GenericShape { size, _ ->

                            moveTo(0f, 0f)

                            lineTo(0f, size.height - 120f)

                            quadraticBezierTo(
                                size.width / 2,
                                size.height + 100f,
                                size.width - 0f,
                                size.height - 200f
                            )

                            lineTo(size.width, 0f)

                            close()
                        }
                    )
                    .background(
                        color = colorResource(R.color.blueBox)
                    )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 200.dp),

                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "TruthBook",
                        fontSize = 48.sp,
                        color = colorResource(R.color.white),
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Cursive
                    )

                    Text(
                        text = "Share your truth with the world",
                        fontSize = 18.sp,
                        color = colorResource(R.color.white),
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Normal
                    )
                }
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp) // ← consistent horizontal padding for whole section

            ) {

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Enter your email/username",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(bottom = 6.dp), // ← tight gap between label and field
                    color = colorResource(R.color.blueBox)
                )

                OutlinedTextField(
                    value = state.identifier,
                    onValueChange = {
                        onIdentifierChange(it)
                    },
                    placeholder = {
                        Text(
                            text = "Email/username",
                            color = colorResource(R.color.blueBox)
                        )
                    },
                    maxLines = 1,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = colorResource(R.color.blueBox),
                        unfocusedBorderColor = colorResource(R.color.blueBox),
                        cursorColor = colorResource(R.color.blueBox)
                    ),
                    shape = RoundedCornerShape(25.dp),
                    modifier = Modifier.fillMaxWidth() // ← fills full width consistently
                )

                Spacer(modifier = Modifier.height(16.dp)) // ← consistent gap between fields

                Text(
                    text = "Enter your Password",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(bottom = 6.dp), // ← same tight gap as above
                    color = colorResource(R.color.blueBox)
                )

                OutlinedTextField(
                    value = state.password,
                    onValueChange = {
                      onPasswordChange(it)
                    },
                    placeholder = {
                        Text(
                            text = "Password",
                            color = colorResource(R.color.blueBox)
                        )
                    },
                    visualTransformation = PasswordVisualTransformation(),

                    maxLines = 1,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = colorResource(R.color.blueBox),
                        unfocusedBorderColor = colorResource(R.color.blueBox),
                        cursorColor = colorResource(R.color.blueBox)
                    ),
                    shape = RoundedCornerShape(25.dp),
                    modifier = Modifier.fillMaxWidth() // ← fills full width consistently
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { onLoginClick() },
                    enabled = !state.isLoading,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .height(48.dp)
                        .fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorResource(R.color.blueBox)
                    )
                ) {
                    if (state.isLoading) {
                        CircularProgressIndicator(
                            color = Color.White,
                            strokeWidth = 2.dp,
                            modifier = Modifier.height(20.dp).padding(end = 8.dp)
                        )
                    } else {
                        Text(
                            text = "Login",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (state.errorMessage != null) {

                    Text(
                        text = state.errorMessage,
                        color = Color.Red
                    )

                }

                ClickableText(
                    text = buildAnnotatedString {
                        withStyle(
                            style = SpanStyle(
                                color = Color.Gray,
                                fontSize = 14.sp
                            )
                        ) {
                            append("Don't have an account? ")
                        }
                        pushStringAnnotation(tag = "SIGNUP", annotation = "signup")
                        withStyle(
                            style = SpanStyle(
                                color = colorResource(R.color.blueBox),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                textDecoration = TextDecoration.Underline
                            )
                        ) {
                            append("Sign Up")
                        }
                        pop()
                    },
                    onClick = { offset ->
                        navController?.navigate("signup")
                    },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )



                Spacer(modifier = Modifier.height(10.dp))

            }


        }
    }
}