package com.example.hw1.utilities

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.example.hw1.interfaces.Callback_MoveCallback

class MoveDetector(context: Context, private val moveCallBack: Callback_MoveCallback?) {

    private val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
    private val sensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER) as Sensor
    private lateinit var sensorEventListener: SensorEventListener
    private var timestamp: Long = 0L

    init{
        initEventListener()
    }

    private fun initEventListener() {
        sensorEventListener = object: SensorEventListener {
            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {
                //pass
            }

            override fun onSensorChanged(event: SensorEvent) {
                val x = event.values[0]
                val y = event.values[1]

                calculateMove(x)
                calculateSpeed(y)
            }

            private fun calculateSpeed(y: Float) {
                when {
                    y <= -6.0f -> moveCallBack?.speedChanged(1.0f)
                    y <= -4.0f -> moveCallBack?.speedChanged(0.75f)
                    y >= 6.0f -> moveCallBack?.speedChanged(0.0f)
                    y >= 4.0f -> moveCallBack?.speedChanged(0.25f)
                    else -> moveCallBack?.speedChanged(0.5f)
                }
            }

            private fun calculateMove(x: Float) {
                if(System.currentTimeMillis() - timestamp >= 250){

                    timestamp = System.currentTimeMillis()
                    if (x >= 4.0) {
                        moveCallBack?.moveRight()
                    } else if (x>=-4.0){
                        moveCallBack?.moveLeft()
                    }
                }
            }
        }
    }

    fun stop() {
        sensorManager
            .unregisterListener(
                sensorEventListener,
                sensor
            )
    }

    fun start() {
        sensorManager
            .registerListener(
                sensorEventListener,
                sensor,
                SensorManager.SENSOR_DELAY_NORMAL
            )
    }
}