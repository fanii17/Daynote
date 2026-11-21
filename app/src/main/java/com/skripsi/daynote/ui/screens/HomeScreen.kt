
package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.ui.components.ProgressCard

private val SageGreen = Color(0xFF52785F)
private val SoftBackground = Color(0xFFF6F8F5)
private val SoftGreen = Color(0xFFE8EFE8)
private val DarkText = Color(0xFF26352B)

@Composable
fun HomeScreen(
    daftarKegiatan: List<Kegiatan>,
    onTambahKegiatan: () -> Unit,
    onStatusChanged: (Int, Boolean) -> Unit,
    onDelete: (Int) -> Unit,
    onEdit: (Int) -> Unit
) {
    val total = daftarKegiatan.size
    val selesai = daftarKegiatan.count { it.selesai }

    Column(
        modifier = Modifier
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
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = SoftGreen
            )
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Today's Progress",
                    style = MaterialTheme.typography.titleMedium,
                    color = DarkText
                )

                ProgressCard(
                    total = total,
                    selesai = selesai
                )
            }
        }

        Button(
            onClick = onTambahKegiatan,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = SageGreen
            )
        ) {
            Text(
                text = "+  Tambah Kegiatan",
                modifier = Modifier.padding(vertical = 6.dp)
            )
        }

        Text(
            text = "Daftar Kegiatan",
            style = MaterialTheme.typography.titleLarge,
            color = DarkText
        )

        KegiatanScreen(
            daftarKegiatan = daftarKegiatan,
            onStatusChanged = onStatusChanged,
            onDelete = onDelete,
            onEdit = onEdit,
            modifier = Modifier.weight(1f)
        )
    }
}
