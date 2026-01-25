package fila2.android.eval

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import fila2.android.eval.ui.home.HomeScreen
import fila2.android.eval.ui.home.HomeViewModel
import fila2.android.eval.ui.recipe_details.RecipeDetailsScreen
import fila2.android.eval.ui.recipe_details.RecipeDetailsViewModel
import fila2.android.eval.ui.recipe_list.RecipeListScreen
import fila2.android.eval.ui.recipe_list.RecipeListViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()

            Scaffold { paddingValues ->
                NavHost(
                    navController = navController,
                    startDestination = "Home"
                ) {
                    composable(route = "Home") {
                        val homeViewModel: HomeViewModel = viewModel()
                        val state by homeViewModel.state.collectAsStateWithLifecycle()

                        HomeScreen(
                            modifier = Modifier.padding(paddingValues),
                            onEvent = homeViewModel::onEvent,
                            state = state,
                            onRecipeCategoryClicked = { category ->
                                navController.navigate("RecipeList/${category.name}")
                            }
                        )
                    }
                    composable(
                        route = "RecipeList/{category}",
                        arguments = listOf(navArgument("category") {
                            type = NavType.StringType
                        })
                    ) { navBackStackEntry ->
                        val category = navBackStackEntry.arguments?.getString("category") ?: ""
                        val recipeListViewModel: RecipeListViewModel = viewModel()
                        val state by recipeListViewModel.state.collectAsStateWithLifecycle()

                        RecipeListScreen(
                            category = category,
                            modifier = Modifier.padding(paddingValues),
                            onEvent = recipeListViewModel::onEvent,
                            state = state,
                            onRecipeClicked = { recipe ->
                                navController.navigate("RecipeDetails/${recipe.id}")
                            },
                            onBackArrowClicked = {
                                navController.popBackStack()
                            }
                        )
                    }
                    composable(
                        route = "RecipeDetails/{id}",
                        arguments = listOf(navArgument("id") {
                            type = NavType.IntType
                        })
                    ) { navBackStackEntry ->
                        val id = navBackStackEntry.arguments?.getInt("id") ?: 0
                        val recipeDetailViewModel: RecipeDetailsViewModel = viewModel()
                        val state by recipeDetailViewModel.state.collectAsStateWithLifecycle()

                        RecipeDetailsScreen(
                            id = id,
                            onBackArrowClicked = {
                                navController.popBackStack()
                            },
                            onEvent = recipeDetailViewModel::onEvent,
                            state = state,
                            modifier = Modifier.padding(paddingValues)
                        )
                    }
                }
            }

        }
    }
}