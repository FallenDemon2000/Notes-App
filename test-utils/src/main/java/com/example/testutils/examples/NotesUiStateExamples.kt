package com.example.testutils.examples

import com.example.notesapp.presentation.ui.uistate.NotesUiState

object NotesUiStateExamples {
    val shopList: NotesUiState =
        NotesUiState(notes = listOf(NoteExamples.shopList))

    val test: NotesUiState =
        NotesUiState(notes = listOf(NoteExamples.test))

    val empty: NotesUiState =
        NotesUiState()
}
