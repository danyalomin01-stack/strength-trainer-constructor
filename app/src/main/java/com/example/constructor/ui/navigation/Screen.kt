package com.example.constructor.ui.navigation

sealed class Screen(val route: String) {
    object Home: Screen("home")
    object Constructor: Screen("constructor")
}