package com.firebasedemo.myapplication.data.remote

import com.firebasedemo.myapplication.domain.models.AuthRequest
import com.firebasedemo.myapplication.domain.models.AuthResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("/auth/login")
    suspend fun login(@Body request: AuthRequest): Response<AuthResponse>

    @POST("/auth/register")
    suspend fun register(@Body request: AuthRequest): Response<AuthResponse>
}