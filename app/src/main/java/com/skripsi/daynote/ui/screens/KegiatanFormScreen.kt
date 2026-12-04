package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import com.skripsi.daynote.data.entity.Kegiatan
import androidx.compose.foundation.clickable

private val Purple = Color(0xFF8B6BB1)

private fun formatTanggal(millis: Long): String {
    val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US)
    formatter.timeZone = TimeZone.getTimeZone("UTC")
    return formatter.format(Date(millis))
}

@OptIn(ExperimentalMaterial3Api::class)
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

    var errorNama by remember { mutableStateOf(false) }
    var errorTanggal by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }

    val datePickerState = rememberDatePickerState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        Text(
            text = if (kegiatanToEdit == null)
                "Tambah Kegiatan"
            else
                "Edit Kegiatan",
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
                if (errorNama) Text("Nama kegiatan wajib diisi")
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
            onValueChange = {},
            readOnly = true,
            label = { Text("Tanggal *") },
            placeholder = { Text("Pilih tanggal kegiatan") },
            trailingIcon = {
                TextButton(onClick = {
                    showDatePicker = true
                }) {
                    Text("Pilih")
                }
            },
            isError = errorTanggal,
            supportingText = {
                if (errorTanggal) Text("Tanggal wajib dipilih")
            },
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    showDatePicker = true
                }
        )

        OutlinedTextField(
            value = jamMulai,
            onValueChange = { jamMulai = it },
            label = { Text("Jam Mulai") },
            placeholder = { Text("08:00") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = jamSelesai,
            onValueChange = { jamSelesai = it },
            label = { Text("Jam Selesai") },
            placeholder = { Text("10:00") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = deskripsi,
            onValueChange = { deskripsi = it },
            label = { Text("Deskripsi / Lokasi (Opsional)") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Button(
            onClick = {
                errorNama = nama.isBlank()
                errorTanggal = tanggal.isBlank()

                if (errorNama || errorTanggal) return@Button

                val kegiatan = Kegiatan(
                    id = kegiatanToEdit?.id ?: 0,
                    namaKegiatan = nama.trim(),
                    kategori = kategori.trim(),
                    tanggal = tanggal,
                    jamMulai = jamMulai.trim(),
                    jamSelesai = jamSelesai.trim(),
                    deskripsi = deskripsi.trim(),
                    status = kegiatanToEdit?.status ?: "Aktif"
                )

                onSimpan(kegiatan)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Purple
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

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = {
                showDatePicker = false
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let {
                            tanggal = formatTanggal(it)
                        }
                        errorTanggal = false
                        showDatePicker = false
                    }
                ) {
                    Text("Pilih", color = Purple)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showDatePicker = false
                    }
                ) {
                    Text("Batal")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}