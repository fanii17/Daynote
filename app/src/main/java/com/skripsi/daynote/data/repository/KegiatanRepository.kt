package com.skripsi.daynote.data.repository

import com.skripsi.daynote.data.dao.KegiatanDao
import com.skripsi.daynote.data.entity.Kegiatan

class KegiatanRepository(
    private val kegiatanDao: KegiatanDao
) {

    val allKegiatan = kegiatanDao.getAllKegiatan()

    suspend fun insert(kegiatan: Kegiatan) {
        kegiatanDao.insertKegiatan(kegiatan)
    }

    suspend fun update(kegiatan: Kegiatan) {
        kegiatanDao.updateKegiatan(kegiatan)
    }

    suspend fun delete(kegiatan: Kegiatan) {
        kegiatanDao.deleteKegiatan(kegiatan)
    }
}