package com.example.project_hydration_reminder

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

// Angelo Burke
// 4.5 Course Project
// June 7, 2026
class MainActivity : AppCompatActivity() {
    private var cups = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val txtCups = findViewById<TextView>(R.id.txtCups)
        val btnAddWater = findViewById<Button>(R.id.btnAddWater)
        val btnSettings = findViewById<Button>(R.id.btnSettings)
        val btnProgress = findViewById<Button>(R.id.btnProgress)
        val sharedPref = getSharedPreferences("HydrationData", MODE_PRIVATE)
        cups = sharedPref.getInt("cups", 0)
        txtCups.text = "$cups/8 Cups"
        btnAddWater.setOnClickListener {
            if (cups < 8) {
                cups++
                txtCups.text = "$cups/8 Cups"
                val editor = sharedPref.edit()
                editor.putInt("cups", cups)
                editor.apply()
            }
        }
        btnSettings.setOnClickListener {
            startActivity(Intent(this, Project_Settings::class.java))
        }
        btnProgress.setOnClickListener {
            startActivity(Intent(this, Project_Progress::class.java))
        }
    }
}