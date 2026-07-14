package com.lemonsquad.musicorganizer.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Album
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.lemonsquad.musicorganizer.data.model.AlbumEntity
import com.lemonsquad.musicorganizer.data.model.ArtistEntity
import com.lemonsquad.musicorganizer.data.model.SongEntity
import com.lemonsquad.musicorganizer.ui.viewmodel.MusicViewModel

@Composable
fun SongsList(viewModel: MusicViewModel, onSongClick: (SongEntity) -> Unit) {
    val songs by viewModel.songs.collectAsState()

    if (songs.isEmpty()) {
        EmptyState(message = "No songs found. Run a scan!")
    } else {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(songs) { song ->
                ListItem(
                    modifier = Modifier.clickable { onSongClick(song) },
                    headlineContent = { Text(song.title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    supportingContent = { Text("${song.artist} • ${song.album}", maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    leadingContent = {
                        ArtworkImage(artworkPath = song.artworkPath, placeholder = Icons.Default.MusicNote)
                    },
                    trailingContent = {
                        Text(formatDuration(song.duration), style = MaterialTheme.typography.bodySmall)
                    }
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
            }
        }
    }
}

@Composable
fun AlbumsGrid(viewModel: MusicViewModel, onAlbumClick: (AlbumEntity) -> Unit) {
    val albums by viewModel.albums.collectAsState()

    if (albums.isEmpty()) {
        EmptyState(message = "No albums found.")
    } else {
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 160.dp),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(albums) { album ->
                Card(
                    onClick = { onAlbumClick(album) },
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                ) {
                    Column {
                        ArtworkImage(
                            artworkPath = album.artworkPath,
                            placeholder = Icons.Default.Album,
                            modifier = Modifier.aspectRatio(1f).fillMaxWidth()
                        )
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text(album.title, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                            Text(album.artist, style = MaterialTheme.typography.bodySmall, maxLines = 1, overflow = TextOverflow.Ellipsis)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ArtistsList(viewModel: MusicViewModel, onArtistClick: (ArtistEntity) -> Unit) {
    val artists by viewModel.artists.collectAsState()

    if (artists.isEmpty()) {
        EmptyState(message = "No artists found.")
    } else {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(artists) { artist ->
                ListItem(
                    modifier = Modifier.clickable { onArtistClick(artist) },
                    headlineContent = { Text(artist.name) },
                    leadingContent = {
                        Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    }
                )
                HorizontalDivider(modifier = Modifier.padding(horizontal = 16.dp), thickness = 0.5.dp, color = MaterialTheme.colorScheme.outlineVariant)
            }
        }
    }
}

@Composable
fun ArtworkImage(artworkPath: String?, placeholder: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier.size(56.dp)) {
    AsyncImage(
        model = artworkPath,
        contentDescription = "Artwork",
        modifier = modifier,
        contentScale = ContentScale.Crop,
        error = androidx.compose.ui.graphics.vector.rememberVectorPainter(placeholder)
    )
}

@Composable
fun EmptyState(message: String) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text(message, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

private fun formatDuration(durationMs: Long): String {
    val seconds = (durationMs / 1000) % 60
    val minutes = (durationMs / (1000 * 60)) % 60
    return String.format("%d:%02d", minutes, seconds)
}
