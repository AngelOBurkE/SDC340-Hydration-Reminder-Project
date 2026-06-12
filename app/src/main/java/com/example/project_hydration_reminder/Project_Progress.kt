package com.example.project_hydration_reminder

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// Angelo Burke
// 4.5 Course Project
// June 7, 2026
class Project_Progress : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_project_progress)
        val txtToday =
            findViewById<TextView>(R.id.txtToday)
        val txtWeekly =
            findViewById<TextView>(R.id.txtWeekly)
        val btnBack =
            findViewById<Button>(R.id.btnBack)
        val sharedPref =
            getSharedPreferences("HydrationData", MODE_PRIVATE)
        val cups =
            sharedPref.getInt("cups", 0)
        txtToday.text = "Today: $cups Cups"
        val weeklyAverage = cups * 7
        txtWeekly.text =
            "Weekly Average:\n$weeklyAverage Cups"
        btnBack.setOnClickListener {
            finish()
        }
    }
}