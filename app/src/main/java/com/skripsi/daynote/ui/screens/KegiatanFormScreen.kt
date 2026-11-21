
package com.skripsi.daynote.ui.screens

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import com.skripsi.daynote.R

class KegiatanFormScreen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_kegiatan_form)

        val etNama = findViewById<EditText>(R.id.etNamaKegiatan)
        val etDeskripsi = findViewById<EditText>(R.id.etDeskripsi)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        val indexEdit = intent.getIntExtra("index_kegiatan", -1)

        val prefs = getSharedPreferences("DaynoteData", MODE_PRIVATE)
        val daftarKegiatan = JSONArray(
            prefs.getString("daftar_kegiatan", "[]")
        )

        // Jika sedang mengedit, tampilkan data lama
        if (indexEdit >= 0 && indexEdit < daftarKegiatan.length()) {
            val kegiatan = daftarKegiatan.getJSONObject(indexEdit)
            etNama.setText(kegiatan.optString("nama"))
            etDeskripsi.setText(kegiatan.optString("deskripsi"))
            btnSimpan.text = "Simpan Perubahan"
        }

        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString().trim()
            val deskripsi = etDeskripsi.text.toString().trim()

            if (nama.isEmpty()) {
                etNama.error = "Nama kegiatan wajib diisi"
                return@setOnClickListener
            }

            val dataTerbaru = JSONArray(
                prefs.getString("daftar_kegiatan", "[]")
            )

            if (indexEdit >= 0 && indexEdit < dataTerbaru.length()) {
                // Mengubah kegiatan lama
                val kegiatan = dataTerbaru.getJSONObject(indexEdit)
                kegiatan.put("nama", nama)
                kegiatan.put("deskripsi", deskripsi)
            } else {
                // Menambahkan kegiatan baru
                val kegiatanBaru = org.json.JSONObject()
                kegiatanBaru.put("nama", nama)
                kegiatanBaru.put("deskripsi", deskripsi)
                kegiatanBaru.put("selesai", false)
                dataTerbaru.put(kegiatanBaru)
            }

            prefs.edit()
                .putString("daftar_kegiatan", dataTerbaru.toString())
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
