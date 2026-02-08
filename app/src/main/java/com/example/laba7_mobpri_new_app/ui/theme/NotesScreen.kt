package com.example.laba7_mobpri_new_app.ui.theme

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.laba7_mobpri_new_app.R
import java.util.UUID

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotesScreen(modifier: Modifier = Modifier) {

    val tasks = remember { mutableStateListOf<Task>() }
    var showDialog by remember { mutableStateOf(false) }
    var text by remember { mutableStateOf("") }


    Scaffold(
        topBar = { TopAppBar() },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showDialog = true },
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            ) {
                Icon(
                    Icons.Default.Add,
                    contentDescription = stringResource(R.string.fab_add)
                )
            }
        },
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        //список с заметками, или простое сообщение о том что заметок нету
        if (tasks.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(stringResource(R.string.empty_notes))
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 8.dp)
            ) {
                items(tasks) { task ->
                    NoteCard(item = task)
                }
            }
        }
    }
    //диалоговое окно для добавления новой заметки
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(stringResource(R.string.note_new_title)) },
            text = {
                androidx.compose.material3.OutlinedTextField(
                    value = text,
                    onValueChange = { text = it },
                    label = { Text(stringResource(R.string.note_new_title)) },
                    placeholder = { Text(stringResource(R.string.note_hint)) },
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (text.isNotBlank()) {
                            tasks.add(
                                Task(
                                    id = UUID.randomUUID().toString(),
                                    title = text.trim(),
                                    description = text.trim()
                                )
                            )
                            text = ""
                            showDialog = false
                        }
                    }
                ) {
                    Text(stringResource(R.string.note_save))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text(stringResource(R.string.note_cancel))
                }
            }
        )
    }
}
//темы светлая и темная
@Preview(showBackground = true, name = "Светлая тема")
@Composable
fun PreviewNotesScreenLight() {
    Laba7_mobpri_new_AppTheme(darkTheme = false) {
        NotesScreen()
    }
}

@Preview(showBackground = true, name = "Темная Тема")
@Composable
fun PreviewNotesScreenDark() {
    Laba7_mobpri_new_AppTheme(darkTheme = true) {
        NotesScreen()
    }
}