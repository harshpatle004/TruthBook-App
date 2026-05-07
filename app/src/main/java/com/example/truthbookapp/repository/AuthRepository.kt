package com.example.truthbookapp.repository

import com.example.truthbookapp.model.request.auth.LoginRequest
import com.example.truthbookapp.model.request.auth.SendOtpRequest
import com.example.truthbookapp.model.request.auth.SetPasswordRequest
import com.example.truthbookapp.model.request.auth.SetUsernameRequest
import com.example.truthbookapp.model.request.auth.VerifyOtpRequest
import com.example.truthbookapp.network.RetrofitInstance

class AuthRepository {

    suspend fun login(

        identifier: String,
        password: String

    ) = RetrofitInstance.api.login(

        LoginRequest(
            identifier = identifier,
            password = password
        )

    )

    suspend fun sendOtp(

        fullName: String,
        email: String

    ) = RetrofitInstance.api.sendOtp(

        SendOtpRequest(
            fullName = fullName,
            email = email
        )

    )

    suspend fun verifyOtp(

        email: String,
        otp: String

    ) = RetrofitInstance.api.verifyOtp(

        VerifyOtpRequest(
            email = email,
            otp = otp
        )

    )

    suspend fun setPassword(

        email: String,
        password: String

    ) = RetrofitInstance.api.setPassword(

        SetPasswordRequest(
            email = email,
            password = password
        )

    )

    suspend fun setUsername(

        email: String,
        userName: String

    ) = RetrofitInstance.api.setUsername(

        SetUsernameRequest(
            email = email,
            userName = userName
        )

    )

}