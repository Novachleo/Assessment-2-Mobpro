package com.novachleo.assessmen2.ui.screen.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.novachleo.assessmen2.R
import com.novachleo.assessmen2.navigation.Screen
import com.novachleo.assessmen2.ui.component.TaskItem
import com.novachleo.assessmen2.viewmodel.TaskViewModel
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.novachleo.assessmen2.viewmodel.ThemeViewModel
import com.novachleo.assessmen2.ui.component.EmptyView
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    themeViewModel: ThemeViewModel
) {
    val viewModel: TaskViewModel = viewModel()
    val tasks by viewModel.allTasks.observeAsState(emptyList())
    val isDarkMode by
    themeViewModel.isDarkMode
        .collectAsStateWithLifecycle()
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.todo_list))
                },
                actions = {
                    IconButton(
                        onClick = {
                            themeViewModel.saveTheme(
                                !isDarkMode
                            )
                        }
                    ) {
                        Icon(
                            imageVector = if (isDarkMode)
                                Icons.Default.LightMode
                            else
                                Icons.Default.DarkMode,

                            contentDescription = null
                        )
                    }
                    IconButton(
                        onClick = {
                            navController.navigate(Screen.RECYCLE_BIN)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = null
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Screen.ADD_EDIT)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = null
                )
            }
        }
    ) { paddingValues ->
        if (tasks.isEmpty()) {
            EmptyView()
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .padding(16.dp),

                verticalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {
                items(tasks) { task ->
                    TaskItem(
                        task = task,
                        onDelete = {
                            viewModel.deleteTask(task)
                        },
                        onEdit = {
                            navController.navigate(
                                "${Screen.ADD_EDIT}?taskId=${task.id}"
                            )
                        }
                    )
                }
            }
        }
    }
}