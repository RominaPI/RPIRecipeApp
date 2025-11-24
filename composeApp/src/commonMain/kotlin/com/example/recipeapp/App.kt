package com.example.recipeapp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.recipeapp.ui.RecipeAppTheme
import com.example.recipeapp.ui.screens.HomeScreenRoute
import com.example.recipeapp.ui.screens.LogInScreenRoute
import com.example.recipeapp.ui.screens.RegisteScreenRoute
import com.example.recipeapp.ui.screens.auth.LogInScreen
import com.example.recipeapp.ui.screens.auth.RegistrerScreen
import com.example.recipeapp.ui.screens.homeScreen.HomeScreen
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import recipeapp.composeapp.generated.resources.Res
import recipeapp.composeapp.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    RecipeAppTheme {
        val nav = rememberNavController()
        NavHost(
            navController = nav,
            startDestination = LogInScreenRoute
        ) {
            composable<RegisteScreenRoute> {
                RegistrerScreen(nav)
            }

            composable<LogInScreenRoute> {
                LogInScreen(nav)
            }

            composable<HomeScreenRoute> {
                HomeScreen(nav)
            }
        }
    }
}