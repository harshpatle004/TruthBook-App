package com.example.truthbookapp.viewModel.state

data class SignupState(

    val fullName: String = "",
    val email: String = "",
    val otp: String = "",
    val password: String = "",
    val username: String = "",

    val currentStep: SignupStep = SignupStep.ENTER_DETAILS,

    val isLoading: Boolean = false,
    val errorMessage: String? = null,

    val token: String? = null

)