package fila2.android.eval.ui.recipe_details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fila2.android.eval.data.repository.RecipeRepositoryImpl
import fila2.android.eval.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RecipeDetailsViewModel(
    private val recipeRespository: RecipeRepository = RecipeRepositoryImpl()
) : ViewModel() {

    private val _state: MutableStateFlow<RecipeDetailsState> =
        MutableStateFlow(RecipeDetailsState())

    val state: StateFlow<RecipeDetailsState>
        get() = _state.asStateFlow()

    init {
        println("RecipeDetailsViewModel initialized")
    }

    fun onEvent(event: RecipeDetailsUiEvent) {
        when (event) {
            is RecipeDetailsUiEvent.FindRecipeDetails -> findRecipeDetails(event.id)
        }
    }


    private fun findRecipeDetails(id: Int) {
        viewModelScope.launch {
            _state.update { state ->
                state.copy(isLoading = true)
            }
            recipeRespository.findRecipeDetail(id = id).collect { result ->
                result.fold(
                    onSuccess = { recipeDetails ->
                        _state.update { state ->
                            state.copy(recipeDetails = recipeDetails, isLoading = false)
                        }
                    },
                    onFailure = { _ ->
                        _state.update { state ->
                            state.copy(recipeDetails = null, isLoading = false)
                        }
                    }
                )
            }
        }
    }

}