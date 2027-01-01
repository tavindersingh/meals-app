package com.codedhaara.mealsapp.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codedhaara.mealsapp.domain.entity.Category
import com.codedhaara.mealsapp.domain.entity.Country
import com.codedhaara.mealsapp.domain.entity.Meal
import com.codedhaara.mealsapp.domain.repository.MealsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.coroutines.cancellation.CancellationException

data class HomeUiState(
    val isLoading: Boolean = true,
    val categories: List<Category> = emptyList(),
    val countries: List<Country> = emptyList(),
    val mealsByCountry: List<Meal> = emptyList(),
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val mealsRepository: MealsRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadHome()
    }

    fun loadHome() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                coroutineScope {
                    launch { getCategories() }
                    launch { getCountries() }
                    launch { getMealsByCountry() }
                } // waits here until all three finish
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                //  _uiState.update { it.copy(errorMessage = "Couldn't load meals. Please try again.") }
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun getCategories() {
        viewModelScope.launch {
            try {
                val categories = mealsRepository.getCategories()
                _uiState.update { state ->
                    state.copy(
                        categories = categories,
                    )
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun getCountries() {
        viewModelScope.launch {
            //    delay(3000.milliseconds)
            try {
                val countries = mealsRepository.getCountries()
                _uiState.update { state ->
                    state.copy(
                        countries = countries
                    )
                }
            } catch (e: Exception) {
            }
        }
    }

    fun getMealsByCountry(country: String = "Japan") {
        viewModelScope.launch {
            // delay(5000.milliseconds)
            try {
                val meals = mealsRepository.getMealsByCountry(country)
                _uiState.update { state ->
                    state.copy(
                        mealsByCountry = meals,
                        isLoading = false
                    )
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }
}

