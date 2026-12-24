package com.codedhaara.mealsapp.domain.repository

import com.codedhaara.mealsapp.data.datasource.RetrofitClient
import com.codedhaara.mealsapp.domain.entity.Category

class MealsRepository(
    private val apiClient: RetrofitClient
) {
    suspend fun getCategories(): List<Category> {
        return apiClient.api.getCategories().categories
    }
}