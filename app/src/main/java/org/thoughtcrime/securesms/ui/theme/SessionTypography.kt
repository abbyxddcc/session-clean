package org.thoughtcrime.securesms.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import network.loki.messenger.R

fun TextStyle.bold() = copy(
    fontWeight = FontWeight.Bold
)

fun TextStyle.monospace() = copy(
    fontFamily = FontFamily.Monospace
)

// iMessage redesign: Inter everywhere (closest open typeface to Apple's San Francisco)
val InterFamily = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
    Font(R.font.inter_bold, FontWeight.Bold),
)

val sessionTypography = SessionTypography()

data class SessionTypography(
    // Body
    val xl: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 18.sp,
        lineHeight = 21.6.sp,
        fontWeight = FontWeight.Normal
    ),

    val large: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 16.sp,
        lineHeight = 19.2.sp,
        fontWeight = FontWeight.Normal
    ),

    val base: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 14.sp,
        lineHeight = 16.8.sp,
        fontWeight = FontWeight.Normal
    ),

    val small: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 12.sp,
        lineHeight = 14.4.sp,
        fontWeight = FontWeight.Normal
    ),

    val extraSmall: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 11.sp,
        lineHeight = 13.2.sp,
        fontWeight = FontWeight.Normal
    ),

    val fine: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 9.sp,
        lineHeight = 10.8.sp,
        fontWeight = FontWeight.Normal
    ),

    // Headings
    val h1: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 36.sp,
        lineHeight = 43.2.sp,
        fontWeight = FontWeight.Bold
    ),

    val h2: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 32.sp,
        lineHeight = 38.4.sp,
        fontWeight = FontWeight.Bold
    ),

    val h3: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 29.sp,
        lineHeight = 34.8.sp,
        fontWeight = FontWeight.Bold
    ),

    val h4: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 26.sp,
        lineHeight = 31.2.sp,
        fontWeight = FontWeight.Bold
    ),

    val h5: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 23.sp,
        lineHeight = 27.6.sp,
        fontWeight = FontWeight.Bold
    ),

    val h6: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 20.sp,
        lineHeight = 24.sp,
        fontWeight = FontWeight.Bold
    ),

    val h7: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 18.sp,
        lineHeight = 21.6.sp,
        fontWeight = FontWeight.Bold
    ),

    val h8: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 16.sp,
        lineHeight = 19.2.sp,
        fontWeight = FontWeight.Bold
    ),

    val h9: TextStyle = TextStyle(
        fontFamily = InterFamily,
        fontSize = 14.sp,
        lineHeight = 16.8.sp,
        fontWeight = FontWeight.Bold
    ),

    val sessionNetworkHeading: TextStyle = TextStyle(
            fontFamily = InterFamily,
            fontSize = 15.sp,
            lineHeight = 18.sp,
            fontWeight = FontWeight.Normal
    )
) {

    // An opinionated override of Material's defaults
    @Composable
    fun asMaterialTypography() = Typography(
        // Display
        displayLarge = h1,
        displayMedium = h1,
        displaySmall = h1,

        // Headline
        headlineLarge = h2,
        headlineMedium = h3,
        headlineSmall = h4,

        // Title
        titleLarge = h5,
        titleMedium = h6,
        titleSmall = h7,

        // Body
        bodyLarge = large,
        bodyMedium = base,
        bodySmall = small,

        // Label
        labelLarge = extraSmall,
        labelMedium = fine,
        labelSmall = fine
    )
}


