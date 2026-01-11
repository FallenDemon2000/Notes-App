package com.example.testutils.presentation

import com.example.notesapp.data.model.Note
import com.example.notesapp.presentation.ui.uistate.NotesUiState
import com.example.notesapp.presentation.viewmodel.NotesViewModel
import com.example.testutils.data.FakeNoteRepository
import com.example.testutils.examples.NotesUiStateExamples
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class FakeNotesViewModel(
    var resultUiState: StateFlow<NotesUiState> = MutableStateFlow(NotesUiStateExamples.empty),
) : NotesViewModel(FakeNoteRepository()) {

    var verifyCalledGetAllNotes: Boolean = false
    var verifyCalledAddNote: Note? = null
    var verifyCalledUpdateNote: Note? = null

    override val uiState: StateFlow<NotesUiState>
        get() = resultUiState

    override fun getAllNotes() {
        verifyCalledGetAllNotes = true
    }

    override fun addNote(note: Note) {
        verifyCalledAddNote = note
    }

    override fun updateNote(note: Note) {
        verifyCalledUpdateNote = note
    }
}
