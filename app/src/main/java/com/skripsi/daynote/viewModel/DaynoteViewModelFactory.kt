package com.skripsi.daynote.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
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
            modelClass.isAssignableFrom(KegiatanViewModel::class.java) || KegiatanViewModel::class.java.isAssignableFrom(modelClass) ->
                KegiatanViewModel(kegiatanRepository) as T

            modelClass.isAssignableFrom(TugasViewModel::class.java) || TugasViewModel::class.java.isAssignableFrom(modelClass) ->
                TugasViewModel(tugasRepository) as T

            modelClass.isAssignableFrom(CatatanViewModel::class.java) || CatatanViewModel::class.java.isAssignableFrom(modelClass) ->
                CatatanViewModel(catatanRepository) as T

            else -> throw IllegalArgumentException(
                "Unknown ViewModel class: ${modelClass.name}"
            )
        }
    }

    override fun <T : ViewModel> create(modelClass: Class<T>, extras: CreationExtras): T {
        return create(modelClass)
    }
}