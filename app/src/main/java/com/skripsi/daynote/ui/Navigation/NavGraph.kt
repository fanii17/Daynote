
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
import androidx.compose.runtime.collectAsState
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
import com.skripsi.daynote.ui.screens.CatatanDetailScreen
import com.skripsi.daynote.ui.screens.CatatanFormScreen
import com.skripsi.daynote.ui.screens.CatatanScreen
import com.skripsi.daynote.ui.screens.SettingsScreen
import com.skripsi.daynote.ui.screens.TugasFormScreen
import com.skripsi.daynote.ui.screens.TugasScreen
import com.skripsi.daynote.ui.theme.ThemeMode
import com.skripsi.daynote.viewModel.CatatanViewModel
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
    val catatanViewModel: CatatanViewModel = viewModel(factory = factory)

    var tugasToEdit by remember {
        mutableStateOf<Tugas?>(null)
    }

    var catatanToEditId by remember {
        mutableStateOf<Int?>(null)
    }

    var catatanDetailId by remember {
        mutableStateOf<Int?>(null)
    }

    val daftarCatatan by catatanViewModel.allCatatan.collectAsState(
        initial = emptyList()
    )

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

        // Halaman daftar Catatan Ide
        composable(route = Screen.Catatan.route) {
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

        // Halaman tambah dan edit Catatan
        composable(route = Screen.CatatanForm.route) {
            CatatanFormScreen(
                viewModel = catatanViewModel,
                catatanId = catatanToEditId,
                onSelesai = {
                    navController.popBackStack()
                }
            )
        }

        // Halaman detail Catatan
        composable(route = Screen.CatatanDetail.route) {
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
