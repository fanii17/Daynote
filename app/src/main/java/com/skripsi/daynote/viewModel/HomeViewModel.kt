package com.skripsi.daynote.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.skripsi.daynote.data.entity.Catatan
import com.skripsi.daynote.data.entity.Kegiatan
import com.skripsi.daynote.data.entity.Tugas
import com.skripsi.daynote.data.repository.CatatanRepository
import com.skripsi.daynote.data.repository.KegiatanRepository
import com.skripsi.daynote.data.repository.TugasRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

data class HomeUiState(
    val totalTugas: Int = 0,
    val tugasSelesai: Int = 0,
    val tugasBelumSelesai: Int = 0,
    val totalKegiatan: Int = 0,
    val kegiatanAktif: Int = 0,
    val totalCatatan: Int = 0,
    val upcomingTugas: List<Tugas> = emptyList(),
    val kegiatanHariIni: List<Kegiatan> = emptyList(),
    val recentCatatan: List<Catatan> = emptyList()
)

class HomeViewModel(
    private val kegiatanRepository: KegiatanRepository,
    private val tugasRepository: TugasRepository,
    private val catatanRepository: CatatanRepository
) : ViewModel() {

    val uiState: StateFlow<HomeUiState> = combine(
        tugasRepository.allTugas,
        kegiatanRepository.allKegiatan,
        catatanRepository.allCatatan
    ) { tugasList, kegiatanList, catatanList ->

        val selesai = tugasList.count {
            it.status.equals("Selesai", ignoreCase = true)
        }

        val belumSelesai = tugasList
            .filterNot {
                it.status.equals("Selesai", ignoreCase = true)
            }
            .sortedBy { parseDate(it.deadline) ?: LocalDate.MAX }

        val kegiatanAktif = kegiatanList.count {
            !it.status.equals("Selesai", ignoreCase = true)
        }

        val kegiatanHariIni = kegiatanList
            .filter { parseDate(it.tanggal) == LocalDate.now() }
            .sortedBy { it.jamMulai }

        HomeUiState(
            totalTugas = tugasList.size,
            tugasSelesai = selesai,
            tugasBelumSelesai = belumSelesai.size,
            totalKegiatan = kegiatanList.size,
            kegiatanAktif = kegiatanAktif,
            totalCatatan = catatanList.size,
            upcomingTugas = belumSelesai.take(4),
            kegiatanHariIni = kegiatanHariIni,
            recentCatatan = catatanList.takeLast(3).reversed()
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = HomeUiState()
    )

    fun toggleTugasStatus(tugas: Tugas) {
        val statusBaru =
            if (tugas.status.equals("Selesai", true)) {
                "Belum Selesai"
            } else {
                "Selesai"
            }

        viewModelScope.launch {
            tugasRepository.update(tugas.copy(status = statusBaru))
        }
    }

    private fun parseDate(value: String): LocalDate? {
        if (value.isBlank()) return null

        val formats = listOf(
            "d MMM yyyy",
            "d MMMM yyyy",
            "dd MMM yyyy",
            "dd MMMM yyyy",
            "yyyy-MM-dd",
            "dd/MM/yyyy",
            "d/M/yyyy",
            "dd-MM-yyyy"
        )

        for (pattern in formats) {
            for (locale in listOf(Locale("id", "ID"), Locale.ENGLISH)) {
                try {
                    return LocalDate.parse(
                        value.trim(),
                        DateTimeFormatter.ofPattern(pattern, locale)
                    )
                } catch (_: Exception) {
                }
            }
        }

        return null
    }
}