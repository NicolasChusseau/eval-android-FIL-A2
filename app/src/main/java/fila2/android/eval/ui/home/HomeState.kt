package fila2.android.eval.ui.home

import fila2.android.eval.domain.model.RecipeCategory

data class HomeState(
    val isLoading: Boolean = false,
    val categories: List<RecipeCategory> = emptyList()
)