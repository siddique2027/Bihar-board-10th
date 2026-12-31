package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val RoyalDisplayFont = FontFamily(
    Font(R.font.playfair_display, FontWeight.Normal),
    Font(R.font.playfair_display, FontWeight.Bold)
)

val BodyFont = FontFamily(
    Font(R.font.plus_jakarta_sans, FontWeight.Normal),
    Font(R.font.plus_jakarta_sans, FontWeight.Medium),
    Font(R.font.plus_jakarta_sans, FontWeight.SemiBold),
    Font(R.font.plus_jakarta_sans, FontWeight.Bold)
)

val MonoLedFont = FontFamily(
    Font(R.font.jetbrains_mono, FontWeight.Normal),
    Font(R.font.jetbrains_mono, FontWeight.Bold)
)

val DevanagariFont = FontFamily(
    Font(R.font.noto_sans_devanagari, FontWeight.Normal),
    Font(R.font.noto_sans_devanagari, FontWeight.Bold)
)

val UrduArabicFont = FontFamily(
    Font(R.font.noto_naskh_arabic, FontWeight.Normal),
    Font(R.font.noto_naskh_arabic, FontWeight.Bold)
)

fun buildAppTypography(scale: Float): Typography {
    val s = scale.coerceIn(0.85f, 1.35f)
    return Typography(
        displayLarge = TextStyle(
            fontFamily = RoyalDisplayFont,
            fontWeight = FontWeight.Bold,
            fontSize = (32f * s).sp,
            lineHeight = (38f * s).sp,
            letterSpacing = 0.5.sp
        ),
        displayMedium = TextStyle(
            fontFamily = RoyalDisplayFont,
            fontWeight = FontWeight.Bold,
            fontSize = (26f * s).sp,
            lineHeight = (32f * s).sp,
            letterSpacing = 0.4.sp
        ),
        headlineMedium = TextStyle(
            fontFamily = RoyalDisplayFont,
            fontWeight = FontWeight.Bold,
            fontSize = (22f * s).sp,
            lineHeight = (28f * s).sp
        ),
        titleLarge = TextStyle(
            fontFamily = BodyFont,
            fontWeight = FontWeight.Bold,
            fontSize = (19f * s).sp,
            lineHeight = (25f * s).sp
        ),
        titleMedium = TextStyle(
            fontFamily = BodyFont,
            fontWeight = FontWeight.SemiBold,
            fontSize = (16f * s).sp,
            lineHeight = (22f * s).sp
        ),
        titleSmall = TextStyle(
            fontFamily = BodyFont,
            fontWeight = FontWeight.SemiBold,
            fontSize = (14f * s).sp,
            lineHeight = (20f * s).sp
        ),
        bodyLarge = TextStyle(
            fontFamily = BodyFont,
            fontWeight = FontWeight.Normal,
            fontSize = (16f * s).sp,
            lineHeight = (24f * s).sp
        ),
        bodyMedium = TextStyle(
            fontFamily = BodyFont,
            fontWeight = FontWeight.Normal,
            fontSize = (14f * s).sp,
            lineHeight = (21f * s).sp
        ),
        bodySmall = TextStyle(
            fontFamily = BodyFont,
            fontWeight = FontWeight.Normal,
            fontSize = (12.5f * s).sp,
            lineHeight = (18f * s).sp
        ),
        labelLarge = TextStyle(
            fontFamily = BodyFont,
            fontWeight = FontWeight.SemiBold,
            fontSize = (14f * s).sp,
            lineHeight = (18f * s).sp
        ),
        labelMedium = TextStyle(
            fontFamily = BodyFont,
            fontWeight = FontWeight.Medium,
            fontSize = (12f * s).sp,
            lineHeight = (16f * s).sp
        ),
        labelSmall = TextStyle(
            fontFamily = BodyFont,
            fontWeight = FontWeight.Bold,
            fontSize = (10.5f * s).sp,
            lineHeight = (14f * s).sp,
            letterSpacing = 0.4.sp
        )
    )
}
