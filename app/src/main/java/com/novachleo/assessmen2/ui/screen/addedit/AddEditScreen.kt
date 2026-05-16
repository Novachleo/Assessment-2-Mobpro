package com.novachleo.assessmen2.ui.screen.addedit

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.novachleo.assessmen2.data.local.entity.Task
import com.novachleo.assessmen2.viewmodel.TaskViewModel
import com.novachleo.assessmen2.R
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditScreen(
    navController: NavController,
    taskId: Long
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
    var currentTaskId by remember {
        mutableStateOf(0L)
    }

    LaunchedEffect(taskId) {

        if (taskId != -1L) {

            val task =
                viewModel.getTaskById(taskId)

            currentTaskId = task.id

            title = task.title

            description = task.description

            priority = task.priority
        }
    }
    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        if (taskId == -1L)
                            stringResource(R.string.add_task)
                        else
                            stringResource(R.string.edit_task)
                    )
                },

                navigationIcon = {

                    IconButton(
                        onClick = {

                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = null
                        )
                    }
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
                    Text(stringResource(R.string.title))
                },

                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = description,
                onValueChange = {
                    description = it
                },

                label = {
                    Text(stringResource(R.string.description))
                },

                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = priority,
                onValueChange = {
                    priority = it
                },

                label = {
                    Text(stringResource(R.string.priority_hint))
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

                        if (taskId == -1L) {

                            viewModel.insertTask(
                                Task(
                                    title = title,
                                    description = description,
                                    priority = priority
                                )
                            )

                        } else {

                            viewModel.updateTask(
                                Task(
                                    id = currentTaskId,
                                    title = title,
                                    description = description,
                                    priority = priority
                                )
                            )
                        }

                        navController.popBackStack()
                    }
                },

                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    if (taskId == -1L)
                        stringResource(R.string.save_task)
                    else
                        stringResource(R.string.update_task)
                )
            }
        }
    }
}