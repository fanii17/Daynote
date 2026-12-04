package com.skripsi.daynote.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
<<<<<<< HEAD
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
=======
import androidx.compose.material3.*
import androidx.compose.runtime.*
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a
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
<<<<<<< HEAD
import com.skripsi.daynote.ui.screens.SettingsScreen
import com.skripsi.daynote.ui.screens.TugasFormScreen
import com.skripsi.daynote.ui.screens.TugasScreen
import com.skripsi.daynote.ui.theme.ThemeMode
import com.skripsi.daynote.viewModel.DaynoteViewModelFactory
import com.skripsi.daynote.viewModel.TugasViewModel
=======

import com.skripsi.daynote.ui.screens.*
import com.skripsi.daynote.ui.theme.ThemeMode
import com.skripsi.daynote.viewModel.*
import kotlinx.coroutines.launch
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a

@Composable
fun DaynoteNavGraph(
    navController: NavHostController,
    currentThemeMode: ThemeMode,
    onThemeModeSelected: (ThemeMode) -> Unit,
    modifier: Modifier = Modifier,
    startDestination: String = Screen.Home.route
) {
    val context = LocalContext.current
<<<<<<< HEAD
    val database = remember { DaynoteDatabase.getDatabase(context) }
    val tugasRepository = remember { TugasRepository(database.tugasDao()) }
    val kegiatanRepository = remember { KegiatanRepository(database.kegiatanDao()) }
    val catatanRepository = remember { CatatanRepository(database.catatanDao()) }
=======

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
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a

    val factory = remember {
        DaynoteViewModelFactory(kegiatanRepository, tugasRepository, catatanRepository)
    }

    val tugasViewModel: TugasViewModel = viewModel(factory = factory)
<<<<<<< HEAD
    var tugasToEdit by remember { mutableStateOf<Tugas?>(null) }
=======
    val kegiatanViewModel: KegiatanViewModel = viewModel(factory = factory)
    val catatanViewModel: CatatanViewModel = viewModel(factory = factory)

    val daftarKegiatan by kegiatanViewModel.allKegiatan
        .collectAsStateWithLifecycle(initialValue = emptyList())

    val daftarCatatan by catatanViewModel.allCatatan
        .collectAsStateWithLifecycle(initialValue = emptyList())

    val scope = rememberCoroutineScope()

    var tugasToEdit by remember {
        mutableStateOf<Tugas?>(null)
    }

    var kegiatanToEdit by remember {
        mutableStateOf<Kegiatan?>(null)
    }

    var catatanToEditId by remember {
        mutableStateOf<Int?>(null)
    }

    var catatanDetailId by remember {
        mutableStateOf<Int?>(null)
    }
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
<<<<<<< HEAD
        composable(route = Screen.Home.route) {
            PlaceholderTabScreen(
                title = "Home",
                description = "Ringkasan kegiatan, tugas, dan catatan ide hari ini."
=======

        // HOME
        composable(Screen.Home.route) {
            HomeScreen(
                daftarKegiatan = daftarKegiatan
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a
            )
        }

        // KEGIATAN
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

        // FORM KEGIATAN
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

        // TUGAS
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

        // FORM TUGAS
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

<<<<<<< HEAD
        composable(route = Screen.Catatan.route) {
            PlaceholderTabScreen(
                title = "Catatan Ide",
                description = "Halaman untuk menulis dan menyimpan catatan ide."
            )
        }

        composable(route = Screen.Profil.route) {
=======
        // CATATAN
        composable(Screen.Catatan.route) {
            CatatanScreen(
                viewModel = catatanViewModel,

                onTambahCatatan = {
                    catatanToEditId = null
                    navController.navigate(Screen.CatatanForm.route)
                },

                onDetailCatatan = { id ->
                    catatanDetailId = id
                    navController.navigate(Screen.CatatanDetail.route)
                },

                onEditCatatan = { id ->
                    catatanToEditId = id
                    navController.navigate(Screen.CatatanForm.route)
                }
            )
        }

        // FORM CATATAN
        composable(Screen.CatatanForm.route) {
            CatatanFormScreen(
                viewModel = catatanViewModel,
                catatanId = catatanToEditId,

                onSelesai = {
                    navController.popBackStack()
                }
            )
        }

        // DETAIL CATATAN
        composable(Screen.CatatanDetail.route) {
            val catatan = daftarCatatan.find {
                it.id == catatanDetailId
            }

            if (catatan != null) {
                CatatanDetailScreen(
                    catatan = catatan,

                    onKembali = {
                        navController.popBackStack()
                    },

                    onEdit = {
                        catatanToEditId = catatan.id
                        navController.navigate(Screen.CatatanForm.route)
                    }
                )
            }
        }

        // PROFIL
        composable(Screen.Profil.route) {
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a
            PlaceholderProfilScreen(
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        // PENGATURAN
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
<<<<<<< HEAD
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
=======
>>>>>>> 1fefd3c473a3ec46d635ceb2d240b8b4a3a2a61a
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