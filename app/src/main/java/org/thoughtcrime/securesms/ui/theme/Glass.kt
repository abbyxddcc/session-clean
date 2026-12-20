package org.thoughtcrime.securesms.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp

/**
 * Glass redesign: shared helpers for the frosted look used across Compose surfaces.
 */

/** Hairline edge for frosted surfaces: light on dark themes, dark on light themes. */
val ThemeColors.glassEdge: Color
    get() = if (isLight) Color.Black.copy(alpha = 0.08f) else Color.White.copy(alpha = 0.14f)

/** Translucent fill for frosted surfaces. */
val ThemeColors.glassFill: Color
    get() = if (isLight) Color.White.copy(alpha = 0.62f) else Color.White.copy(alpha = 0.07f)

/** The accent colour gently rotated around the colour wheel, used as a gradient partner. */
val ThemeColors.accentCompanion: Color
    get() = accent.shiftHue(32f)

/** Diagonal accent gradient used for our own message bubbles and primary highlights. */
@Composable
@ReadOnlyComposable
fun accentGradient(base: Color = LocalColors.current.accent): Brush =
    Brush.linearGradient(listOf(base, base.shiftHue(32f)))

/**
 * Paints a frosted surface: translucent [fill] clipped to [shape] with a hairline [edge].
 */
fun Modifier.glassSurface(
    shape: Shape,
    fill: Color,
    edge: Color,
) = this
    .background(color = fill, shape = shape)
    .border(width = 1.dp, color = edge, shape = shape)

fun Color.shiftHue(degrees: Float): Color {
    val hsv = FloatArray(3)
    android.graphics.Color.colorToHSV(toArgb(), hsv)
    hsv[0] = ((hsv[0] + degrees) % 360f + 360f) % 360f
    return Color(android.graphics.Color.HSVToColor(hsv)).copy(alpha = alpha)
}
