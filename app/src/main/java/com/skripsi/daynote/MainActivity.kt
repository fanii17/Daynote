
package com.skripsi.daynote

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.mutableStateListOf
import com.skripsi.daynote.ui.screens.HomeScreen
import com.skripsi.daynote.ui.screens.Kegiatan
import com.skripsi.daynote.ui.screens.KegiatanFormScreen
import org.json.JSONArray
import org.json.JSONObject

class MainActivity : AppCompatActivity() {

    private val daftarKegiatan = mutableStateListOf<Kegiatan>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                HomeScreen(
                    daftarKegiatan = daftarKegiatan,

                    onTambahKegiatan = {
                        startActivity(
                            Intent(this, KegiatanFormScreen::class.java)
                        )
                    },

                    onStatusChanged = { index, selesai ->
                        ubahStatus(index, selesai)
                    },

                    onDelete = { index ->
                        hapusKegiatan(index)
                    },

                    onEdit = { index ->
                        val intent = Intent(
                            this,
                            KegiatanFormScreen::class.java
                        )
                        intent.putExtra("index_kegiatan", index)
                        startActivity(intent)
                    }
                )
            }
        }

        muatKegiatan()
    }

    override fun onResume() {
        super.onResume()
        muatKegiatan()
    }

    private fun muatKegiatan() {
        val prefs = getSharedPreferences("DaynoteData", MODE_PRIVATE)
        val data = JSONArray(
            prefs.getString("daftar_kegiatan", "[]")
        )

        daftarKegiatan.clear()

        for (i in 0 until data.length()) {
            val item = data.getJSONObject(i)

            daftarKegiatan.add(
                Kegiatan(
                    nama = item.optString("nama"),
                    deskripsi = item.optString("deskripsi"),
                    selesai = item.optBoolean("selesai", false)
                )
            )
        }
    }

    private fun ubahStatus(index: Int, selesai: Boolean) {
        val data = ambilData()
        if (index !in 0 until data.length()) return

        data.getJSONObject(index).put("selesai", selesai)
        simpanData(data)
        muatKegiatan()
    }

    private fun hapusKegiatan(index: Int) {
        val dataLama = ambilData()
        val dataBaru = JSONArray()

        for (i in 0 until dataLama.length()) {
            if (i != index) {
                dataBaru.put(dataLama.getJSONObject(i))
            }
        }

        simpanData(dataBaru)
        muatKegiatan()
    }

    private fun ambilData(): JSONArray {
        val prefs = getSharedPreferences("DaynoteData", MODE_PRIVATE)
        return JSONArray(
            prefs.getString("daftar_kegiatan", "[]")
        )
    }

    private fun simpanData(data: JSONArray) {
        val prefs = getSharedPreferences("DaynoteData", MODE_PRIVATE)
        prefs.edit()
            .putString("daftar_kegiatan", data.toString())
            .apply()
    }
}
