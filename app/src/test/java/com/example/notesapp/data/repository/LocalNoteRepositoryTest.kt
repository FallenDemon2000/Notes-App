package com.example.notesapp.data.repository

import app.cash.turbine.test
import com.example.test_utils.data.FakeNoteDao
import com.example.test_utils.examples.NoteExamples
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
class LocalNoteRepositoryTest {

    private lateinit var fakeNoteDao: FakeNoteDao

    private lateinit var localNoteRepository: LocalNoteRepository

    @Before
    fun setUp() {
        fakeNoteDao = FakeNoteDao()
        localNoteRepository = LocalNoteRepository(fakeNoteDao)
    }

    @Test
    fun `WHEN get all notes, THEN return dao notes`() = runTest {
        val noteList1 = listOf(NoteExamples.shopList, NoteExamples.test)
        val noteList2 = listOf(NoteExamples.empty)
        fakeNoteDao.resultGetAllNotes = flowOf(noteList1, noteList2)

        localNoteRepository.getAllNotes().test {
            awaitItem().let { result ->
                assertEquals(2, result.size)
                assertEquals("Shop List", result.first().title)
                assertEquals("Test", result.last().title)
            }

            awaitItem().let { result ->
                assertEquals(1, result.size)
                assertEquals("", result.first().title)
            }
            awaitComplete()
        }
    }

    @Test
    fun `WHEN get deleted notes, THEN return dao deleted notes`() = runTest {
        val noteList1 = listOf(NoteExamples.shopList, NoteExamples.test)
        val noteList2 = listOf(NoteExamples.empty)
        fakeNoteDao.resultGetDeletedNotes = flowOf(noteList1, noteList2)

        localNoteRepository.getDeletedNotes().test {
            awaitItem().let { result ->
                assertEquals(2, result.size)
                assertEquals("Shop List", result.first().title)
                assertEquals("Test", result.last().title)
            }

            awaitItem().let { result ->
                assertEquals(1, result.size)
                assertEquals("", result.first().title)
            }
            awaitComplete()
        }
    }

    @Test
    fun `WHEN add note, THEN add dao note`() = runTest {
        val newNote = NoteExamples.shopList

        localNoteRepository.addNote(newNote)

        assertEquals(newNote, fakeNoteDao.verifyCalledAddNote)
    }

    @Test
    fun `WHEN update note, THEN update dao note`() = runTest {
        val newNote = NoteExamples.shopList

        localNoteRepository.updateNote(newNote)

        assertEquals(newNote, fakeNoteDao.verifyCalledUpdateNote)
    }

    @Test
    fun `WHEN delete note, THEN delete dao note`() = runTest {
        val newNote = NoteExamples.shopList

        localNoteRepository.deleteNote(newNote)

        assertEquals(newNote, fakeNoteDao.verifyCalledDeleteNote)
    }
}
