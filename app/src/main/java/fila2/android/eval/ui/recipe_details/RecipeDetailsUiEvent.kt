package fila2.android.eval.ui.recipe_details

sealed interface RecipeDetailsUiEvent {

    data class FindRecipeDetails(val id: Int) : RecipeDetailsUiEvent

}
