package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
<<<<<<< HEAD
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
=======
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
<<<<<<< HEAD
import com.skripsi.daynote.data.entity.Catatan
import com.skripsi.daynote.data.entity.Kegiatan
import com.skripsi.daynote.data.entity.Tugas
import com.skripsi.daynote.ui.components.ProfileAvatar
import com.skripsi.daynote.viewModel.HomeUiState
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale
=======
import com.skripsi.daynote.data.entity.Kegiatan
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a

private val Cream = Color(0xFFFAF8F2)
private val Sage = Color(0xFF82977A)
private val DarkGreen = Color(0xFF405442)
private val Muted = Color(0xFF899087)
private val SoftBorder = Color(0xFFECEDE6)

@Composable
fun HomeScreen(
<<<<<<< HEAD
    uiState: HomeUiState,
    userName: String,
    isSignedIn: Boolean,
    avatarColorIndex: Int,
    avatarUri: String,
    compactMode: Boolean,
    onTambahTugasClick: () -> Unit,
    onToggleTugasStatus: (Tugas) -> Unit,
    onEditTugasClick: (Tugas) -> Unit,
    onNavigateToTugas: () -> Unit,
    onNavigateToKegiatan: () -> Unit,
    onNavigateToCatatan: () -> Unit,
    onNavigateToProfil: () -> Unit,
    modifier: Modifier = Modifier
) {
    val firstName = userName.trim().substringBefore(" ")
        .ifBlank { "Teman" }

    val greeting = when (LocalTime.now().hour) {
        in 4..10 -> "Selamat pagi,"
        in 11..14 -> "Selamat siang,"
        in 15..17 -> "Selamat sore,"
        else -> "Selamat malam,"
    }

    val todayText = LocalDate.now().format(
        DateTimeFormatter.ofPattern(
            "EEEE, d MMMM yyyy",
            Locale("id", "ID")
        )
    )

    LazyColumn(
=======
    daftarKegiatan: List<Kegiatan>,
    modifier: Modifier = Modifier
) {
    val total = daftarKegiatan.size

    val selesai = daftarKegiatan.count {
        it.status == "Selesai"
    }

    val aktif = daftarKegiatan.count {
        it.status != "Selesai"
    }

    Column(
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a
        modifier = modifier
            .fillMaxSize()
            .background(Cream),
        contentPadding = PaddingValues(
            horizontal = 20.dp,
            vertical = if (compactMode) 14.dp else 20.dp
        ),
        verticalArrangement = Arrangement.spacedBy(
            if (compactMode) 14.dp else 18.dp
        )
    ) {
<<<<<<< HEAD
        // HEADER
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(greeting, color = Muted)
=======

        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "🌿 Daynote",
                style = MaterialTheme.typography.titleLarge,
                color = SageGreen
            )
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a

                    Text(
                        text = if (isSignedIn) firstName else "Pengguna",
                        color = DarkGreen,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        todayText.replaceFirstChar { it.uppercase() },
                        color = Muted,
                        style = MaterialTheme.typography.labelMedium
                    )
                }

                Surface(
                    modifier = Modifier
                        .size(56.dp)
                        .clickable(onClick = onNavigateToProfil),
                    shape = CircleShape,
                    color = Color.White,
                    border = BorderStroke(1.dp, SoftBorder)
                ) {
                    ProfileAvatar(
                        photoUri = avatarUri,
                        name = userName,
                        size = 54.dp,
                        colorIndex = avatarColorIndex
                    )
                }
            }
        }

<<<<<<< HEAD
        // STATISTIK
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SummaryTile(
                    title = "Total Tugas",
                    value = uiState.totalTugas,
                    caption = "${uiState.tugasBelumSelesai} belum selesai",
                    icon = Icons.Default.CheckCircle,
                    modifier = Modifier.weight(1f)
                )

                SummaryTile(
                    title = "Tugas Selesai",
                    value = uiState.tugasSelesai,
                    caption = "Sudah diselesaikan",
                    icon = Icons.Default.Check,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                SummaryTile(
                    title = "Kegiatan",
                    value = uiState.totalKegiatan,
                    caption = "${uiState.kegiatanAktif} masih aktif",
                    icon = Icons.Default.DateRange,
                    modifier = Modifier.weight(1f)
                )

                SummaryTile(
                    title = "Catatan",
                    value = uiState.totalCatatan,
                    caption = "Catatan tersimpan",
                    icon = Icons.Default.Edit,
                    modifier = Modifier.weight(1f)
=======
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = SoftGreen
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Ringkasan Kegiatan",
                    style = MaterialTheme.typography.titleLarge,
                    color = DarkText
                )

                Text(
                    text = "Total Kegiatan: $total",
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = "Kegiatan Aktif: $aktif",
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = "Kegiatan Selesai: $selesai",
                    style = MaterialTheme.typography.bodyLarge
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a
                )
            }
        }

<<<<<<< HEAD
        // KARTU MOTIVASI DAN TAMBAH TUGAS
        item {
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(0xFFEAF0E5)
                ),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            "Mulai hari dengan teratur",
                            color = DarkGreen,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(4.dp))

                        Text(
                            "${uiState.tugasSelesai} dari ${uiState.totalTugas} tugas sudah selesai.",
                            color = Color(0xFF68786A),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Surface(
                        shape = CircleShape,
                        color = Color.White,
                        modifier = Modifier
                            .size(44.dp)
                            .clickable(onClick = onTambahTugasClick)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Default.Add,
                                contentDescription = "Tambah tugas",
                                tint = DarkGreen
                            )
                        }
                    }
                }
            }
        }

        // TUGAS TERDEKAT
        item {
            SectionHeader(
                title = "Tugas Terdekat",
                action = "Lihat semua",
                onClick = onNavigateToTugas
            )
        }

        if (uiState.upcomingTugas.isEmpty()) {
            item {
                EmptyCard(
                    "Belum ada tugas",
                    "Tambahkan tugas agar deadline pentingmu tidak terlewat."
                )
            }
        } else {
            items(
                items = uiState.upcomingTugas,
                key = { "task_${it.id}" }
            ) { task ->
                TaskHomeCard(
                    task = task,
                    onClick = { onEditTugasClick(task) },
                    onToggle = { onToggleTugasStatus(task) }
                )
            }
        }

        // KEGIATAN HARI INI
        item {
            SectionHeader(
                title = "Kegiatan Hari Ini",
                action = "Lihat semua",
                onClick = onNavigateToKegiatan
            )
        }

        if (uiState.kegiatanHariIni.isEmpty()) {
            item {
                EmptyCard(
                    "Belum ada kegiatan hari ini",
                    "Jadwal kegiatan untuk hari ini akan muncul di bagian ini."
                )
            }
        } else {
            items(
                items = uiState.kegiatanHariIni,
                key = { "activity_${it.id}" }
            ) { activity ->
                ActivityHomeCard(activity)
            }
        }

        // CATATAN TERBARU
        item {
            SectionHeader(
                title = "Catatan Terbaru",
                action = "Lihat semua",
                onClick = onNavigateToCatatan
            )
        }

        if (uiState.recentCatatan.isEmpty()) {
            item {
                EmptyCard(
                    "Belum ada catatan",
                    "Simpan ide atau hal pentingmu melalui menu Catatan."
                )
            }
        } else {
            items(
                items = uiState.recentCatatan,
                key = { "note_${it.id}" }
            ) { note ->
                NoteHomeCard(
                    note = note,
                    onClick = onNavigateToCatatan
                )
            }
        }

        item { Spacer(Modifier.height(8.dp)) }
    }
}

@Composable
private fun SummaryTile(
    title: String,
    value: Int,
    caption: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftBorder),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(11.dp))
                    .background(Color(0xFFEAF0E5)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    icon,
                    contentDescription = null,
                    tint = Sage,
                    modifier = Modifier.size(19.dp)
                )
            }

            Text(
                value.toString(),
                color = DarkGreen,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                title,
                color = DarkGreen,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )

            Text(
                caption,
                color = Muted,
                style = MaterialTheme.typography.labelSmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun SectionHeader(
    title: String,
    action: String,
    onClick: () -> Unit
) {
    Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            title,
            modifier = Modifier.weight(1f),
            color = DarkGreen,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        TextButton(
            onClick = onClick,
            contentPadding = PaddingValues(horizontal = 4.dp)
        ) {
            Text(
                action,
                color = Sage,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun EmptyCard(
    title: String,
    description: String
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftBorder),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(18.dp)
        ) {
            Text(
                title,
                color = DarkGreen,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(Modifier.height(4.dp))

            Text(
                description,
                color = Muted,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}

@Composable
private fun TaskHomeCard(
    task: Tugas,
    onClick: () -> Unit,
    onToggle: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftBorder),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    task.namaTugas,
                    color = DarkGreen,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(5.dp))

                Text(
                    "${task.mataKuliah.ifBlank { "Umum" }} • ${task.deadline.ifBlank { "Tanpa deadline" }}",
                    color = Muted,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(Modifier.width(10.dp))

            Surface(
                modifier = Modifier
                    .size(34.dp)
                    .clickable(onClick = onToggle),
                shape = CircleShape,
                color = Color(0xFFEAF0E5)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = "Ubah status tugas",
                        tint = DarkGreen,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ActivityHomeCard(activity: Kegiatan) {
    Card(
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftBorder),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFF3EEE4)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.DateRange,
                    contentDescription = null,
                    tint = Color(0xFF9A805D)
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    activity.namaKegiatan,
                    color = DarkGreen,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    "${activity.jamMulai} - ${activity.jamSelesai} • ${activity.kategori}",
                    color = Muted,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}

@Composable
private fun NoteHomeCard(
    note: Catatan,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(17.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, SoftBorder),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .padding(15.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFEAF0E5)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Edit,
                    contentDescription = null,
                    tint = Sage
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(Modifier.weight(1f)) {
                Text(
                    note.judul.ifBlank { "Catatan Tanpa Judul" },
                    color = DarkGreen,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    note.isi.ifBlank { "Belum ada isi catatan." },
                    color = Muted,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                if (note.tanggal.isNotBlank()) {
                    Spacer(Modifier.height(5.dp))
                    Text(
                        note.tanggal,
                        color = Sage,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        }
    }
=======
        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Tetap produktif dan selesaikan kegiatanmu!",
            style = MaterialTheme.typography.bodyMedium,
            color = DarkText
        )
    }
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a
}