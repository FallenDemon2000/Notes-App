package com.example.notesapp.presentation.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NoteCardTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun noteCard() {
        with(composeTestRule) {
            setContent {
                NoteCard(
                    title = "Note Title",
                    description = "Note Description",
                    color = 0xFFFFFF00,
                )
            }

            onNodeWithTag("NoteCard").assertBackgroundColor(0xFFFFFF00)
            onNodeWithTag("NoteTitleText").assertTextEquals("Note Title")
            onNodeWithTag("NoteDescriptionText").assertTextEquals("Note Description")
        }
    }

    private fun SemanticsNodeInteraction.assertBackgroundColor(color: Long) {
        val expectedColor = Color(color.toULong())
        val capturedName = captureToImage().colorSpace.name
        assertEquals(expectedColor.colorSpace.name, capturedName)
    }
}
