package nl.tictackids.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import nl.tictackids.app.model.CellState
import nl.tictackids.app.model.GameResult
import nl.tictackids.app.model.GameState
import nl.tictackids.app.model.Player
import nl.tictackids.app.model.SoundManager

class GameViewModel(application: Application) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow(GameState())
    val uiState: StateFlow<GameState> = _uiState.asStateFlow()

    init {
        SoundManager.initialize(application)
    }

    fun setMode(isSinglePlayer: Boolean) {
        _uiState.value = _uiState.value.copy(isSinglePlayer = isSinglePlayer)
    }

    fun onCellTapped(index: Int) {
        val state = _uiState.value
        if (state.board[index] != CellState.EMPTY || state.result != GameResult.IN_PROGRESS) return

        val newBoard = state.board.toMutableList()
        newBoard[index] = if (state.currentPlayer == Player.X) CellState.X else CellState.O
        SoundManager.playTap()

        val (result, winningCells) = checkResult(newBoard)
        val nextPlayer = if (state.currentPlayer == Player.X) Player.O else Player.X

        _uiState.value = when (result) {
            GameResult.X_WINS -> {
                SoundManager.playWin()
                state.copy(board = newBoard, result = result, winningCells = winningCells, scoreX = state.scoreX + 1)
            }
            GameResult.O_WINS -> {
                SoundManager.playWin()
                state.copy(board = newBoard, result = result, winningCells = winningCells, scoreO = state.scoreO + 1)
            }
            GameResult.DRAW -> {
                SoundManager.playDraw()
                state.copy(board = newBoard, result = result)
            }
            GameResult.IN_PROGRESS -> {
                state.copy(board = newBoard, currentPlayer = nextPlayer)
            }
        }

        if (result == GameResult.IN_PROGRESS && state.isSinglePlayer && nextPlayer == Player.O) {
            viewModelScope.launch {
                delay(600)
                makeAiMove()
            }
        }
    }

    private fun makeAiMove() {
        val state = _uiState.value
        if (state.result != GameResult.IN_PROGRESS) return

        val idx = aiMove(state.board)
        val newBoard = state.board.toMutableList()
        newBoard[idx] = CellState.O
        SoundManager.playTap()

        val (result, winningCells) = checkResult(newBoard)

        _uiState.value = when (result) {
            GameResult.O_WINS -> {
                SoundManager.playWin()
                state.copy(board = newBoard, result = result, winningCells = winningCells, scoreO = state.scoreO + 1)
            }
            GameResult.DRAW -> {
                SoundManager.playDraw()
                state.copy(board = newBoard, result = result)
            }
            else -> state.copy(board = newBoard, currentPlayer = Player.X)
        }
    }

    fun resetGame() {
        val state = _uiState.value
        val nextFirst = if (state.currentPlayer == Player.X) Player.O else Player.X
        _uiState.value = state.copy(
            board = List(9) { CellState.EMPTY },
            currentPlayer = nextFirst,
            result = GameResult.IN_PROGRESS,
            winningCells = emptyList()
        )
        if (state.isSinglePlayer && nextFirst == Player.O) {
            viewModelScope.launch {
                delay(600)
                makeAiMove()
            }
        }
    }

    fun newGame() {
        val state = _uiState.value
        _uiState.value = GameState(isSinglePlayer = state.isSinglePlayer)
    }

    internal fun checkResult(board: List<CellState>): Pair<GameResult, List<Int>> {
        val lines = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
            listOf(0, 4, 8), listOf(2, 4, 6)
        )
        for (line in lines) {
            val (a, b, c) = line
            if (board[a] != CellState.EMPTY && board[a] == board[b] && board[b] == board[c]) {
                val result = if (board[a] == CellState.X) GameResult.X_WINS else GameResult.O_WINS
                return result to line
            }
        }
        return if (board.none { it == CellState.EMPTY }) {
            GameResult.DRAW to emptyList()
        } else {
            GameResult.IN_PROGRESS to emptyList()
        }
    }

    internal fun aiMove(board: List<CellState>): Int {
        findWinningMove(board, CellState.O)?.let { return it }
        findWinningMove(board, CellState.X)?.let { return it }
        if (board[4] == CellState.EMPTY) return 4
        return board.indices.filter { board[it] == CellState.EMPTY }.random()
    }

    private fun findWinningMove(board: List<CellState>, player: CellState): Int? {
        val lines = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
            listOf(0, 4, 8), listOf(2, 4, 6)
        )
        for (line in lines) {
            val cells = line.map { board[it] }
            if (cells.count { it == player } == 2 && cells.count { it == CellState.EMPTY } == 1) {
                return line[cells.indexOf(CellState.EMPTY)]
            }
        }
        return null
    }

    override fun onCleared() {
        super.onCleared()
        SoundManager.release()
    }
}
