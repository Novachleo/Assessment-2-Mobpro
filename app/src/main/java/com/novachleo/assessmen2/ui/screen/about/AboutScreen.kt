package com.novachleo.assessmen2.ui.screen.about

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.novachleo.assessmen2.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(
    navController: NavController
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        stringResource(R.string.about_app)
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            imageVector =
                                Icons.Default.ArrowBack,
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
                .padding(24.dp)
                .fillMaxSize(),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text =
                    stringResource(R.string.app_name),
                style =
                    MaterialTheme.typography.headlineMedium
            )
            HorizontalDivider()
            Column(
                verticalArrangement =
                    Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Developer",
                    style =
                        MaterialTheme.typography.titleMedium
                )
                Text(
                    text =
                        stringResource(
                            R.string.developer_name
                        )
                )
                Text(
                    text =
                        stringResource(
                            R.string.developer_nim
                        )
                )
                Text(
                    text =
                        stringResource(
                            R.string.developer_class
                        )
                )
            }
            HorizontalDivider()
            Column(
                verticalArrangement =
                    Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Description",

                    style =
                        MaterialTheme.typography.titleMedium
                )
                Text(
                    text =
                        stringResource(
                            R.string.app_description
                        )
                )
            }
        }
    }
}