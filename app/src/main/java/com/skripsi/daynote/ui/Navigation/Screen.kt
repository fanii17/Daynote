
package com.skripsi.daynote.navigation

sealed class Screen(val route: String, val title: String) {
    object Home : Screen(route = "home", title = "Home")
    object Kegiatan : Screen(route = "kegiatan", title = "Kegiatan")
    object KegiatanForm : Screen(route = "kegiatan_form", title = "Form Kegiatan")
    object Tugas : Screen(route = "tugas", title = "Tugas")
    object Catatan : Screen(route = "catatan", title = "Catatan")
    object CatatanForm : Screen(route = "catatan_form", title = "Form Catatan")
    object CatatanDetail : Screen(route = "catatan_detail", title = "Detail Catatan")
    object Profil : Screen(route = "profil", title = "Profil")
    object Settings : Screen(route = "settings", title = "Pengaturan")
    object TugasForm : Screen(route = "tugas_form", title = "Form Tugas")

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
