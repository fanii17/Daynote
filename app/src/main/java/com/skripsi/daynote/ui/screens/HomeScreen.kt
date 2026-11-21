
package com.skripsi.daynote.ui.screens

import android.app.Activity
import android.view.View
import android.widget.LinearLayout
import com.skripsi.daynote.R
import com.skripsi.daynote.ui.components.ProgressCard

class HomeScreen(activity: Activity) {

    val rootView: View =
        activity.layoutInflater.inflate(R.layout.activity_main, null)

    val activeTaskContainer: LinearLayout =
        rootView.findViewById(R.id.activeTaskContainer)

    val completedTaskContainer: LinearLayout =
        rootView.findViewById(R.id.completedTaskContainer)

    private val progressCard = ProgressCard(rootView)

    fun updateProgress(total: Int, selesai: Int) {
        progressCard.updateProgress(total, selesai)
    }
}
