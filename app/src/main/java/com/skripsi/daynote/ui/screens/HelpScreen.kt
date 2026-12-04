package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.vector.ImageVector

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpScreen(
    onNavigateBack: () -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Scaffold(
        containerColor = colors.background,
        topBar = {
            TopAppBar(
                title = {
                    Text("Bantuan")
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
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
                .padding(20.dp)
        ) {

            Text(
                text = "Panduan Penggunaan Daynote",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = colors.onBackground
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Berikut panduan singkat untuk menggunakan fitur-fitur yang tersedia di Daynote.",
                color = colors.onSurfaceVariant,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            ItemBantuan(
                icon = Icons.Outlined.Info,
                judul = "Dashboard",
                deskripsi = "Halaman utama untuk melihat ringkasan kegiatan, tugas, dan catatan."
            )

            ItemBantuan(
                icon = Icons.Outlined.DateRange,
                judul = "Kegiatan",
                deskripsi = "Tambahkan kegiatan, ubah informasi kegiatan, hapus kegiatan, dan perbarui statusnya."
            )

            ItemBantuan(
                icon = Icons.Outlined.CheckCircle,
                judul = "Tugas",
                deskripsi = "Gunakan halaman ini untuk mencatat tugas, mengubah detail tugas, menghapus tugas, dan memperbarui status penyelesaiannya."
            )

            ItemBantuan(
                icon = Icons.Outlined.Edit,
                judul = "Catatan",
                deskripsi = "Simpan catatan penting, ide, atau informasi perkuliahan. Catatan dapat ditambahkan, diedit, dan dihapus."
            )

            ItemBantuan(
                icon = Icons.Outlined.Person,
                judul = "Profil",
                deskripsi = "Kelola informasi profil dan foto pengguna serta lihat ringkasan aktivitas."
            )

            ItemBantuan(
                icon = Icons.Outlined.Settings,
                judul = "Pengaturan",
                deskripsi = "Atur tampilan aplikasi menggunakan pilihan tema terang, gelap, atau mengikuti pengaturan perangkat."
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = colors.primaryContainer
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Text(
                        text = "Tips Penggunaan",
                        fontWeight = FontWeight.Bold,
                        color = colors.onPrimaryContainer
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Gunakan Daynote secara rutin untuk membantu mengatur kegiatan, menyelesaikan tugas, dan menyimpan catatan penting.",
                        color = colors.onPrimaryContainer,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun ItemBantuan(
    icon: ImageVector,
    judul: String,
    deskripsi: String
) {
    val colors = MaterialTheme.colorScheme

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surface
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = colors.primary,
                modifier = Modifier.size(26.dp)
            )

            Spacer(modifier = Modifier.width(14.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = judul,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.onSurface
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = deskripsi,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant
                )
            }
        }
    }
}