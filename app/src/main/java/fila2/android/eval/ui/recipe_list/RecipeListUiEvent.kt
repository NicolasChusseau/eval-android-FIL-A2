package fila2.android.eval.ui.recipe_list

sealed interface RecipeListUiEvent {

    data class FindRecipes(val category: String) : RecipeListUiEvent

    data class ChangeSearchText(val searchTerm: String) : RecipeListUiEvent

    data object ClearSearchTerm : RecipeListUiEvent

    data object ChangeSortRecipesType : RecipeListUiEvent

}
