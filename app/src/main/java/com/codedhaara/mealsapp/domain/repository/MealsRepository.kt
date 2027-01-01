package com.codedhaara.mealsapp.domain.repository

import com.codedhaara.mealsapp.data.datasource.MealsApiService
import com.codedhaara.mealsapp.domain.entity.Category
import com.codedhaara.mealsapp.domain.entity.Country
import com.codedhaara.mealsapp.domain.entity.Meal
import javax.inject.Inject

class MealsRepository @Inject constructor(
    private val apiService: MealsApiService
) {
    suspend fun getCategories(): List<Category> {
        return apiService.getCategories().categories
    }

    suspend fun getCountries(): List<Country> {
        return apiService.getCountries().countries
    }

    suspend fun getMealsByCountry(
        country: String
    ): List<Meal> {
        return apiService.getMealsByCountry(country).meals
    }

    suspend fun getMealsById(Id: String): Meal {
        return apiService.getMealById(Id).meals.first()
    }
}