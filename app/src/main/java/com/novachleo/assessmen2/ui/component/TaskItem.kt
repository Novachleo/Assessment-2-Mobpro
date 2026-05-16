package com.novachleo.assessmen2.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.novachleo.assessmen2.data.local.entity.Task
import com.novachleo.assessmen2.R
@Composable
fun TaskItem(
    task: Task,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {
    var showDialog by remember {
        mutableStateOf(false)
    }
    if (showDialog) {
        DeleteDialog(
            onConfirm = {
                onDelete()
                showDialog = false
            },
            onDismiss = {
                showDialog = false
            }
        )
    }
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = task.title,
                style =
                    MaterialTheme.typography.titleMedium
            )
            Spacer(
                modifier = Modifier.height(8.dp)
            )
            Text(task.description)
            Spacer(
                modifier = Modifier.height(8.dp)
            )
            Text("${stringResource(R.string.priority)}: ${task.priority}")
            Spacer(
                modifier = Modifier.height(12.dp)
            )
            Button(
                onClick = {
                    showDialog = true
                }
            ) {
                Text(stringResource(R.string.delete))
            }
            Spacer(
                modifier = Modifier.height(8.dp)
            )

            OutlinedButton(
                onClick = onEdit
            ) {

                Text(stringResource(R.string.edit))
            }
        }
    }
}