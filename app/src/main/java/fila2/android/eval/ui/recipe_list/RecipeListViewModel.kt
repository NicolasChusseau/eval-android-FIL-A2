package fila2.android.eval.ui.recipe_list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fila2.android.eval.data.repository.RecipeRepositoryImpl
import fila2.android.eval.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RecipeListViewModel(
    private val recipeRepository: RecipeRepository = RecipeRepositoryImpl()
) : ViewModel() {

    private val _state: MutableStateFlow<RecipeListState> = MutableStateFlow(RecipeListState())

    val state: StateFlow<RecipeListState>
        get() = _state.asStateFlow()

    init {
        println("RecipeListViewModel initialized")
    }


    fun onEvent(event: RecipeListUiEvent) {
        when (event) {
            is RecipeListUiEvent.FindRecipes -> findRecipe(event.category)
            is RecipeListUiEvent.ChangeSearchText -> updateSearchText(event.searchTerm)
            is RecipeListUiEvent.ClearSearchTerm -> clearSearchTerm()
            is RecipeListUiEvent.ChangeSortRecipesType -> changeSortRecipeType()
        }
    }

    private fun findRecipe(category: String) {
        viewModelScope.launch {
            _state.update { state ->
                state.copy(isLoading = true)
            }
            recipeRepository.findRecipes(category).collect { result ->
                result.fold(
                    onSuccess = { recipes ->
                        _state.update { state ->
                            state.copy(
                                recipes = recipes,
                                recipesToDisplay = recipes,
                                isLoading = false
                            )
                        }
                    },
                    onFailure = { _ -> // TODO : faire une meilleur gestion d'erreur
                        _state.update { state ->
                            state.copy(
                                recipes = emptyList(),
                                recipesToDisplay = emptyList(),
                                isLoading = false
                            )
                        }
                    }
                )
            }
        }
    }

    private fun updateSearchText(text: String) {
        _state.update {
            it.copy(searchTerm = text)
        }
        filterRecipes()
    }

    private fun clearSearchTerm() {
        _state.update {
            it.copy(searchTerm = "")
        }
        filterRecipes()
    }

    private fun changeSortRecipeType() {
        val newDisplayType = when (state.value.displayType) {
            RecipeDisplayType.ALPHABETIC -> RecipeDisplayType.REVERSED
            RecipeDisplayType.REVERSED -> RecipeDisplayType.ALPHABETIC
        }
        _state.update {
            it.copy(displayType = newDisplayType)
        }
        sortRecipes()
    }

    private fun filterRecipes() {
        val recipes = state.value.recipes
        val searchTerm = state.value.searchTerm
        val filteredRecipesToDisplay =
            recipes.filter { recipe -> recipe.name.contains(other = searchTerm, ignoreCase = true) }
        _state.update {
            it.copy(recipesToDisplay = filteredRecipesToDisplay)
        }
        sortRecipes()
    }

    private fun sortRecipes() {
        val displayType = state.value.displayType
        val recipesToDisplay = state.value.recipesToDisplay
        val sortedRecipesToDisplay = when (displayType) {
            RecipeDisplayType.ALPHABETIC -> recipesToDisplay.sortedBy { it.name }
            RecipeDisplayType.REVERSED -> recipesToDisplay.sortedBy { it.name }.reversed()
        }
        _state.update {
            it.copy(recipesToDisplay = sortedRecipesToDisplay)
        }
    }


}