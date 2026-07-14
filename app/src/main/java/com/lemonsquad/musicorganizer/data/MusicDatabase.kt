package com.lemonsquad.musicorganizer.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.lemonsquad.musicorganizer.data.dao.MusicDao
import com.lemonsquad.musicorganizer.data.model.AlbumEntity
import com.lemonsquad.musicorganizer.data.model.ArtistEntity
import com.lemonsquad.musicorganizer.data.model.SongEntity

@Database(entities = [SongEntity::class, AlbumEntity::class, ArtistEntity::class], version = 1, exportSchema = false)
abstract class MusicDatabase : RoomDatabase() {
    abstract fun musicDao(): MusicDao

    companion object {
        @Volatile
        private var INSTANCE: MusicDatabase? = null

        fun getDatabase(context: Context): MusicDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MusicDatabase::class.java,
                    "music_database"
                ).fallbackToDestructiveMigration(true).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
