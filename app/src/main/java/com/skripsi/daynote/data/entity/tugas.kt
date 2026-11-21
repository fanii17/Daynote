package com.skripsi.daynote.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tugas")
data class Tugas(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val namaTugas: String,

    val mataKuliah: String,

    val deadline: String,

    val status: String = "Belum Selesai"
)