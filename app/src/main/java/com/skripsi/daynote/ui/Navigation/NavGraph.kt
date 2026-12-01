
package com.skripsi.daynote.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.skripsi.daynote.data.database.DaynoteDatabase
import com.skripsi.daynote.data.entity.Tugas
import com.skripsi.daynote.data.repository.CatatanRepository
import com.skripsi.daynote.data.repository.KegiatanRepository
import com.skripsi.daynote.data.repository.TugasRepository
import com.skripsi.daynote.ui.screens.*
import com.skripsi.daynote.viewModel.*

@Composable
fun DaynoteNavGraph(
    navController: NavHostController,
    settingsViewModel: SettingsViewModel,
    modifier: Modifier = Modifier,
    startDestination: String = Screen.Home.route
) {
    val context = LocalContext.current

    // DATABASE
    val database = remember(context) {
        DaynoteDatabase.getDatabase(context)
    }

    // REPOSITORY
    val tugasRepository = remember(database) {
        TugasRepository(database.tugasDao())
    }

    val kegiatanRepository = remember(database) {
        KegiatanRepository(database.kegiatanDao())
    }

    val catatanRepository = remember(database) {
        CatatanRepository(database.catatanDao())
    }

    // VIEWMODEL FACTORY
    val factory = remember(
        tugasRepository,
        kegiatanRepository,
        catatanRepository
    ) {
        DaynoteViewModelFactory(
            kegiatanRepository,
            tugasRepository,
            catatanRepository
        )
    }

    // VIEWMODEL
    val homeViewModel: HomeViewModel = viewModel(
        factory = factory
    )

    val tugasViewModel: TugasViewModel = viewModel(
        factory = factory
    )

    val profileViewModel: ProfileViewModel = viewModel()

    // STATE
    val homeUiState by homeViewModel.uiState.collectAsState()

    val userProfile by profileViewModel.uiState.collectAsState()

    val settingsState by settingsViewModel.uiState.collectAsState()

    val allTugas by tugasViewModel.allTugas.collectAsState(
        initial = emptyList()
    )

    var tugasToEdit by remember {
        mutableStateOf<Tugas?>(null)
    }

    // NAVIGATION
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {

        // HOME
        composable(Screen.Home.route) {
            HomeScreen(
                uiState = homeUiState,
                userName = userProfile.nama,
                isSignedIn = userProfile.isSignedIn,
                avatarColorIndex = userProfile.avatarColorIndex,
                avatarUri = userProfile.avatarUri,
                compactMode = settingsState.compactMode,

                onTambahTugasClick = {
                    tugasToEdit = null
                    navController.navigate(Screen.TugasForm.route)
                },

                onToggleTugasStatus = { tugas ->
                    homeViewModel.toggleTugasStatus(tugas)
                },

                onEditTugasClick = { tugas ->
                    tugasToEdit = tugas
                    navController.navigate(Screen.TugasForm.route)
                },

                onNavigateToTugas = {
                    navigateToTab(navController, Screen.Tugas.route)
                },

                onNavigateToKegiatan = {
                    navigateToTab(navController, Screen.Kegiatan.route)
                },

                onNavigateToCatatan = {
                    navigateToTab(navController, Screen.Catatan.route)
                },

                onNavigateToProfil = {
                    navigateToTab(navController, Screen.Profil.route)
                }
            )
        }

        // KEGIATAN
        composable(Screen.Kegiatan.route) {
            PlaceholderTabScreen(
                title = "Kegiatan",
                description = "Halaman untuk mengelola jadwal dan kegiatan harian."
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

        // CATATAN
        composable(Screen.Catatan.route) {
            PlaceholderTabScreen(
                title = "Catatan Ide",
                description = "Halaman untuk menulis dan menyimpan catatan ide."
            )
        }

        // PROFIL
        composable(Screen.Profil.route) {
            ProfileScreen(
                userProfile = userProfile,
                totalTugas = homeUiState.totalTugas,
                tugasSelesai = homeUiState.tugasSelesai,
                totalKegiatan = homeUiState.totalKegiatan,
                totalCatatan = homeUiState.totalCatatan,

                onNavigateToEditProfile = {
                    navController.navigate(Screen.EditProfile.route)
                },

                onSignOut = {
                    profileViewModel.signOut()
                },

                onSignIn = { nama, email ->
                    profileViewModel.signIn(nama, email)
                },

                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                }
            )
        }

        // EDIT PROFIL
        composable(Screen.EditProfile.route) {
            EditProfileScreen(
                profile = userProfile,

                onSave = { nama, username, email, phone, bio, avatarUri ->
                    profileViewModel.updateProfile(
                        nama = nama,
                        username = username,
                        email = email,
                        phone = phone,
                        bio = bio,
                        avatarUri = avatarUri
                    )

                    navController.popBackStack()
                },

                onBack = {
                    navController.popBackStack()
                }
            )
        }

        // PENGATURAN
        composable(Screen.Settings.route) {
            SettingScreen(
                settingsState = settingsState,
                totalTugas = homeUiState.totalTugas,
                tugasSelesaiCount = homeUiState.tugasSelesai,
                totalKegiatan = homeUiState.totalKegiatan,
                totalCatatan = homeUiState.totalCatatan,

                onSelectThemeMode = settingsViewModel::setThemeMode,
                onToggleDynamicColor = settingsViewModel::setDynamicColor,
                onToggleCompactMode = settingsViewModel::setCompactMode,
                onToggleDailyReminder = settingsViewModel::setDailyReminder,
                onToggleDeadlineReminder = settingsViewModel::setDeadlineReminder,
                onToggleKegiatanReminder = settingsViewModel::setKegiatanReminder,

                onClearCompletedTugas = {
                    allTugas
                        .filter { tugas ->
                            tugas.status == "Selesai"
                        }
                        .forEach { tugas ->
                            tugasViewModel.deleteTugas(tugas)
                        }
                },

                onResetSettings = settingsViewModel::resetSettings,

                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

// FUNGSI NAVIGASI TAB
private fun navigateToTab(
    navController: NavHostController,
    route: String
) {
    navController.navigate(route) {
        popUpTo(
            navController.graph.findStartDestination().id
        ) {
            saveState = true
        }

        launchSingleTop = true
        restoreState = true
    }
}

// HALAMAN SEMENTARA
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

        Spacer(Modifier.height(8.dp))

        Text(
            text = description,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
