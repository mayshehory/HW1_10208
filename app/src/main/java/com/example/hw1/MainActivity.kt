package com.example.hw1

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hw1.logic.GameManager
import com.example.hw1.utillities.Constants
import com.example.hw1.utillities.SignalManager
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var main_FAB_left: FloatingActionButton
    private lateinit var main_FAB_right: FloatingActionButton
    private lateinit var main_IMG_hearts: Array<AppCompatImageView>
    private lateinit var main_IMG_hunters: Array<AppCompatImageView>
    private lateinit var main_IMG_vampires: Array<Array<AppCompatImageView>>
    private lateinit var gameManager: GameManager
    private var lifeCount = 0
    private var gameRunning = false

    private val handler = Handler(Looper.getMainLooper())
    private val runnable = object : Runnable {
        override fun run() {
            val isHit = gameManager.updateGameStep()

            if (isHit) {
                SignalManager.getInstance().toast("Crash💥", SignalManager.ToastLength.SHORT)
                SignalManager.getInstance().vibrate(SignalManager.VibrateLength.SHORT.length)
            }

            refreshUI()

            if (gameManager.isGameOver) {
                stopGame()
            } else {
                handler.postDelayed(this, Constants.Timer.DELAY)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        SignalManager.init(this)

        findViews()
        lifeCount = main_IMG_hearts.size
        gameManager = GameManager(lifeCount)
        initViews()
        startGame()
    }

    private fun findViews() {
        main_FAB_left = findViewById(R.id.main_FAB_left)
        main_FAB_right = findViewById(R.id.main_FAB_right)

        main_IMG_vampires = arrayOf(
            arrayOf(
                findViewById(R.id.main_IMG_vampire00),
                findViewById(R.id.main_IMG_vampire01),
                findViewById(R.id.main_IMG_vampire02)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_vampire10),
                findViewById(R.id.main_IMG_vampire11),
                findViewById(R.id.main_IMG_vampire12)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_vampire20),
                findViewById(R.id.main_IMG_vampire21),
                findViewById(R.id.main_IMG_vampire22)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_vampire30),
                findViewById(R.id.main_IMG_vampire31),
                findViewById(R.id.main_IMG_vampire32)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_vampire40),
                findViewById(R.id.main_IMG_vampire41),
                findViewById(R.id.main_IMG_vampire42)
            )
        )

        main_IMG_hearts = arrayOf(
            findViewById(R.id.main_IMG_heart0),
            findViewById(R.id.main_IMG_heart1),
            findViewById(R.id.main_IMG_heart2)
        )

        main_IMG_hunters = arrayOf(
            findViewById(R.id.main_IMG_hunter0),
            findViewById(R.id.main_IMG_hunter1),
            findViewById(R.id.main_IMG_hunter2)
        )
    }

    private fun initViews() {
        gameManager.resetGame()
        playGame()
        refreshUI()
    }

    private fun playGame() {
        main_FAB_left.setOnClickListener {
            gameManager.moveLeft()
            refreshUI()
        }

        main_FAB_right.setOnClickListener {
            gameManager.moveRight()
            refreshUI()
        }

    }

    private fun startGame() {
        if (!gameRunning) {
            gameRunning = true
            handler.postDelayed(runnable, Constants.Timer.DELAY)
        }
    }

    private fun stopGame() {
        SignalManager
            .getInstance()
            .toast(
                "💀 Game Over",
                SignalManager.ToastLength.LONG
            )

        SignalManager
            .getInstance()
            .vibrate(SignalManager.VibrateLength.LONG.length)
        handler.removeCallbacks(runnable)
        gameRunning = false

        resetTheGame()

    }

    private fun refreshUI() {
        for (i in 0 until gameManager.rows) {
            for (j in 0 until gameManager.cols) {
                main_IMG_vampires[i][j].visibility =
                    if (gameManager.getItemAt(i, j) == 1) View.VISIBLE else View.INVISIBLE
            }
        }
        for (i in 0 until gameManager.cols) {
            main_IMG_hunters[i].visibility =
                if (i == gameManager.currentCol) View.VISIBLE else View.INVISIBLE
        }

        for (i in 0 until lifeCount) {
            main_IMG_hearts[i].visibility =
                if (i < gameManager.crashes) View.INVISIBLE else View.VISIBLE
        }
    }



    private fun resetTheGame() {
        gameManager.resetGame()
        startGame()
    }
}
