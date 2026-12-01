
package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.skripsi.daynote.data.entity.Catatan
import com.skripsi.daynote.viewModel.CatatanViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatatanFormScreen(
    viewModel: CatatanViewModel,
    catatanId: Int? = null,
    onSelesai: () -> Unit
) {
    val daftarCatatan by viewModel.allCatatan.collectAsStateWithLifecycle(
        initialValue = emptyList()
    )

    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }
    var pesanError by remember { mutableStateOf("") }

    val catatanLama = daftarCatatan.find { it.id == catatanId }

    LaunchedEffect(catatanLama) {
        if (catatanLama != null) {
            judul = catatanLama.judul
            isi = catatanLama.isi
        }
    }

    val modeEdit = catatanId != null

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(if (modeEdit) "Edit Catatan" else "Tambah Catatan")
                },
                navigationIcon = {
                    IconButton(onClick = onSelesai) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            Text(
                text = "Judul Catatan",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = judul,
                onValueChange = {
                    judul = it
                    pesanError = ""
                },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Masukkan judul catatan") },
                singleLine = true,
                shape = MaterialTheme.shapes.medium
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Isi Catatan",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = isi,
                onValueChange = {
                    isi = it
                    pesanError = ""
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 180.dp),
                placeholder = {
                    Text("Tuliskan ide atau catatanmu di sini...")
                },
                shape = MaterialTheme.shapes.medium
            )

            if (pesanError.isNotEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = pesanError,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (judul.isBlank() || isi.isBlank()) {
                        pesanError = "Judul dan isi catatan harus diisi."
                    } else {
                        val tanggal = SimpleDateFormat(
                            "dd MMMM yyyy",
                            Locale("id", "ID")
                        ).format(Date())

                        if (modeEdit && catatanLama != null) {
                            viewModel.updateCatatan(
                                catatanLama.copy(
                                    judul = judul.trim(),
                                    isi = isi.trim(),
                                    tanggal = tanggal
                                )
                            )
                        } else if (!modeEdit) {
                            viewModel.insertCatatan(
                                Catatan(
                                    judul = judul.trim(),
                                    isi = isi.trim(),
                                    tanggal = tanggal
                                )
                            )
                        }

                        onSelesai()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Icon(
                    Icons.Default.Check,
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (modeEdit) "Simpan Perubahan" else "Simpan Catatan")
            }
        }
    }
}
