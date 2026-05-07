package com.example.truthbookapp.network
import com.example.truthbookapp.model.request.auth.LoginRequest
import com.example.truthbookapp.model.request.auth.SendOtpRequest
import com.example.truthbookapp.model.request.auth.SetPasswordRequest
import com.example.truthbookapp.model.request.auth.SetUsernameRequest
import com.example.truthbookapp.model.request.auth.VerifyOtpRequest
import com.example.truthbookapp.model.response.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi{

    @POST("/api/auth/login")

    suspend fun login (
        @Body request: LoginRequest
    ) : Response<LoginResponse>

    @POST("/api/auth/send-otp")
    suspend fun sendOtp(
        @Body request: SendOtpRequest
    )

    @POST("/api/auth/verify-otp")
    suspend fun verifyOtp(
        @Body request: VerifyOtpRequest
    )

    @POST("/api/auth/set-password")
    suspend fun setPassword(
        @Body request: SetPasswordRequest
    )

    @POST("/api/auth/set-username")
    suspend fun setUsername(
        @Body request: SetUsernameRequest
    )



}