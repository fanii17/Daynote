package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.skripsi.daynote.ui.components.CatatanItem
import com.skripsi.daynote.viewModel.CatatanViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatatanScreen(
    viewModel: CatatanViewModel,
    onTambahCatatan: () -> Unit,
    onDetailCatatan: (Int) -> Unit,
    onEditCatatan: (Int) -> Unit
) {
    val daftarCatatan by viewModel.allCatatan.collectAsStateWithLifecycle(
        initialValue = emptyList()
    )

    var pencarian by remember { mutableStateOf("") }
    var tampilPencarian by remember { mutableStateOf(false) }

    var catatanTerpilih by remember {
        mutableStateOf<com.skripsi.daynote.data.entity.Catatan?>(null)
    }

    var tampilDialogHapus by remember { mutableStateOf(false) }

    val colors = MaterialTheme.colorScheme

    val daftarFilter = daftarCatatan.filter {
        it.judul.contains(pencarian, ignoreCase = true) ||
                it.isi.contains(pencarian, ignoreCase = true)
    }

    Scaffold(
        containerColor = colors.background,

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Catatan",
                        style = MaterialTheme.typography.headlineSmall
                    )
                },
                actions = {
                    IconButton(
                        onClick = {
                            tampilPencarian = !tampilPencarian
                            if (!tampilPencarian) {
                                pencarian = ""
                            }
                        }
                    ) {
                        Icon(
                            imageVector = if (tampilPencarian)
                                Icons.Default.Close
                            else
                                Icons.Default.Search,
                            contentDescription = "Cari Catatan"
                        )
                    }

                    FilledIconButton(
                        onClick = onTambahCatatan,
                        modifier = Modifier.size(42.dp),
                        shape = RoundedCornerShape(50),
                        colors = IconButtonDefaults.filledIconButtonColors(
                            containerColor = colors.primary,
                            contentColor = colors.onPrimary
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Tambah Catatan"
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
                .padding(horizontal = 16.dp)
        ) {

            // KOLOM PENCARIAN
            if (tampilPencarian) {
                OutlinedTextField(
                    value = pencarian,
                    onValueChange = { pencarian = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text("Cari catatan...")
                    },
                    leadingIcon = {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))
            }

            // DAFTAR CATATAN
            if (daftarFilter.isEmpty()) {

                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (pencarian.isNotBlank())
                            "Catatan tidak ditemukan"
                        else
                            "Belum ada catatan.\nTekan + untuk membuat catatan baru.",
                        color = colors.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

            } else {

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(
                        top = 8.dp,
                        bottom = 90.dp
                    )
                ) {

                    items(
                        items = daftarFilter,
                        key = { it.id }
                    ) { catatan ->

                        CatatanItem(
                            catatan = catatan,
                            onClick = {
                                onDetailCatatan(catatan.id)
                            },
                            onEdit = {
                                onEditCatatan(catatan.id)
                            },
                            onDelete = {
                                catatanTerpilih = catatan
                                tampilDialogHapus = true
                            }
                        )
                    }
                }
            }
        }
    }

    // DIALOG HAPUS
    if (tampilDialogHapus && catatanTerpilih != null) {

        AlertDialog(
            onDismissRequest = {
                tampilDialogHapus = false
                catatanTerpilih = null
            },
            title = {
                Text("Hapus Catatan?")
            },
            text = {
                Text("Apakah kamu yakin ingin menghapus catatan ini?")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        catatanTerpilih?.let {
                            viewModel.deleteCatatan(it)
                        }

                        tampilDialogHapus = false
                        catatanTerpilih = null
                    }
                ) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tampilDialogHapus = false
                        catatanTerpilih = null
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}