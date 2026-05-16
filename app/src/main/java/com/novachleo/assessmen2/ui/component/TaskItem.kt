package com.novachleo.assessmen2.ui.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.novachleo.assessmen2.R
import com.novachleo.assessmen2.data.local.entity.Task
@Composable
fun TaskItem(
    task: Task,
    onClick: () -> Unit,
    onToggleDone: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.SpaceBetween
            ) {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clickable {

                            onClick()
                        }
                ) {
                    Text(
                        text = task.title,

                        textDecoration =
                            if (task.isDone)
                                TextDecoration.LineThrough
                            else
                                TextDecoration.None,

                        style =
                            MaterialTheme.typography.titleMedium
                    )
                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )
                    Text(task.description)
                    Spacer(
                        modifier = Modifier.height(4.dp)
                    )
                    Text(
                        text =
                            "${stringResource(R.string.priority)}: ${task.priority}"
                    )
                }
                IconButton(
                    onClick = onToggleDone
                ) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = null
                    )
                }
            }
        }
    }
}