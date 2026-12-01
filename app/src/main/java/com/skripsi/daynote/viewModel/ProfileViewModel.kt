package com.skripsi.daynote.viewModel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

data class UserProfile(
    val nama: String = "Pengguna Daynote",
    val username: String = "@pengguna",
    val email: String = "",
    val phone: String = "",
    val bio: String = "Produktif setiap hari bersama Daynote",
    val avatarUri: String = "",
    val avatarColorIndex: Int = 0,
    val joinedDate: String = "",
    val isSignedIn: Boolean = true
)

class ProfileViewModel(application: Application) :
    AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences(
        "daynote_profile",
        Context.MODE_PRIVATE
    )

    private val _uiState = MutableStateFlow(loadProfile())
    val uiState: StateFlow<UserProfile> = _uiState.asStateFlow()

    private fun loadProfile(): UserProfile {
        val tanggalGabung = prefs.getString("joined_date", null)
            ?: LocalDate.now().format(
                DateTimeFormatter.ofPattern(
                    "d MMM yyyy",
                    Locale("id", "ID")
                )
            ).also {
                prefs.edit().putString("joined_date", it).apply()
            }

        return UserProfile(
            nama = prefs.getString("nama", "Pengguna Daynote")
                ?: "Pengguna Daynote",
            username = prefs.getString("username", "@pengguna")
                ?: "@pengguna",
            email = prefs.getString("email", "") ?: "",
            phone = prefs.getString("phone", "") ?: "",
            bio = prefs.getString(
                "bio",
                "Produktif setiap hari bersama Daynote"
            ) ?: "",
            avatarUri = prefs.getString("avatar_uri", "") ?: "",
            avatarColorIndex = prefs.getInt("avatar_color", 0),
            joinedDate = tanggalGabung,
            isSignedIn = prefs.getBoolean("signed_in", true)
        )
    }

    fun updateProfile(
        nama: String,
        username: String,
        email: String,
        phone: String,
        bio: String,
        avatarUri: String
    ) {
        val usernameFinal = username.trim()
            .removePrefix("@")
            .let { if (it.isBlank()) "@pengguna" else "@$it" }

        val updated = _uiState.value.copy(
            nama = nama.trim(),
            username = usernameFinal,
            email = email.trim(),
            phone = phone.trim(),
            bio = bio.trim(),
            avatarUri = avatarUri
        )

        saveProfile(updated)
    }

    fun signOut() {
        saveProfile(_uiState.value.copy(isSignedIn = false))
    }

    fun signIn(nama: String, email: String) {
        saveProfile(
            _uiState.value.copy(
                nama = nama.trim(),
                email = email.trim(),
                isSignedIn = true
            )
        )
    }

    private fun saveProfile(profile: UserProfile) {
        prefs.edit()
            .putString("nama", profile.nama)
            .putString("username", profile.username)
            .putString("email", profile.email)
            .putString("phone", profile.phone)
            .putString("bio", profile.bio)
            .putString("avatar_uri", profile.avatarUri)
            .putInt("avatar_color", profile.avatarColorIndex)
            .putBoolean("signed_in", profile.isSignedIn)
            .apply()

        _uiState.value = profile
    }
}