package com.codedhaara.mealsapp.domain.entity

import kotlinx.serialization.Serializable


@Serializable
data class Country(
        val strArea : String,
        val strCountry: String,
        //set priority for the countries
)