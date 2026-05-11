package com.dwialfa0010.ass1mobpro.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.dwialfa0010.ass1mobpro.model.Task
import com.dwialfa0010.ass1mobpro.viewmodel.TaskViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTaskScreen(
    navController: NavController,
    viewModel: TaskViewModel,
    taskId: Int
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var isImportant by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {

        val task = viewModel.getTaskById(taskId)

        title = task.title
        description = task.description
        isImportant = task.isImportant
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Edit Task",
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        }

    ) { paddingValues ->

        Column(

            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)

        ) {

            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                },
                label = {
                    Text("Title")
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            OutlinedTextField(
                value = description,
                onValueChange = {
                    description = it
                },
                label = {
                    Text("Description")
                },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = isImportant,
                    onCheckedChange = {
                        isImportant = it
                    }
                )
                Spacer(modifier = Modifier.width(8.dp))

                Text("Important")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(

                onClick = {

                    scope.launch {

                        val oldTask = viewModel.getTaskById(taskId)

                        viewModel.updateTask(

                            Task(
                                id = oldTask.id,
                                title = title,
                                description = description,
                                imageUri = oldTask.imageUri,
                                timestamp = oldTask.timestamp,
                                isImportant = isImportant
                            )
                        )

                        navController.popBackStack()
                    }
                },

                modifier = Modifier.fillMaxWidth()

            ) {

                Text("Update")
            }
        }
    }
}