package com.firebasedemo.myapplication.domain.models

data class AuthRequest(
    val email: String,
    val password: String,
    val name: String? = null
)

data class AuthResponse(
    val message: String?,
    val session: SupabaseSession?,
    val error: String?
)

data class SupabaseSession(
    val access_token: String
)