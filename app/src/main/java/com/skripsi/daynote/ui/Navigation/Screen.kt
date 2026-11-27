package com.skripsi.daynote.navigation

sealed class Screen(val route: String, val title: String) {
    object Home : Screen(route = "home", title = "Home")
    object Kegiatan : Screen(route = "kegiatan", title = "Kegiatan")
    object Tugas : Screen(route = "tugas", title = "Tugas")
    object Catatan : Screen(route = "catatan", title = "Catatan")
    object Profil : Screen(route = "profil", title = "Profil")
    object Settings : Screen(route = "settings", title = "Pengaturan")

    companion object {
        val bottomBarRoutes: Set<String> = setOf(
            Home.route,
            Kegiatan.route,
            Tugas.route,
            Catatan.route,
            Profil.route
        )
    }
}