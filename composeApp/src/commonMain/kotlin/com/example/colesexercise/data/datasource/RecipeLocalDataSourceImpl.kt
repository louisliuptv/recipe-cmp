package com.example.colesexercise.data.datasource

import com.example.colesexercise.data.model.RecipesResponseDto
import com.example.colesexercise.generated.resources.Res
import kotlinx.serialization.json.Json
import org.jetbrains.compose.resources.ExperimentalResourceApi

@OptIn(ExperimentalResourceApi::class)
class RecipeLocalDataSourceImpl : RecipeLocalDataSource {

    private val json = Json { ignoreUnknownKeys = true }

    override suspend fun getRecipes(): RecipesResponseDto {
        val jsonString = Res.readBytes("files/recipesSample.json").decodeToString()
        return json.decodeFromString(jsonString)
    }
}
