package com.codedhaara.mealsapp.domain.repository

import com.codedhaara.mealsapp.data.datasource.RetrofitClient
import com.codedhaara.mealsapp.domain.entity.Category
import com.codedhaara.mealsapp.domain.entity.Country
import com.codedhaara.mealsapp.domain.entity.Meal

class MealsRepository(
    private val apiClient: RetrofitClient
) {
    suspend fun getCategories(): List<Category> {
        return apiClient.api.getCategories().categories
    }
    suspend fun getCountries() : List<Country> {
        return apiClient.api.getCountries().countries
    }


    suspend fun getMealsByCountry(
        country: String
    ): List<Meal> {
        return apiClient.api.getMealsByCountry(country).meals
    }

}