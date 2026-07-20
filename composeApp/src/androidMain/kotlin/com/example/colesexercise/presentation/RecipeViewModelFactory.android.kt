package com.example.colesexercise.presentation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.colesexercise.di.AppContainer

@Composable
actual fun rememberRecipeViewModel(): RecipeViewModel = viewModel {
    RecipeViewModel(
        AppContainer.recipeRepository,
        AppContainer.sortRecipesByTotalTimeUseCase
    )
}
