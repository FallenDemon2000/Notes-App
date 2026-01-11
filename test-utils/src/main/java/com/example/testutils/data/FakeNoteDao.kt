package com.example.testutils.data

import com.example.notesapp.data.ds.NoteDao
import com.example.notesapp.data.model.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

class FakeNoteDao(
    var resultGetAllNotes: Flow<List<Note>> = emptyFlow(),
    var resultGetDeletedNotes: Flow<List<Note>> = emptyFlow(),
) : NoteDao {

    var verifyCalledAddNote: Note? = null
    var verifyCalledUpdateNote: Note? = null
    var verifyCalledDeleteNote: Note? = null

    override fun getAllNotes(): Flow<List<Note>> =
        resultGetAllNotes

    override fun getDeletedNotes(): Flow<List<Note>> =
        resultGetDeletedNotes

    override suspend fun addNote(note: Note) {
        verifyCalledAddNote = note
    }

    override suspend fun updateNote(note: Note) {
        verifyCalledUpdateNote = note
    }

    override suspend fun deleteNote(note: Note) {
        verifyCalledDeleteNote = note
    }
}
