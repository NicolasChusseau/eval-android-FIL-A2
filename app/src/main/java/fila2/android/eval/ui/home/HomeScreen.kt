package fila2.android.eval.ui.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fila2.android.eval.R
import fila2.android.eval.domain.model.RecipeCategory
import fila2.android.eval.ui.component.RecipeCategoryCard

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    state: HomeState,
    onEvent: (HomeUIEvent) -> Unit = {},
    onRecipeCategoryClicked: (category: RecipeCategory) -> Unit
) {

    LaunchedEffect(true) {
        onEvent.invoke(HomeUIEvent.FindCategories)
    }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = stringResource(R.string.welcome_text),
            fontWeight = FontWeight.Bold,
            color = Color.Magenta
        )
        Spacer(modifier = Modifier.height(24.dp))
        LazyVerticalGrid(
            modifier = Modifier.padding(8.dp),
            columns = GridCells.Fixed(count = 2)
        ) {
            items(state.categories) { category ->
                RecipeCategoryCard(
                    recipeCategory = category,
                    onClick = {
                        onRecipeCategoryClicked.invoke(category)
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
fun HomeScreenPreview() {
    HomeScreen(
        state = HomeState(),
        onRecipeCategoryClicked = {}
    )
}
