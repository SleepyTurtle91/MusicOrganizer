package com.lemonsquad.musicorganizer.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.lemonsquad.musicorganizer.data.MusicDatabase
import com.lemonsquad.musicorganizer.data.model.SongEntity
import com.lemonsquad.musicorganizer.data.repository.MusicRepository
import com.lemonsquad.musicorganizer.data.scanner.MediaScanner
import com.lemonsquad.musicorganizer.ui.navigation.Route
import com.lemonsquad.musicorganizer.ui.screens.*
import com.lemonsquad.musicorganizer.ui.theme.MusicOrganizerTheme
import com.lemonsquad.musicorganizer.ui.viewmodel.MusicViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.LaunchedEffect

import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.HasDefaultViewModelProviderFactory

@Composable
fun MusicOrganizerApp() {
    val context = LocalContext.current
    val database = remember { MusicDatabase.getDatabase(context) }
    val scanner = remember { MediaScanner(context) }
    val repository = remember { MusicRepository(database.musicDao(), scanner) }
    
    val viewModelStoreOwner = checkNotNull(LocalViewModelStoreOwner.current) {
        "No ViewModelStoreOwner was provided via LocalViewModelStoreOwner"
    }

    val musicViewModel: MusicViewModel = viewModel(
        viewModelStoreOwner = viewModelStoreOwner,
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return MusicViewModel(repository) as T
            }
        }
    )

    val backStack = rememberNavBackStack(Route.Library) // Starting with library

    MusicOrganizerTheme {
        NavDisplay(
            backStack = backStack,
            modifier = Modifier.fillMaxSize(),
            onBack = { backStack.removeLastOrNull() }
        ) { key ->
                NavEntry(key) {
                    when (key) {
                        Route.Dashboard -> DashboardScreen(musicViewModel)
                        Route.Library -> LibraryScreen(
                            musicViewModel,
                            onSongClick = { song ->
                                backStack.add(Route.Details("song", song.id))
                            }
                        )
                        Route.Scanner -> ScannerScreen(musicViewModel)
                        Route.DuplicateFinder -> DuplicateFinderScreen(musicViewModel)
                        Route.Settings -> SettingsScreen()
                        is Route.Details -> {
                            if (key.type == "song") {
                                var songToEdit by remember { mutableStateOf<SongEntity?>(null) }
                                val songs by musicViewModel.songs.collectAsState()
                                
                                LaunchedEffect(key.id, songs) {
                                    songToEdit = songs.find { it.id == key.id }
                                }
                                
                                songToEdit?.let { song ->
                                    MetadataInspectorScreen(
                                        song = song,
                                        viewModel = musicViewModel,
                                        onSaved = { backStack.removeLastOrNull() }
                                    )
                                } ?: Text("Loading...")
                            } else {
                                DetailsScreen(key.type, key.id)
                            }
                        }
                        else -> Text("Unknown Route")
                    }
                }
            }
    }
}

@Composable
fun SettingsScreen() {
    Text(text = "Settings")
}

@Composable
fun DetailsScreen(type: String, id: Long) {
    Text(text = "Details: $type ($id)")
}
