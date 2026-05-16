package com.novachleo.assessmen2.ui.screen.detail

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.novachleo.assessmen2.navigation.Screen
import com.novachleo.assessmen2.viewmodel.TaskViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.ui.res.stringResource
import com.novachleo.assessmen2.ui.component.DeleteDialog
import com.novachleo.assessmen2.R
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    navController: NavController,
    taskId: Long
) {
    val viewModel: TaskViewModel = viewModel()
    var task by remember {
        mutableStateOf<com.novachleo.assessmen2.data.local.entity.Task?>(null)
    }
    var showDialog by remember {

        mutableStateOf(false)
    }
    LaunchedEffect(Unit) {

        task =
            viewModel.getTaskById(taskId)
    }
    if (showDialog) {

        DeleteDialog(

            onConfirm = {

                task?.let {

                    viewModel.deleteTask(it)
                }

                showDialog = false

                navController.popBackStack()
            },

            onDismiss = {

                showDialog = false
            }
        )
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.task_detail))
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
                },
                actions = {
                    task?.let {
                        IconButton(
                            onClick = {

                                navController.navigate(
                                    "${Screen.ADD_EDIT}?taskId=${it.id}"
                                )
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = null
                            )
                        }
                        IconButton(
                            onClick = {
                                showDialog = true
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = null
                            )
                        }
                    }
                }
            )
        }

    ) { paddingValues ->

        task?.let {

            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .padding(16.dp)
                    .fillMaxSize(),

                verticalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = it.title,

                    textDecoration =
                        if (it.isDone)
                            TextDecoration.LineThrough
                        else
                            TextDecoration.None,

                    style =
                        MaterialTheme.typography.headlineSmall
                )
                Text(it.description)
                Text("Priority: ${it.priority}")
            }
        }
    }
}