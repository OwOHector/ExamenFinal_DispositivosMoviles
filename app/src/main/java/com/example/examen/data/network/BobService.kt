package com.example.examen.data.network

import com.example.examen.data.model.Character
import retrofit2.http.GET
import retrofit2.http.Query

interface BobService {
    @GET("characters/")
    suspend fun getCharacters(
        @Query("limit") limit: Int = 50,
        @Query("skip") skip: Int = 0
    ): List<Character>
}
