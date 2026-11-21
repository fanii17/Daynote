package com.skripsi.daynote.viewModel

import androidx.lifecycle.ViewModel
import com.skripsi.daynote.data.entity.Kegiatan
import com.skripsi.daynote.data.repository.KegiatanRepository
import kotlinx.coroutines.flow.Flow

class KegiatanViewModel(
    private val repository: KegiatanRepository
) : ViewModel() {

    val allKegiatan: Flow<List<Kegiatan>> =
        repository.allKegiatan

    suspend fun insertKegiatan(kegiatan: Kegiatan) {
        repository.insert(kegiatan)
    }

    suspend fun updateKegiatan(kegiatan: Kegiatan) {
        repository.update(kegiatan)
    }

    suspend fun deleteKegiatan(kegiatan: Kegiatan) {
        repository.delete(kegiatan)
    }
}