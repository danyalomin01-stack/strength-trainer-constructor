package com.example.constructor.ui.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.runtime.Composable

import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.constructor.ui.constructor.ConstructorScreen
import com.example.constructor.ui.home.HomeScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
){
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        enterTransition = { EnterTransition.None },
        exitTransition = { ExitTransition.None },
        popEnterTransition = { EnterTransition.None },
        popExitTransition = { ExitTransition.None }
    ){
        composable(route = Screen.Home.route){
            HomeScreen(
                onClickNext = {
                    navController.navigate(Screen.Constructor.route)
                }
            )
        }
        composable(route = Screen.Constructor.route){
            ConstructorScreen(
                onClickBack = {
                    if(navController.previousBackStackEntry!=null){
                        navController.popBackStack()
                    }
                }
            )
        }
    }
}