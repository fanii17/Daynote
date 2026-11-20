package com.skripsi.daynote.ui.screens

import android.app.Activity
import android.view.View
import android.widget.LinearLayout
import com.skripsi.daynote.R
import com.skripsi.daynote.ui.components.ProgressCard

class HomeScreen(activity: Activity) {

    val rootView: View =
        activity.layoutInflater.inflate(R.layout.activity_main, null)

    private val taskContainer: LinearLayout =
        rootView.findViewById(R.id.taskContainer)

    private val progressCard = ProgressCard(rootView)

    fun getTaskContainer(): LinearLayout {
        return taskContainer
    }

    fun updateProgress(total: Int, selesai: Int) {
        progressCard.updateProgress(total, selesai)
    }
}