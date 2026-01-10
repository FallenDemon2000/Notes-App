package com.example.notesapp.presentation.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.notesapp.data.model.Note
import com.example.notesapp.presentation.NoteLazyList
import com.example.notesapp.presentation.viewmodel.DeletedNotesViewModel
import org.koin.androidx.compose.koinViewModel

const val DELETED_NOTES_SCREEN_ROUTE = "trash-screen"

@Composable
fun TrashScreen() {
    val viewModel = koinViewModel<DeletedNotesViewModel>()
    val notesUiState = viewModel.uiState.collectAsState().value

    val onDeleteNote: (Note) -> Unit = { viewModel.deleteNote(it) }
    val onRestoreNote: (Note) -> Unit = { viewModel.updateNote(it.copy(isDeleted = false)) }

    NoteLazyList(
        noteList = notesUiState.notes,
        onDeleteNote = onDeleteNote,
        onRestoreNote = onRestoreNote,
        onRefresh = { viewModel.getDeletedNotes() },
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize(),
    )
}
