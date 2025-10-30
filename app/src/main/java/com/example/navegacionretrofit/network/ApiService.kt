package com.example.navegacionretrofit.network

import com.example.navegacionretrofit.data.Character
import com.example.navegacionretrofit.data.CharactersResponse
import com.example.navegacionretrofit.data.Transformation
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("characters")
    suspend fun getCharacters(
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): CharactersResponse

    @GET("characters/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): Character

    @GET("transformations/{id}")
    suspend fun getTransformationById(@Path("id") id: Int): Transformation
}