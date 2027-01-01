package com.codedhaara.mealsapp.di

import com.codedhaara.mealsapp.data.datasource.MealsApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

@Module
@InstallIn(ActivityComponent::class)
object ApiModule {

    @Provides
    fun provideApiClient(
        // Potential dependencies of this type
    ): MealsApiService {
       val json = Json { ignoreUnknownKeys = true }
        return Retrofit.Builder()
            .baseUrl("https://www.themealdb.com/api/json/v1/1/")
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(MealsApiService::class.java)
    }
}