package com.skripsi.daynote.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skripsi.daynote.data.entity.Tugas
import com.skripsi.daynote.data.repository.TugasRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class TugasViewModel(
    private val repository: TugasRepository
) : ViewModel() {

    val allTugas: Flow<List<Tugas>> = repository.allTugas

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    // Tab awal: Semua
    private val _selectedTab = MutableStateFlow("Semua")
    val selectedTab: StateFlow<String> = _selectedTab.asStateFlow()

    // Filter tugas berdasarkan tab dan pencarian
    val filteredTugas: Flow<List<Tugas>> =
        combine(allTugas, _searchQuery, _selectedTab) { list, query, tab ->

            list.filter { tugas ->

                val matchesTab = when (tab) {
                    "Semua" -> true
                    "Belum Selesai" -> tugas.status != "Selesai"
                    "Selesai" -> tugas.status == "Selesai"
                    else -> true
                }

                val matchesQuery = query.isBlank() ||
                        tugas.namaTugas.contains(query, ignoreCase = true) ||
                        tugas.mataKuliah.contains(query, ignoreCase = true)

                matchesTab && matchesQuery
            }
        }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun setSelectedTab(tab: String) {
        _selectedTab.value = tab
    }

    fun insertTugas(
        tugas: Tugas,
        onComplete: () -> Unit = {}
    ) {
        viewModelScope.launch {
            repository.insert(tugas)
            onComplete()
        }
    }

    fun updateTugas(
        tugas: Tugas,
        onComplete: () -> Unit = {}
    ) {
        viewModelScope.launch {
            repository.update(tugas)
            onComplete()
        }
    }

    fun deleteTugas(tugas: Tugas) {
        viewModelScope.launch {
            repository.delete(tugas)
        }
    }

    fun toggleStatus(tugas: Tugas) {
        val statusBaru = if (tugas.status == "Selesai") {
            "Belum Selesai"
        } else {
            "Selesai"
        }

        updateTugas(tugas.copy(status = statusBaru))
    }
}