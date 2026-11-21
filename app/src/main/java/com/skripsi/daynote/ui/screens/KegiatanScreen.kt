
package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.ui.components.KegiatanItem

data class Kegiatan(
    val nama: String,
    val deskripsi: String,
    val selesai: Boolean
)

@Composable
fun KegiatanScreen(
    daftarKegiatan: List<Kegiatan>,
    onStatusChanged: (Int, Boolean) -> Unit,
    onDelete: (Int) -> Unit,
    onEdit: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val kegiatanAktif = daftarKegiatan.withIndex()
        .filter { !it.value.selesai }

    val kegiatanSelesai = daftarKegiatan.withIndex()
        .filter { it.value.selesai }

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text(
                text = "Kegiatan Aktif",
                color = Color(0xFF52785F)
            )
        }

        if (kegiatanAktif.isEmpty()) {
            item {
                Text("Tidak ada kegiatan aktif.")
            }
        }

        items(kegiatanAktif) { item ->
            KegiatanItem(
                nama = item.value.nama,
                deskripsi = item.value.deskripsi,
                selesai = item.value.selesai,
                onStatusChanged = {
                    onStatusChanged(item.index, it)
                },
                onDelete = {
                    onDelete(item.index)
                },
                onEdit = {
                    onEdit(item.index)
                }
            )
        }

        item {
            Text(
                text = "Kegiatan Selesai",
                color = Color(0xFF52785F),
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        if (kegiatanSelesai.isEmpty()) {
            item {
                Text("Belum ada kegiatan yang selesai.")
            }
        }

        items(kegiatanSelesai) { item ->
            KegiatanItem(
                nama = item.value.nama,
                deskripsi = item.value.deskripsi,
                selesai = item.value.selesai,
                onStatusChanged = {
                    onStatusChanged(item.index, it)
                },
                onDelete = {
                    onDelete(item.index)
                },
                onEdit = {
                    onEdit(item.index)
                }
            )
        }
    }
}
