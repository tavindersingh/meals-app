package com.codedhaara.mealsapp.di


import com.codedhaara.mealsapp.data.datasource.MealsApiService
import com.codedhaara.mealsapp.domain.entity.Meal
import com.codedhaara.mealsapp.domain.repository.MealsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityComponent

@Module
@InstallIn(ActivityComponent::class)
object RespositoryModule {

    @Provides
    fun provideMealRespository(
    apiService : MealsApiService
    ): MealsRepository {
      return MealsRepository(apiService)
    }
}