package com.zonibil.tictactoe

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Test

class GameTest {
    @Test
    fun localMovesAlternateAndInvalidMovesAreIgnored() {
        val game = Game().play(0)
        assertEquals(Mark.X, game.board[0])
        assertEquals(Mark.O, game.turn)
        assertSame(game, game.play(0))
        assertSame(game, game.play(-1))
        assertSame(game, game.play(9))
        assertEquals(Mark.O, game.play(1).board[1])
    }

    @Test
    fun allWinningLinesAreDetected() {
        val lines = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
            listOf(0, 4, 8), listOf(2, 4, 6),
        )
        for (line in lines) {
            val board = MutableList<Mark?>(9) { null }
            board[line[0]] = Mark.X
            board[line[1]] = Mark.X
            val won = Game(board = board).play(line[2])
            assertEquals(line.toString(), Result.X_WINS, won.result)
            assertEquals(1, won.xScore)
            assertSame(won, won.play(board.indexOf(null)))
        }
    }

    @Test
    fun oWinAndDrawAreScoredOnce() {
        val oWin = listOf(0, 3, 1, 4, 8, 5).fold(Game()) { game, move -> game.play(move) }
        assertEquals(Result.O_WINS, oWin.result)
        assertEquals(1, oWin.oScore)
        val draw = listOf(0, 1, 2, 4, 3, 5, 7, 6, 8).fold(Game()) { game, move -> game.play(move) }
        assertEquals(Result.DRAW, draw.result)
        assertEquals(1, draw.draws)
        assertSame(draw, draw.play(0))
    }

    @Test
    fun resetsAndModeChangesHaveIndependentEffects() {
        val won = listOf(0, 3, 1, 4, 2).fold(Game()) { game, move -> game.play(move) }
        val reset = won.resetBoard()
        assertEquals(List<Mark?>(9) { null }, reset.board)
        assertEquals(Mark.X, reset.turn)
        assertNull(reset.result)
        assertEquals(1, reset.xScore)
        assertEquals(0, won.resetScores().xScore)
        assertEquals(won.board, won.resetScores().board)
        val switched = won.changeMode(Mode.COMPUTER)
        assertEquals(reset.board, switched.board)
        assertEquals(1, switched.xScore)
        assertSame(switched, switched.changeMode(Mode.COMPUTER))
    }

    @Test
    fun computerRespondsBlocksAndTakesAWin() {
        val first = Game(mode = Mode.COMPUTER).play(0)
        assertEquals(Mark.O, first.board[4])
        assertEquals(Mark.X, first.turn)
        val blocked = first.play(1)
        assertEquals(Mark.O, blocked.board[2])
        assertNull(blocked.result)

        val board = listOf(Mark.X, Mark.X, null, Mark.O, Mark.O, null, null, null, null)
        val won = Game(board = board, mode = Mode.COMPUTER).play(6)
        assertEquals(Mark.O, won.board[5])
        assertEquals(Result.O_WINS, won.result)
        assertEquals(1, won.oScore)
    }

    @Test
    fun computerDoesNotPlayAfterHumanWins() {
        val board = listOf(Mark.X, Mark.X, null, Mark.O, Mark.O, null, null, null, null)
        val won = Game(board = board, mode = Mode.COMPUTER).play(2)
        assertEquals(Result.X_WINS, won.result)
        assertNull(won.board[5])
        assertEquals(1, won.xScore)
    }

    @Test
    fun lastHumanMoveCanEndInADraw() {
        val board = listOf(
            Mark.X, Mark.O, Mark.X,
            Mark.X, Mark.O, Mark.O,
            Mark.O, Mark.X, null,
        )
        val draw = Game(board = board, mode = Mode.COMPUTER).play(8)
        assertEquals(Result.DRAW, draw.result)
        assertEquals(1, draw.draws)
    }
}
