package com.example.notesapp.presentation.ui.screens

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.notesapp.R

enum class Screens(
    val route: String,
    val icon: ImageVector,
    @StringRes val descriptionID: Int,
) {
    HOME(
        route = "home-screen",
        icon = Icons.Default.Home,
        descriptionID = R.string.home_screen_icon,
    ),
    TRASH(
        route = "trash-screen",
        icon = Icons.Default.Delete,
        descriptionID = R.string.trash_screen_icon,
    ),
}
