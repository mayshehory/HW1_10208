package com.example.hw1.ui

import android.os.Bundle
import android.widget.FrameLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hw1.R
import com.example.hw1.interfaces.Callback_HighScoreClicked

class HighScoreActivity : AppCompatActivity() ,Callback_HighScoreClicked {

    private lateinit var main_FRAME_list: FrameLayout
    private lateinit var main_FRAME_map: FrameLayout

    private lateinit var mapFragment: MapFragment
    private lateinit var highScoreFragment: HighScoreFragment

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_high_score)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViews()
        initViews()
    }

    private fun initViews() {
        mapFragment = MapFragment()
        supportFragmentManager
            .beginTransaction()
            .add(R.id.main_FRAME_map,mapFragment)
            .commit()
        highScoreFragment = HighScoreFragment()
        supportFragmentManager
            .beginTransaction()
            .add(R.id.main_FRAME_list,highScoreFragment)
            .commit()
    }

    private fun findViews() {
        main_FRAME_map = findViewById(R.id.main_FRAME_map)

        main_FRAME_list = findViewById(R.id.main_FRAME_list)
    }

    override fun highScoreItemClicked(lat: Double, lon: Double) {
        mapFragment.zoom(lat, lon)
    }

}