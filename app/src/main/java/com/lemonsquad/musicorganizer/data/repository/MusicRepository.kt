package com.lemonsquad.musicorganizer.data.repository

import android.util.Log
import com.lemonsquad.musicorganizer.data.dao.MusicDao
import com.lemonsquad.musicorganizer.data.model.AlbumEntity
import com.lemonsquad.musicorganizer.data.model.ArtistEntity
import com.lemonsquad.musicorganizer.data.model.SongEntity
import com.lemonsquad.musicorganizer.data.scanner.MediaScanner
import kotlinx.coroutines.flow.Flow

class MusicRepository(
    private val musicDao: MusicDao,
    private val mediaScanner: MediaScanner
) {
    val allSongs: Flow<List<SongEntity>> = musicDao.getAllSongs()
    val allAlbums: Flow<List<AlbumEntity>> = musicDao.getAllAlbums()
    val allArtists: Flow<List<ArtistEntity>> = musicDao.getAllArtists()

    suspend fun refreshLibrary() {
        val songs = mediaScanner.scanLocalMedia()
        val (albums, artists) = mediaScanner.extractAlbumsAndArtists(songs)
        
        Log.d("MusicRepository", "Extracted: ${songs.size} songs, ${albums.size} albums, ${artists.size} artists")
        
        musicDao.deleteAllSongs()
        musicDao.deleteAllAlbums()
        musicDao.deleteAllArtists()

        musicDao.insertSongs(songs)
        musicDao.insertAlbums(albums)
        musicDao.insertArtists(artists)
        Log.d("MusicRepository", "Library refreshed in database")
    }

    suspend fun updateSong(song: SongEntity) {
        musicDao.updateSong(song)
    }

    suspend fun getSongById(id: Long): SongEntity? {
        return musicDao.getSongById(id)
    }
}
