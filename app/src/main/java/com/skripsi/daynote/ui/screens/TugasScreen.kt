package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.data.entity.Tugas
import com.skripsi.daynote.ui.components.TugasItem
import com.skripsi.daynote.ui.components.TugasSearchBar
import com.skripsi.daynote.viewModel.TugasViewModel

private val Purple = Color(0xFF4F5CCB)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TugasScreen(
    viewModel: TugasViewModel,
    onTambahTugasClick: () -> Unit,
    onEditTugasClick: (Tugas) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    val allTugasList by viewModel.allTugas.collectAsState(
        initial = emptyList()
    )
    val filteredList by viewModel.filteredTugas.collectAsState(
        initial = emptyList()
    )
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedTab by viewModel.selectedTab.collectAsState()

    var showSearchField by remember { mutableStateOf(false) }
    var tugasToDelete by remember { mutableStateOf<Tugas?>(null) }

    val countSemua = allTugasList.size
    val countBelumSelesai = allTugasList.count {
        it.status != "Selesai"
    }
    val countSelesai = allTugasList.count {
        it.status == "Selesai"
    }

    if (tugasToDelete != null) {
        AlertDialog(
            onDismissRequest = {
                tugasToDelete = null
            },
            title = {
                Text("Hapus Tugas?")
            },
            text = {
                Text("Tugas \"${tugasToDelete?.namaTugas}\" akan dihapus permanen.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        tugasToDelete?.let {
                            viewModel.deleteTugas(it)
                        }
                        tugasToDelete = null
                    }
                ) {
                    Text("Hapus", color = colors.error)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        tugasToDelete = null
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = colors.background,

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Tugas",
                        fontWeight = FontWeight.Bold,
                        color = colors.onBackground
                    )
                },
                actions = {
                    IconButton(
                        onClick = {
                            showSearchField = !showSearchField
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = "Cari Tugas",
                            tint = Purple
                        )
                    }

                    IconButton(
                        onClick = onTambahTugasClick,
                        modifier = Modifier
                            .padding(end = 8.dp)
                            .size(36.dp)
                            .background(
                                color = Purple,
                                shape = CircleShape
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Tambah Tugas",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colors.background
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(colors.background)
                .padding(horizontal = 16.dp)
        ) {

            // SEARCH
            if (showSearchField || searchQuery.isNotEmpty()) {
                TugasSearchBar(
                    query = searchQuery,
                    onQueryChange = {
                        viewModel.setSearchQuery(it)
                    },
                    modifier = Modifier.padding(bottom = 12.dp)
                )
            }

            // TAB FILTER
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .background(
                        color = colors.surfaceVariant,
                        shape = RoundedCornerShape(30.dp)
                    )
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                val tabs = listOf(
                    Triple("Semua", countSemua, "Semua"),
                    Triple("Belum Selesai", countBelumSelesai, "Belum Selesai"),
                    Triple("Selesai", countSelesai, "Selesai")
                )

                tabs.forEach { (label, count, value) ->
                    val selected = selectedTab == value

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .background(
                                color = if (selected) Purple
                                else Color.Transparent,
                                shape = RoundedCornerShape(24.dp)
                            )
                    ) {
                        TextButton(
                            onClick = {
                                viewModel.setSelectedTab(value)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            contentPadding = PaddingValues(
                                horizontal = 2.dp,
                                vertical = 6.dp
                            )
                        ) {
                            Text(
                                text = "$label ($count)",
                                color = if (selected) Color.White
                                else colors.onSurface,
                                fontWeight = if (selected) {
                                    FontWeight.Bold
                                } else {
                                    FontWeight.Normal
                                },
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                    }
                }
            }

            // DAFTAR TUGAS
            if (filteredList.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            modifier = Modifier.size(60.dp),
                            tint = Purple.copy(alpha = 0.5f)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = when {
                                searchQuery.isNotEmpty() ->
                                    "Tugas tidak ditemukan"
                                selectedTab == "Belum Selesai" ->
                                    "Tidak ada tugas belum selesai"
                                selectedTab == "Selesai" ->
                                    "Belum ada tugas selesai"
                                else ->
                                    "Belum ada tugas"
                            },
                            color = colors.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentPadding = PaddingValues(bottom = 90.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        items = filteredList,
                        key = { it.id }
                    ) { tugas ->
                        TugasItem(
                            tugas = tugas,
                            onStatusToggle = {
                                viewModel.toggleStatus(it)
                            },
                            onEdit = {
                                onEditTugasClick(it)
                            },
                            onDelete = {
                                tugasToDelete = it
                            }
                        )
                    }
                }
            }
        }
    }
}