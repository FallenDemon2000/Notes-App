package com.example.notesapp.data.repository

import com.example.notesapp.data.model.Note
import com.example.notesapp.data.remote.NoteApiService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

class RemoteNoteRepository(
    private val apiService: NoteApiService,
) : NoteRepository {
    override fun getAllNotes(): Flow<List<Note>> =
        flow { emit(apiService.getAllNotes()) }

    override fun getDeletedNotes(): Flow<List<Note>> =
        flow { emit(apiService.getDeletedNotes()) }

    override suspend fun addNote(note: Note) {
        apiService.addNote(note)
    }

    override suspend fun updateNote(note: Note) {
        require(note.id != null)
        apiService.updateNote(note.id, note)
    }

    override suspend fun deleteNote(note: Note) {
        require(note.id != null)
        apiService.deleteNote(note.id)
    }
}
