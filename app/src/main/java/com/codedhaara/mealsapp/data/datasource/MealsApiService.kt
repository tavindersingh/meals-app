package com.codedhaara.mealsapp.data.datasource

import com.codedhaara.mealsapp.data.models.CategoriesListResponse
import com.codedhaara.mealsapp.data.models.CountriesListResponse
import com.codedhaara.mealsapp.data.models.MealsListResponse
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface MealsApiService {
    @GET("categories.php")
    suspend fun getCategories(): CategoriesListResponse

    @GET("list.php?a=list")
    suspend fun getCountries() : CountriesListResponse

    @GET ("filter.php")
    suspend fun getMealsByCountry(@Query("a") country: String,) : MealsListResponse
}


object RetrofitClient {
    private val json = Json { ignoreUnknownKeys = true }

    val api: MealsApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://www.themealdb.com/api/json/v1/1/")
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(MealsApiService::class.java)
    }
}