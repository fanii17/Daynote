package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.data.entity.Kegiatan
import com.skripsi.daynote.data.entity.Tugas
import com.skripsi.daynote.data.entity.Catatan
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun HomeScreen(
    daftarKegiatan: List<Kegiatan>,
    daftarTugas: List<Tugas>,
    daftarCatatan: List<Catatan>,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    val tugasSelesai = daftarTugas.count {
        it.status == "Selesai"
    }

    val kegiatanAktif = daftarKegiatan.count {
        it.status != "Selesai"
    }

    val tugasPrioritas = daftarTugas.count {
        it.status != "Selesai" &&
                it.deadline == LocalDate.now().toString()
    }

    val tanggalHariIni = LocalDate.now().format(
        DateTimeFormatter.ofPattern(
            "EEEE, dd MMMM yyyy",
            Locale("id", "ID")
        )
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(colors.background)
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(
            top = 24.dp,
            bottom = 24.dp
        )
    ) {

        // HEADER
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Hallo 👋",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = colors.onBackground
                    )

                    Text(
                        text = "Semangat hari ini!",
                        color = colors.onSurfaceVariant,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = colors.primary.copy(alpha = 0.10f)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Notifications,
                        contentDescription = "Notifikasi",
                        tint = colors.primary,
                        modifier = Modifier
                            .padding(10.dp)
                            .size(26.dp)
                    )
                }
            }
        }

        // TANGGAL
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = colors.primaryContainer
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Hari Ini",
                            color = colors.onPrimaryContainer,
                            fontWeight = FontWeight.Bold
                        )

                        Text(
                            text = tanggalHariIni.replaceFirstChar {
                                it.uppercase()
                            },
                            color = colors.onPrimaryContainer
                        )
                    }

                    Icon(
                        imageVector = Icons.Outlined.DateRange,
                        contentDescription = "Tanggal",
                        tint = colors.primary,
                        modifier = Modifier.size(34.dp)
                    )
                }
            }
        }

        // STATISTIK
        item {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatistikCard(
                        icon = Icons.Outlined.CheckCircle,
                        jumlah = tugasSelesai.toString(),
                        judul = "Tugas Selesai",
                        modifier = Modifier.weight(1f)
                    )

                    StatistikCard(
                        icon = Icons.Outlined.DateRange,
                        jumlah = kegiatanAktif.toString(),
                        judul = "Kegiatan",
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatistikCard(
                        icon = Icons.Outlined.Edit,
                        jumlah = daftarCatatan.size.toString(),
                        judul = "Catatan",
                        modifier = Modifier.weight(1f)
                    )

                    StatistikCard(
                        icon = Icons.Outlined.Star,
                        jumlah = tugasPrioritas.toString(),
                        judul = "Prioritas Hari Ini",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // AKTIVITAS TERBARU
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Aktivitas Terbaru",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = colors.onBackground
                )

                Text(
                    text = "Hari ini",
                    color = colors.primary,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }

        // DAFTAR KEGIATAN DAN TUGAS
        if (daftarKegiatan.isEmpty() && daftarTugas.isEmpty()) {
            item {
                Text(
                    text = "Belum ada aktivitas.",
                    color = colors.onSurfaceVariant
                )
            }
        } else {
            items(
                count = minOf(daftarKegiatan.size, 3)
            ) { index ->
                val kegiatan = daftarKegiatan[index]

                AktivitasItem(
                    icon = Icons.Outlined.DateRange,
                    judul = kegiatan.namaKegiatan,
                    keterangan = kegiatan.tanggal,
                    status = kegiatan.status
                )
            }

            items(
                count = minOf(daftarTugas.size, 3)
            ) { index ->
                val tugas = daftarTugas[index]

                AktivitasItem(
                    icon = Icons.Outlined.CheckCircle,
                    judul = tugas.namaTugas,
                    keterangan = tugas.mataKuliah,
                    status = tugas.status
                )
            }
        }
    }
}

// KARTU STATISTIK
@Composable
private fun StatistikCard(
    icon: ImageVector,
    jumlah: String,
    judul: String,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    Card(
        modifier = modifier.height(105.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = colors.primary.copy(alpha = 0.10f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = colors.primary,
                    modifier = Modifier
                        .padding(6.dp)
                        .size(22.dp)
                )
            }

            Text(
                text = jumlah,
                color = colors.onSurface,
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge
            )

            Text(
                text = judul,
                color = colors.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

// ITEM AKTIVITAS
@Composable
private fun AktivitasItem(
    icon: ImageVector,
    judul: String,
    keterangan: String,
    status: String
) {
    val colors = MaterialTheme.colorScheme

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = colors.primary.copy(alpha = 0.10f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = colors.primary,
                    modifier = Modifier
                        .padding(9.dp)
                        .size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = judul,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSurface
                )

                Text(
                    text = keterangan,
                    color = colors.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Text(
                text = status,
                color = colors.primary,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}