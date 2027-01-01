package com.codedhaara.mealsapp.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.codedhaara.mealsapp.domain.entity.Category
import com.codedhaara.mealsapp.domain.entity.Country
import com.codedhaara.mealsapp.domain.entity.Meal
import com.codedhaara.mealsapp.domain.repository.MealsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
@HiltViewModel
class MealsViewModel @Inject constructor(
    private val mealsRepository : MealsRepository
) : ViewModel() {

    data class MealUiState(
        val isLoading: Boolean = false,
        val meal : Meal? = null,
    )
    data class IngredientMeasure(val ingredient: String, val measure: String)

    private val _mealUiState = MutableStateFlow<MealUiState>(MealUiState())
    val uiState: StateFlow<MealUiState> = _mealUiState.asStateFlow()



     fun fetchMealsById(mealId:String){
         viewModelScope.launch {
           val mealfetched =   mealsRepository.getMealsById(mealId)
             _mealUiState.update { it -> it.copy(meal = mealfetched)
             }
         }
    }

    fun getMealTags(fullString: String?): List<String> {
        if (fullString.isNullOrBlank()) return emptyList()
        return fullString.split(",")
    }

    fun getIngredients(meal: Meal): List<String> {
        return listOfNotNull(
            meal.strIngredient1, meal.strIngredient2, meal.strIngredient3, meal.strIngredient4, meal.strIngredient5,
            meal.strIngredient6, meal.strIngredient7, meal.strIngredient8, meal.strIngredient9, meal.strIngredient10,
            meal.strIngredient11, meal.strIngredient12, meal.strIngredient13, meal.strIngredient14, meal.strIngredient15,
            meal.strIngredient16, meal.strIngredient17, meal.strIngredient18, meal.strIngredient19, meal.strIngredient20
        ).filter { it.isNotBlank() }
    }

    fun getMeasures(meal: Meal): List<String> {
        return listOfNotNull(
            meal.strMeasure1, meal.strMeasure2, meal.strMeasure3, meal.strMeasure4, meal.strMeasure5,
            meal.strMeasure6, meal.strMeasure7, meal.strMeasure8, meal.strMeasure9, meal.strMeasure10,
            meal.strMeasure11, meal.strMeasure12, meal.strMeasure13, meal.strMeasure14, meal.strMeasure15,
            meal.strMeasure16, meal.strMeasure17, meal.strMeasure18, meal.strMeasure19, meal.strMeasure20
        ).filter { it.isNotBlank() }
    }



    fun getIngredientMeasures(meal: Meal): List<Pair<String,String>> {
        val ingredients = getIngredients(meal)
        val measures = getMeasures(meal)
        return ingredients.zip(measures)
    }
}