package com.example.testutils.data

import com.example.notesapp.data.ds.NoteApiService
import com.example.notesapp.data.model.Note

class FakeNoteApiService(
    var resultGetAllNotes: List<Note> = emptyList(),
    var resultGetDeletedNotes: List<Note> = emptyList(),
) : NoteApiService {

    var verifyCalledAddNote: Note? = null
    var verifyCalledUpdateNote: Note? = null
    var verifyCalledDeleteNote: Int? = null

    override suspend fun getAllNotes(): List<Note> =
        resultGetAllNotes

    override suspend fun getDeletedNotes(): List<Note> =
        resultGetDeletedNotes

    override suspend fun addNote(note: Note): Note {
        verifyCalledAddNote = note
        return note
    }

    override suspend fun updateNote(
        id: Int,
        note: Note,
    ): Note {
        verifyCalledUpdateNote = note
        return note
    }

    override suspend fun deleteNote(id: Int) {
        verifyCalledDeleteNote = id
    }
}
