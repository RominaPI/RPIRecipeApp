package com.example.recipeapp.ui.screens.auth


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.recipeapp.ui.RecipeAppTheme
import com.example.recipeapp.ui.screens.LogInScreenRoute
import com.example.recipeapp.ui.screens.MainScreenRoute
import com.example.recipeapp.ui.screens.auth.components.AuthCard
import com.example.recipeapp.ui.screens.auth.components.Background
import com.example.recipeapp.ui.viewModels.AuthViewModel

import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.reflect.KClass

@Composable
fun LogInScreen(
    nav: NavController
){
    val colors = MaterialTheme.colorScheme
    val viewModel: AuthViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: KClass<T>, extras: CreationExtras): T {
                return AuthViewModel() as T
            }
        }
    )
    var email by remember { mutableStateOf("") }
    var  password by remember { mutableStateOf("") }
    var isLogged by remember{ mutableStateOf(false) }

    LaunchedEffect(isLogged){
        if (isLogged){
            nav.navigate(MainScreenRoute){
                popUpTo(LogInScreenRoute){ inclusive = true }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
    ){
        Background {

            AuthCard(
                nav = nav,
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.Center)



                    .height(350.dp)
                    .padding(horizontal = 24.dp)
                    .shadow(10.dp,RoundedCornerShape(20.dp))
                       .clip(RoundedCornerShape(20.dp))

                    .background(colors.surface)
                    .padding(vertical = 10.dp, horizontal = 10.dp),
                title = "Log In",

                nameValue = "",
                onNameChange = {newValue -> newValue},
                emailValue = email,
                onEmailChange = {newValue -> email = newValue},
                passwordValue = password,

                onPasswordChange = {newValue -> password = newValue},
                confirmPasswordValue = "confirmPassword",
                onConfirmPasswordChange = {newValue -> newValue}
            ) {
                if (email.isBlank() || password.isBlank()) {
                    return@AuthCard
                }



                viewModel.login(
                    email = email,
                    password = password
                ) { success, message ->
                    if (success) isLogged = true
                }

            }
        }
    }
}

@Preview
@Composable
fun LISPreview(){
    RecipeAppTheme {
        LogInScreen(rememberNavController())
    }
}