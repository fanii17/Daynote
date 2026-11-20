package com.skripsi.daynote.ui.screens

import android.content.Context
import android.view.View
import android.widget.LinearLayout
import com.skripsi.daynote.ui.components.KegiatanItem

class KegiatanScreen(context: Context) {

    private val kegiatanItem = KegiatanItem(context)

    fun tampilkan(
        container: LinearLayout,
        nama: String,
        deskripsi: String,
        selesai: Boolean,
        onStatusChanged: (Boolean) -> Unit,
        onDelete: () -> Unit
    ) {
        val itemView: View = kegiatanItem.createView(
            nama,
            deskripsi,
            selesai,
            onStatusChanged,
            onDelete
        )

        container.addView(itemView)
    }

    fun bersihkan(container: LinearLayout) {
        container.removeAllViews()
    }
}