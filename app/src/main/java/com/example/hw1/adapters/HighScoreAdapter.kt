package com.example.hw1.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.hw1.R
import com.example.hw1.model.HighScore

class HighScoreAdapter(
    private val scores : List<HighScore>,
    private val onItemClick: (HighScore) -> Unit
    ) : RecyclerView.Adapter<HighScoreAdapter.ScoreViewHolder>() {

    private val topScores = scores
        .sortedByDescending { it.score }
        .take(10)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ScoreViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_high_score, parent, false)

        return ScoreViewHolder(view)
    }

    override fun onBindViewHolder(holder: ScoreViewHolder, position: Int) {
       val item = topScores[position]
        holder.item_LBL_rank.text = (position+1).toString()
        holder.item_LBL_name.text = item.name
        holder.item_LBL_score.text = item.score.toString()

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int {
        return topScores.size
    }

    inner class ScoreViewHolder(v : View) : RecyclerView.ViewHolder(v) {

        val item_LBL_rank = v.findViewById<TextView>(R.id.item_LBL_rank)
        val item_LBL_name = v.findViewById<TextView>(R.id.item_LBL_name)
        val item_LBL_score = v.findViewById<TextView>(R.id.item_LBL_score)
    }
}