package com.example.project_hydration_reminder

import android.os.Bundle
import android.widget.Button
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

// Angelo Burke
// 4.5 Course Project
// June 7, 2026
class Project_Settings : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_project_settings)
        val switchNotifications =
            findViewById<Switch>(R.id.switchNotifications)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnBack = findViewById<Button>(R.id.btnBack)
        val sharedPref =
            getSharedPreferences("HydrationData", MODE_PRIVATE)
        switchNotifications.isChecked =
            sharedPref.getBoolean("notifications", true)
        btnSave.setOnClickListener {
            val editor = sharedPref.edit()
            editor.putBoolean(
                "notifications",
                switchNotifications.isChecked
            )
            editor.apply()
            Toast.makeText(
                this,
                "Settings Saved",
                Toast.LENGTH_SHORT
            ).show()
        }
        btnBack.setOnClickListener {
            finish()
        }
    }
}