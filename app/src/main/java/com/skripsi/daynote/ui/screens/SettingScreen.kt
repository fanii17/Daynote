package com.skripsi.daynote.ui.screens

import android.content.Context
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.skripsi.daynote.ui.theme.ThemeMode

private val Purple = Color(0xFF6C63B5)
private val LightPurple = Color(0xFFE8E5FA)
private val Background = Color(0xFFFAF9FD)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    currentThemeMode: ThemeMode,
    onThemeModeSelected: (ThemeMode) -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    val prefs = remember {
        context.getSharedPreferences("daynote_prefs", Context.MODE_PRIVATE)
    }

    var reminderEnabled by remember {
        mutableStateOf(prefs.getBoolean("daily_reminder", true))
    }

    var showBackupDialog by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Pengaturan",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            Icons.Filled.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 18.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            // TAMPILAN
            SettingsHeader("Tampilan")

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                        RoundedCornerShape(14.dp)
                    )
                    .padding(5.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    ThemeButton(
                        title = "Terang",
                        selected = currentThemeMode == ThemeMode.LIGHT,
                        modifier = Modifier.weight(1f)
                    ) {
                        onThemeModeSelected(ThemeMode.LIGHT)
                    }

                    ThemeButton(
                        title = "Gelap",
                        selected = currentThemeMode == ThemeMode.DARK,
                        modifier = Modifier.weight(1f)
                    ) {
                        onThemeModeSelected(ThemeMode.DARK)
                    }

                    ThemeButton(
                        title = "Sistem",
                        selected = currentThemeMode == ThemeMode.SYSTEM,
                        modifier = Modifier.weight(1f)
                    ) {
                        onThemeModeSelected(ThemeMode.SYSTEM)
                    }
                }
            }

            // NOTIFIKASI
            SettingsHeader("Notifikasi")

            SettingsCard {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            reminderEnabled = !reminderEnabled
                            prefs.edit()
                                .putBoolean("daily_reminder", reminderEnabled)
                                .apply()
                        }
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Outlined.Notifications,
                        contentDescription = null,
                        tint = Purple
                    )

                    Spacer(Modifier.width(14.dp))

                    Text(
                        "Notifikasi",
                        modifier = Modifier.weight(1f),
                        fontSize = 14.sp
                    )

                    Switch(
                        checked = reminderEnabled,
                        onCheckedChange = {
                            reminderEnabled = it
                            prefs.edit()
                                .putBoolean("daily_reminder", it)
                                .apply()
                        },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = Purple
                        )
                    )
                }
            }

            // BAHASA
            SettingsHeader("Preferensi")

            SettingsCard {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "🌐",
                        fontSize = 20.sp
                    )

                    Spacer(Modifier.width(14.dp))

                    Text(
                        "Bahasa",
                        modifier = Modifier.weight(1f),
                        fontSize = 14.sp
                    )

                    Text(
                        "Indonesia  ›",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 13.sp
                    )
                }
            }

            // DATA
            SettingsHeader("Data")

            SettingsCard {
                SettingsMenuItem(
                    icon = "☁",
                    title = "Backup Data",
                    onClick = { showBackupDialog = true }
                )

                HorizontalDivider(
                    color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                )

                SettingsMenuItem(
                    icon = "▤",
                    title = "Hapus Data",
                    onClick = { showDeleteDialog = true },
                    danger = true
                )
            }

            // TENTANG
            SettingsHeader("Tentang")

            SettingsCard {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Outlined.Info,
                        contentDescription = null,
                        tint = Purple
                    )

                    Spacer(Modifier.width(14.dp))

                    Column {
                        Text(
                            "Daynote",
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            "Versi 1.0.0",
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            Spacer(Modifier.height(12.dp))
        }
    }

    // DIALOG BACKUP
    if (showBackupDialog) {
        AlertDialog(
            onDismissRequest = { showBackupDialog = false },
            title = { Text("Backup Data") },
            text = {
                Text("Fitur backup data belum tersedia.")
            },
            confirmButton = {
                TextButton(onClick = { showBackupDialog = false }) {
                    Text("Mengerti")
                }
            }
        )
    }

    // DIALOG HAPUS DATA
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Hapus Data?") },
            text = {
                Text("Fitur penghapusan data belum diaktifkan.")
            },
            confirmButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Mengerti")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
private fun SettingsHeader(title: String) {
    Text(
        text = title,
        fontSize = 14.sp,
        fontWeight = FontWeight.SemiBold,
        color = Purple
    )
}

@Composable
private fun SettingsCard(
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f),
                RoundedCornerShape(14.dp)
            ),
        content = content
    )
}

@Composable
private fun ThemeButton(
    title: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .background(
                if (selected) Purple else Color.Transparent,
                RoundedCornerShape(10.dp)
            )
            .clickable(onClick = onClick)
            .padding(vertical = 11.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            color = if (selected) Color.White
            else MaterialTheme.colorScheme.onSurface,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun SettingsMenuItem(
    icon: String,
    title: String,
    onClick: () -> Unit,
    danger: Boolean = false
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = icon,
            fontSize = 19.sp,
            color = if (danger) MaterialTheme.colorScheme.error else Purple
        )

        Spacer(Modifier.width(14.dp))

        Text(
            text = title,
            modifier = Modifier.weight(1f),
            fontSize = 14.sp,
            color = if (danger) MaterialTheme.colorScheme.error
            else MaterialTheme.colorScheme.onSurface
        )

        Text(
            "›",
            fontSize = 20.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}