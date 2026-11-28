package com.zonibil.tictactoe

enum class Mark { X, O }
enum class Mode { LOCAL, COMPUTER }
enum class Result { X_WINS, O_WINS, DRAW }

data class Game(
    val board: List<Mark?> = List(9) { null },
    val turn: Mark = Mark.X,
    val result: Result? = null,
    val xScore: Int = 0,
    val oScore: Int = 0,
    val draws: Int = 0,
    val mode: Mode = Mode.LOCAL,
) {
    fun play(index: Int): Game {
        if (index !in board.indices || board[index] != null || result != null) return this
        val afterMove = move(index)
        return if (mode == Mode.COMPUTER && afterMove.result == null) {
            afterMove.move(afterMove.computerMove())
        } else {
            afterMove
        }
    }

    fun resetBoard(): Game = copy(board = List(9) { null }, turn = Mark.X, result = null)

    fun resetScores(): Game = copy(xScore = 0, oScore = 0, draws = 0)

    fun changeMode(newMode: Mode): Game =
        if (mode == newMode) this else resetBoard().copy(mode = newMode)

    private fun move(index: Int): Game {
        val nextBoard = board.toMutableList().apply { this[index] = turn }
        val nextResult = resultFor(nextBoard)
        return copy(
            board = nextBoard,
            turn = if (turn == Mark.X) Mark.O else Mark.X,
            result = nextResult,
            xScore = xScore + if (nextResult == Result.X_WINS) 1 else 0,
            oScore = oScore + if (nextResult == Result.O_WINS) 1 else 0,
            draws = draws + if (nextResult == Result.DRAW) 1 else 0,
        )
    }

    private fun computerMove(): Int {
        val empty = board.indices.filter { board[it] == null }
        fun winningMove(mark: Mark): Int? = empty.firstOrNull { index ->
            val candidate = board.toMutableList().apply { this[index] = mark }
            resultFor(candidate) == if (mark == Mark.X) Result.X_WINS else Result.O_WINS
        }
        return winningMove(Mark.O) ?: winningMove(Mark.X)
        ?: if (4 in empty) 4 else empty.first()
    }
}

private val winningLines = listOf(
    listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
    listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
    listOf(0, 4, 8), listOf(2, 4, 6),
)

private fun resultFor(board: List<Mark?>): Result? {
    for ((a, b, c) in winningLines) {
        if (board[a] != null && board[a] == board[b] && board[a] == board[c]) {
            return if (board[a] == Mark.X) Result.X_WINS else Result.O_WINS
        }
    }
    return if (board.all { it != null }) Result.DRAW else null
}
