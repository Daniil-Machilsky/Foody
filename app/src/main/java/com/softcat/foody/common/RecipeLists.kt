package com.softcat.foody.common

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.softcat.foody.ui.theme.FoodyTheme

@Composable
fun RecipeGrid(
    modifier: Modifier = Modifier,
    onRecipeClick: (Int) -> Unit,
    changeFavouriteStatus: (Int) -> Unit,
    recipes: List<RecipeModel>,
    topPadding: Dp = 0.dp
) {
    LazyVerticalGrid(
        modifier = Modifier
            .fillMaxSize()
            .then(modifier),
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(4.dp)
    ) {
        item {
            Spacer(Modifier.height(topPadding))
        }
        item {
            Spacer(Modifier.height(topPadding))
        }
        itemsIndexed(items = recipes, key = { _, item -> item.id }) { index, recipe ->
            RecipeCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(256.dp)
                    .padding(4.dp),
                recipe = recipe,
                index = index,
                onFavouriteClick = { changeFavouriteStatus(recipe.id) },
                onClick = onRecipeClick
            )
        }
    }
}

@Composable
fun RecipeList(
    modifier: Modifier = Modifier,
    onRecipeClick: (Int) -> Unit,
    changeFavouriteStatus: (Int) -> Unit,
    recipes: List<RecipeWithImageModel>,
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .then(modifier),
        contentPadding = PaddingValues(top = 16.dp)
    ) {
        items(
            items = recipes,
            key = { it.id }
        ) { item ->
            RecipeImageCard(
                recipeModel = item,
                onFavouriteClick = changeFavouriteStatus,
                onClick = onRecipeClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
            )
        }
    }
}

@Composable
@Preview
private fun RecipeList_Preview() {
    val recipes = listOf(
        RecipeWithImageModel(
            id = 1,
            favouriteButtonVisible = true,
            isFavourite = true,
            tag = "Завтрак",
            title = "Простые блины",
            description = "Быстрый и вкусный завтрак. Всего 4 ингредиента",
            score = "4.5",
            scoreVisible = true,
            imageUrl = ""
        ),
        RecipeWithImageModel(
            id = 2,
            favouriteButtonVisible = true,
            isFavourite = false,
            tag = "Праздничное",
            title = "Салат цезарь",
            description = "Любимый всеми рецепт. Подойдёт как к праздничному столу, так и к вкусному ужину.",
            score = "5.0",
            scoreVisible = true,
            imageUrl = ""
        )
    )

    FoodyTheme {
        RecipeList(
            onRecipeClick = {},
            changeFavouriteStatus = {},
            recipes = recipes
        )
    }
}