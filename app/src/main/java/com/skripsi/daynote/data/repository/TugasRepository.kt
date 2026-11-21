package com.skripsi.daynote.data.repository

import com.skripsi.daynote.data.dao.TugasDao
import com.skripsi.daynote.data.entity.Tugas

class TugasRepository(
    private val tugasDao: TugasDao
) {

    val allTugas = tugasDao.getAllTugas()

    suspend fun insert(tugas: Tugas) {
        tugasDao.insertTugas(tugas)
    }

    suspend fun update(tugas: Tugas) {
        tugasDao.updateTugas(tugas)
    }

    suspend fun delete(tugas: Tugas) {
        tugasDao.deleteTugas(tugas)
    }
}