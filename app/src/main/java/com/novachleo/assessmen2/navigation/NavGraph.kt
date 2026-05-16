package com.novachleo.assessmen2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.novachleo.assessmen2.ui.screen.addedit.AddEditScreen
import com.novachleo.assessmen2.ui.screen.home.HomeScreen
import com.novachleo.assessmen2.ui.screen.recyclebin.RecycleBinScreen

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.HOME
    ) {

        composable(Screen.HOME) {

            HomeScreen(navController)
        }

        composable(Screen.ADD_EDIT) {

            AddEditScreen(navController)
        }

        composable(Screen.RECYCLE_BIN) {

            RecycleBinScreen(navController)
        }
    }
}