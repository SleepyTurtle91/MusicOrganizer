package com.lemonsquad.musicorganizer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Rule
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.lemonsquad.musicorganizer.data.model.SongEntity
import com.lemonsquad.musicorganizer.ui.viewmodel.MusicViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(viewModel: MusicViewModel, onSongClick: (SongEntity) -> Unit) {
    var selectedTab by remember { mutableIntStateOf(0) }
    
    val tabs = listOf(
        LibraryTab("Dashboard", Icons.Default.Dashboard),
        LibraryTab("Songs", Icons.Default.MusicNote),
        LibraryTab("Albums", Icons.Default.Album),
        LibraryTab("Artists", Icons.Default.Person),
        LibraryTab("Tools", Icons.Default.Rule),
        LibraryTab("Scanner", Icons.Default.Settings)
    )

    NavigationSuiteScaffold(
        modifier = Modifier.windowInsetsPadding(WindowInsets.systemBars.only(WindowInsetsSides.Horizontal)),
        navigationSuiteItems = {
            tabs.forEachIndexed { index, tab ->
                item(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    icon = { Icon(tab.icon, contentDescription = tab.title) },
                    label = { Text(tab.title) }
                )
            }
        }
    ) {
        Scaffold(
            contentWindowInsets = WindowInsets.navigationBars,
            topBar = {
                CenterAlignedTopAppBar(
                    windowInsets = WindowInsets.statusBars,
                    title = { Text(tabs[selectedTab].title, style = MaterialTheme.typography.titleLarge) },
                    colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        titleContentColor = MaterialTheme.colorScheme.primary
                    )
                )
            }
        ) { innerPadding ->
            Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
                when (selectedTab) {
                    0 -> DashboardScreen(viewModel)
                    1 -> SongsList(viewModel, onSongClick = onSongClick)
                    2 -> AlbumsGrid(viewModel, onAlbumClick = {})
                    3 -> ArtistsList(viewModel, onArtistClick = {})
                    4 -> ToolsScreen(viewModel)
                    5 -> ScannerScreen(viewModel)
                }
            }
        }
    }
}

@Composable
fun ToolsScreen(viewModel: MusicViewModel) {
    var selectedTool by remember { mutableIntStateOf(0) }
    Column {
        TabRow(selectedTabIndex = selectedTool) {
            Tab(selected = selectedTool == 0, onClick = { selectedTool = 0 }, text = { Text("Duplicates") })
            Tab(selected = selectedTool == 1, onClick = { selectedTool = 1 }, text = { Text("Organization") })
        }
        when (selectedTool) {
            0 -> DuplicateFinderScreen(viewModel)
            1 -> OrganizationAssistantScreen(viewModel)
        }
    }
}

data class LibraryTab(val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)
