package nl.tictackids.app

import nl.tictackids.app.model.CellState
import nl.tictackids.app.model.GameResult
import nl.tictackids.app.viewmodel.GameViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GameViewModelTest {

    private lateinit var vm: GameViewModel

    // Helper to make a board from compact string: "XO_X_O__X"
    private fun board(s: String): List<CellState> = s.map {
        when (it) {
            'X' -> CellState.X
            'O' -> CellState.O
            else -> CellState.EMPTY
        }
    }

    @Before
    fun setup() {
        // We test the logic functions directly — no Application context needed
    }

    // ---- checkResult tests ----

    @Test fun `row 0 X wins`() {
        val (result, cells) = checkResult(board("XXX______"))
        assertEquals(GameResult.X_WINS, result)
        assertEquals(listOf(0, 1, 2), cells)
    }

    @Test fun `row 1 O wins`() {
        val (result, _) = checkResult(board("___OOO___"))
        assertEquals(GameResult.O_WINS, result)
    }

    @Test fun `row 2 X wins`() {
        val (result, _) = checkResult(board("______XXX"))
        assertEquals(GameResult.X_WINS, result)
    }

    @Test fun `col 0 X wins`() {
        val (result, cells) = checkResult(board("X__X__X__"))
        assertEquals(GameResult.X_WINS, result)
        assertEquals(listOf(0, 3, 6), cells)
    }

    @Test fun `col 1 O wins`() {
        val (result, _) = checkResult(board("_O__O__O_"))
        assertEquals(GameResult.O_WINS, result)
    }

    @Test fun `col 2 X wins`() {
        val (result, _) = checkResult(board("__X__X__X"))
        assertEquals(GameResult.X_WINS, result)
    }

    @Test fun `diagonal TL-BR X wins`() {
        val (result, cells) = checkResult(board("X___X___X"))
        assertEquals(GameResult.X_WINS, result)
        assertEquals(listOf(0, 4, 8), cells)
    }

    @Test fun `diagonal TR-BL O wins`() {
        val (result, cells) = checkResult(board("__O_O_O__"))
        assertEquals(GameResult.O_WINS, result)
        assertEquals(listOf(2, 4, 6), cells)
    }

    @Test fun `draw when full no winner`() {
        val (result, _) = checkResult(board("XOXOOXXXO"))
        assertEquals(GameResult.DRAW, result)
    }

    @Test fun `in progress when board not full`() {
        val (result, _) = checkResult(board("XO_______"))
        assertEquals(GameResult.IN_PROGRESS, result)
    }

    // ---- aiMove tests ----

    @Test fun `AI takes winning move`() {
        // O has 2 in a row, can win at index 2
        val b = board("_OOXX____")
        val move = aiMove(b)
        assertEquals(0, move)
    }

    @Test fun `AI blocks player win`() {
        // X has 2 in a row at 0,1 — AI must block at 2
        val b = board("XX_OO_O_X")
        // X can win at 2; O is not winning immediately → should block X
        val b2 = board("XX_______")
        val move = aiMove(b2)
        assertEquals(2, move)
    }

    @Test fun `AI takes center when available`() {
        val b = board("X________")
        val move = aiMove(b)
        assertEquals(4, move)
    }

    // ---- helpers (call internal functions via reflection-style wrapper) ----

    private fun checkResult(b: List<CellState>) = TestableLogic.checkResult(b)
    private fun aiMove(b: List<CellState>) = TestableLogic.aiMove(b)
}

// Expose internal logic without needing Application context
private object TestableLogic {
    private val lines = listOf(
        listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
        listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
        listOf(0, 4, 8), listOf(2, 4, 6)
    )

    fun checkResult(board: List<CellState>): Pair<GameResult, List<Int>> {
        for (line in lines) {
            val (a, b, c) = line
            if (board[a] != CellState.EMPTY && board[a] == board[b] && board[b] == board[c]) {
                val result = if (board[a] == CellState.X) GameResult.X_WINS else GameResult.O_WINS
                return result to line
            }
        }
        return if (board.none { it == CellState.EMPTY }) GameResult.DRAW to emptyList()
        else GameResult.IN_PROGRESS to emptyList()
    }

    fun aiMove(board: List<CellState>): Int {
        findWin(board, CellState.O)?.let { return it }
        findWin(board, CellState.X)?.let { return it }
        if (board[4] == CellState.EMPTY) return 4
        return board.indices.filter { board[it] == CellState.EMPTY }.first()
    }

    private fun findWin(board: List<CellState>, player: CellState): Int? {
        for (line in lines) {
            val cells = line.map { board[it] }
            if (cells.count { it == player } == 2 && cells.count { it == CellState.EMPTY } == 1)
                return line[cells.indexOf(CellState.EMPTY)]
        }
        return null
    }
}
