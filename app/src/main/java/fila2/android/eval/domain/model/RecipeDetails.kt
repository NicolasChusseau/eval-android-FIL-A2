package fila2.android.eval.domain.model

data class RecipeDetails(
    val id: String,
    val name: String,
    val area: String,
    val instructions: String,
    val imageUrl: String,
    val ingredients: List<Ingredient>,
    val sourceUrl: String?,
    val youtubeUrl: String?
)

data class Ingredient(
    val name: String,
    val measure: String
)
