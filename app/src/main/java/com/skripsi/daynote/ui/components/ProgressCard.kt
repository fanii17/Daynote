
package com.skripsi.daynote.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import kotlin.math.roundToInt

@Composable
fun ProgressCard(
    total: Int,
    selesai: Int,
    onTambahTugasClick: () -> Unit
) {
    val progress = if (total > 0) {
        selesai.toFloat() / total
    } else {
        0f
    }

    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = "${(progress * 100).roundToInt()}% Completed")

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier.fillMaxWidth(),
            color = Color(0xFF52785F),
            trackColor = Color(0xFFE8EFE8)
        )
    }
}
