package com.skripsi.daynote.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query
import androidx.room.OnConflictStrategy
import com.skripsi.daynote.data.entity.Tugas
import kotlinx.coroutines.flow.Flow

@Dao
interface TugasDao {

    // Mengambil semua tugas
    @Query("SELECT * FROM tugas ORDER BY id DESC")
    fun getAllTugas(): Flow<List<Tugas>>

    // Menambahkan tugas
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTugas(tugas: Tugas)

    // Mengubah tugas
    @Update
    suspend fun updateTugas(tugas: Tugas)

    // Menghapus tugas
    @Delete
    suspend fun deleteTugas(tugas: Tugas)
}