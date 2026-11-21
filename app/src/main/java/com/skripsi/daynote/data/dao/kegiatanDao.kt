package com.skripsi.daynote.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query
import androidx.room.OnConflictStrategy
import com.skripsi.daynote.data.entity.Kegiatan
import kotlinx.coroutines.flow.Flow

@Dao
interface KegiatanDao {

    // Menampilkan semua kegiatan
    @Query("SELECT * FROM kegiatan ORDER BY id DESC")
    fun getAllKegiatan(): Flow<List<Kegiatan>>

    // Menambahkan kegiatan
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertKegiatan(kegiatan: Kegiatan)

    // Mengubah kegiatan
    @Update
    suspend fun updateKegiatan(kegiatan: Kegiatan)

    // Menghapus kegiatan
    @Delete
    suspend fun deleteKegiatan(kegiatan: Kegiatan)
}