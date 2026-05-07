package nl.tictackids.app.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import nl.tictackids.app.model.CellState
import nl.tictackids.app.model.GameResult

@Composable
fun GameBoard(
    board: List<CellState>,
    winningCells: List<Int>,
    result: GameResult,
    onCellTapped: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val isGameOver = result != GameResult.IN_PROGRESS
    Column(
        modifier = modifier.padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        for (row in 0..2) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (col in 0..2) {
                    val index = row * 3 + col
                    GameCell(
                        cellState = board[index],
                        isWinning = index in winningCells,
                        isGameOver = isGameOver,
                        onClick = { onCellTapped(index) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}
