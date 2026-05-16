package com.novachleo.assessmen2.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.novachleo.assessmen2.ui.screen.addedit.AddEditScreen
import com.novachleo.assessmen2.ui.screen.home.HomeScreen
import com.novachleo.assessmen2.ui.screen.recyclebin.RecycleBinScreen
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.novachleo.assessmen2.viewmodel.ThemeViewModel
@Composable
fun NavGraph(
    themeViewModel: ThemeViewModel
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.HOME
    ) {

        composable(Screen.HOME) {

            HomeScreen(
                navController = navController,
                themeViewModel = themeViewModel
            )
        }

        composable(
            route = "${Screen.ADD_EDIT}?taskId={taskId}",
            arguments = listOf(
                navArgument("taskId") {
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) {

            val taskId =
                it.arguments?.getLong("taskId") ?: -1L

            AddEditScreen(
                navController = navController,
                taskId = taskId
            )
        }

        composable(Screen.RECYCLE_BIN) {

            RecycleBinScreen(navController)
        }
    }
}