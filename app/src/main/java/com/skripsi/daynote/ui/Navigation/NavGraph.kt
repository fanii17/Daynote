package com.skripsi.daynote.navigation

import com.skripsi.daynote.ui.screens.HomeScreen
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.skripsi.daynote.data.database.DaynoteDatabase
import com.skripsi.daynote.data.entity.Kegiatan
import com.skripsi.daynote.data.entity.Tugas
import com.skripsi.daynote.data.repository.CatatanRepository
import com.skripsi.daynote.data.repository.KegiatanRepository
import com.skripsi.daynote.data.repository.TugasRepository
import com.skripsi.daynote.ui.screens.*
import com.skripsi.daynote.ui.theme.ThemeMode
import com.skripsi.daynote.viewModel.*
import kotlinx.coroutines.launch

@Composable
fun DaynoteNavGraph(
    navController: NavHostController,
    currentThemeMode: ThemeMode,
    onThemeModeSelected: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier,
    startDestination: String = Screen.Home.route
) {
    val context = LocalContext.current

    val database = remember {
        DaynoteDatabase.getDatabase(context)
    }

    val tugasRepository = remember {
        TugasRepository(database.tugasDao())
    }

    val kegiatanRepository = remember {
        KegiatanRepository(database.kegiatanDao())
    }

    val catatanRepository = remember {
        CatatanRepository(database.catatanDao())
    }

    val factory = remember {
        DaynoteViewModelFactory(
            kegiatanRepository,
            tugasRepository,
            catatanRepository
        )
    }

    val tugasViewModel: TugasViewModel = viewModel(factory = factory)
    val kegiatanViewModel: KegiatanViewModel = viewModel(factory = factory)

    val daftarKegiatan by kegiatanViewModel.allKegiatan
        .collectAsStateWithLifecycle(initialValue = emptyList())

    val scope = rememberCoroutineScope()

    var tugasToEdit by remember {
        mutableStateOf<Tugas?>(null)
    }

    var kegiatanToEdit by remember {
        mutableStateOf<Kegiatan?>(null)
    }

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {

        composable(Screen.Home.route) {
            HomeScreen(
                daftarKegiatan = daftarKegiatan
            )
        }

        composable(Screen.Kegiatan.route) {
            KegiatanScreen(
                daftarKegiatan = daftarKegiatan,

                onStatusChanged = { kegiatan, selesai ->
                    scope.launch {
                        kegiatanViewModel.updateKegiatan(
                            kegiatan.copy(
                                status = if (selesai) "Selesai" else "Aktif"
                            )
                        )
                    }
                },

                onDelete = { kegiatan ->
                    scope.launch {
                        kegiatanViewModel.deleteKegiatan(kegiatan)
                    }
                },

                onEdit = { kegiatan ->
                    kegiatanToEdit = kegiatan
                    navController.navigate(Screen.KegiatanForm.route)
                },

                onTambahClick = {
                    kegiatanToEdit = null
                    navController.navigate(Screen.KegiatanForm.route)
                }
            )
        }

        composable(Screen.KegiatanForm.route) {
            KegiatanFormScreen(
                kegiatanToEdit = kegiatanToEdit,

                onSimpan = { kegiatan ->
                    scope.launch {
                        if (kegiatan.id == 0) {
                            kegiatanViewModel.insertKegiatan(kegiatan)
                        } else {
                            kegiatanViewModel.updateKegiatan(kegiatan)
                        }

                        navController.popBackStack()
                    }
                },

                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Tugas.route) {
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

        composable(Screen.TugasForm.route) {
            TugasFormScreen(
                tugasToEdit = tugasToEdit,
                onSimpan = { tugas ->
                    scope.launch {
                        if (tugas.id == 0) {
                            tugasViewModel.insertTugas(tugas)
                        } else {
                            tugasViewModel.updateTugas(tugas)
                        }

                        navController.popBackStack()
                    }
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.Catatan.route) {
            PlaceholderTabScreen(
                title = "Catatan Ide",
                description = "Halaman untuk menulis dan menyimpan catatan ide."
            )
        }

        composable(Screen.Profil.route) {
            PlaceholderProfilScreen(
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        composable(Screen.Settings.route) {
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
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium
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
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = onNavigateToSettings) {
            Icon(
                imageVector = Icons.Outlined.Settings,
                contentDescription = null
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text("Buka Pengaturan")
        }
    }
}