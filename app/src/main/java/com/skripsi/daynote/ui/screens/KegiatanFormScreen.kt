
package com.skripsi.daynote.ui.screens

import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.json.JSONArray
import org.json.JSONObject

class KegiatanFormScreen : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val indexEdit = intent.getIntExtra("index_kegiatan", -1)

        val prefs = getSharedPreferences("DaynoteData", MODE_PRIVATE)
        val daftarKegiatan = JSONArray(
            prefs.getString("daftar_kegiatan", "[]")
        )

        val namaAwal: String
        val deskripsiAwal: String

        if (indexEdit >= 0 && indexEdit < daftarKegiatan.length()) {
            val kegiatan = daftarKegiatan.getJSONObject(indexEdit)
            namaAwal = kegiatan.optString("nama")
            deskripsiAwal = kegiatan.optString("deskripsi")
        } else {
            namaAwal = ""
            deskripsiAwal = ""
        }

        setContent {
            var nama by rememberSaveable {
                mutableStateOf(namaAwal)
            }
            var deskripsi by rememberSaveable {
                mutableStateOf(deskripsiAwal)
            }
            var errorNama by rememberSaveable {
                mutableStateOf(false)
            }

            MaterialTheme {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = if (indexEdit >= 0) {
                            "Edit Kegiatan"
                        } else {
                            "Tambah Kegiatan"
                        },
                        style = MaterialTheme.typography.headlineSmall
                    )

                    OutlinedTextField(
                        value = nama,
                        onValueChange = {
                            nama = it
                            errorNama = false
                        },
                        label = { Text("Nama Kegiatan") },
                        isError = errorNama,
                        supportingText = {
                            if (errorNama) {
                                Text("Nama kegiatan wajib diisi")
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = deskripsi,
                        onValueChange = { deskripsi = it },
                        label = { Text("Deskripsi") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Button(
                        onClick = {
                            if (nama.trim().isEmpty()) {
                                errorNama = true
                            } else {
                                val dataTerbaru = JSONArray(
                                    prefs.getString(
                                        "daftar_kegiatan",
                                        "[]"
                                    )
                                )

                                if (
                                    indexEdit >= 0 &&
                                    indexEdit < dataTerbaru.length()
                                ) {
                                    val kegiatan =
                                        dataTerbaru.getJSONObject(indexEdit)

                                    kegiatan.put("nama", nama.trim())
                                    kegiatan.put(
                                        "deskripsi",
                                        deskripsi.trim()
                                    )
                                } else {
                                    val kegiatanBaru = JSONObject().apply {
                                        put("nama", nama.trim())
                                        put("deskripsi", deskripsi.trim())
                                        put("selesai", false)
                                    }

                                    dataTerbaru.put(kegiatanBaru)
                                }

                                prefs.edit()
                                    .putString(
                                        "daftar_kegiatan",
                                        dataTerbaru.toString()
                                    )
                                    .apply()

                                Toast.makeText(
                                    this@KegiatanFormScreen,
                                    "Kegiatan berhasil disimpan",
                                    Toast.LENGTH_SHORT
                                ).show()

                                finish()
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF52785F),
                            contentColor = Color.White
                        )
                    ) {
                        Text("Simpan")
                    }
                }
            }
        }
    }
}
