package com.example.listpasapp.network

import com.example.listpasapp.model.LoginRequest
import com.example.listpasapp.model.LoginResponse
import com.example.listpasapp.model.PasienResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.GET

interface ApiService {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("pasien")
    suspend fun getPasien(
        @Header("Authorization") token: String
    ): Response<PasienResponse>
}