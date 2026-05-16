package com.novachleo.assessmen2.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.novachleo.assessmen2.data.local.entity.Task

@Composable
fun TaskItem(
    task: Task,
    onDelete: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = task.title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(task.description)

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = onDelete
            ) {

                Text("Delete")
            }
        }
    }
}