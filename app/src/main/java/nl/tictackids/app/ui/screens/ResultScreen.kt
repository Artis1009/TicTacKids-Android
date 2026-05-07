package nl.tictackids.app.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import nl.tictackids.app.model.GameResult
import nl.tictackids.app.ui.theme.KidBackground
import nl.tictackids.app.ui.theme.KidBlue
import nl.tictackids.app.ui.theme.KidGreen
import nl.tictackids.app.ui.theme.KidRed
import nl.tictackids.app.ui.theme.KidWhite
import nl.tictackids.app.ui.theme.KidYellow
import nl.tictackids.app.viewmodel.GameViewModel
import kotlin.random.Random

private val confettiColors = listOf(
    Color(0xFFE53935), Color(0xFF1565C0), Color(0xFFFDD835),
    Color(0xFF43A047), Color(0xFFE91E63), Color(0xFF9C27B0)
)

@Composable
fun ResultScreen(
    resultString: String,
    mode: String,
    gameViewModel: GameViewModel,
    onPlayAgain: () -> Unit,
    onMenu: () -> Unit
) {
    BackHandler { /* disabled — user must use on-screen buttons */ }

    val result = runCatching { GameResult.valueOf(resultString) }.getOrDefault(GameResult.DRAW)
    val isSinglePlayer = mode == "single"
    val isWin = result == GameResult.X_WINS || result == GameResult.O_WINS

    val emoji = if (isWin) "🎉" else "🤝"
    val headline = when {
        result == GameResult.X_WINS && isSinglePlayer -> "You Win!"
        result == GameResult.O_WINS && isSinglePlayer -> "CPU Wins!"
        result == GameResult.X_WINS -> "X Wins!"
        result == GameResult.O_WINS -> "O Wins!"
        else -> "It's a Draw!"
    }

    val bgColor = if (isWin) KidYellow else KidBackground

    // Confetti animation
    val confettiProgress = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        if (isWin) {
            confettiProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 2000, easing = LinearEasing)
            )
        }
    }

    // Random confetti positions (stable across recompositions)
    val confettiDots = remember {
        List(30) {
            Triple(Random.nextFloat(), Random.nextFloat() * 0.7f, confettiColors.random())
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(bgColor)) {
        if (isWin) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val progress = confettiProgress.value
                confettiDots.forEach { (xFrac, yStart, color) ->
                    val x = xFrac * size.width
                    val y = (yStart + progress * 1.3f) * size.height
                    if (y < size.height) {
                        drawCircle(color = color, radius = 14f, center = Offset(x, y))
                    }
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = emoji, fontSize = 96.sp)

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = headline,
                fontSize = 40.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if (isWin) KidBlue else KidBlue,
                style = MaterialTheme.typography.displayMedium
            )

            Spacer(modifier = Modifier.height(56.dp))

            Button(
                onClick = onPlayAgain,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .semantics { contentDescription = "Play Again" },
                shape = RoundedCornerShape(24.dp),
                colors = ButtonDefaults.buttonColors(containerColor = KidGreen)
            ) {
                Text(
                    text = "Play Again",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = KidWhite
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = onMenu,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(72.dp)
                    .semantics { contentDescription = "Menu" },
                shape = RoundedCornerShape(24.dp)
            ) {
                Text(
                    text = "Menu",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = KidBlue
                )
            }
        }
    }
}
