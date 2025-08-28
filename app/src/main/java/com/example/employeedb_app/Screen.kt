package com.example.employeedb_app

sealed class Screen(val route: String) {
    object HomeScreen : Screen("home_screen")
    object AddEditScreen : Screen("add_edit_screen")
    object DetailsScreen : Screen("details_screen")
}