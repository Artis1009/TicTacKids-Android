package nl.tictackids.app.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import nl.tictackids.app.model.Player
import nl.tictackids.app.ui.theme.KidBlue
import nl.tictackids.app.ui.theme.KidRed
import nl.tictackids.app.ui.theme.KidYellow

@Composable
fun PlayerIndicator(
    currentPlayer: Player,
    isSinglePlayer: Boolean,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        PlayerToken(
            symbol = "X",
            label = if (isSinglePlayer) "You" else "Player 1",
            color = KidRed,
            isActive = currentPlayer == Player.X
        )
        Text(
            text = "vs",
            style = MaterialTheme.typography.titleMedium,
            color = KidBlue.copy(alpha = 0.5f)
        )
        PlayerToken(
            symbol = "O",
            label = if (isSinglePlayer) "CPU" else "Player 2",
            color = KidBlue,
            isActive = currentPlayer == Player.O
        )
    }
}

@Composable
private fun PlayerToken(
    symbol: String,
    label: String,
    color: Color,
    isActive: Boolean
) {
    val scale by animateFloatAsState(
        targetValue = if (isActive) 1.15f else 0.9f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy),
        label = "token_scale"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .scale(scale)
            .semantics { contentDescription = "$symbol turn: $isActive" }
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(if (isActive) color else color.copy(alpha = 0.15f))
        ) {
            Text(
                text = symbol,
                fontSize = 32.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if (isActive) Color.White else color
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = if (isActive) color else color.copy(alpha = 0.5f),
            fontWeight = if (isActive) FontWeight.Bold else FontWeight.Normal
        )
    }
}
