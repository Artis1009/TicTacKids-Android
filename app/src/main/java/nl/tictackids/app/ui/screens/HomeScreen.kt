package nl.tictackids.app.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import nl.tictackids.app.ui.theme.KidBackground
import nl.tictackids.app.ui.theme.KidBlue
import nl.tictackids.app.ui.theme.KidGreen
import nl.tictackids.app.ui.theme.KidRed
import nl.tictackids.app.ui.theme.KidWhite

@Composable
fun HomeScreen(onModeSelected: (String) -> Unit) {
    val infiniteTransition = rememberInfiniteTransition(label = "logo_bounce")
    val xScale by infiniteTransition.animateFloat(
        initialValue = 0.9f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "x_scale"
    )
    val oScale by infiniteTransition.animateFloat(
        initialValue = 1.1f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "o_scale"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(KidBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "TicTac Kids",
            fontSize = 48.sp,
            fontWeight = FontWeight.ExtraBold,
            color = KidBlue,
            style = MaterialTheme.typography.displayLarge
        )

        Spacer(modifier = Modifier.height(32.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "X",
                fontSize = 72.sp,
                fontWeight = FontWeight.ExtraBold,
                color = KidRed,
                modifier = Modifier.scale(xScale)
            )
            Text(
                text = "O",
                fontSize = 72.sp,
                fontWeight = FontWeight.ExtraBold,
                color = KidBlue,
                modifier = Modifier.scale(oScale)
            )
        }

        Spacer(modifier = Modifier.height(56.dp))

        Button(
            onClick = { onModeSelected("single") },
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .semantics { contentDescription = "1 Player mode button" },
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(containerColor = KidBlue)
        ) {
            Text(
                text = "⭐  1 Player",
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = KidWhite
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { onModeSelected("multi") },
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp)
                .semantics { contentDescription = "2 Players mode button" },
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(containerColor = KidGreen)
        ) {
            Text(
                text = "👥  2 Players",
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = KidWhite
            )
        }
    }
}
