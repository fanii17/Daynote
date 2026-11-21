package com.skripsi.daynote

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.room.Room
import com.skripsi.daynote.data.database.DaynoteDatabase
import com.skripsi.daynote.data.entity.Kegiatan
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import kotlinx.coroutines.flow.first
import com.skripsi.daynote.data.entity.Tugas
import com.skripsi.daynote.data.entity.Catatan

@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {

    private lateinit var database: DaynoteDatabase

    @Before
    fun setup() {
        val context = InstrumentationRegistry
            .getInstrumentation()
            .targetContext

        database = Room.inMemoryDatabaseBuilder(
            context,
            DaynoteDatabase::class.java
        ).allowMainThreadQueries().build()
    }

    @After
    fun closeDatabase() {
        database.close()
    }

    @Test
    fun testTambahDanBacaKegiatan() = runBlocking {
        val kegiatan = Kegiatan(
            namaKegiatan = "Belajar Kotlin",
            kategori = "Akademik",
            tanggal = "21-11-2026",
            jamMulai = "08:00",
            jamSelesai = "10:00",
            deskripsi = "Belajar Room Database"
        )

        database.kegiatanDao().insertKegiatan(kegiatan)

        val hasil = database.kegiatanDao().getAllKegiatan().first()

        assertEquals(1, hasil.size)
        assertEquals("Belajar Kotlin", hasil[0].namaKegiatan)
    }
    @Test
    fun testUpdateDanHapusKegiatan() = runBlocking {

        // 1. Masukkan data awal
        val kegiatan = Kegiatan(
            namaKegiatan = "Belajar Kotlin",
            kategori = "Akademik",
            tanggal = "21-11-2026",
            jamMulai = "08:00",
            jamSelesai = "10:00",
            deskripsi = "Belajar Room Database"
        )

        database.kegiatanDao().insertKegiatan(kegiatan)

        // 2. Ambil data yang tersimpan
        val dataAwal = database.kegiatanDao()
            .getAllKegiatan().first()[0]

        // 3. Ubah nama kegiatan
        val dataUpdate = dataAwal.copy(
            namaKegiatan = "Belajar Android"
        )

        database.kegiatanDao().updateKegiatan(dataUpdate)

        // 4. Periksa hasil perubahan
        val hasilUpdate = database.kegiatanDao()
            .getAllKegiatan().first()

        assertEquals("Belajar Android", hasilUpdate[0].namaKegiatan)

        // 5. Hapus data
        database.kegiatanDao().deleteKegiatan(dataUpdate)

        // 6. Periksa apakah data sudah terhapus
        val hasilHapus = database.kegiatanDao()
            .getAllKegiatan().first()

        assertEquals(0, hasilHapus.size)
    }
    @Test
    fun testCRUDTugas() = runBlocking {

        // 1. Tambah data tugas
        val tugas = Tugas(
            namaTugas = "Membuat Laporan",
            mataKuliah = "Pemrograman Mobile",
            deadline = "25-11-2026"
        )

        database.tugasDao().insertTugas(tugas)

        // 2. Baca data tugas
        val hasilTambah = database.tugasDao()
            .getAllTugas().first()

        assertEquals(1, hasilTambah.size)
        assertEquals("Membuat Laporan", hasilTambah[0].namaTugas)

        // 3. Update data tugas
        val dataUpdate = hasilTambah[0].copy(
            namaTugas = "Menyelesaikan Laporan"
        )

        database.tugasDao().updateTugas(dataUpdate)

        val hasilUpdate = database.tugasDao()
            .getAllTugas().first()

        assertEquals("Menyelesaikan Laporan", hasilUpdate[0].namaTugas)

        // 4. Hapus data tugas
        database.tugasDao().deleteTugas(dataUpdate)

        val hasilHapus = database.tugasDao()
            .getAllTugas().first()

        assertEquals(0, hasilHapus.size)
    }
    @Test
    fun testCRUDCatatan() = runBlocking {

        // 1. Tambah catatan
        val catatan = Catatan(
            judul = "Catatan Kuliah",
            isi = "Belajar database Room",
            tanggal = "21-11-2026"
        )

        database.catatanDao().insertCatatan(catatan)

        // 2. Baca catatan
        val hasilTambah = database.catatanDao()
            .getAllCatatan().first()

        assertEquals(1, hasilTambah.size)
        assertEquals("Catatan Kuliah", hasilTambah[0].judul)

        // 3. Update catatan
        val dataUpdate = hasilTambah[0].copy(
            judul = "Catatan Pemrograman Mobile"
        )

        database.catatanDao().updateCatatan(dataUpdate)

        val hasilUpdate = database.catatanDao()
            .getAllCatatan().first()

        assertEquals(
            "Catatan Pemrograman Mobile",
            hasilUpdate[0].judul
        )

        // 4. Hapus catatan
        database.catatanDao().deleteCatatan(dataUpdate)

        val hasilHapus = database.catatanDao()
            .getAllCatatan().first()

        assertEquals(0, hasilHapus.size)
    }
}