package com.dwialfa0010.ass1mobpro.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dwialfa0010.ass1mobpro.screen.AboutScreen
import com.dwialfa0010.ass1mobpro.screen.AddTaskScreen
import com.dwialfa0010.ass1mobpro.screen.DetailTaskScreen
import com.dwialfa0010.ass1mobpro.screen.EditTaskScreen
import com.dwialfa0010.ass1mobpro.screen.HomeScreen
import com.dwialfa0010.ass1mobpro.viewmodel.HomeViewModel
import com.dwialfa0010.ass1mobpro.viewmodel.TaskViewModel

@Composable
fun AppNavigation(
    viewModel: TaskViewModel,
    homeViewModel: HomeViewModel
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                navController = navController,
                viewModel = viewModel,
                homeViewModel = homeViewModel
            )
        }

        composable("add") {
            AddTaskScreen(
                navController = navController,
                viewModel = viewModel
            )
        }

        composable("edit/{taskId}") { backStackEntry ->

            val taskId = backStackEntry.arguments
                ?.getString("taskId")
                ?.toIntOrNull() ?: 0

            EditTaskScreen(
                navController = navController,
                viewModel = viewModel,
                taskId = taskId
            )
        }

        composable("detail/{taskId}") { backStackEntry ->

            val taskId = backStackEntry.arguments
                ?.getString("taskId")
                ?.toIntOrNull() ?: 0

            DetailTaskScreen(
                navController = navController,
                viewModel = viewModel,
                taskId = taskId
            )
        }

        composable("about") {

            AboutScreen(navController)
        }
    }
}