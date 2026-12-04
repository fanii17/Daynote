package com.skripsi.daynote.navigation

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("home", "Home")
    object Kegiatan : Screen("kegiatan", "Kegiatan")
    object KegiatanForm : Screen("kegiatan_form", "Form Kegiatan")
    object Tugas : Screen("tugas", "Tugas")
    object Catatan : Screen("catatan", "Catatan")
    object CatatanForm : Screen("catatan_form", "Form Catatan")
    object CatatanDetail : Screen("catatan_detail", "Detail Catatan")
    object Profil : Screen("profil", "Profil")
    object Settings : Screen("settings", "Pengaturan")
    object TugasForm : Screen("tugas_form", "Form Tugas")

    // HALAMAN BARU
    object About : Screen("about", "Tentang Daynote")
    object Help : Screen("help", "Bantuan")

    companion object {
        val bottomBarRoutes: Set<String>
            get() = setOf(
                Home.route,
                Kegiatan.route,
                Tugas.route,
                Catatan.route,
                Profil.route
            )
    }
}