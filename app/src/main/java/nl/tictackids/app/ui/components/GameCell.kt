package nl.tictackids.app.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import nl.tictackids.app.model.CellState
import nl.tictackids.app.ui.theme.CellBackground
import nl.tictackids.app.ui.theme.GridLine
import nl.tictackids.app.ui.theme.KidRed
import nl.tictackids.app.ui.theme.KidBlue
import nl.tictackids.app.ui.theme.KidYellow

@Composable
fun GameCell(
    cellState: CellState,
    isWinning: Boolean,
    isGameOver: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(16.dp)
    val backgroundColor = if (isWinning) KidYellow else CellBackground

    var appeared by remember(cellState) { mutableStateOf(cellState == CellState.EMPTY) }
    LaunchedEffect(cellState) { if (cellState != CellState.EMPTY) appeared = true }

    val scale by animateFloatAsState(
        targetValue = if (appeared && cellState != CellState.EMPTY) 1f else 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        label = "cell_scale"
    )

    val isClickable = cellState == CellState.EMPTY && !isGameOver
    val description = when (cellState) {
        CellState.EMPTY -> "Empty cell"
        CellState.X -> "X"
        CellState.O -> "O"
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .aspectRatio(1f)
            .clip(shape)
            .background(backgroundColor)
            .border(2.dp, GridLine, shape)
            .then(
                if (isClickable) Modifier.clickable(onClick = onClick)
                else Modifier
            )
            .semantics { contentDescription = description }
    ) {
        if (cellState != CellState.EMPTY) {
            val (symbol, color) = when (cellState) {
                CellState.X -> "X" to KidRed
                CellState.O -> "O" to KidBlue
                CellState.EMPTY -> "" to Color.Transparent
            }
            Text(
                text = symbol,
                fontSize = 64.sp,
                fontWeight = FontWeight.ExtraBold,
                color = color,
                modifier = Modifier.scale(scale)
            )
        }
    }
}
