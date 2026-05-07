package nl.tictackids.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val KidsColorScheme = lightColorScheme(
    primary = KidBlue,
    secondary = KidYellow,
    tertiary = KidGreen,
    background = KidBackground,
    surface = KidWhite,
    onPrimary = KidWhite,
    onSecondary = KidBlue,
    onBackground = KidBlue,
    onSurface = KidBlue,
    error = KidRed
)

@Composable
fun TicTacKidsTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = KidsColorScheme,
        typography = TicTacKidsTypography,
        content = content
    )
}
