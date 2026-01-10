package com.example.hw1.ui

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.hw1.R
import com.example.hw1.adapters.HighScoreAdapter
import com.example.hw1.interfaces.Callback_HighScoreClicked
import com.example.hw1.utilities.HighScoreDataManager
import androidx.fragment.app.Fragment


class HighScoreFragment : Fragment() {

    private lateinit var highScore_LST_scores : RecyclerView
    private var callback: Callback_HighScoreClicked? = null
    private lateinit var dataManager : HighScoreDataManager
    private lateinit var adapter: HighScoreAdapter




    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        var v: View = inflater.inflate(
            R.layout.fragment_high_score,
            container,
            false)
        findViews(v)
        initViews(v)
        return v
    }

    private fun initViews(v: View) {
        val top10 = dataManager.getTop10()

        adapter = HighScoreAdapter(top10) { highScore ->
            callback?.highScoreItemClicked(highScore.lat, highScore.lon)
        }


        highScore_LST_scores.layoutManager = LinearLayoutManager(requireContext())
        highScore_LST_scores.adapter = adapter

    }

    private fun findViews(v: View) {
        highScore_LST_scores= v.findViewById(R.id.highScore_LST_scores)
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)
        callback = context as? Callback_HighScoreClicked
        dataManager = HighScoreDataManager(context)
    }

    override fun onDetach() {
        super.onDetach()
        callback = null
    }

}