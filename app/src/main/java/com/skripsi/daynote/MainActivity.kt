
package com.skripsi.daynote

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.skripsi.daynote.ui.screens.HomeScreen
import com.skripsi.daynote.ui.screens.KegiatanScreen
import com.skripsi.daynote.ui.screens.KegiatanFormScreen
import org.json.JSONArray

class MainActivity : AppCompatActivity() {

    private lateinit var homeScreen: HomeScreen
    private lateinit var kegiatanScreen: KegiatanScreen

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        homeScreen = HomeScreen(this)
        setContentView(homeScreen.rootView)

        kegiatanScreen = KegiatanScreen(this)

        val btnAddTask =
            homeScreen.rootView.findViewById<android.widget.Button>(R.id.btnAddTask)

        btnAddTask.setOnClickListener {
            val intent = Intent(this, KegiatanFormScreen::class.java)
            startActivity(intent)
        }

        tampilkanKegiatan()
    }

    override fun onResume() {
        super.onResume()

        if (::homeScreen.isInitialized) {
            tampilkanKegiatan()
        }
    }

    private fun tampilkanKegiatan() {
        val taskContainer = homeScreen.getTaskContainer()
        kegiatanScreen.bersihkan(taskContainer)

        val prefs = getSharedPreferences("DaynoteData", MODE_PRIVATE)
        val data = prefs.getString("daftar_kegiatan", "[]")
        val daftarKegiatan = JSONArray(data)

        val totalKegiatan = daftarKegiatan.length()
        var kegiatanSelesai = 0

        for (i in 0 until totalKegiatan) {
            if (daftarKegiatan.getJSONObject(i).optBoolean("selesai", false)) {
                kegiatanSelesai++
            }
        }

        homeScreen.updateProgress(totalKegiatan, kegiatanSelesai)

        if (totalKegiatan == 0) {
            val kosong = TextView(this).apply {
                text = "No activities yet. Add your first activity!"
                textSize = 14f
                setPadding(18, 18, 18, 18)
                gravity = Gravity.CENTER_VERTICAL
            }
            taskContainer.addView(kosong)
            return
        }

        for (i in 0 until totalKegiatan) {
            val kegiatan = daftarKegiatan.getJSONObject(i)

            kegiatanScreen.tampilkan(
                container = taskContainer,
                nama = kegiatan.optString("nama"),
                deskripsi = kegiatan.optString("deskripsi"),
                selesai = kegiatan.optBoolean("selesai", false),

                onStatusChanged = { isChecked ->
                    val dataLama = prefs.getString("daftar_kegiatan", "[]")
                    val daftarBaru = JSONArray(dataLama)

                    if (i < daftarBaru.length()) {
                        daftarBaru.getJSONObject(i).put("selesai", isChecked)

                        prefs.edit()
                            .putString("daftar_kegiatan", daftarBaru.toString())
                            .apply()

                        tampilkanKegiatan()
                    }
                },

                onDelete = {
                    val dataLama = prefs.getString("daftar_kegiatan", "[]")
                    val daftarBaru = JSONArray(dataLama)
                    val hasil = JSONArray()

                    for (j in 0 until daftarBaru.length()) {
                        if (j != i) {
                            hasil.put(daftarBaru.getJSONObject(j))
                        }
                    }

                    prefs.edit()
                        .putString("daftar_kegiatan", hasil.toString())
                        .apply()

                    Toast.makeText(
                        this,
                        "Kegiatan dihapus",
                        Toast.LENGTH_SHORT
                    ).show()

                    tampilkanKegiatan()
                }
            )
        }
    }
}
