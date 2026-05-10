package com.dwialfa0010.ass1mobpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import com.dwialfa0010.ass1mobpro.data.TaskDatabase
import com.dwialfa0010.ass1mobpro.data.ViewPreference
import com.dwialfa0010.ass1mobpro.navigation.AppNavigation
import com.dwialfa0010.ass1mobpro.ui.theme.Ass1MobProTheme
import com.dwialfa0010.ass1mobpro.viewmodel.HomeViewModel
import com.dwialfa0010.ass1mobpro.viewmodel.TaskViewModel
import com.dwialfa0010.ass1mobpro.viewmodel.TaskViewModelFactory

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val database = TaskDatabase.getDatabase(this)
            val viewModel: TaskViewModel = viewModel(
                factory = TaskViewModelFactory(database.taskDao())
            )
            val homeViewModel = remember {
                HomeViewModel(
                    ViewPreference(applicationContext)
                )
            }
            Ass1MobProTheme {

                AppNavigation(
                    viewModel = viewModel,
                    homeViewModel = homeViewModel
                )
            }
        }
    }
}