package com.example.colesexercise.presentation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.example.colesexercise.di.AppContainer

@Composable
actual fun rememberRecipeViewModel(): RecipeViewModel = remember {
    RecipeViewModel(
        AppContainer.recipeRepository,
        AppContainer.sortRecipesByTotalTimeUseCase
    )
}
