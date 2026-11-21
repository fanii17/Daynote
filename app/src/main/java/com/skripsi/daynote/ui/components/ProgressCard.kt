
package com.skripsi.daynote.ui.components

import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import com.skripsi.daynote.R
import kotlin.math.roundToInt

class ProgressCard(view: View) {

    private val tvProgress: TextView =
        view.findViewById(R.id.tvProgress)

    private val progressBar: ProgressBar =
        view.findViewById(R.id.progressBar)

    fun updateProgress(total: Int, selesai: Int) {
        val progress = if (total > 0) {
            (selesai * 100.0 / total).roundToInt()
        } else {
            0
        }

        tvProgress.text = "$progress% Completed"
        progressBar.progress = progress
    }
}
