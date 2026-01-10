package com.example.hw1.logic

import com.example.hw1.utilities.Constants

class GameManager(private var lifeCount: Int) {

     var currentCol = 2
        private set
    val rows = Constants.Game.ROWS
    val cols = Constants.Game.COLS

    val grid = Array(rows) { IntArray(cols) }

    var crashes = 0
        private set

    var score = 0
        private set

    var distance = 0
        private set

    val isGameOver: Boolean
        get() = crashes >= lifeCount

    private var stepsUntilNextItem = 1

    private fun randomNextItem(): Int {
        return (1..4).random()
    }

    fun moveLeft() {
        if (currentCol > 0) {
            currentCol--
        }
    }


    fun moveRight() {
        if (currentCol < cols-1) {
            currentCol++
        }
    }

    fun resetGame() {
        cleanGrid()
        stepsUntilNextItem = 2
        currentCol= 2
        crashes = 0
        score = 0
    }

    private fun cleanGrid() {
        for(i in 0 until rows){
            for(j in 0 until cols){
                grid[i][j]=0;
            }
        }
    }

    fun loseLife(){
        if(isGameOver){
            resetGame()
        } else {
            crashes++
        }
    }

    fun checkIfCrashed(): Boolean {
        if(grid[rows-1][currentCol]==1){
            loseLife()
            return true
        } else if (grid[rows-1][currentCol]==2){
            score ++
        }
        return false
    }


    fun updateGameStep(): Boolean{
        val hit = checkIfCrashed()
        distance++

        for(i in rows-1 downTo 1){
            for(j in 0 until cols){
                grid[i][j]=grid[i-1][j]
            }
        }

        for (j in 0 until cols) grid[0][j] = 0

        stepsUntilNextItem--

        if (stepsUntilNextItem == 0) {
            val randomCol = (0 until cols).random()
            grid[0][randomCol] = (1..2).random()
            stepsUntilNextItem = randomNextItem()
        }

        return hit
    }

    fun getItemAt(row: Int, col: Int): Int = grid[row][col]

}
