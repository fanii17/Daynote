package com.skripsi.daynote.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.skripsi.daynote.data.repository.CatatanRepository
import com.skripsi.daynote.data.repository.KegiatanRepository
import com.skripsi.daynote.data.repository.TugasRepository

class DaynoteViewModelFactory(
    private val kegiatanRepository: KegiatanRepository,
    private val tugasRepository: TugasRepository,
    private val catatanRepository: CatatanRepository
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(HomeViewModel::class.java) ->
                HomeViewModel(kegiatanRepository, tugasRepository, catatanRepository) as T

            modelClass.isAssignableFrom(KegiatanViewModel::class.java) ->
                KegiatanViewModel(kegiatanRepository) as T

            modelClass.isAssignableFrom(TugasViewModel::class.java) ->
                TugasViewModel(tugasRepository) as T

            modelClass.isAssignableFrom(CatatanViewModel::class.java) ->
                CatatanViewModel(catatanRepository) as T

            else -> throw IllegalArgumentException(
                "Unknown ViewModel class: ${modelClass.name}"
            )
        }
    }
}