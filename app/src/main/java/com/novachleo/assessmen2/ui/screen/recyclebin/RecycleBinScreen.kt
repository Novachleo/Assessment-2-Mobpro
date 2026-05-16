package com.novachleo.assessmen2.ui.screen.recyclebin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.novachleo.assessmen2.viewmodel.TaskViewModel
import com.novachleo.assessmen2.R
import com.novachleo.assessmen2.ui.component.EmptyRecycleBinView
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecycleBinScreen(
    navController: NavController
) {

    val viewModel: TaskViewModel = viewModel()

    val deletedTasks by
    viewModel.deletedTasks.observeAsState(emptyList())

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        stringResource(R.string.recycle_bin)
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
        if (deletedTasks.isEmpty()) {
            EmptyRecycleBinView()
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(paddingValues)
                    .padding(16.dp)
                    .fillMaxSize(),

                verticalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {
                items(deletedTasks) { task ->

                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = task.title,

                                style =
                                    MaterialTheme
                                        .typography
                                        .titleMedium
                            )
                            Spacer(
                                modifier = Modifier.height(8.dp)
                            )
                            Text(task.description)
                            Spacer(
                                modifier = Modifier.height(12.dp)
                            )
                            Button(
                                onClick = {

                                    viewModel.restoreTask(task)
                                }
                            ) {

                                Text(
                                    stringResource(
                                        R.string.restore
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}