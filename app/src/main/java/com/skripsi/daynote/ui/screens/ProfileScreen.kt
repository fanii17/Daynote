
package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.ui.components.ProfileAvatar
import com.skripsi.daynote.viewModel.UserProfile

private val Cream = Color(0xFFFAF8F2)
private val Sage = Color(0xFF82977A)
private val DarkGreen = Color(0xFF405442)
private val Muted = Color(0xFF899087)
private val SoftBorder = Color(0xFFECEDE6)

@Composable
fun ProfileScreen(
    userProfile: UserProfile,
    totalTugas: Int,
    tugasSelesai: Int,
    totalKegiatan: Int,
    totalCatatan: Int,
    onNavigateToEditProfile: () -> Unit,
    onSignOut: () -> Unit,
    onSignIn: (String, String) -> Unit,
    onNavigateToSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showLogoutDialog by remember { mutableStateOf(false) }
    var showAccountDialog by remember { mutableStateOf(false) }
    var showAboutDialog by remember { mutableStateOf(false) }
    var showHelpDialog by remember { mutableStateOf(false) }
    var showSignInDialog by remember { mutableStateOf(false) }

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text("Keluar dari Daynote?") },
            text = {
                Text(
                    "Kamu akan beralih ke mode tamu. " +
                            "Data tugas, kegiatan, dan catatan tetap tersimpan di perangkat."
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        onSignOut()
                    }
                ) {
                    Text(
                        "Keluar",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showLogoutDialog = false }
                ) {
                    Text("Batal")
                }
            }
        )
    }

    if (showAccountDialog) {
        InfoDialog(
            title = "Akun dan Keamanan",
            message = "Status: ${
                if (userProfile.isSignedIn) "Profil lokal aktif" else "Mode tamu"
            }.\n\n" +
                    "Informasi profil saat ini disimpan secara lokal di perangkat. " +
                    "Autentikasi online belum diaktifkan."
        ) {
            showAccountDialog = false
        }
    }

    if (showAboutDialog) {
        InfoDialog(
            title = "Tentang Daynote",
            message = "Daynote membantu mengelola tugas, kegiatan harian, dan catatan dalam satu aplikasi."
        ) {
            showAboutDialog = false
        }
    }

    if (showHelpDialog) {
        InfoDialog(
            title = "Bantuan",
            message = "Gunakan menu Tugas untuk mencatat deadline, Kegiatan untuk mengatur jadwal, dan Catatan untuk menyimpan ide."
        ) {
            showHelpDialog = false
        }
    }

    if (showSignInDialog) {
        SignInDialog(
            onDismiss = { showSignInDialog = false },
            onConfirm = { nama, email ->
                onSignIn(nama, email)
                showSignInDialog = false
            }
        )
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = Cream,
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Cream)
                    .padding(horizontal = 20.dp, vertical = 18.dp)
            ) {
                Text(
                    text = "Profil",
                    color = DarkGreen,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Kelola informasi dan preferensi akunmu",
                    color = Muted,
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // KARTU IDENTITAS
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                ),
                border = BorderStroke(1.dp, SoftBorder),
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    ProfileAvatar(
                        photoUri = userProfile.avatarUri,
                        name = userProfile.nama,
                        size = 96.dp,
                        colorIndex = userProfile.avatarColorIndex
                    )

                    Spacer(Modifier.height(12.dp))

                    Text(
                        text = userProfile.nama,
                        color = DarkGreen,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = userProfile.username,
                        color = Sage,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    if (userProfile.email.isNotBlank()) {
                        Text(
                            text = userProfile.email,
                            color = Muted,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    if (userProfile.phone.isNotBlank()) {
                        Text(
                            text = userProfile.phone,
                            color = Muted,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = userProfile.bio.ifBlank {
                            "Belum ada bio."
                        },
                        color = Muted,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(Modifier.height(16.dp))

                    Button(
                        onClick = onNavigateToEditProfile,
                        shape = RoundedCornerShape(13.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Sage
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = "Edit Profil"
                        )

                        Spacer(Modifier.width(6.dp))

                        Text("Edit Profil")
                    }
                }
            }

            // STATISTIK
            Text(
                text = "Ringkasan Aktivitas",
                color = DarkGreen,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ProfileStat(
                    title = "Total Tugas",
                    value = totalTugas,
                    modifier = Modifier.weight(1f)
                )

                ProfileStat(
                    title = "Tugas Selesai",
                    value = tugasSelesai,
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ProfileStat(
                    title = "Kegiatan",
                    value = totalKegiatan,
                    modifier = Modifier.weight(1f)
                )

                ProfileStat(
                    title = "Catatan",
                    value = totalCatatan,
                    modifier = Modifier.weight(1f)
                )
            }

            // MENU AKUN
            Text(
                text = "Akun",
                color = DarkGreen,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            MenuCard {
                ProfileMenuRow(
                    icon = Icons.Outlined.Person,
                    title = "Informasi Akun",
                    subtitle = "Status dan informasi pengguna"
                ) {
                    showAccountDialog = true
                }

                MenuDivider()

                ProfileMenuRow(
                    icon = Icons.Outlined.Lock,
                    title = "Akun dan Keamanan",
                    subtitle = "Informasi keamanan akun"
                ) {
                    showAccountDialog = true
                }

                MenuDivider()

                ProfileMenuRow(
                    icon = Icons.Outlined.Email,
                    title = "Email",
                    subtitle = userProfile.email.ifBlank {
                        "Belum ditambahkan"
                    }
                ) {
                    onNavigateToEditProfile()
                }
            }

            // MENU PREFERENSI
            Text(
                text = "Preferensi",
                color = DarkGreen,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            MenuCard {
                ProfileMenuRow(
                    icon = Icons.Outlined.Settings,
                    title = "Pengaturan",
                    subtitle = "Tema, tampilan, dan pengingat"
                ) {
                    onNavigateToSettings()
                }

                MenuDivider()

                ProfileMenuRow(
                    icon = Icons.Outlined.Info,
                    title = "Tentang Daynote",
                    subtitle = "Informasi aplikasi"
                ) {
                    showAboutDialog = true
                }

                MenuDivider()

                ProfileMenuRow(
                    icon = Icons.Outlined.Info,
                    title = "Bantuan",
                    subtitle = "Panduan penggunaan aplikasi"
                ) {
                    showHelpDialog = true
                }
            }

            // KELUAR / MASUK
            MenuCard {
                if (userProfile.isSignedIn) {
                    ProfileMenuRow(
                        icon = Icons.Outlined.Lock,
                        title = "Keluar Akun",
                        subtitle = "Beralih ke mode tamu",
                        titleColor = Color(0xFFB65D55)
                    ) {
                        showLogoutDialog = true
                    }
                } else {
                    ProfileMenuRow(
                        icon = Icons.Outlined.Person,
                        title = "Masuk Akun",
                        subtitle = "Isi informasi profil pengguna"
                    ) {
                        showSignInDialog = true
                    }
                }
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}

// KOMPONEN STATISTIK
@Composable
private fun ProfileStat(
    title: String,
    value: Int,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        border = BorderStroke(1.dp, SoftBorder),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Text(
                text = value.toString(),
                color = DarkGreen,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = title,
                color = Muted,
                style = MaterialTheme.typography.labelMedium
            )
        }
    }
}

// KARTU MENU
@Composable
private fun MenuCard(
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        border = BorderStroke(1.dp, SoftBorder),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(content = content)
    }
}

// PEMISAH MENU
@Composable
private fun MenuDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp),
        color = SoftBorder
    )
}

// BARIS MENU PROFIL
@Composable
private fun ProfileMenuRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    titleColor: Color = DarkGreen,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Sage
        )

        Spacer(Modifier.width(14.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = title,
                color = titleColor,
                fontWeight = FontWeight.SemiBold,
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = subtitle,
                color = Muted,
                style = MaterialTheme.typography.labelSmall
            )
        }

        Text(
            text = "›",
            color = Muted,
            style = MaterialTheme.typography.headlineSmall
        )
    }
}

// DIALOG INFORMASI
@Composable
private fun InfoDialog(
    title: String,
    message: String,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(title)
        },
        text = {
            Text(message)
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text("Tutup")
            }
        }
    )
}

// DIALOG MASUK AKUN
@Composable
private fun SignInDialog(
    onDismiss: () -> Unit,
    onConfirm: (String, String) -> Unit
) {
    var nama by remember {
        mutableStateOf("")
    }

    var email by remember {
        mutableStateOf("")
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text("Masuk ke Daynote")
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = {
                        nama = it
                    },
                    label = {
                        Text("Nama")
                    },
                    singleLine = true
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                    },
                    label = {
                        Text("Email (opsional)")
                    },
                    singleLine = true
                )

                Text(
                    text = "Ini hanya menyimpan profil lokal, bukan autentikasi online.",
                    color = Muted,
                    style = MaterialTheme.typography.labelSmall
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (nama.isNotBlank()) {
                        onConfirm(nama, email)
                    }
                }
            ) {
                Text("Lanjutkan")
            }
        },
        dismissButton = {
            TextButton(
                onClick = onDismiss
            ) {
                Text("Batal")
            }
        }
    )
}
