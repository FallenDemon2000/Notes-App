package com.example.testutils.examples

import com.example.notesapp.data.model.Note

object NoteExamples {
    val empty: Note
        get() = Note(
            id = null,
            title = "",
            description = "",
            date = "",
            color = -1L,
            isDeleted = false,
        )
}
