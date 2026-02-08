package com.example.laba7_mobpri_new_app.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.laba7_mobpri_new_app.R

//дата класс для заметки
data class Task(val id: String, val title: String, val description: String)

//функция для отображения 1 из заметок
@Composable
fun NoteCard(item: Task) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(item.title, style = MaterialTheme.typography.titleMedium)
            Text(item.description, style = MaterialTheme.typography.bodyMedium)
        }
    }
}


//превью для заметки
@Preview
@Composable
fun NoteCardPreview() {
    Laba7_mobpri_new_AppTheme {
        NoteCard(item = Task(
            stringResource(R.string.number)
        ,
            stringResource(R.string.notes_title)
        ,
        stringResource(R.string.note_hint)))
    }
}