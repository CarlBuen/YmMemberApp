package com.example.gymmemberapp.data.authentication

import retrofit2.http.Body
import retrofit2.http.POST

// Data classes for API Request/Response
// Note: You would likely put these in a separate 'network' or 'dto' package in a real app
data class AuthRequest(val email: String, val password: String)
data class AuthResponse(val token: String, val userId: String) // Server sends back a JWT and the user's ID

/**
 * Retrofit interface defining the authentication endpoints on the backend server.
 */
interface AuthApiService {

    // You would replace BASE_URL with your actual server URL in the Retrofit setup.
    companion object {
        const val BASE_URL = "https://api.yourgymserver.com/api/"
    }

    @POST("auth/login")
    suspend fun login(@Body request: AuthRequest): AuthResponse

    @POST("auth/register")
    suspend fun register(@Body request: AuthRequest): AuthResponse
}
