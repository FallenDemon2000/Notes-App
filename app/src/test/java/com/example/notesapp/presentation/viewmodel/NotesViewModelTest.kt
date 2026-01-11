package com.example.notesapp.presentation.viewmodel

import app.cash.turbine.test
import com.example.notesapp.data.model.Note
import com.example.test_utils.data.FakeNoteRepository
import com.example.test_utils.examples.NoteExamples
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.JUnit4

@RunWith(JUnit4::class)
@OptIn(ExperimentalCoroutinesApi::class)
class NotesViewModelTest {

    private lateinit var fakeNoteRepository: FakeNoteRepository

    private lateinit var notesViewModel: NotesViewModel

    @Before
    fun setUp() {
        fakeNoteRepository = FakeNoteRepository()
        notesViewModel = NotesViewModel(fakeNoteRepository)
    }

    @Test
    fun `WHEN get all notes, THEN return repository notes`() = runTest {
        val noteList1 = listOf(NoteExamples.empty)
        val noteList2 = listOf(NoteExamples.shopList, NoteExamples.test)
        fakeNoteRepository.resultGetAllNotes = flowOf(noteList1, noteList2)

        notesViewModel.uiState.test {
            notesViewModel.getAllNotes()

            assertEquals(emptyList<Note>(), awaitItem().notes)
            assertEquals(noteList1, awaitItem().notes)
            assertEquals(noteList2, awaitItem().notes)
        }
    }

    @Test
    fun `WHEN add note, THEN add repository note`() = runTest {
        val newNote = NoteExamples.shopList
        notesViewModel.addNote(newNote)

        delay(1L)
        advanceUntilIdle()
        assertEquals(newNote, fakeNoteRepository.verifyCalledAddNote)
    }

    @Test
    fun `WHEN update note, THEN update repository note`() = runTest {
        val newNote = NoteExamples.shopList
        notesViewModel.updateNote(newNote)

        delay(1L)
        advanceUntilIdle()
        assertEquals(newNote, fakeNoteRepository.verifyCalledUpdateNote)
    }
}
