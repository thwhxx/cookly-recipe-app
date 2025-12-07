package com.example.cookly.data.source.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {

    // Search meals by keyword
    @GET("search.php")
    suspend fun searchMeals(
        @Query("s") query: String
    ): MealResponse

    // Lookup meal by ID
    @GET("lookup.php")
    suspend fun getMealById(
        @Query("i") id: String
    ): MealResponse
}
