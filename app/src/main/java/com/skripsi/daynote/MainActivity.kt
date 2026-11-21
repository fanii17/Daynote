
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
            homeScreen.rootView.findViewById<android.widget.Button>(
                R.id.btnAddTask
            )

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

        val activeContainer = homeScreen.activeTaskContainer
        val completedContainer = homeScreen.completedTaskContainer

        kegiatanScreen.bersihkan(activeContainer)
        kegiatanScreen.bersihkan(completedContainer)

        val prefs = getSharedPreferences("DaynoteData", MODE_PRIVATE)

        val daftarKegiatan = JSONArray(
            prefs.getString("daftar_kegiatan", "[]")
        )

        val totalKegiatan = daftarKegiatan.length()
        var kegiatanSelesai = 0

        for (i in 0 until totalKegiatan) {
            if (daftarKegiatan.getJSONObject(i)
                    .optBoolean("selesai", false)
            ) {
                kegiatanSelesai++
            }
        }

        homeScreen.updateProgress(totalKegiatan, kegiatanSelesai)

        if (totalKegiatan == 0) {
            activeContainer.addView(TextView(this).apply {
                text = "Belum ada kegiatan. Tambahkan kegiatan pertamamu!"
                textSize = 14f
                setPadding(18, 18, 18, 18)
                gravity = Gravity.CENTER_VERTICAL
            })

            completedContainer.addView(TextView(this).apply {
                text = "Belum ada kegiatan yang selesai."
                setPadding(18, 18, 18, 18)
            })

            return
        }

        for (i in 0 until totalKegiatan) {

            val kegiatan = daftarKegiatan.getJSONObject(i)
            val selesai = kegiatan.optBoolean("selesai", false)

            val targetContainer = if (selesai) {
                completedContainer
            } else {
                activeContainer
            }

            kegiatanScreen.tampilkan(
                container = targetContainer,
                nama = kegiatan.optString("nama"),
                deskripsi = kegiatan.optString("deskripsi"),
                selesai = selesai,

                onStatusChanged = { isChecked ->

                    val dataLama =
                        prefs.getString("daftar_kegiatan", "[]")

                    val daftarBaru = JSONArray(dataLama)

                    if (i < daftarBaru.length()) {
                        daftarBaru.getJSONObject(i)
                            .put("selesai", isChecked)

                        prefs.edit()
                            .putString(
                                "daftar_kegiatan",
                                daftarBaru.toString()
                            )
                            .apply()

                        tampilkanKegiatan()
                    }
                },

                onDelete = {

                    val dataLama =
                        prefs.getString("daftar_kegiatan", "[]")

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
                },

                onEdit = {

                    val intent = Intent(
                        this,
                        KegiatanFormScreen::class.java
                    )

                    intent.putExtra("index_kegiatan", i)
                    startActivity(intent)
                }
            )
        }

        if (activeContainer.childCount == 0) {
            activeContainer.addView(TextView(this).apply {
                text = "Semua kegiatan sudah selesai!"
                setPadding(18, 18, 18, 18)
            })
        }

        if (completedContainer.childCount == 0) {
            completedContainer.addView(TextView(this).apply {
                text = "Belum ada kegiatan yang selesai."
                setPadding(18, 18, 18, 18)
            })
        }
    }
}
