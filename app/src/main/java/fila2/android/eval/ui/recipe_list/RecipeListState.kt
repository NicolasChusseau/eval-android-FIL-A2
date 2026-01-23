package fila2.android.eval.ui.recipe_list

import fila2.android.eval.domain.model.Recipe

data class RecipeListState(
    val isLoading: Boolean = false,
    val searchTerm: String = "",
    val recipes: List<Recipe> = emptyList(),
    val recipesToDisplay: List<Recipe> = emptyList(),
    val displayType: RecipeDisplayType = RecipeDisplayType.ALPHABETIC
)

enum class RecipeDisplayType {
    ALPHABETIC, REVERSED
}