package com.example.hw1.utilities

import android.annotation.SuppressLint
import android.content.Context
import android.os.Looper
import com.google.android.gms.location.LocationRequest
import com.example.hw1.interfaces.Callback_LocationChanged
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority

class GameLocationManager (
    context: Context,
    private val callback: Callback_LocationChanged
    ) {
        private val fusedLocationClient: FusedLocationProviderClient =
            LocationServices.getFusedLocationProviderClient(context)

        private var lastLat: Double = 0.0
        private var lastLon: Double = 0.0

        private val locationCallback = object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                val loc = result.lastLocation ?: return
                lastLat = loc.latitude
                lastLon = loc.longitude
                callback.onLocationChanged(lastLat, lastLon)
            }
        }

        @SuppressLint("MissingPermission")
        fun start() {
            val request = LocationRequest.Builder(
                Priority.PRIORITY_HIGH_ACCURACY,
                2000L
            ).build()

            fusedLocationClient.requestLocationUpdates(
                request,
                locationCallback,
                Looper.getMainLooper()
            )
        }

        fun stop() {
            fusedLocationClient.removeLocationUpdates(locationCallback)
        }

        fun getLastLat(): Double = lastLat
        fun getLastLon(): Double = lastLon


}