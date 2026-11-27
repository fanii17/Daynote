package com.skripsi.daynote.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.skripsi.daynote.data.entity.Tugas
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale

enum class PrioritasTugas(
    val label: String,
    val textColor: Color,
    val containerColor: Color
) {
    TINGGI("Tinggi", Color(0xFFD32F2F), Color(0xFFFFE5E5)),
    SEDANG("Sedang", Color(0xFFE65100), Color(0xFFFFEEDD)),
    RENDAH("Rendah", Color(0xFF2E7D32), Color(0xFFE2F7E2)),
    TERLAMBAT("Terlambat", Color(0xFF616161), Color(0xFFEEEEEE));

    companion object {
        fun hitungPrioritas(deadlineStr: String): PrioritasTugas {
            if (deadlineStr.isBlank()) return RENDAH

            val cleanStr = deadlineStr.trim()
            val formatters = listOf(
                DateTimeFormatter.ofPattern("d MMM yyyy", Locale.forLanguageTag("id")),
                DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.forLanguageTag("id")),
                DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH),
                DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH),
                DateTimeFormatter.ofPattern("yyyy-MM-dd"),
                DateTimeFormatter.ofPattern("dd/MM/yyyy"),
                DateTimeFormatter.ofPattern("d/M/yyyy")
            )

            var deadlineDate: LocalDate? = null
            for (formatter in formatters) {
                try {
                    deadlineDate = LocalDate.parse(cleanStr, formatter)
                    break
                } catch (_: Exception) {}
            }

            if (deadlineDate == null) {
                try {
                    val parts = cleanStr.split(" ", "-", "/", ".")
                    if (parts.size >= 3) {
                        val day = parts[0].toIntOrNull()
                        val year = parts.last().toIntOrNull()
                        if (day != null && year != null) {
                            val month = when (parts[1].lowercase(Locale.ROOT)) {
                                "jan", "januari", "january" -> 1
                                "feb", "februari", "february" -> 2
                                "mar", "maret", "march" -> 3
                                "apr", "april" -> 4
                                "mei", "may" -> 5
                                "jun", "juni", "june" -> 6
                                "jul", "juli", "july" -> 7
                                "agu", "agustus", "aug", "august" -> 8
                                "sep", "september" -> 9
                                "okt", "oktober", "oct", "october" -> 10
                                "nov", "november" -> 11
                                "des", "desember", "dec", "december" -> 12
                                else -> parts[1].toIntOrNull() ?: 1
                            }
                            deadlineDate = LocalDate.of(year, month, day)
                        }
                    }
                } catch (_: Exception) {}
            }

            if (deadlineDate == null) return RENDAH

            val today = LocalDate.now()
            val selisihHari = ChronoUnit.DAYS.between(today, deadlineDate)

            return when {
                selisihHari < 0 -> TERLAMBAT
                selisihHari <= 1 -> TINGGI
                selisihHari in 2..3 -> SEDANG
                else -> RENDAH
            }
        }
    }
}

@Composable
fun TugasItem(
    tugas: Tugas,
    onStatusToggle: (Tugas) -> Unit,
    onEdit: (Tugas) -> Unit,
    onDelete: (Tugas) -> Unit,
    modifier: Modifier = Modifier
) {
    var showMenu by remember { mutableStateOf(false) }
    val isSelesai = tugas.status == "Selesai"
    val prioritas = remember(tugas.deadline) { PrioritasTugas.hitungPrioritas(tugas.deadline) }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onEdit(tugas) },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            // Icon Kotak di sebelah Kiri
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Kolom Teks Tengah (Judul, Matkul, Deadline + Badge)
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = tugas.namaTugas,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textDecoration = if (isSelesai) TextDecoration.LineThrough else TextDecoration.None,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                Text(
                    text = tugas.mataKuliah,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "Deadline: ${tugas.deadline}",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (!isSelesai) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(prioritas.containerColor)
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        ) {
                            Text(
                                text = prioritas.label,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = prioritas.textColor,
                                fontSize = 11.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.width(6.dp))

            // Sebelah Kanan: Checkbox & Menu Titik Tiga
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Checkbox(
                    checked = isSelesai,
                    onCheckedChange = { onStatusToggle(tugas) },
                    colors = CheckboxDefaults.colors(
                        checkedColor = MaterialTheme.colorScheme.primary,
                        uncheckedColor = MaterialTheme.colorScheme.outline
                    )
                )

                Box {
                    IconButton(
                        onClick = { showMenu = true },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "Menu Opsi",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Edit") },
                            leadingIcon = {
                                Icon(Icons.Default.Edit, contentDescription = null)
                            },
                            onClick = {
                                showMenu = false
                                onEdit(tugas)
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Hapus", color = MaterialTheme.colorScheme.error) },
                            leadingIcon = {
                                Icon(
                                    Icons.Default.Delete,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.error
                                )
                            },
                            onClick = {
                                showMenu = false
                                onDelete(tugas)
                            }
                        )
                    }
                }
            }
        }
    }
}