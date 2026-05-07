package nl.tictackids.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.delay
import nl.tictackids.app.model.GameResult
import nl.tictackids.app.ui.components.GameBoard
import nl.tictackids.app.ui.components.PlayerIndicator
import nl.tictackids.app.ui.theme.KidBackground
import nl.tictackids.app.ui.theme.KidBlue
import nl.tictackids.app.ui.theme.KidRed
import nl.tictackids.app.viewmodel.GameViewModel

@Composable
fun GameScreen(
    mode: String,
    gameViewModel: GameViewModel,
    onNavigateToResult: (String) -> Unit,
    onNavigateHome: () -> Unit
) {
    val uiState by gameViewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(mode) {
        gameViewModel.setMode(mode == "single")
    }

    LaunchedEffect(uiState.result) {
        if (uiState.result != GameResult.IN_PROGRESS) {
            delay(1200)
            onNavigateToResult(uiState.result.name)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(KidBackground)
            .padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(48.dp))

        // Top bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = onNavigateHome,
                modifier = Modifier
                    .size(48.dp)
                    .semantics { contentDescription = "Back to home" }
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    tint = KidBlue,
                    modifier = Modifier.size(32.dp)
                )
            }

            Text(
                text = "X: ${uiState.scoreX}  —  O: ${uiState.scoreO}",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = KidBlue,
                style = MaterialTheme.typography.titleMedium
            )

            // Spacer to balance the back button
            Spacer(modifier = Modifier.size(48.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        PlayerIndicator(
            currentPlayer = uiState.currentPlayer,
            isSinglePlayer = uiState.isSinglePlayer
        )

        Spacer(modifier = Modifier.height(24.dp))

        GameBoard(
            board = uiState.board,
            winningCells = uiState.winningCells,
            result = uiState.result,
            onCellTapped = { gameViewModel.onCellTapped(it) },
            modifier = Modifier.fillMaxWidth()
        )
    }
}
