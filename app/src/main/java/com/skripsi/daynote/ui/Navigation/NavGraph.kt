package com.skripsi.daynote.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.skripsi.daynote.ui.screens.SettingsScreen
import com.skripsi.daynote.ui.theme.ThemeMode

@Composable
fun DaynoteNavGraph(
    navController: NavHostController,
    currentThemeMode: ThemeMode,
    onThemeModeSelected: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier,
    startDestination: String = Screen.Home.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = Screen.Home.route) {
            // TODO: Ganti dengan Composable HomeScreen milik anggota tim
            PlaceholderTabScreen(
                title = "Home",
                description = "Ringkasan kegiatan, tugas, dan catatan ide hari ini."
            )
        }

        composable(route = Screen.Kegiatan.route) {
            // TODO: Ganti dengan Composable KegiatanScreen milik anggota tim
            PlaceholderTabScreen(
                title = "Kegiatan",
                description = "Halaman untuk mengelola jadwal dan kegiatan harian."
            )
        }

        composable(route = Screen.Tugas.route) {
            // TODO: Ganti dengan Composable TugasScreen milik anggota tim
            PlaceholderTabScreen(
                title = "Tugas",
                description = "Halaman untuk mengelola daftar tugas dan prioritas."
            )
        }

        composable(route = Screen.Catatan.route) {
            // TODO: Ganti dengan Composable CatatanScreen milik anggota tim
            PlaceholderTabScreen(
                title = "Catatan Ide",
                description = "Halaman untuk menulis dan menyimpan catatan ide."
            )
        }

        composable(route = Screen.Profil.route) {
            // TODO: Ganti dengan Composable ProfilScreen milik anggota tim,
            // lalu teruskan callback: onNavigateToSettings = { navController.navigate(Screen.Settings.route) }
            PlaceholderProfilScreen(
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        composable(route = Screen.Settings.route) {
            SettingsScreen(
                currentThemeMode = currentThemeMode,
                onThemeModeSelected = onThemeModeSelected,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

@Composable
private fun PlaceholderTabScreen(
    title: String,
    description: String
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun PlaceholderProfilScreen(
    onNavigateToSettings: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Profil",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Kelola akun dan buka pengaturan aplikasi dari sini.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = onNavigateToSettings) {
            Icon(
                imageVector = Icons.Outlined.Settings,
                contentDescription = null
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Buka Pengaturan")
        }
    }
}