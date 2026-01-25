package fila2.android.eval.ui.recipe_list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fila2.android.eval.R
import fila2.android.eval.domain.model.Recipe
import fila2.android.eval.ui.component.RecipeCard

@Composable
fun RecipeListScreen(
    category: String,
    state: RecipeListState,
    onRecipeClicked: (recipe: Recipe) -> Unit,
    onBackArrowClicked: () -> Unit,
    modifier: Modifier = Modifier,
    onEvent: (RecipeListUiEvent) -> Unit = {}
) {

    LaunchedEffect(true) {
        onEvent.invoke(RecipeListUiEvent.FindRecipes(category))
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = {
                    onBackArrowClicked.invoke()
                },
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.baseline_arrow_back_ios_new_24),
                    contentDescription = stringResource(R.string.back_stack_content_description)
                )
            }
            Text(
                text = stringResource(R.string.category_text, category),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f),
                color = Color.Magenta,
                textAlign = TextAlign.Center
            )
            IconButton(
                onClick = {
                    onEvent(RecipeListUiEvent.ChangeSortRecipesType)
                },
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.outline_sort_by_alpha_24),
                        contentDescription = stringResource(R.string.alphabetic_sort)
                    )
                    Icon(
                        imageVector =
                            if (RecipeDisplayType.ALPHABETIC == state.displayType) ImageVector.vectorResource(
                                R.drawable.baseline_arrow_downward_24
                            )
                            else ImageVector.vectorResource(R.drawable.outline_arrow_upward_24),
                        contentDescription = if (RecipeDisplayType.ALPHABETIC == state.displayType) stringResource(
                            R.string.descending_order
                        ) else stringResource(R.string.ascending_order)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            value = state.searchTerm,
            onValueChange = {
                onEvent(RecipeListUiEvent.ChangeSearchText(it))
            },
            trailingIcon = {
                IconButton(
                    onClick = {
                        onEvent(RecipeListUiEvent.ClearSearchTerm)
                    }
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.baseline_clear_24),
                        contentDescription = stringResource(R.string.clear_search_term)
                    )
                }
            }
        )
        Spacer(modifier = Modifier.height(24.dp))
        LazyVerticalStaggeredGrid(
            modifier = Modifier.padding(8.dp),
            columns = StaggeredGridCells.Fixed(count = 2)
        ) {
            items(state.recipesToDisplay) { recipe ->
                RecipeCard(
                    recipe = recipe,
                    onClick = {
                        onRecipeClicked.invoke(recipe)
                    }
                )
            }
        }
    }

    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecipeListScreenPreview() {
    RecipeListScreen(
        category = "Category",
        state = RecipeListState(),
        onRecipeClicked = {},
        onBackArrowClicked = {}
    )
}
