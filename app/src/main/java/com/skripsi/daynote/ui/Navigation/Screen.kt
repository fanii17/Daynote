package com.skripsi.daynote.navigation

sealed class Screen(
    val route: String,
    val title: String
) {
    object Home : Screen("home", "Home")
    object Kegiatan : Screen("kegiatan", "Kegiatan")
    object Tugas : Screen("tugas", "Tugas")
    object Catatan : Screen("catatan", "Catatan")
    object Profil : Screen("profil", "Profil")
    object Settings : Screen("settings", "Pengaturan")
    object EditProfile : Screen("edit_profile", "Edit Profil")
    object TugasForm : Screen("tugas_form", "Form Tugas")

    companion object {
        val bottomBarRoutes = setOf(
            Home.route,
            Kegiatan.route,
            Tugas.route,
            Catatan.route,
            Profil.route
        )
    }
}