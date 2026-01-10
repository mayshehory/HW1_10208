package com.example.hw1

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.hw1.interfaces.Callback_MoveCallback
import com.example.hw1.logic.GameManager
import com.example.hw1.model.HighScore
import com.example.hw1.utilities.Constants
import com.example.hw1.utilities.GameLocationManager
import com.example.hw1.utilities.HighScoreDataManager
import com.example.hw1.utilities.MoveDetector
import com.example.hw1.utilities.SignalManager
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textview.MaterialTextView
import com.example.hw1.interfaces.Callback_LocationChanged
import com.example.hw1.utilities.SoundPlayer


class GameActivity : AppCompatActivity() {

    private lateinit var main_FAB_left: FloatingActionButton
    private lateinit var main_FAB_right: FloatingActionButton
    private lateinit var main_IMG_hearts: Array<AppCompatImageView>
    private lateinit var main_IMG_hunters: Array<AppCompatImageView>
    private lateinit var main_IMG_vampires: Array<Array<AppCompatImageView>>
    private lateinit var main_IMG_coins: Array<Array<AppCompatImageView>>
    private lateinit var main_LBL_score: MaterialTextView
    private lateinit var main_LBL_distance: MaterialTextView
    private lateinit var gameManager: GameManager
    private lateinit var moveDetector: MoveDetector
    private lateinit var highScoreDataManager: HighScoreDataManager
    private lateinit var gameLocationManager: GameLocationManager
    private lateinit var soundPlayer: SoundPlayer
    private var lastLat: Double = 0.0
    private var lastLon: Double = 0.0

    private var lifeCount = 0
    private var gameRunning = false
    private var isSensorMode = false


    private var delay = Constants.Timer.SLOW_DELAY

    private val handler = Handler(Looper.getMainLooper())
    private val runnable = object : Runnable {
        override fun run() {
            val isHit = gameManager.updateGameStep()

            if (isHit) {
                SignalManager.getInstance().toast("Crash💥", SignalManager.ToastLength.SHORT)
                SignalManager.getInstance().vibrate(SignalManager.VibrateLength.SHORT.length)
                soundPlayer.playSound(R.raw.hit)
            }

            refreshUI()

            if (gameManager.isGameOver) {
                stopGame()
            } else {
                handler.postDelayed(this, delay)
            }
        }
    }

    private val locationPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
            val fineGranted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true
            val coarseGranted = permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true

            if (fineGranted || coarseGranted) {
                gameLocationManager.start()
            }
        }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_game)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        findViews()
        initGameVariables()
        applyMode()
        initViews()
        startGame()
    }

    private fun applyMode() {
        val mode = intent.getStringExtra("MODE")
        when (mode) {
            "SLOW" -> {
                playGameWithButtons()
            }

            "FAST" -> {
                delay = Constants.Timer.FAST_DELAY
                playGameWithButtons()
            }

            "SENSOR" -> {
                isSensorMode = true
                main_FAB_left.visibility = View.INVISIBLE
                main_FAB_right.visibility = View.INVISIBLE
                playGameWithSensors()
            }

            else -> {
                playGameWithButtons()
            }
        }
    }

    private fun initGameVariables() {
        SignalManager.init(this)
        highScoreDataManager = HighScoreDataManager(this)
        gameLocationManager = GameLocationManager(this, object : Callback_LocationChanged {
            override fun onLocationChanged(lat: Double, lon: Double) {
                lastLat = lat
                lastLon = lon
            }
        })
        soundPlayer = SoundPlayer(this)
        lifeCount = main_IMG_hearts.size
        gameManager = GameManager(lifeCount)
    }

    private fun findViews() {
        main_FAB_left = findViewById(R.id.main_FAB_left)
        main_FAB_right = findViewById(R.id.main_FAB_right)
        main_LBL_score = findViewById(R.id.main_LBL_score)
        main_LBL_distance = findViewById(R.id.main_LBL_distance)

        main_IMG_vampires = arrayOf(
            arrayOf(
                findViewById(R.id.main_IMG_vampire00),
                findViewById(R.id.main_IMG_vampire01),
                findViewById(R.id.main_IMG_vampire02),
                findViewById(R.id.main_IMG_vampire03),
                findViewById(R.id.main_IMG_vampire04)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_vampire10),
                findViewById(R.id.main_IMG_vampire11),
                findViewById(R.id.main_IMG_vampire12),
                findViewById(R.id.main_IMG_vampire13),
                findViewById(R.id.main_IMG_vampire14)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_vampire20),
                findViewById(R.id.main_IMG_vampire21),
                findViewById(R.id.main_IMG_vampire22),
                findViewById(R.id.main_IMG_vampire23),
                findViewById(R.id.main_IMG_vampire24)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_vampire30),
                findViewById(R.id.main_IMG_vampire31),
                findViewById(R.id.main_IMG_vampire32),
                findViewById(R.id.main_IMG_vampire33),
                findViewById(R.id.main_IMG_vampire34)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_vampire40),
                findViewById(R.id.main_IMG_vampire41),
                findViewById(R.id.main_IMG_vampire42),
                findViewById(R.id.main_IMG_vampire43),
                findViewById(R.id.main_IMG_vampire44)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_vampire50),
                findViewById(R.id.main_IMG_vampire51),
                findViewById(R.id.main_IMG_vampire52),
                findViewById(R.id.main_IMG_vampire53),
                findViewById(R.id.main_IMG_vampire54)
            )
        )

        main_IMG_coins = arrayOf(
            arrayOf(
                findViewById(R.id.main_IMG_coin00),
                findViewById(R.id.main_IMG_coin01),
                findViewById(R.id.main_IMG_coin02),
                findViewById(R.id.main_IMG_coin03),
                findViewById(R.id.main_IMG_coin04)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_coin10),
                findViewById(R.id.main_IMG_coin11),
                findViewById(R.id.main_IMG_coin12),
                findViewById(R.id.main_IMG_coin13),
                findViewById(R.id.main_IMG_coin14)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_coin20),
                findViewById(R.id.main_IMG_coin21),
                findViewById(R.id.main_IMG_coin22),
                findViewById(R.id.main_IMG_coin23),
                findViewById(R.id.main_IMG_coin24)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_coin30),
                findViewById(R.id.main_IMG_coin31),
                findViewById(R.id.main_IMG_coin32),
                findViewById(R.id.main_IMG_coin33),
                findViewById(R.id.main_IMG_coin34)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_coin40),
                findViewById(R.id.main_IMG_coin41),
                findViewById(R.id.main_IMG_coin42),
                findViewById(R.id.main_IMG_coin43),
                findViewById(R.id.main_IMG_coin44)
            ),
            arrayOf(
                findViewById(R.id.main_IMG_coin50),
                findViewById(R.id.main_IMG_coin51),
                findViewById(R.id.main_IMG_coin52),
                findViewById(R.id.main_IMG_coin53),
                findViewById(R.id.main_IMG_coin54)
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
            findViewById(R.id.main_IMG_hunter2),
            findViewById(R.id.main_IMG_hunter3),
            findViewById(R.id.main_IMG_hunter4)
        )
    }

    private fun initViews() {
        gameManager.resetGame()
        refreshUI()
    }

    private fun playGameWithButtons() {
        main_FAB_left.setOnClickListener {
            gameManager.moveLeft()
            refreshUI()
        }

        main_FAB_right.setOnClickListener {
            gameManager.moveRight()
            refreshUI()
        }

    }

    private fun playGameWithSensors() {
        moveDetector = MoveDetector(this, object : Callback_MoveCallback {
            override fun moveRight() {
                gameManager.moveRight()
                refreshUI()
            }

            override fun moveLeft() {
                gameManager.moveLeft()
                refreshUI()
            }

            override fun speedChanged(factor: Float) {
                delay = when (factor) {
                    1.0f -> 250L
                    0.75f -> 400L
                    0.5f -> 600L
                    0.25f -> 800L
                    else -> 900L
                }
            }
        })
    }

    private fun startGame() {
        if (!gameRunning) {
            gameRunning = true
            requestLocationPermissionIfNeeded()
            handler.postDelayed(runnable, delay)
        }
    }

    private fun stopGame() {
        SignalManager
            .getInstance()
            .toast(
                "💀 Game Over",
                SignalManager.ToastLength.LONG
            )
        soundPlayer.playSound(R.raw.game_over)

        SignalManager
            .getInstance()
            .vibrate(SignalManager.VibrateLength.LONG.length)
        handler.removeCallbacks(runnable)
        gameRunning = false
        gameLocationManager.stop()

        if (isSensorMode) {
            moveDetector.stop()
        }


        val finalScore = gameManager.score
        val editText = EditText(this)
        AlertDialog.Builder(this)
            .setTitle("Game Over!")
            .setMessage("Enter your name to save your score of $finalScore")
            .setView(editText)
            .setPositiveButton("Save") { _, _ ->
                val name = editText.text.toString().trim().ifBlank { "Player" }
                val hs = HighScore.Builder()
                    .score(finalScore)
                    .name(name)
                    .lat(lastLat)
                    .lon(lastLon)
                    .build()

                highScoreDataManager.addScore(hs)
                startActivity(Intent(this, MenuActivity::class.java))
                finish()
            }
            .setNegativeButton("Cancel") { _, _ ->
                startActivity(Intent(this, MenuActivity::class.java))
                finish()
            }
            .setCancelable(false)
            .show()
    }

    private fun refreshUI() {

        main_LBL_distance.text = "${gameManager.distance}M"
        main_LBL_score.text = gameManager.score.toString()
        for (i in 0 until gameManager.rows) {
            for (j in 0 until gameManager.cols) {
                val item: Int = gameManager.getItemAt(i, j)
                when (item) {
                    1 -> {
                        main_IMG_vampires[i][j].visibility = View.VISIBLE
                        main_IMG_coins[i][j].visibility = View.INVISIBLE
                    }

                    2 -> {
                        main_IMG_vampires[i][j].visibility = View.INVISIBLE
                        main_IMG_coins[i][j].visibility = View.VISIBLE
                    }

                    else -> {
                        main_IMG_vampires[i][j].visibility = View.INVISIBLE
                        main_IMG_coins[i][j].visibility = View.INVISIBLE
                    }
                }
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

    private fun requestLocationPermissionIfNeeded() {
        val fineGranted =
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) ==
                    PackageManager.PERMISSION_GRANTED

        val coarseGranted =
            ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) ==
                    PackageManager.PERMISSION_GRANTED

        if (fineGranted || coarseGranted) {
            gameLocationManager.start()
        } else {
            locationPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }


    override fun onResume() {
        super.onResume()
        if (isSensorMode) moveDetector.start()
    }

    override fun onPause() {
        super.onPause()
        if (isSensorMode) moveDetector.stop()
    }
}




