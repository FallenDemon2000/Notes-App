package com.example.notesapp.di

import android.app.Application
import android.content.Context
import com.example.notesapp.data.repository.NoteRepository
import com.example.notesapp.presentation.viewmodel.DeletedNotesViewModel
import com.example.notesapp.presentation.viewmodel.NotesViewModel
import io.mockk.every
import io.mockk.mockk
import io.mockk.mockkClass
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.test.KoinTest
import org.koin.test.get
import org.koin.test.mock.MockProviderRule
import org.koin.test.mock.declareMock
import org.koin.test.verify.verify
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import retrofit2.Retrofit
import kotlin.test.assertNotNull

@RunWith(RobolectricTestRunner::class)
@Config(application = Application::class)
class KoinNotesModuleTest : KoinTest {

    @get:Rule
    val mockProvider = MockProviderRule.create { cls -> mockkClass(cls) }

    @Before
    fun setUp() {
        startKoin {
            modules(remoteStoreModule + localStoreModule + uiModule)
        }
    }

    @After
    fun tearDown() {
        stopKoin()
    }

    @OptIn(KoinExperimentalAPI::class)
    @Test
    fun `Check All Remote Store Module`() {
        remoteStoreModule.verify()
    }

    @OptIn(KoinExperimentalAPI::class)
    @Test
    fun `Check All Local Store Module`() {
        localStoreModule.verify()
    }

    @OptIn(KoinExperimentalAPI::class)
    @Test
    fun `Check All UI Module`() {
        uiModule.verify(
            extraTypes = listOf(
                NoteRepository::class,
            ),
        )
    }

    @Test
    fun `WHEN inject notes view model, THEN not null`() {
        declareMock<Context> {
            every { getSystemService(any()) } returns mockk()
        }

        assertDoesNotThrow { get<NotesViewModel>() }
    }

    @Test
    fun `WHEN inject deleted notes view model, THEN not null`() {
        declareMock<Context> {
            every { getSystemService(any()) } returns mockk()
        }

        assertDoesNotThrow { get<DeletedNotesViewModel>() }
    }

    @Test
    fun `WHEN inject retrofit, THEN not null`() {
        assertDoesNotThrow { get<Retrofit>() }
    }

    private fun assertDoesNotThrow(block: () -> Unit) =
        assertNotNull(
            runCatching { block() }
                .onFailure { it.printStackTrace() }
                .getOrNull(),
        )
}
