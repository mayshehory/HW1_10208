package com.example.hw1.utilities

import android.content.Context
import com.example.hw1.model.HighScore
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class HighScoreDataManager(context : Context) {
    private val sp = SharedPreferencesManager(context)
    private val gson = Gson()

    private val KEY_HIGH_SCORES = "KEY_HIGH_SCORES"

    fun loadScores(): MutableList<HighScore> {
        val json = sp.getString(KEY_HIGH_SCORES, "[]")
        val type = object : TypeToken<MutableList<HighScore>>() {}.type
        return gson.fromJson(json, type) ?: mutableListOf()
    }

    fun addScore(score: HighScore) {
        val scores = loadScores()
        scores.add(score)
        sp.putString(KEY_HIGH_SCORES, gson.toJson(scores))
    }

    fun getTop10(): List<HighScore> {
        val top10 = loadScores()
            .sortedByDescending { it.score }
            .take(10)
        return top10
    }
}