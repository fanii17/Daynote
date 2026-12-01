
package com.skripsi.daynote.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skripsi.daynote.data.entity.Catatan
import com.skripsi.daynote.data.repository.CatatanRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class CatatanViewModel(
    private val repository: CatatanRepository
) : ViewModel() {

    val allCatatan: Flow<List<Catatan>> =
        repository.allCatatan

    fun insertCatatan(catatan: Catatan) {
        viewModelScope.launch {
            repository.insert(catatan)
        }
    }

    fun updateCatatan(catatan: Catatan) {
        viewModelScope.launch {
            repository.update(catatan)
        }
    }

    fun deleteCatatan(catatan: Catatan) {
        viewModelScope.launch {
            repository.delete(catatan)
        }
    }
}
