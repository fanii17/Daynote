package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.data.entity.Kegiatan

@Composable
fun KegiatanFormScreen(
    kegiatanToEdit: Kegiatan?,
    onSimpan: (Kegiatan) -> Unit,
    onNavigateBack: () -> Unit
) {
    var nama by remember(kegiatanToEdit) {
        mutableStateOf(kegiatanToEdit?.namaKegiatan ?: "")
    }

    var kategori by remember(kegiatanToEdit) {
        mutableStateOf(kegiatanToEdit?.kategori ?: "")
    }

    var tanggal by remember(kegiatanToEdit) {
        mutableStateOf(kegiatanToEdit?.tanggal ?: "")
    }

    var jamMulai by remember(kegiatanToEdit) {
        mutableStateOf(kegiatanToEdit?.jamMulai ?: "")
    }

    var jamSelesai by remember(kegiatanToEdit) {
        mutableStateOf(kegiatanToEdit?.jamSelesai ?: "")
    }

    var deskripsi by remember(kegiatanToEdit) {
        mutableStateOf(kegiatanToEdit?.deskripsi ?: "")
    }

    var errorNama by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = if (kegiatanToEdit == null) {
                "Tambah Kegiatan"
            } else {
                "Edit Kegiatan"
            },
            style = MaterialTheme.typography.headlineSmall
        )

        OutlinedTextField(
            value = nama,
            onValueChange = {
                nama = it
                errorNama = false
            },
            label = { Text("Nama Kegiatan *") },
            isError = errorNama,
            supportingText = {
                if (errorNama) {
                    Text("Nama kegiatan wajib diisi")
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = kategori,
            onValueChange = { kategori = it },
            label = { Text("Kategori") },
            placeholder = { Text("Akademik / Pribadi") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = tanggal,
            onValueChange = { tanggal = it },
            label = { Text("Tanggal") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = jamMulai,
            onValueChange = { jamMulai = it },
            label = { Text("Jam Mulai") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = jamSelesai,
            onValueChange = { jamSelesai = it },
            label = { Text("Jam Selesai") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi (Opsional)") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Button(
            onClick = {
                if (nama.isBlank()) {
                    errorNama = true
                    return@Button
                }

                val kegiatan = Kegiatan(
                    id = kegiatanToEdit?.id ?: 0,
                    namaKegiatan = nama.trim(),
                    kategori = kategori.trim(),
                    tanggal = tanggal.trim(),
                    jamMulai = jamMulai.trim(),
                    jamSelesai = jamSelesai.trim(),
                    deskripsi = deskripsi.trim(),
                    status = kegiatanToEdit?.status ?: "Aktif"
                )

                onSimpan(kegiatan)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF52785F),
                contentColor = Color.White
            )
        ) {
            Text("Simpan")
        }

        OutlinedButton(
            onClick = onNavigateBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Kembali")
        }
    }
}