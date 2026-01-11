package com.example.notesapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.notesapp.data.model.Note
import com.example.notesapp.data.repository.NoteRepository
import com.example.notesapp.presentation.ui.uistate.NotesUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

open class DeletedNotesViewModel(
    private val noteRepository: NoteRepository,
) : ViewModel() {

    private val _uiState = MutableStateFlow(NotesUiState())
    open val uiState: StateFlow<NotesUiState> = _uiState

    init {
        getDeletedNotes()
    }

    open fun getDeletedNotes() {
        viewModelScope.launch {
            noteRepository.getDeletedNotes().collect { notes ->
                _uiState.update { it.copy(notes = notes) }
            }
        }
    }

    open fun updateNote(note: Note) {
        viewModelScope.launch {
            noteRepository.updateNote(note)
            delay(250L)
        }
    }

    open fun deleteNote(note: Note) {
        viewModelScope.launch {
            noteRepository.deleteNote(note)
            delay(250L)
        }
    }
}
