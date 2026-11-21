
package com.skripsi.daynote.ui.components

import android.content.Context
import android.widget.Button
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView

class KegiatanItem(private val context: Context) {

    fun createView(
        nama: String,
        deskripsi: String,
        selesai: Boolean,
        onStatusChanged: (Boolean) -> Unit,
        onDelete: () -> Unit,
        onEdit: () -> Unit
    ): LinearLayout {

        val layout = LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 16, 24, 16)
        }

        val tvNama = TextView(context).apply {
            text = nama
            textSize = 18f
        }

        val tvDeskripsi = TextView(context).apply {
            text = deskripsi
            textSize = 14f
        }

        val checkBox = CheckBox(context).apply {
            text = "Tandai selesai"
            isChecked = selesai
            setOnCheckedChangeListener { _, checked ->
                onStatusChanged(checked)
            }
        }

        val btnEdit = Button(context).apply {
            text = "Edit"
            setOnClickListener { onEdit() }
        }

        val btnHapus = Button(context).apply {
            text = "Hapus"
            setOnClickListener { onDelete() }
        }

        layout.addView(tvNama)
        layout.addView(tvDeskripsi)
        layout.addView(checkBox)
        layout.addView(btnEdit)
        layout.addView(btnHapus)

        return layout
    }
}
