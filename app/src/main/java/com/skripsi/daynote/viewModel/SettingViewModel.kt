package com.skripsi.daynote.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.skripsi.daynote.ui.theme.AppSettingsState
import com.skripsi.daynote.ui.theme.ThemeMode
import com.skripsi.daynote.ui.theme.ThemePreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val themePreferences = ThemePreferences(application.applicationContext)

    private val _uiState = MutableStateFlow(themePreferences.getAppSettings())
    val uiState: StateFlow<AppSettingsState> = _uiState.asStateFlow()

    fun setThemeMode(mode: ThemeMode) {
        update(_uiState.value.copy(themeMode = mode))
    }

    fun setDynamicColor(enabled: Boolean) {
        update(_uiState.value.copy(dynamicColor = enabled))
    }

    fun setCompactMode(enabled: Boolean) {
        update(_uiState.value.copy(compactMode = enabled))
    }

    fun setDailyReminder(enabled: Boolean) {
        update(_uiState.value.copy(dailyReminder = enabled))
    }

    fun setDeadlineReminder(enabled: Boolean) {
        update(_uiState.value.copy(deadlineReminder = enabled))
    }

    fun setKegiatanReminder(enabled: Boolean) {
        update(_uiState.value.copy(kegiatanReminder = enabled))
    }

    fun resetSettings() {
        _uiState.value = themePreferences.resetAppSettings()
    }

    private fun update(state: AppSettingsState) {
        themePreferences.saveAppSettings(state)
        _uiState.value = state
    }
}