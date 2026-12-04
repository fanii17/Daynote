package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.data.entity.Kegiatan
import com.skripsi.daynote.ui.components.KegiatanItem

private val SageGreen = Color(0xFF52785F)

@Composable
fun KegiatanScreen(
    daftarKegiatan: List<Kegiatan>,
    onStatusChanged: (Kegiatan, Boolean) -> Unit,
    onDelete: (Kegiatan) -> Unit,
    onEdit: (Kegiatan) -> Unit,
    onTambahClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val kegiatanAktif = daftarKegiatan.filter {
        it.status != "Selesai"
    }

    val kegiatanSelesai = daftarKegiatan.filter {
        it.status == "Selesai"
    }

    Box(modifier = modifier.fillMaxSize()) {

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(
                top = 16.dp,
                bottom = 90.dp
            ),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            item {
                Text(
                    text = "Kegiatan Aktif (${kegiatanAktif.size})",
                    style = MaterialTheme.typography.titleLarge,
                    color = SageGreen
                )
            }

            if (kegiatanAktif.isEmpty()) {
                item {
                    Text("Tidak ada kegiatan aktif.")
                }
            }

            items(
                items = kegiatanAktif,
                key = { it.id }
            ) { kegiatan ->

                KegiatanItem(
                    nama = kegiatan.namaKegiatan,
                    deskripsi = "${kegiatan.tanggal} • ${kegiatan.jamMulai} - ${kegiatan.jamSelesai}",
                    selesai = false,
                    onStatusChanged = {
                        onStatusChanged(kegiatan, it)
                    },
                    onDelete = {
                        onDelete(kegiatan)
                    },
                    onEdit = {
                        onEdit(kegiatan)
                    }
                )
            }

            item {
                Text(
                    text = "Kegiatan Selesai (${kegiatanSelesai.size})",
                    style = MaterialTheme.typography.titleLarge,
                    color = SageGreen,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            if (kegiatanSelesai.isEmpty()) {
                item {
                    Text("Belum ada kegiatan yang selesai.")
                }
            }

            items(
                items = kegiatanSelesai,
                key = { it.id }
            ) { kegiatan ->

                KegiatanItem(
                    nama = kegiatan.namaKegiatan,
                    deskripsi = "${kegiatan.tanggal} • ${kegiatan.jamMulai} - ${kegiatan.jamSelesai}",
                    selesai = true,
                    onStatusChanged = {
                        onStatusChanged(kegiatan, it)
                    },
                    onDelete = {
                        onDelete(kegiatan)
                    },
                    onEdit = {
                        onEdit(kegiatan)
                    }
                )
            }
        }

        Button(
            onClick = onTambahClick,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp),
            colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                containerColor = SageGreen
            )
        ) {
            Text("+ Tambah Kegiatan")
        }
    }
}