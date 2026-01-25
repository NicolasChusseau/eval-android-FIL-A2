package fila2.android.eval.ui.recipe_details

import fila2.android.eval.domain.model.RecipeDetails

data class RecipeDetailsState(
    val isLoading: Boolean = false,
    val recipeDetails: RecipeDetails? = null
)