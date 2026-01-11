package com.example.notesapp.presentation.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.notesapp.presentation.ui.screens.Screens
import com.example.notesapp.presentation.ui.theme.NotesAppTheme

@Composable
fun NotesTabNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier,
) {
    var selectedDestination by rememberSaveable { mutableIntStateOf(Screens.HOME.ordinal) }

    PrimaryTabRow(selectedTabIndex = selectedDestination, modifier = modifier) {
        Screens.entries.forEachIndexed { index, screen ->
            val isSelected = selectedDestination == index
            val tabColor = MaterialTheme.colorScheme.onBackground
            val selectedTabColor = MaterialTheme.colorScheme.primary

            Tab(
                selected = isSelected,
                onClick = {
                    navController.navigate(route = screen.route)
                    selectedDestination = index
                },
                icon = {
                    Icon(
                        imageVector = screen.icon,
                        contentDescription = stringResource(screen.descriptionID),
                        tint = if (isSelected) selectedTabColor else tabColor,
                    )
                },
            )
        }
    }
}

@Preview
@Composable
@Suppress("detekt:UnusedPrivateMember")
private fun NotesTabNavigationPreview() {
    NotesAppTheme {
        NotesTabNavigation(
            navController = rememberNavController(),
            modifier = Modifier.fillMaxWidth(),
        )
    }
}
