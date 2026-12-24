package com.codedhaara.mealsapp.data.models

import com.codedhaara.mealsapp.domain.entity.Category
import kotlinx.serialization.Serializable

@Serializable
data class CategoriesListResponse(
    val categories: List<Category>,
)

