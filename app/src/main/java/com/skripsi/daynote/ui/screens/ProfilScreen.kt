package com.skripsi.daynote.ui.screens

import android.graphics.BitmapFactory
import android.net.Uri
import android.content.Intent

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.filled.Edit

import androidx.compose.material3.*
import androidx.compose.runtime.*

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.skripsi.daynote.data.entity.Kegiatan
import com.skripsi.daynote.data.entity.Tugas
import com.skripsi.daynote.data.entity.Catatan

private val DaynotePurple = Color(0xFF4F5CCB)

@Composable
fun ProfilScreen(
    daftarKegiatan: List<Kegiatan>,
    daftarTugas: List<Tugas>,
    daftarCatatan: List<Catatan>,
    onNavigateToSettings: () -> Unit,
    onNavigateToAbout: () -> Unit,
    onNavigateToHelp: () -> Unit
) {
    val colors = MaterialTheme.colorScheme
    val context = LocalContext.current

    // PENYIMPANAN PROFIL
    val preferences = remember {
        context.getSharedPreferences("daynote_profile", 0)
    }

    // NAMA PROFIL
    var namaProfil by remember {
        mutableStateOf(
            preferences.getString("nama_profil", "Fathin") ?: "Fathin"
        )
    }

    var showEditDialog by remember {
        mutableStateOf(false)
    }

    var namaSementara by remember {
        mutableStateOf(namaProfil)
    }

    // FOTO PROFIL
    var fotoProfilUri by remember {
        mutableStateOf(
            preferences.getString("foto_profil_uri", null)
        )
    }

    // MEMILIH FOTO DARI GALERI
    val pilihFotoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->

        uri?.let {
            try {
                context.contentResolver.takePersistableUriPermission(
                    it,
                    Intent.FLAG_GRANT_READ_URI_PERMISSION
                )
            } catch (_: Exception) {
            }

            fotoProfilUri = it.toString()

            preferences.edit()
                .putString("foto_profil_uri", fotoProfilUri)
                .apply()
        }
    }

    // MEMUAT FOTO
    val fotoBitmap = remember(fotoProfilUri) {
        try {
            fotoProfilUri?.let { uri ->
                context.contentResolver
                    .openInputStream(Uri.parse(uri))
                    ?.use { input ->
                        BitmapFactory.decodeStream(input)?.asImageBitmap()
                    }
            }
        } catch (_: Exception) {
            null
        }
    }

    // DIALOG EDIT NAMA
    if (showEditDialog) {
        AlertDialog(
            onDismissRequest = {
                showEditDialog = false
            },
            title = {
                Text("Edit Nama Profil")
            },
            text = {
                OutlinedTextField(
                    value = namaSementara,
                    onValueChange = {
                        namaSementara = it
                    },
                    label = {
                        Text("Nama")
                    },
                    singleLine = true
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (namaSementara.isNotBlank()) {
                            namaProfil = namaSementara.trim()

                            preferences.edit()
                                .putString("nama_profil", namaProfil)
                                .apply()
                        }

                        showEditDialog = false
                    }
                ) {
                    Text("Simpan")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        namaSementara = namaProfil
                        showEditDialog = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }

    // HALAMAN PROFIL
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {

        // JUDUL
        Text(
            text = "Profil",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = colors.onBackground
        )

        Spacer(modifier = Modifier.height(24.dp))

        // KARTU PROFIL
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = colors.surface
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // FOTO PROFIL
                Box(
                    modifier = Modifier
                        .size(110.dp)
                        .clip(CircleShape)
                        .background(
                            DaynotePurple.copy(alpha = 0.12f)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (fotoBitmap != null) {
                        Image(
                            bitmap = fotoBitmap,
                            contentDescription = "Foto Profil",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Outlined.Person,
                            contentDescription = "Foto Profil",
                            tint = DaynotePurple,
                            modifier = Modifier.size(55.dp)
                        )
                    }
                }

                // TOMBOL GANTI FOTO
                Spacer(modifier = Modifier.height(8.dp))

                TextButton(
                    onClick = {
                        pilihFotoLauncher.launch(arrayOf("image/*"))
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )

                    Spacer(modifier = Modifier.width(6.dp))

                    Text("Ganti Foto Profil")
                }

                // NAMA PROFIL
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = namaProfil,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = colors.onSurface
                    )

                    IconButton(
                        onClick = {
                            namaSementara = namaProfil
                            showEditDialog = true
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit Nama",
                            tint = DaynotePurple
                        )
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Mahasiswa · Universitas Teuku Umar",
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // STATISTIK AKTIVITAS
        Text(
            text = "Statistik Aktivitas",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = colors.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StatistikProfil(
                jumlah = daftarKegiatan.size,
                label = "Kegiatan",
                icon = Icons.Outlined.DateRange,
                modifier = Modifier.weight(1f)
            )

            StatistikProfil(
                jumlah = daftarTugas.size,
                label = "Tugas",
                icon = Icons.Outlined.CheckCircle,
                modifier = Modifier.weight(1f)
            )

            StatistikProfil(
                jumlah = daftarCatatan.size,
                label = "Catatan",
                icon = Icons.Outlined.Edit,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        // MENU APLIKASI
        Text(
            text = "Akun dan Aplikasi",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = colors.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = colors.surface
            )
        ) {
            Column {

                // PENGATURAN
                ProfilMenuItem(
                    icon = Icons.Outlined.Settings,
                    title = "Pengaturan",
                    subtitle = "Tema dan preferensi aplikasi",
                    onClick = onNavigateToSettings
                )

                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = colors.outlineVariant
                )

                // TENTANG DAYNOTE
                ProfilMenuItem(
                    icon = Icons.Outlined.Info,
                    title = "Tentang Daynote",
                    subtitle = "Informasi aplikasi Daynote",
                    onClick = onNavigateToAbout
                )
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 16.dp),
                    color = colors.outlineVariant
                )

                // BANTUAN
                ProfilMenuItem(
                    icon = Icons.Outlined.Info,
                    title = "Bantuan",
                    subtitle = "Panduan penggunaan aplikasi",
                    onClick = onNavigateToHelp
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // VERSI APLIKASI
        Text(
            text = "Daynote v1.0",
            modifier = Modifier.fillMaxWidth(),
            style = MaterialTheme.typography.bodySmall,
            color = colors.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
}

// KOMPONEN STATISTIK
@Composable
private fun StatistikProfil(
    jumlah: Int,
    label: String,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surface
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 18.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = DaynotePurple,
                modifier = Modifier.size(26.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = jumlah.toString(),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = colors.onSurface
            )

            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = colors.onSurfaceVariant
            )
        }
    }
}

// KOMPONEN MENU PROFIL
@Composable
private fun ProfilMenuItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.Transparent,
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.padding(
                horizontal = 16.dp,
                vertical = 15.dp
            ),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = DaynotePurple,
                modifier = Modifier.size(26.dp)
            )

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSurface
                )

                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant
                )
            }
        }
    }
}