package com.example.hw1

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hw1.ui.HighScoreActivity
import com.google.android.material.button.MaterialButton

class MenuActivity : AppCompatActivity() {


    private lateinit var menu_BTN_slowMode : MaterialButton

    private lateinit var menu_BTN_fastMode : MaterialButton

    private lateinit var menu_BTN_sensorMode : MaterialButton

    private lateinit var menu_BTN_HighScoreTable : MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViews()
        initViews()
    }

    private fun initViews() {
        menu_BTN_slowMode.setOnClickListener {
            val intent = Intent(this, GameActivity::class.java)
            intent.putExtra("MODE", "SLOW")
            startActivity(intent)
        }
        menu_BTN_fastMode.setOnClickListener {
            val intent = Intent(this, GameActivity::class.java)
            intent.putExtra("MODE", "FAST")
            startActivity(intent)
        }
        menu_BTN_sensorMode.setOnClickListener {
            val intent = Intent(this, GameActivity::class.java)
            intent.putExtra("MODE", "SENSOR")
            startActivity(intent)
        }
        menu_BTN_HighScoreTable.setOnClickListener {
            val intent = Intent(this, HighScoreActivity::class.java)
            startActivity(intent)
        }
    }

    private fun findViews() {
        menu_BTN_slowMode = findViewById(R.id.menu_BTN_slowMode)
        menu_BTN_fastMode = findViewById(R.id.menu_BTN_fastMode)
        menu_BTN_sensorMode = findViewById(R.id.menu_BTN_sensorMode)
        menu_BTN_HighScoreTable = findViewById(R.id.menu_BTN_HighScoreTable)
    }


}