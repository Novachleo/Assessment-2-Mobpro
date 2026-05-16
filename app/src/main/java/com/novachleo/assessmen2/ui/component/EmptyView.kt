package com.novachleo.assessmen2.ui.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.novachleo.assessmen2.R

@Composable
fun EmptyView() {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment =
            Alignment.CenterHorizontally,

        verticalArrangement =
            Arrangement.Center
    ) {
        Text(
            text =
                stringResource(R.string.no_task),

            style =
                MaterialTheme.typography.headlineSmall
        )
        Spacer(
            modifier = Modifier.height(8.dp)
        )
        Text(
            text =
                stringResource(R.string.add_first_task),

            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun EmptyRecycleBinView() {
    Column(
        modifier = Modifier.fillMaxSize(),

        horizontalAlignment =
            Alignment.CenterHorizontally,

        verticalArrangement =
            Arrangement.Center
    ) {
        Text(
            text =
                stringResource(
                    R.string.empty_recycle_bin
                ),
            style =
                MaterialTheme.typography.headlineSmall
        )
        Spacer(
            modifier = Modifier.height(8.dp)
        )
        Text(
            text =
                stringResource(
                    R.string.deleted_task_here
                ),
            textAlign = TextAlign.Center
        )
    }
}