package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.data.entity.Kegiatan

private val SageGreen = Color(0xFF52785F)
private val SoftBackground = Color(0xFFF6F8F5)
private val SoftGreen = Color(0xFFE8EFE8)
private val DarkText = Color(0xFF26352B)

@Composable
fun HomeScreen(
    daftarKegiatan: List<Kegiatan>,
    modifier: Modifier = Modifier
) {
    val total = daftarKegiatan.size

    val selesai = daftarKegiatan.count {
        it.status == "Selesai"
    }

    val aktif = daftarKegiatan.count {
        it.status != "Selesai"
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(SoftBackground)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "🌿 Daynote",
                style = MaterialTheme.typography.titleLarge,
                color = SageGreen
            )

            Text(
                text = "Selamat datang!",
                style = MaterialTheme.typography.headlineMedium,
                color = DarkText
            )

            Text(
                text = "Mari selesaikan kegiatanmu hari ini.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = SoftGreen
            )
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Ringkasan Kegiatan",
                    style = MaterialTheme.typography.titleLarge,
                    color = DarkText
                )

                Text(
                    text = "Total Kegiatan: $total",
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = "Kegiatan Aktif: $aktif",
                    style = MaterialTheme.typography.bodyLarge
                )

                Text(
                    text = "Kegiatan Selesai: $selesai",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Tetap produktif dan selesaikan kegiatanmu!",
            style = MaterialTheme.typography.bodyMedium,
            color = DarkText
        )
    }
}