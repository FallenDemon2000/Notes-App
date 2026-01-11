package com.example.notesapp.data.repository

import com.example.testutils.data.FakeNoteApiService
import com.example.testutils.examples.NoteExamples
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class RemoteNoteRepositoryTest {

    private lateinit var fakeNoteApiService: FakeNoteApiService

    private lateinit var remoteNoteRepository: RemoteNoteRepository

    @Before
    fun setUp() {
        fakeNoteApiService = FakeNoteApiService()
        remoteNoteRepository = RemoteNoteRepository(fakeNoteApiService)
    }

    @Test
    fun `WHEN get all notes, THEN return dao notes`() = runTest {
        fakeNoteApiService.resultGetAllNotes =
            listOf(NoteExamples.shopList, NoteExamples.test)

        val result = remoteNoteRepository.getAllNotes().first()

        assertEquals(2, result.size)
        assertEquals("Shop List", result.first().title)
        assertEquals("Test", result.last().title)
    }

    @Test
    fun `WHEN get deleted notes, THEN return dao deleted notes`() = runTest {
        fakeNoteApiService.resultGetDeletedNotes =
            listOf(NoteExamples.shopList, NoteExamples.test)

        val result = remoteNoteRepository.getDeletedNotes().first()

        assertEquals(2, result.size)
        assertEquals("Shop List", result.first().title)
        assertEquals("Test", result.last().title)
    }

    @Test
    fun `WHEN add note, THEN add dao note`() = runTest {
        val newNote = NoteExamples.shopList

        remoteNoteRepository.addNote(newNote)

        assertEquals(newNote, fakeNoteApiService.verifyCalledAddNote)
    }

    @Test
    fun `WHEN update note, GIVEN null id, THEN update dao note`() {
        val newNote = NoteExamples.empty

        assertThrows(IllegalArgumentException::class.java) {
            runTest { remoteNoteRepository.updateNote(newNote) }
        }
    }

    @Test
    fun `WHEN update note, GIVEN valid id, THEN update dao note`() = runTest {
        val newNote = NoteExamples.shopList

        remoteNoteRepository.updateNote(newNote)

        assertEquals(newNote, fakeNoteApiService.verifyCalledUpdateNote)
    }

    @Test
    fun `WHEN delete note, GIVEN null id, THEN delete dao note`() {
        val newNote = NoteExamples.empty

        assertThrows(IllegalArgumentException::class.java) {
            runTest { remoteNoteRepository.deleteNote(newNote) }
        }
    }

    @Test
    fun `WHEN delete note, GIVEN valid id, THEN delete dao note`() = runTest {
        val newNote = NoteExamples.shopList

        remoteNoteRepository.deleteNote(newNote)

        assertEquals(newNote.id, fakeNoteApiService.verifyCalledDeleteNote)
    }
}
