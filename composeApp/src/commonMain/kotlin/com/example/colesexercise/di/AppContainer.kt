package com.example.colesexercise.di

import com.example.colesexercise.data.datasource.RecipeLocalDataSource
import com.example.colesexercise.data.datasource.RecipeLocalDataSourceImpl
import com.example.colesexercise.data.repository.RecipeRepositoryImpl
import com.example.colesexercise.domain.repository.RecipeRepository
import com.example.colesexercise.domain.usecase.SortRecipesByTotalTimeUseCase

object AppContainer {
    private val localDataSource: RecipeLocalDataSource = RecipeLocalDataSourceImpl()
    val recipeRepository: RecipeRepository = RecipeRepositoryImpl(localDataSource)
    val sortRecipesByTotalTimeUseCase: SortRecipesByTotalTimeUseCase = SortRecipesByTotalTimeUseCase()
}
