package com.codedhaara.mealsapp.data.models

import com.codedhaara.mealsapp.domain.entity.Country
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CountriesListResponse(
    @SerialName("meals")
    val countries : List<Country>
    //display favourable 10 countries 1st
)