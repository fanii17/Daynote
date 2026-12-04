package com.skripsi.daynote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.skripsi.daynote.navigation.DaynoteNavGraph
import com.skripsi.daynote.navigation.Screen
import com.skripsi.daynote.ui.components.DaynoteBottomBar
import com.skripsi.daynote.ui.theme.DaynoteTheme
import com.skripsi.daynote.ui.theme.ThemeMode
import com.skripsi.daynote.viewModel.SettingsViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            val settingsViewModel: SettingsViewModel = viewModel()
            val settingsState by settingsViewModel.uiState.collectAsState()

            DaynoteTheme(
                themeMode = settingsState.themeMode,
                dynamicColor = settingsState.dynamicColor
            ) {
                DaynoteApp(
                    currentThemeMode = settingsState.themeMode,
                    onThemeModeSelected = { selectedMode ->
                        settingsViewModel.setThemeMode(selectedMode)
                    }
                )
            }
        }
    }
}

@Composable
fun DaynoteApp(
    currentThemeMode: ThemeMode,
    onThemeModeSelected: (ThemeMode) -> Unit
) {
    val navController = rememberNavController()

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val showBottomBar =
        currentRoute == null || currentRoute in Screen.bottomBarRoutes

    Scaffold(
        modifier = Modifier.fillMaxSize(),

        bottomBar = {
            if (showBottomBar) {
                DaynoteBottomBar(
                    navController = navController,
                    currentRoute = currentRoute
                )
            }
        }

    ) { innerPadding ->

        DaynoteNavGraph(
            navController = navController,
            currentThemeMode = currentThemeMode,
            onThemeModeSelected = onThemeModeSelected,
            modifier = Modifier.padding(innerPadding)
        )
    }
}