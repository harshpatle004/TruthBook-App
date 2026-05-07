package com.example.truthbookapp.model.request.auth

data class VerifyOtpRequest (
    val email : String ,
    val otp : String
)