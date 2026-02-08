package com.example.laba7_mobpri_new_app.ui.theme

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.laba7_mobpri_new_app.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable

//наша верхняя панель с иконкой лупы для поиска и заголовком
fun TopAppBar() {
    TopAppBar(
        title = {
            Text(stringResource(R.string.notes_title))
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        ),
        actions = {
            IconButton(onClick = { /* поиск, меню */ }) {
                Icon(Icons.Default.Search, contentDescription = null)
            }
        }
    )
}