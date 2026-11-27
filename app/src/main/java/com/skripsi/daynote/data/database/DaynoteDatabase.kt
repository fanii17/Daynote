package com.skripsi.daynote.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

import com.skripsi.daynote.data.dao.KegiatanDao
import com.skripsi.daynote.data.dao.TugasDao
import com.skripsi.daynote.data.dao.CatatanDao

import com.skripsi.daynote.data.entity.Kegiatan
import com.skripsi.daynote.data.entity.Tugas
import com.skripsi.daynote.data.entity.Catatan

@Database(
    entities = [
        Kegiatan::class,
        Tugas::class,
        Catatan::class
    ],
    version = 2,
    exportSchema = false
)
abstract class DaynoteDatabase : RoomDatabase() {

    abstract fun kegiatanDao(): KegiatanDao

    abstract fun tugasDao(): TugasDao

    abstract fun catatanDao(): CatatanDao

    companion object {

        @Volatile
        private var INSTANCE: DaynoteDatabase? = null

        fun getDatabase(context: Context): DaynoteDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DaynoteDatabase::class.java,
                    "daynote_database"
                )
                .fallbackToDestructiveMigration(true)
                .allowMainThreadQueries()
                .build()

                INSTANCE = instance

                instance
            }
        }
    }
}