package com.example.notesapp.presentation.viewmodel

import app.cash.turbine.test
import com.example.notesapp.data.model.Note
import com.example.testutils.data.FakeNoteRepository
import com.example.testutils.examples.NoteExamples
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
class DeletedNotesViewModelTest {

    private lateinit var fakeNoteRepository: FakeNoteRepository

    private lateinit var notesViewModel: DeletedNotesViewModel

    @Before
    fun setUp() {
        fakeNoteRepository = FakeNoteRepository()
        notesViewModel = DeletedNotesViewModel(fakeNoteRepository)
    }

    @Test
    fun `WHEN get all notes, THEN return repository notes`() = runTest {
        val noteList1 = listOf(NoteExamples.empty)
        val noteList2 = listOf(NoteExamples.shopList, NoteExamples.test)
        fakeNoteRepository.resultGetDeletedNotes = flowOf(noteList1, noteList2)

        notesViewModel.uiState.test {
            notesViewModel.getDeletedNotes()

            assertEquals(emptyList<Note>(), awaitItem().notes)
            assertEquals(noteList1, awaitItem().notes)
            assertEquals(noteList2, awaitItem().notes)
        }
    }

    @Test
    fun `WHEN update note, THEN update repository note`() = runTest {
        val newNote = NoteExamples.shopList
        notesViewModel.updateNote(newNote)

        delay(1L)
        advanceUntilIdle()
        assertEquals(newNote, fakeNoteRepository.verifyCalledUpdateNote)
    }

    @Test
    fun `WHEN add note, THEN add repository note`() = runTest {
        val newNote = NoteExamples.shopList
        notesViewModel.deleteNote(newNote)

        delay(1L)
        advanceUntilIdle()
        assertEquals(newNote, fakeNoteRepository.verifyCalledDeleteNote)
    }
}
