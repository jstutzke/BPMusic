package com.bpmusic.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.bpmusic.app.R

/* ---------- Colours: Material 3 light scheme tokens used in the Figma file ---------- */
val Primary = Color(0xFF6750A4)
val PrimaryContainer = Color(0xFFEADDFF)
val OnPrimaryContainer = Color(0xFF4F378A)
val Secondary = Color(0xFF625B71)
val SecondaryContainer = Color(0xFFE8DEF8)
val OnSecondaryContainer = Color(0xFF4A4459)
val OnErrorContainer = Color(0xFF852221)      // the heart colour
val Surface = Color(0xFFFEF7FF)
val SurfaceContainer = Color(0xFFF3EDF7)
val SurfaceContainerHighest = Color(0xFFE6E0E9)
val OnSurface = Color(0xFF1D1B20)
val OnSurfaceVariant = Color(0xFF49454F)
val OutlineVariant = Color(0xFFCAC4D0)
val PlaceholderImage = Color(0xFFECE6F0)

private val LightColors = lightColorScheme(
    primary = Primary,
    onPrimary = Color.White,
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = OnPrimaryContainer,
    secondary = Secondary,
    onSecondary = Color.White,
    secondaryContainer = SecondaryContainer,
    onSecondaryContainer = OnSecondaryContainer,
    onErrorContainer = OnErrorContainer,
    background = Color.White,
    onBackground = OnSurface,
    surface = Surface,
    onSurface = OnSurface,
    onSurfaceVariant = OnSurfaceVariant,
    surfaceContainer = SurfaceContainer,
    surfaceContainerHighest = SurfaceContainerHighest,
    outlineVariant = OutlineVariant,
)

/* ---------- Type ---------- */
// Inter is used for the "BPMusic" wordmark, page titles and the bpm readout.
// Everything else uses Roboto, which is Android's default sans-serif, via the M3 type scale.
val Inter = FontFamily(Font(R.font.inter, FontWeight.Normal))

val BrandTextStyle = TextStyle(fontFamily = Inter, fontWeight = FontWeight.Normal, fontSize = 40.sp, color = Color.Black)
val PageTitleTextStyle = TextStyle(fontFamily = Inter, fontWeight = FontWeight.Normal, fontSize = 36.sp, color = Color.Black)
val HomeLinkTextStyle = TextStyle(fontFamily = Inter, fontWeight = FontWeight.Normal, fontSize = 13.sp, color = Color.Black)

@Composable
fun BPMusicTheme(content: @Composable () -> Unit) {
    // The design is light-only, so dark mode is intentionally not applied.
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(),   // M3 defaults match the kit's type tokens
        content = content,
    )
}
