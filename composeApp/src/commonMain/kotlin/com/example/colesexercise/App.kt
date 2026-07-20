package com.example.colesexercise

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.colesexercise.presentation.rememberRecipeViewModel
import com.example.colesexercise.presentation.screen.RecipeScreen
import com.example.colesexercise.presentation.theme.ColesExerciseTheme

@Composable
fun App() {
    val viewModel = rememberRecipeViewModel()
    ColesExerciseTheme {
        val state by viewModel.viewState.collectAsState()

        RecipeScreen(
            state = state,
            onEvent = { event -> viewModel.setEvent(event) },
            effect = viewModel.effect
        )
    }
}
