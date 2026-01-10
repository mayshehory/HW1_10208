package com.example.hw1.model

data class HighScore private constructor(
    val score: Int,
    val name: String,
    val lat: Double,
    val lon: Double
) {
    class Builder(
        var score: Int = 0,
        var name: String = "",
        var lat: Double = 0.0,
        var lon: Double = 0.0
    ) {
        fun score(score: Int) = apply { this.score = score }
        fun name(name: String) = apply { this.name = name }
        fun lat(lat: Double) = apply { this.lat = lat }
        fun lon(lon: Double) = apply { this.lon = lon }

        fun build() = HighScore(
            score,
            name,
            lat,
            lon
        )
    }
}