package com.codedhaara.mealsapp.domain.entity

import kotlinx.serialization.Serializable

@Serializable
data class Meal(
    val strMeal: String,
    val strMealThumb: String,
    val idMeal: String,
    val strArea: String,
    val strCountry: String,
)