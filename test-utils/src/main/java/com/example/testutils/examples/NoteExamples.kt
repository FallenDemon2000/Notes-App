package com.example.testutils.examples

import com.example.notesapp.data.model.Note

object NoteExamples {
    val shopList: Note
        get() = Note(
            id = null,
            title = "Shop List",
            description = "Shop List",
            date = "Yesterday",
            color = 0xFF1F1F1F,
            isDeleted = false,
        )

    val test: Note
        get() = Note(
            id = null,
            title = "Test",
            description = "Test",
            date = "Today",
            color = 0xFFFFFFFF,
            isDeleted = false,
        )

    val empty: Note
        get() = Note(
            id = null,
            title = "",
            description = "",
            date = "",
            color = 0x0,
            isDeleted = false,
        )
}
