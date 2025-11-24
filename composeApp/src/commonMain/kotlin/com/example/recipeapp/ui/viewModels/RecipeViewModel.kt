package com.example.recipeapp.ui.viewModels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recipeapp.data.KtorfitClient
import com.example.recipeapp.domain.dtos.Prompt
import com.example.recipeapp.domain.dtos.RecipeDTO
import com.example.recipeapp.domain.models.Recipe

import kotlinx.coroutines.launch

class RecipeViewModel: ViewModel() {
    val userId = 2

    val recipeService = KtorfitClient.createRecipeService()
    var recipes by mutableStateOf<List<Recipe>>(listOf())
    var fullRecipes by mutableStateOf<List<Recipe>>(listOf())
    var generatedRecipe by mutableStateOf<RecipeDTO?>(null)
    var showSheet by mutableStateOf(false)
    var isLoading by mutableStateOf(false)



    var isSaved by mutableStateOf(false)


    init {
        getRecipes()
    }

    fun showModalFromList(recipe: RecipeDTO) {
        generatedRecipe = recipe
        showSheet = true
    }
    fun hideModal() {
        showSheet = false
    }
    fun generateRecipe(prompt: Prompt){
        viewModelScope.launch {
            try {
                val result = recipeService.generateRecipe(prompt)
                showSheet = true



                generatedRecipe = result
                println(result.toString())
            } catch (e: Error){
                showSheet = false
                println(e.toString())
            } finally {
                isLoading = false
            }

        }
    }

    fun getRecipes(){
        viewModelScope.launch {
            try {
                val result = recipeService.getRecipesByUserId(userId)
                recipes  = result.takeLast(5).reversed()
                fullRecipes = result
                println(result.toString())
            } catch (e: Error){
                println(e.toString())
            }
        }
    }

    fun saveRecipe(){
        viewModelScope.launch {
            try {
                val recipe = Recipe(
                    id = 0,
                    userId = userId,


                        category = generatedRecipe?.category ?: "",
                    imageUrl = generatedRecipe?.imageUrl ?: "",
                       ingredients = generatedRecipe?.ingredients ?: listOf(),
                    instructions = generatedRecipe?.instructions ?: listOf(),
                    minutes = generatedRecipe?.stars ?: 0,
                    stars = generatedRecipe?.stars ?: 0,
                    title = generatedRecipe?.title ?: ""
                )
                val result = recipeService.saveGeneratedRecipe(recipe = recipe)
                isSaved = true
                println(result.toString())
            }catch (e: Exception){
                println(e.toString())
            }
        }
    }
}