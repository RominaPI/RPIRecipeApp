package com.example.recipeapp.domain.dtos



import kotlinx.serialization.Serializable

@Serializable
data class Prompt(
    val ingredients: String
)