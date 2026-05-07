package nl.tictackids.app.model

enum class Player { X, O }
enum class CellState { EMPTY, X, O }
enum class GameResult { IN_PROGRESS, X_WINS, O_WINS, DRAW }

data class GameState(
    val board: List<CellState> = List(9) { CellState.EMPTY },
    val currentPlayer: Player = Player.X,
    val result: GameResult = GameResult.IN_PROGRESS,
    val winningCells: List<Int> = emptyList(),
    val scoreX: Int = 0,
    val scoreO: Int = 0,
    val isSinglePlayer: Boolean = false
)
