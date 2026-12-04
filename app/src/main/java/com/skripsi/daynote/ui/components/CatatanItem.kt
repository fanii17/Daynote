package com.skripsi.daynote.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.skripsi.daynote.data.entity.Catatan

@Composable
fun CatatanItem(
    catatan: Catatan,
    onClick: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    var menuTerbuka by remember {
        mutableStateOf(false)
    }

    val colors = MaterialTheme.colorScheme

    // ILUSTRASI THUMBNAIL
    val emoji = when {
        catatan.judul.contains("skripsi", true) -> "💡"
        catatan.judul.contains("ide", true) -> "🌱"
        catatan.judul.contains("kuliah", true) -> "📚"
        catatan.judul.contains("bisnis", true) -> "🚀"
        catatan.judul.contains("konten", true) -> "🪴"
        else -> "📝"
    }

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colors.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // THUMBNAIL
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(colors.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = emoji,
                    style = MaterialTheme.typography.headlineLarge
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // INFORMASI CATATAN
            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = catatan.judul,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = colors.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(5.dp))

                Text(
                    text = catatan.isi,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(7.dp))

                Text(
                    text = catatan.tanggal,
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.onSurfaceVariant
                )
            }

            // MENU TITIK TIGA
            Box {
                IconButton(
                    onClick = {
                        menuTerbuka = true
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "Menu Catatan",
                        tint = colors.onSurfaceVariant
                    )
                }

                DropdownMenu(
                    expanded = menuTerbuka,
                    onDismissRequest = {
                        menuTerbuka = false
                    }
                ) {

                    DropdownMenuItem(
                        text = {
                            Text("Edit")
                        },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = null
                            )
                        },
                        onClick = {
                            menuTerbuka = false
                            onEdit()
                        }
                    )

                    DropdownMenuItem(
                        text = {
                            Text("Hapus")
                        },
                        leadingIcon = {
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = null
                            )
                        },
                        onClick = {
                            menuTerbuka = false
                            onDelete()
                        }
                    )
                }
            }
        }
    }
}