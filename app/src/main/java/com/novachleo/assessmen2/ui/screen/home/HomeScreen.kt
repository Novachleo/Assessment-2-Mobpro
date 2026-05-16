package com.novachleo.assessmen2.ui.screen.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.ui.res.painterResource
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    themeViewModel: ThemeViewModel
) {
    val viewModel: TaskViewModel = viewModel()
    val tasks by viewModel.allTasks.observeAsState(emptyList())
    val isDarkMode by themeViewModel.isDarkMode.collectAsStateWithLifecycle()
    val isGridMode by themeViewModel.isGridMode.collectAsStateWithLifecycle()
    var expanded by remember { mutableStateOf(false) }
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
                            themeViewModel.saveLayoutMode(
                                !isGridMode
                            )
                        }
                    ) {
                        Icon(
                            painter = painterResource(

                                id =
                                    if (isGridMode)
                                        R.drawable.baseline_view_list_24
                                    else
                                        R.drawable.baseline_grid_view_24
                            ),
                            contentDescription = null
                        )
                    }
                    Box {
                        IconButton(
                            onClick = {

                                expanded = true
                            }
                        ) {
                            Icon(
                                imageVector = Icons.Default.MoreVert,
                                contentDescription = null
                            )
                        }
                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = {
                                expanded = false
                            }
                        ) {
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        stringResource(
                                            R.string.recycle_bin
                                        )
                                    )
                                },
                                onClick = {
                                    expanded = false
                                    navController.navigate(
                                        Screen.RECYCLE_BIN
                                    )
                                }
                            )
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        stringResource(
                                            R.string.about_app
                                        )
                                    )
                                },
                                onClick = {
                                    expanded = false
                                    navController.navigate(
                                        Screen.ABOUT
                                    )
                                }
                            )
                        }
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
            if (tasks.isEmpty()) {

                EmptyView()

            } else {

                if (isGridMode) {

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),

                        modifier = Modifier
                            .padding(paddingValues)
                            .fillMaxSize()
                            .padding(16.dp),

                        horizontalArrangement =
                            Arrangement.spacedBy(12.dp),

                        verticalArrangement =
                            Arrangement.spacedBy(12.dp)
                    ) {

                        items(tasks) { task ->

                            TaskItem(
                                task = task,
                                onClick = {
                                    navController.navigate(
                                        "detail/${task.id}"
                                    )
                                },
                                onToggleDone = {
                                    viewModel.toggleDone(task)
                                }
                            )
                        }
                    }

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
                                onClick = {
                                    navController.navigate(
                                        "detail/${task.id}"
                                    )
                                },
                                onToggleDone = {
                                    viewModel.toggleDone(task)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}