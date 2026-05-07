package com.example.truthbookapp.viewModel.event

sealed class SignupEvent {

    data class FullNameChanged(val value: String) : SignupEvent()

    data class EmailChanged(val value: String) : SignupEvent()

    data class OtpChanged(val value: String) : SignupEvent()

    data class PasswordChanged(val value: String) : SignupEvent()

    data class UsernameChanged(val value: String) : SignupEvent()

    data object SendOtp : SignupEvent()

    data object VerifyOtp : SignupEvent()

    data object SetPassword : SignupEvent()

    data object SetUsername : SignupEvent()

}