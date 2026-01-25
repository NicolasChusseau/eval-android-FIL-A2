package fila2.android.eval.ui.recipe_details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import fila2.android.eval.ui.component.RecipeDetailsCard

@Composable
fun RecipeDetailsScreen(
    id: Int,
    onBackArrowClicked: () -> Unit,
    state: RecipeDetailsState,
    modifier: Modifier = Modifier,
    onEvent: (RecipeDetailsUiEvent) -> Unit = {}
) {

    LaunchedEffect(true) {
        onEvent.invoke(RecipeDetailsUiEvent.FindRecipeDetails(id = id))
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
                text = stringResource(R.string.recipe_text),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f),
                color = Color.Magenta,
                textAlign = TextAlign.Center
            )
        }
        RecipeDetailsCard(
            recipeDetails = state.recipeDetails
        )
    }

    if (state.isLoading) {
        Box(modifier = Modifier.fillMaxSize()) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RecipeDetailsScreenPreview() {
    RecipeDetailsScreen(
        id = 0,
        onBackArrowClicked = {},
        state = RecipeDetailsState()
    )
}
