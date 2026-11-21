package com.skripsi.daynote.data.repository

import com.skripsi.daynote.data.dao.CatatanDao
import com.skripsi.daynote.data.entity.Catatan

class CatatanRepository(
    private val catatanDao: CatatanDao
) {

    val allCatatan = catatanDao.getAllCatatan()

    suspend fun insert(catatan: Catatan) {
        catatanDao.insertCatatan(catatan)
    }

    suspend fun update(catatan: Catatan) {
        catatanDao.updateCatatan(catatan)
    }

    suspend fun delete(catatan: Catatan) {
        catatanDao.deleteCatatan(catatan)
    }
}