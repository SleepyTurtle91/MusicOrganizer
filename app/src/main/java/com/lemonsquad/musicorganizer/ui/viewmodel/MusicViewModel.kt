package com.lemonsquad.musicorganizer.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lemonsquad.musicorganizer.data.model.AlbumEntity
import com.lemonsquad.musicorganizer.data.model.ArtistEntity
import com.lemonsquad.musicorganizer.data.model.SongEntity
import com.lemonsquad.musicorganizer.data.repository.MusicRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MusicViewModel(private val repository: MusicRepository) : ViewModel() {

    private val _isScanning = MutableStateFlow(false)
    val isScanning = _isScanning.asStateFlow()

    val songs: StateFlow<List<SongEntity>> = repository.allSongs
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val albums: StateFlow<List<AlbumEntity>> = repository.allAlbums
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val artists: StateFlow<List<ArtistEntity>> = repository.allArtists
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val stats = songs.map { songList ->
        LibraryStats(
            totalSongs = songList.size,
            totalAlbums = songList.distinctBy { it.album }.size,
            totalArtists = songList.distinctBy { it.artist }.size,
            missingArtworkCount = songList.count { it.artworkPath == null },
            unknownMetadataCount = songList.count { it.artist == "Unknown Artist" || it.album == "Unknown Album" }
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), LibraryStats())

    val duplicates = songs.map { songList ->
        songList.groupBy { "${it.title}|${it.duration}|${it.size}" }
            .filter { it.value.size > 1 }
            .values.flatten()
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun scanMedia() {
        viewModelScope.launch {
            Log.d("MusicViewModel", "Starting library scan...")
            _isScanning.value = true
            try {
                repository.refreshLibrary()
                Log.d("MusicViewModel", "Scan finished successfully")
            } catch (e: Exception) {
                Log.e("MusicViewModel", "Scan failed", e)
            } finally {
                _isScanning.value = false
            }
        }
    }

    fun updateSong(song: SongEntity) {
        viewModelScope.launch {
            repository.updateSong(song)
        }
    }
}

data class LibraryStats(
    val totalSongs: Int = 0,
    val totalAlbums: Int = 0,
    val totalArtists: Int = 0,
    val missingArtworkCount: Int = 0,
    val unknownMetadataCount: Int = 0
)
