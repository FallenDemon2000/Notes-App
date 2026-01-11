package com.example.testutils.presentation

import com.example.notesapp.data.model.Note
import com.example.notesapp.presentation.ui.uistate.NotesUiState
import com.example.notesapp.presentation.viewmodel.DeletedNotesViewModel
import com.example.testutils.data.FakeNoteRepository
import com.example.testutils.examples.NotesUiStateExamples
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class FakeDeletedNotesViewModel(
    var resultUiState: StateFlow<NotesUiState> = MutableStateFlow(NotesUiStateExamples.empty),
) : DeletedNotesViewModel(FakeNoteRepository()) {

    var verifyCalledGetDeletedNotes: Boolean = false
    var verifyCalledUpdateNote: Note? = null
    var verifyCalledDeleteNote: Note? = null

    override val uiState: StateFlow<NotesUiState>
        get() = resultUiState

    override fun getDeletedNotes() {
        verifyCalledGetDeletedNotes = true
    }

    override fun updateNote(note: Note) {
        verifyCalledUpdateNote = note
    }

    override fun deleteNote(note: Note) {
        verifyCalledDeleteNote = note
    }
}
