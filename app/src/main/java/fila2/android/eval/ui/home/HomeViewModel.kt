package fila2.android.eval.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import fila2.android.eval.data.repository.RecipeRepositoryImpl
import fila2.android.eval.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class HomeViewModel(
    private val recipeRepository: RecipeRepository = RecipeRepositoryImpl()
) : ViewModel() {

    private val _state: MutableStateFlow<HomeState> = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState>
        get() = _state.asStateFlow()

    init {
        println("HomeViewModel initialized")
    }

    fun onEvent(event: HomeUIEvent) {
        when (event) {
            is HomeUIEvent.FindCategories -> findCategories()
        }
    }

    private fun findCategories() {
        viewModelScope.launch {
            _state.update { state ->
                state.copy(isLoading = true)
            }
            recipeRepository.findCategories().collect { result ->
                result.fold(
                    onSuccess = { categories ->
                        _state.update { state ->
                            state.copy(categories = categories, isLoading = false)
                        }
                    },
                    onFailure = { _ -> // TODO : faire une meilleur gestion d'erreur
                        _state.update { state ->
                            state.copy(categories = emptyList(), isLoading = false)
                        }
                    }
                )
            }
        }
    }
}
