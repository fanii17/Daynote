package com.skripsi.daynote.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kegiatan")
data class Kegiatan(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val namaKegiatan: String,

    val kategori: String,

    val tanggal: String,

    val jamMulai: String,

    val jamSelesai: String,

    val deskripsi: String = "",

    val status: String = "Aktif"
)