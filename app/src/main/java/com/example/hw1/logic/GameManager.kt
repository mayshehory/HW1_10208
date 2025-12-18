package com.example.hw1.logic

import com.example.hw1.utillities.Constants

class GameManager(private var lifeCount: Int) {

     var currentCol = 1
        private set
    val rows = Constants.Game.ROWS
    val cols = Constants.Game.COLS

    val grid = Array(rows) { IntArray(cols) }

    var crashes = 0
        private set

    val isGameOver: Boolean
        get() = crashes >= lifeCount

    private var stepsUntilNextVampire = 1

    private fun randomNextVampire(): Int {
        return (1..4).random()
    }

    fun moveLeft() {
        if (currentCol > 0) {
            currentCol--
        }
    }


    fun moveRight() {
        if (currentCol < 2) {
            currentCol++
        }
    }

    fun resetGame() {
        cleanGrid()
        stepsUntilNextVampire = 2
        currentCol= 1
        crashes = 0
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
        }
        return false
    }

    fun updateGameStep(): Boolean{
        val hit = checkIfCrashed()

        for(i in rows-1 downTo 1){
            for(j in 0 until cols){
                grid[i][j]=grid[i-1][j]
            }
        }

        for (j in 0 until cols) grid[0][j] = 0

        stepsUntilNextVampire--

        if (stepsUntilNextVampire == 0) {
            val randomCol = (0 until cols).random()
            grid[0][randomCol] = 1
            stepsUntilNextVampire = randomNextVampire()
        }

        return hit
    }

    fun getItemAt(row: Int, col: Int): Int = grid[row][col]

}
