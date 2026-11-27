package com.skripsi.daynote

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.skripsi.daynote.navigation.DaynoteNavGraph
import com.skripsi.daynote.navigation.Screen
import com.skripsi.daynote.ui.components.DaynoteBottomBar
import com.skripsi.daynote.ui.theme.DaynoteTheme
import com.skripsi.daynote.ui.theme.ThemeMode
import com.skripsi.daynote.ui.theme.ThemePreferences

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val themePreferences = ThemePreferences(applicationContext)

        setContent {
            var themeMode by remember {
                mutableStateOf(themePreferences.getThemeMode())
            }

            DaynoteTheme(themeMode = themeMode) {
                DaynoteApp(
                    currentThemeMode = themeMode,
                    onThemeModeSelected = { selectedMode ->
                        themeMode = selectedMode
                        themePreferences.setThemeMode(selectedMode)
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
    val showBottomBar = currentRoute == null || currentRoute in Screen.bottomBarRoutes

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