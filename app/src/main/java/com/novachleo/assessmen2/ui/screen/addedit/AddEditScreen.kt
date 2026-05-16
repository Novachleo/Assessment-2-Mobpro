package com.novachleo.assessmen2.ui.screen.addedit

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.novachleo.assessmen2.data.local.entity.Task
import com.novachleo.assessmen2.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditScreen(
    navController: NavController
) {

    val viewModel: TaskViewModel = viewModel()

    var title by remember {
        mutableStateOf("")
    }

    var description by remember {
        mutableStateOf("")
    }

    var priority by remember {
        mutableStateOf("")
    }

    Scaffold(

        topBar = {

            TopAppBar(
                title = {
                    Text("Add Task")
                }
            )
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize(),

            verticalArrangement = Arrangement.spacedBy(16.dp)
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

            OutlinedTextField(
                value = priority,
                onValueChange = {
                    priority = it
                },

                label = {
                    Text("Priority")
                },

                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {

                    if (
                        title.isNotBlank() &&
                        description.isNotBlank() &&
                        priority.isNotBlank()
                    ) {

                        viewModel.insertTask(
                            Task(
                                title = title,
                                description = description,
                                priority = priority
                            )
                        )

                        navController.popBackStack()
                    }
                },

                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Save Task")
            }
        }
    }
}