package com.skripsi.daynote.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.MoreVert
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.data.entity.Kegiatan
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

// WARNA
private val Purple = Color(0xFF4F5CCB)
private val LightPurple = Color(0xFFE5E7FF)

// FORMAT TANGGAL
private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)

private fun dateString(calendar: Calendar): String {
    return dateFormat.format(calendar.time)
}

private fun displayDate(date: String): String {
    return try {
        val parsed = dateFormat.parse(date)
        SimpleDateFormat("dd MMM", Locale("id", "ID")).format(parsed!!)
    } catch (e: Exception) {
        date
    }
}

@Composable
fun KegiatanScreen(
    daftarKegiatan: List<Kegiatan>,
    onStatusChanged: (Kegiatan, Boolean) -> Unit,
    onDelete: (Kegiatan) -> Unit,
    onEdit: (Kegiatan) -> Unit,
    onTambahClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val today = remember {
        Calendar.getInstance()
    }

    var selectedDate by remember {
        mutableStateOf(dateString(today))
    }

    var displayedMonth by remember {
        mutableStateOf(
            Calendar.getInstance().apply {
                set(Calendar.DAY_OF_MONTH, 1)
            }
        )
    }

    var showSearch by remember {
        mutableStateOf(false)
    }

    var searchQuery by remember {
        mutableStateOf("")
    }

    val monthName = SimpleDateFormat(
        "MMMM yyyy",
        Locale("id", "ID")
    ).format(displayedMonth.time)

    val daysInMonth =
        displayedMonth.getActualMaximum(Calendar.DAY_OF_MONTH)

    val firstDay = displayedMonth.get(Calendar.DAY_OF_WEEK)

    val offset =
        (firstDay - Calendar.SUNDAY + 7) % 7

    val calendarDates =
        (0 until offset).map { null } +
                (1..daysInMonth).map { it }

    val todayString = dateString(today)

    val filteredActivities = daftarKegiatan.filter {
        it.namaKegiatan.contains(searchQuery, ignoreCase = true)
    }

    val selectedActivities = filteredActivities
        .filter { it.tanggal == selectedDate }
        .sortedBy { it.jamMulai }

    val tomorrow = remember(todayString) {
        Calendar.getInstance().apply {
            add(Calendar.DAY_OF_MONTH, 1)
        }
    }

    val tomorrowString = dateString(tomorrow)

    val isToday = selectedDate == todayString
    val isTomorrow = selectedDate == tomorrowString

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 14.dp)
    ) {

        // HEADER
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Kegiatan",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = {
                        showSearch = !showSearch
                        if (!showSearch) {
                            searchQuery = ""
                        }
                    }
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = "Cari",
                        tint = Purple
                    )
                }

                IconButton(
                    onClick = onTambahClick,
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = Purple,
                        contentColor = Color.White
                    )
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Add,
                        contentDescription = "Tambah kegiatan"
                    )
                }
            }
        }

        // PENCARIAN
        if (showSearch) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                placeholder = {
                    Text("Cari kegiatan...")
                },
                singleLine = true
            )
        }

        // KALENDER BULAN
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(12.dp)
            ) {

                // HEADER KALENDER
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    // BULAN SEBELUMNYA
                    IconButton(
                        onClick = {
                            displayedMonth =
                                (displayedMonth.clone() as Calendar).apply {
                                    add(Calendar.MONTH, -1)
                                }
                        }
                    ) {
                        Text(
                            text = "‹",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Purple
                        )
                    }

                    // NAMA BULAN
                    Text(
                        text = monthName.replaceFirstChar {
                            it.uppercase()
                        },
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    // BULAN BERIKUTNYA
                    IconButton(
                        onClick = {
                            displayedMonth =
                                (displayedMonth.clone() as Calendar).apply {
                                    add(Calendar.MONTH, 1)
                                }
                        }
                    ) {
                        Text(
                            text = "›",
                            style = MaterialTheme.typography.headlineMedium,
                            color = Purple
                        )
                    }
                }

                // NAMA HARI
                val weekdays = listOf(
                    "Min", "Sen", "Sel", "Rab",
                    "Kam", "Jum", "Sab"
                )

                Row(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    weekdays.forEach { day ->
                        Box(
                            modifier = Modifier.weight(1f),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = day,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // TANGGAL KALENDER
                calendarDates.chunked(7).forEach { week ->

                    Row(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        week.forEach { day ->

                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(36.dp),
                                contentAlignment = Alignment.Center
                            ) {

                                if (day != null) {

                                    val dayCalendar =
                                        displayedMonth.clone() as Calendar

                                    dayCalendar.set(
                                        Calendar.DAY_OF_MONTH,
                                        day
                                    )

                                    val date = dateString(dayCalendar)
                                    val selected = date == selectedDate

                                    Box(
                                        modifier = Modifier
                                            .size(30.dp)
                                            .background(
                                                color = if (selected) Purple
                                                else Color.Transparent,
                                                shape = CircleShape
                                            )
                                            .clickable {
                                                selectedDate = date
                                            },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = day.toString(),
                                            color = if (selected) Color.White
                                            else MaterialTheme.colorScheme.onSurface,
                                            fontWeight = if (selected) {
                                                FontWeight.Bold
                                            } else {
                                                FontWeight.Normal
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        repeat(7 - week.size) {
                            Spacer(
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // JUDUL DAFTAR KEGIATAN
        val sectionTitle = when {
            isToday -> "Hari Ini • ${displayDate(selectedDate)}"
            isTomorrow -> "Besok • ${displayDate(selectedDate)}"
            else -> displayDate(selectedDate)
        }

        Text(
            text = sectionTitle,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 6.dp)
        )

        // DAFTAR KEGIATAN
        if (selectedActivities.isEmpty()) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 30.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "▦",
                        color = Purple,
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Tidak ada kegiatan pada tanggal ini.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

        } else {

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                contentPadding = PaddingValues(bottom = 90.dp)
            ) {
                items(
                    items = selectedActivities,
                    key = { it.id }
                ) { kegiatan ->

                    KegiatanCalendarItem(
                        kegiatan = kegiatan,
                        onEdit = {
                            onEdit(kegiatan)
                        },
                        onDelete = {
                            onDelete(kegiatan)
                        },
                        onStatusChanged = { selesai ->
                            onStatusChanged(kegiatan, selesai)
                        }
                    )
                }
            }
        }
    }
}

// ITEM KEGIATAN
@Composable
private fun KegiatanCalendarItem(
    kegiatan: Kegiatan,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onStatusChanged: (Boolean) -> Unit
) {
    var menuExpanded by remember {
        mutableStateOf(false)
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onEdit()
            },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // IKON KEGIATAN
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .background(
                        LightPurple,
                        RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "▦",
                    color = Purple,
                    style = MaterialTheme.typography.headlineMedium
                )
            }

            // INFORMASI KEGIATAN
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 12.dp)
            ) {
                Text(
                    text = kegiatan.namaKegiatan,
                    fontWeight = FontWeight.SemiBold,
                    textDecoration = if (kegiatan.status == "Selesai") {
                        TextDecoration.LineThrough
                    } else {
                        TextDecoration.None
                    }
                )

                Text(
                    text = "${kegiatan.jamMulai} - ${kegiatan.jamSelesai}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                if (kegiatan.deskripsi.isNotBlank()) {
                    Text(
                        text = kegiatan.deskripsi,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // MENU KEGIATAN
            Box {
                IconButton(
                    onClick = {
                        menuExpanded = true
                    }
                ) {
                    Icon(
                        imageVector = Icons.Outlined.MoreVert,
                        contentDescription = "Menu kegiatan"
                    )
                }

                DropdownMenu(
                    expanded = menuExpanded,
                    onDismissRequest = {
                        menuExpanded = false
                    }
                ) {
                    DropdownMenuItem(
                        text = {
                            Text(
                                if (kegiatan.status == "Selesai") {
                                    "Tandai belum selesai"
                                } else {
                                    "Tandai selesai"
                                }
                            )
                        },
                        onClick = {
                            onStatusChanged(
                                kegiatan.status != "Selesai"
                            )
                            menuExpanded = false
                        }
                    )

                    DropdownMenuItem(
                        text = {
                            Text("Edit")
                        },
                        onClick = {
                            menuExpanded = false
                            onEdit()
                        }
                    )

                    DropdownMenuItem(
                        text = {
                            Text("Hapus")
                        },
                        onClick = {
                            menuExpanded = false
                            onDelete()
                        }
                    )
                }
            }
        }
    }
}