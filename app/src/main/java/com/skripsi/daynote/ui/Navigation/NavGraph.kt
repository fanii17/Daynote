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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.skripsi.daynote.data.database.DaynoteDatabase
import com.skripsi.daynote.data.entity.Tugas
import com.skripsi.daynote.data.repository.CatatanRepository
import com.skripsi.daynote.data.repository.KegiatanRepository
import com.skripsi.daynote.data.repository.TugasRepository
import com.skripsi.daynote.ui.screens.SettingsScreen
import com.skripsi.daynote.ui.screens.TugasFormScreen
import com.skripsi.daynote.ui.screens.TugasScreen
import com.skripsi.daynote.ui.theme.ThemeMode
import com.skripsi.daynote.viewModel.DaynoteViewModelFactory
import com.skripsi.daynote.viewModel.TugasViewModel

@Composable
fun DaynoteNavGraph(
    navController: NavHostController,
    currentThemeMode: ThemeMode,
    onThemeModeSelected: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier,
    startDestination: String = Screen.Home.route
) {
    val context = LocalContext.current
    val database = remember { DaynoteDatabase.getDatabase(context) }
    val tugasRepository = remember { TugasRepository(database.tugasDao()) }
    val kegiatanRepository = remember { KegiatanRepository(database.kegiatanDao()) }
    val catatanRepository = remember { CatatanRepository(database.catatanDao()) }

    val factory = remember {
        DaynoteViewModelFactory(kegiatanRepository, tugasRepository, catatanRepository)
    }

    val tugasViewModel: TugasViewModel = viewModel(factory = factory)
    var tugasToEdit by remember { mutableStateOf<Tugas?>(null) }

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = Screen.Home.route) {
            PlaceholderTabScreen(
                title = "Home",
                description = "Ringkasan kegiatan, tugas, dan catatan ide hari ini."
            )
        }

        composable(route = Screen.Kegiatan.route) {
            PlaceholderTabScreen(
                title = "Kegiatan",
                description = "Halaman untuk mengelola jadwal dan kegiatan harian."
            )
        }

        composable(route = Screen.Tugas.route) {
            TugasScreen(
                viewModel = tugasViewModel,
                onTambahTugasClick = {
                    tugasToEdit = null
                    navController.navigate(Screen.TugasForm.route)
                },
                onEditTugasClick = { tugas ->
                    tugasToEdit = tugas
                    navController.navigate(Screen.TugasForm.route)
                }
            )
        }

        composable(route = Screen.TugasForm.route) {
            TugasFormScreen(
                tugasToEdit = tugasToEdit,
                onSimpan = { tugas ->
                    if (tugas.id == 0) {
                        tugasViewModel.insertTugas(tugas)
                    } else {
                        tugasViewModel.updateTugas(tugas)
                    }
                    navController.popBackStack()
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = Screen.Catatan.route) {
            PlaceholderTabScreen(
                title = "Catatan Ide",
                description = "Halaman untuk menulis dan menyimpan catatan ide."
            )
        }

        composable(route = Screen.Profil.route) {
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