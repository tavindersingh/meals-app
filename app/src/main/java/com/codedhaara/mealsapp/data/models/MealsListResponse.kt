package com.codedhaara.mealsapp.data.models

import kotlinx.serialization.SerialName
import com.codedhaara.mealsapp.domain.entity.Meal
import kotlinx.serialization.Serializable

@Serializable
data class MealsListResponse(

    val meals: List<Meal>
)
