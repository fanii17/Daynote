package com.skripsi.daynote.ui.screens

import android.os.Build
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.ui.components.SettingOptionItem
import com.skripsi.daynote.ui.components.SettingSwitchItem
import com.skripsi.daynote.ui.components.ThemeSelectorRow
import com.skripsi.daynote.ui.theme.AppSettingsState
import com.skripsi.daynote.ui.theme.DaynoteTheme
import com.skripsi.daynote.ui.theme.ThemeMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingScreen(
    settingsState: AppSettingsState,
    totalTugas: Int,
    tugasSelesaiCount: Int,
    totalKegiatan: Int,
    totalCatatan: Int,
    onSelectThemeMode: (ThemeMode) -> Unit,
    onToggleDynamicColor: (Boolean) -> Unit,
    onToggleCompactMode: (Boolean) -> Unit,
    onToggleDailyReminder: (Boolean) -> Unit,
    onToggleDeadlineReminder: (Boolean) -> Unit,
    onToggleKegiatanReminder: (Boolean) -> Unit,
    onClearCompletedTugas: () -> Unit,
    onResetSettings: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showClearTugasDialog by remember { mutableStateOf(false) }
    var showResetDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    var showAppInfoDialog by remember { mutableStateOf(false) }

    if (showClearTugasDialog) {
        AlertDialog(
            onDismissRequest = { showClearTugasDialog = false },
            title = { Text("Hapus Tugas Selesai?") },
            text = {
                Text("Sebanyak $tugasSelesaiCount tugas yang sudah selesai akan dihapus permanen dari database lokal.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showClearTugasDialog = false
                        onClearCompletedTugas()
                    }
                ) {
                    Text("Hapus", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearTugasDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset Pengaturan?") },
            text = {
                Text("Tema, tampilan, dan semua preferensi notifikasi akan dikembalikan ke setelan default.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showResetDialog = false
                        onResetSettings()
                    }
                ) {
                    Text("Reset", color = MaterialTheme.colorScheme.error)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }

    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            title = { Text("Privasi & Keamanan Data") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Semua data Daynote (daftar tugas, jadwal kegiatan, catatan ide, dan informasi profil) disimpan 100% secara lokal di perangkat menggunakan Room Database dan SharedPreferences.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "Tidak ada pengumpulan data pribadi atau pelacakan pihak ketiga.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showPrivacyDialog = false }) {
                    Text("Mengerti")
                }
            }
        )
    }

    if (showAppInfoDialog) {
        AlertDialog(
            onDismissRequest = { showAppInfoDialog = false },
            title = { Text("Informasi Aplikasi") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "Daynote v1.0.0",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Package: com.skripsi.daynote",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Aplikasi pengelolaan kegiatan, tugas, dan catatan ide harian berbasis Jetpack Compose & Material 3.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showAppInfoDialog = false }) {
                    Text("Tutup")
                }
            }
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Pengaturan",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            SettingSectionHeader(title = "Tema Aplikasi")
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Pilih Mode Tampilan",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    ThemeSelectorRow(
                        selectedMode = settingsState.themeMode,
                        onSelectMode = onSelectThemeMode
                    )
                }
            }

            SettingSectionHeader(title = "Tampilan")
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    val supportsDynamic = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
                    SettingSwitchItem(
                        icon = Icons.Outlined.Settings,
                        title = "Warna Dinamis (Material You)",
                        subtitle = if (supportsDynamic) {
                            "Sesuaikan palet warna dengan wallpaper sistem"
                        } else {
                            "Tersedia mulai Android 12 ke atas"
                        },
                        checked = settingsState.dynamicColor && supportsDynamic,
                        enabled = supportsDynamic,
                        onCheckedChange = onToggleDynamicColor
                    )
                    SettingDivider()
                    SettingSwitchItem(
                        icon = Icons.Outlined.Settings,
                        title = "Tampilan Ringkas",
                        subtitle = "Jarak kartu lebih rapat di halaman Beranda",
                        checked = settingsState.compactMode,
                        iconTint = MaterialTheme.colorScheme.secondary,
                        iconBackground = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                        onCheckedChange = onToggleCompactMode
                    )
                }
            }

            SettingSectionHeader(title = "Notifikasi")
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    SettingSwitchItem(
                        icon = Icons.Outlined.Notifications,
                        title = "Pengingat Harian",
                        subtitle = "Ringkasan aktivitas & tugas setiap hari",
                        checked = settingsState.dailyReminder,
                        onCheckedChange = onToggleDailyReminder
                    )
                    SettingDivider()
                    SettingSwitchItem(
                        icon = Icons.Outlined.DateRange,
                        title = "Pengingat Deadline Tugas",
                        subtitle = "Peringatan saat batas waktu tugas mendekat",
                        checked = settingsState.deadlineReminder,
                        iconTint = MaterialTheme.colorScheme.tertiary,
                        iconBackground = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                        onCheckedChange = onToggleDeadlineReminder
                    )
                    SettingDivider()
                    SettingSwitchItem(
                        icon = Icons.Outlined.Notifications,
                        title = "Pengingat Jadwal Kegiatan",
                        subtitle = "Notifikasi sebelum kegiatan dimulai",
                        checked = settingsState.kegiatanReminder,
                        iconTint = MaterialTheme.colorScheme.secondary,
                        iconBackground = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                        onCheckedChange = onToggleKegiatanReminder
                    )
                }
            }

            SettingSectionHeader(title = "Penyimpanan Data")
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    StorageBreakdownBlock(
                        totalTugas = totalTugas,
                        totalKegiatan = totalKegiatan,
                        totalCatatan = totalCatatan
                    )
                    SettingDivider()
                    SettingOptionItem(
                        icon = Icons.Outlined.Delete,
                        title = "Hapus Tugas Selesai",
                        subtitle = if (tugasSelesaiCount > 0) {
                            "Bersihkan $tugasSelesaiCount tugas yang sudah selesai"
                        } else {
                            "Tidak ada tugas selesai untuk dibersihkan"
                        },
                        enabled = tugasSelesaiCount > 0,
                        iconTint = if (tugasSelesaiCount > 0) {
                            MaterialTheme.colorScheme.error
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        iconBackground = if (tugasSelesaiCount > 0) {
                            MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f)
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        },
                        titleColor = if (tugasSelesaiCount > 0) {
                            MaterialTheme.colorScheme.error
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        },
                        onClick = { showClearTugasDialog = true }
                    )
                    SettingDivider()
                    SettingOptionItem(
                        icon = Icons.Outlined.Refresh,
                        title = "Reset Pengaturan",
                        subtitle = "Kembalikan tema, tampilan, dan notifikasi ke default",
                        onClick = { showResetDialog = true }
                    )
                }
            }

            SettingSectionHeader(title = "Privasi & Informasi Aplikasi")
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    SettingOptionItem(
                        icon = Icons.Outlined.Lock,
                        title = "Privasi Data",
                        subtitle = "Kebijakan penyimpanan data lokal Daynote",
                        iconTint = MaterialTheme.colorScheme.secondary,
                        iconBackground = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                        onClick = { showPrivacyDialog = true }
                    )
                    SettingDivider()
                    SettingOptionItem(
                        icon = Icons.Outlined.Info,
                        title = "Informasi Aplikasi",
                        subtitle = "Daynote v1.0.0 • com.skripsi.daynote",
                        onClick = { showAppInfoDialog = true }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun StorageBreakdownBlock(
    totalTugas: Int,
    totalKegiatan: Int,
    totalCatatan: Int
) {
    val totalAll = (totalTugas + totalKegiatan + totalCatatan).coerceAtLeast(1)
    val tugasWeight = (totalTugas.toFloat() / totalAll).coerceAtLeast(0.08f)
    val kegiatanWeight = (totalKegiatan.toFloat() / totalAll).coerceAtLeast(0.08f)
    val catatanWeight = (totalCatatan.toFloat() / totalAll).coerceAtLeast(0.08f)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Database Lokal (Room)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Surface(
                shape = RoundedCornerShape(50),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
            ) {
                Text(
                    text = "${totalTugas + totalKegiatan + totalCatatan} Item",
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(50)),
            horizontalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Box(
                modifier = Modifier
                    .weight(tugasWeight)
                    .height(10.dp)
                    .background(MaterialTheme.colorScheme.primary)
            )
            Box(
                modifier = Modifier
                    .weight(kegiatanWeight)
                    .height(10.dp)
                    .background(MaterialTheme.colorScheme.secondary)
            )
            Box(
                modifier = Modifier
                    .weight(catatanWeight)
                    .height(10.dp)
                    .background(MaterialTheme.colorScheme.tertiary)
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StorageLegendItem(
                label = "Tugas ($totalTugas)",
                color = MaterialTheme.colorScheme.primary
            )
            StorageLegendItem(
                label = "Kegiatan ($totalKegiatan)",
                color = MaterialTheme.colorScheme.secondary
            )
            StorageLegendItem(
                label = "Catatan ($totalCatatan)",
                color = MaterialTheme.colorScheme.tertiary
            )
        }
    }
}

@Composable
private fun StorageLegendItem(
    label: String,
    color: androidx.compose.ui.graphics.Color
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(color)
                .padding(4.dp)
        )
        Spacer(modifier = Modifier.padding(horizontal = 3.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun SettingSectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(horizontal = 4.dp)
    )
}

@Composable
private fun SettingDivider() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .height(1.dp)
            .background(MaterialTheme.colorScheme.outlineVariant)
    )
}

@Preview(showBackground = true)
@Composable
private fun SettingScreenLightPreview() {
    DaynoteTheme(themeMode = ThemeMode.LIGHT) {
        SettingScreen(
            settingsState = AppSettingsState(),
            totalTugas = 6,
            tugasSelesaiCount = 2,
            totalKegiatan = 3,
            totalCatatan = 4,
            onSelectThemeMode = {},
            onToggleDynamicColor = {},
            onToggleCompactMode = {},
            onToggleDailyReminder = {},
            onToggleDeadlineReminder = {},
            onToggleKegiatanReminder = {},
            onClearCompletedTugas = {},
            onResetSettings = {},
            onNavigateBack = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun SettingScreenDarkPreview() {
    DaynoteTheme(themeMode = ThemeMode.DARK) {
        SettingScreen(
            settingsState = AppSettingsState(themeMode = ThemeMode.DARK),
            totalTugas = 6,
            tugasSelesaiCount = 2,
            totalKegiatan = 3,
            totalCatatan = 4,
            onSelectThemeMode = {},
            onToggleDynamicColor = {},
            onToggleCompactMode = {},
            onToggleDailyReminder = {},
            onToggleDeadlineReminder = {},
            onToggleKegiatanReminder = {},
            onClearCompletedTugas = {},
            onResetSettings = {},
            onNavigateBack = {}
        )
    }
}