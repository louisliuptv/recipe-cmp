package com.example.colesexercise.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RecipesResponseDto(
    @SerialName("recipes") val recipes: List<RecipeDto>? = null
)

@Serializable
data class RecipeDto(
    @SerialName("dynamicTitle") val dynamicTitle: String? = null,
    @SerialName("dynamicDescription") val dynamicDescription: String? = null,
    @SerialName("dynamicThumbnail") val dynamicThumbnail: String? = null,
    @SerialName("dynamicThumbnailAlt") val dynamicThumbnailAlt: String? = null,
    @SerialName("recipeDetails") val recipeDetails: RecipeDetailsDto? = null,
    @SerialName("ingredients") val ingredients: List<IngredientDto>? = null
)

@Serializable
data class RecipeDetailsDto(
    @SerialName("amountLabel") val amountLabel: String? = null,
    @SerialName("amountNumber") val amountNumber: Int? = null,
    @SerialName("prepLabel") val prepLabel: String? = null,
    @SerialName("prepTime") val prepTime: String? = null,
    @SerialName("prepNote") val prepNote: String? = null,
    @SerialName("cookingLabel") val cookingLabel: String? = null,
    @SerialName("cookingTime") val cookingTime: String? = null,
    @SerialName("cookTimeAsMinutes") val cookTimeAsMinutes: Int? = null,
    @SerialName("prepTimeAsMinutes") val prepTimeAsMinutes: Int? = null
)

@Serializable
data class IngredientDto(
    @SerialName("ingredient") val ingredient: String? = null
)
