package com.dwialfa0010.ass1mobpro.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dwialfa0010.ass1mobpro.model.Task
import com.dwialfa0010.ass1mobpro.screen.AboutScreen
import com.dwialfa0010.ass1mobpro.screen.AddTaskScreen
import com.dwialfa0010.ass1mobpro.screen.HomeScreen


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    val taskList = remember {
        mutableStateListOf<Task>()
    }

    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeScreen(navController, taskList)
        }

        composable("add") {
            AddTaskScreen(navController, taskList)
        }

        composable("about") {
            AboutScreen(navController)
        }
    }
}