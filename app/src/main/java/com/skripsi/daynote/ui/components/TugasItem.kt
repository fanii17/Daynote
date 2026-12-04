package com.skripsi.daynote.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.data.entity.Tugas
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale

private val Purple = Color(0xFF4F5CCB)

// PERHITUNGAN PRIORITAS
enum class PrioritasTugas(val label: String) {
    TINGGI("Tinggi"),
    SEDANG("Sedang"),
    RENDAH("Rendah"),
    TERLAMBAT("Terlambat");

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
                } catch (_: Exception) {
                }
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
                } catch (_: Exception) {
                }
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

// KARTU ITEM TUGAS
@Composable
fun TugasItem(
    tugas: Tugas,
    onStatusToggle: (Tugas) -> Unit,
    onEdit: (Tugas) -> Unit,
    onDelete: (Tugas) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    var showMenu by remember { mutableStateOf(false) }

    val isSelesai = tugas.status == "Selesai"

    val prioritas = remember(tugas.deadline) {
        PrioritasTugas.hitungPrioritas(tugas.deadline)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable {
                onEdit(tugas)
            },
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 1.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // CHECKBOX
            Checkbox(
                checked = isSelesai,
                onCheckedChange = {
                    onStatusToggle(tugas)
                },
                colors = CheckboxDefaults.colors(
                    checkedColor = colors.primary,
                    uncheckedColor = colors.outline,
                    checkmarkColor = colors.onPrimary
                )
            )

            Spacer(modifier = Modifier.width(6.dp))

            // INFORMASI TUGAS
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = tugas.namaTugas,
                    fontWeight = FontWeight.SemiBold,
                    color = if (isSelesai) {
                        colors.onSurfaceVariant
                    } else {
                        colors.onSurface
                    },
                    textDecoration = if (isSelesai) {
                        TextDecoration.LineThrough
                    } else {
                        TextDecoration.None
                    },
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Text(
                    text = if (isSelesai) {
                        "Selesai • ${tugas.deadline}"
                    } else {
                        "Deadline: ${tugas.deadline}"
                    },
                    color = colors.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1
                )

                if (!isSelesai && tugas.mataKuliah.isNotBlank()) {
                    Text(
                        text = tugas.mataKuliah,
                        color = colors.onSurfaceVariant,
                        style = MaterialTheme.typography.labelSmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // BOOKMARK PRIORITAS
            if (!isSelesai) {
                Canvas(
                    modifier = Modifier.size(width = 16.dp, height = 21.dp)
                ) {
                    val bookmarkPath = Path().apply {
                        moveTo(0f, 0f)
                        lineTo(size.width, 0f)
                        lineTo(size.width, size.height)
                        lineTo(size.width / 2f, size.height * 0.72f)
                        lineTo(0f, size.height)
                        close()
                    }

                    drawPath(
                        path = bookmarkPath,
                        color = when (prioritas) {
                            PrioritasTugas.TERLAMBAT -> Color(0xFFE57373)
                            PrioritasTugas.TINGGI -> colors.primary
                            PrioritasTugas.SEDANG -> Color(0xFF8B7BD8)
                            PrioritasTugas.RENDAH -> Color(0xFFB5B1D9)
                        }
                    )
                }
            }

            // MENU EDIT DAN HAPUS
            Box {
                IconButton(
                    onClick = {
                        showMenu = true
                    },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Menu Tugas",
                        tint = colors.onSurfaceVariant
                    )
                }

                DropdownMenu(
                    expanded = showMenu,
                    onDismissRequest = {
                        showMenu = false
                    }
                ) {
                    DropdownMenuItem(
                        text = {
                            Text("Edit")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Edit,
                                contentDescription = null,
                                tint = colors.primary
                            )
                        },
                        onClick = {
                            showMenu = false
                            onEdit(tugas)
                        }
                    )

                    DropdownMenuItem(
                        text = {
                            Text(
                                "Hapus",
                                color = colors.error
                            )
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = null,
                                tint = colors.error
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