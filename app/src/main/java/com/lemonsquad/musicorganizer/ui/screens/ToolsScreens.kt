package com.lemonsquad.musicorganizer.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.lemonsquad.musicorganizer.data.model.SongEntity
import com.lemonsquad.musicorganizer.ui.viewmodel.MusicViewModel

@Composable
fun DashboardScreen(viewModel: MusicViewModel) {
    val stats by viewModel.stats.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                "Library Health",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                StatCard("Songs", stats.totalSongs.toString(), Icons.Default.MusicNote, Modifier.weight(1f))
                StatCard("Albums", stats.totalAlbums.toString(), Icons.Default.Album, Modifier.weight(1f))
            }
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                StatCard("Artists", stats.totalArtists.toString(), Icons.Default.Person, Modifier.weight(1f))
                StatCard("Missing Art", stats.missingArtworkCount.toString(), Icons.Default.BrokenImage, Modifier.weight(1f), MaterialTheme.colorScheme.error)
            }
        }
        item {
            StatCard("Unknown Tags", stats.unknownMetadataCount.toString(), Icons.Default.QuestionMark, Modifier.fillMaxWidth(), MaterialTheme.colorScheme.tertiary)
        }
    }
}

@Composable
fun StatCard(label: String, value: String, icon: ImageVector, modifier: Modifier = Modifier, color: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.primary) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Icon(icon, contentDescription = null, tint = color)
            Spacer(modifier = Modifier.height(8.dp))
            Text(value, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(label, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
fun DuplicateFinderScreen(viewModel: MusicViewModel) {
    val duplicates by viewModel.duplicates.collectAsState()

    if (duplicates.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("No duplicates found!")
        }
    } else {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            item {
                Text(
                    "Potential Duplicates",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            items(duplicates) { song ->
                ListItem(
                    headlineContent = { Text(song.title) },
                    supportingContent = { Text(song.path) },
                    trailingContent = { Text("${song.size / 1024} KB") }
                )
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun OrganizationAssistantScreen(viewModel: MusicViewModel) {
    val songs by viewModel.songs.collectAsState()
    
    LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp)) {
        item {
            Text(
                "Organization Assistant",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "Suggested structure: Artist / Album / Title.ext",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
        items(songs.take(10)) { song ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Original: ${song.path}", style = MaterialTheme.typography.bodySmall)
                    Icon(Icons.Default.ArrowDownward, contentDescription = null, modifier = Modifier.size(16.dp))
                    Text("Suggested: Music/${song.artist}/${song.album}/${song.title}.${song.format.substringAfter("/")}", 
                        style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.secondary)
                }
            }
        }
    }
}
