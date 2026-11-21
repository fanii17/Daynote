package com.skripsi.daynote.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query
import androidx.room.OnConflictStrategy
import com.skripsi.daynote.data.entity.Catatan
import kotlinx.coroutines.flow.Flow

@Dao
interface CatatanDao {

    // Mengambil semua catatan
    @Query("SELECT * FROM catatan ORDER BY id DESC")
    fun getAllCatatan(): Flow<List<Catatan>>

    // Menambahkan catatan
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCatatan(catatan: Catatan)

    // Mengubah catatan
    @Update
    suspend fun updateCatatan(catatan: Catatan)

    // Menghapus catatan
    @Delete
    suspend fun deleteCatatan(catatan: Catatan)
}