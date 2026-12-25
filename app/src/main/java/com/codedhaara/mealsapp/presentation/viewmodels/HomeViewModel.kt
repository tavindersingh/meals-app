package com.codedhaara.mealsapp.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codedhaara.mealsapp.data.datasource.RetrofitClient
import com.codedhaara.mealsapp.domain.entity.Category
import com.codedhaara.mealsapp.domain.entity.Country
import com.codedhaara.mealsapp.domain.entity.Meal
import com.codedhaara.mealsapp.domain.repository.MealsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading: Boolean = false,
    val categories: List<Category> = emptyList(),
    val countries: List<Country> = emptyList(),
    val mealsByCountry : List<Meal> = emptyList(),
)

class HomeViewModel(
//    private val mealsRepository: MealsRepository
) : ViewModel() {
    val mealsRepository = MealsRepository(RetrofitClient)

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()


    init {
        _uiState.update {
            it.copy(isLoading = true)
        }

        getCategories()
        getCountries()
        getMealsByCountry()

        _uiState.update { state ->
            state.copy(
                isLoading = false
            )
        }
    }

    fun getCategories() {
        viewModelScope.launch {

            val categories = mealsRepository.getCategories()

            _uiState.update { state ->
                state.copy(
                    categories = categories,
                )
            }
        }
    }

    fun getCountries() {
        viewModelScope.launch {
            val countries = mealsRepository.getCountries()
            //set priority of countries here , sort country by priority
            _uiState.update { state ->
                state.copy(
                    countries = countries
                )
            }

        }
    }

    fun getMealsByCountry(country: String = "Japan"){
        viewModelScope.launch {
             val meals = mealsRepository.getMealsByCountry(country)
            _uiState.update { state ->
                state.copy(
                    mealsByCountry = meals
                )
            }
        }
    }
}

