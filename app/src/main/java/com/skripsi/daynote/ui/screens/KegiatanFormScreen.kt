package com.skripsi.daynote.ui.screens

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import org.json.JSONObject
import com.skripsi.daynote.R

class KegiatanFormScreen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kegiatan_form)

        val etNama = findViewById<EditText>(R.id.etNamaKegiatan)
        val etDeskripsi = findViewById<EditText>(R.id.etDeskripsi)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val deskripsi = etDeskripsi.text.toString().trim()

            if (nama.isEmpty()) {
                etNama.error = "Nama kegiatan wajib diisi"
            } else {

                // Mengambil penyimpanan sebelumnya
                val prefs = getSharedPreferences(
                    "DaynoteData",
                    MODE_PRIVATE
                )

                val dataLama = prefs.getString(
                    "daftar_kegiatan",
                    "[]"
                )

                val daftarKegiatan = JSONArray(dataLama)

                // Membuat data kegiatan baru
                val kegiatanBaru = JSONObject()
                kegiatanBaru.put("nama", nama)
                kegiatanBaru.put("deskripsi", deskripsi)
                kegiatanBaru.put("selesai", false)

                // Menambahkan ke daftar
                daftarKegiatan.put(kegiatanBaru)

                // Menyimpan daftar ke HP
                prefs.edit()
                    .putString("daftar_kegiatan", daftarKegiatan.toString())
                    .apply()

                Toast.makeText(
                    this,
                    "Kegiatan berhasil disimpan",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            }
        }
    }
}