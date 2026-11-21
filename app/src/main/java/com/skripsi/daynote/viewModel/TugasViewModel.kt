package com.skripsi.daynote.viewModel

import androidx.lifecycle.ViewModel
import com.skripsi.daynote.data.entity.Tugas
import com.skripsi.daynote.data.repository.TugasRepository
import kotlinx.coroutines.flow.Flow

class TugasViewModel(
    private val repository: TugasRepository
) : ViewModel() {

    val allTugas: Flow<List<Tugas>> =
        repository.allTugas

    suspend fun insertTugas(tugas: Tugas) {
        repository.insert(tugas)
    }

    suspend fun updateTugas(tugas: Tugas) {
        repository.update(tugas)
    }

    suspend fun deleteTugas(tugas: Tugas) {
        repository.delete(tugas)
    }
}