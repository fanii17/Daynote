package com.skripsi.daynote.ui.components

import android.graphics.BitmapFactory
import android.net.Uri
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

private val AvatarColors = listOf(
    Color(0xFFDCE8D7),
    Color(0xFFEADFD0),
    Color(0xFFDDE7E8),
    Color(0xFFE9DDE5),
    Color(0xFFE9E8D8)
)

@Composable
fun ProfileAvatar(
    photoUri: String,
    name: String,
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    colorIndex: Int = 0
) {
    val context = LocalContext.current

    var imageBitmap by remember(photoUri) {
        mutableStateOf<androidx.compose.ui.graphics.ImageBitmap?>(null)
    }

    LaunchedEffect(photoUri) {
        imageBitmap = if (photoUri.isBlank()) {
            null
        } else {
            withContext(Dispatchers.IO) {
                runCatching {
                    context.contentResolver
                        .openInputStream(Uri.parse(photoUri))
                        ?.use { stream ->
                            BitmapFactory.decodeStream(stream)?.asImageBitmap()
                        }
                }.getOrNull()
            }
        }
    }

    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(
                AvatarColors[colorIndex.coerceIn(AvatarColors.indices)]
            ),
        contentAlignment = Alignment.Center
    ) {
        if (imageBitmap != null) {
            Image(
                bitmap = imageBitmap!!,
                contentDescription = "Foto profil $name",
                modifier = Modifier.matchParentSize(),
                contentScale = ContentScale.Crop
            )
        } else if (name.isNotBlank()) {
            Text(
                text = name.trim().first().uppercase(),
                color = Color(0xFF405442),
                style = MaterialTheme.typography.titleLarge
            )
        } else {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Foto profil",
                tint = Color(0xFF405442)
            )
        }
    }
}