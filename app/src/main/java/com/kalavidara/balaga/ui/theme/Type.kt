package com.kalavidara.balaga.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val Typography = Typography(
    headlineMedium = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize   = 22.sp,
        color      = TextPrimary
    ),
    titleLarge = TextStyle(
        fontFamily = FontFamily.Serif,
        fontWeight = FontWeight.Bold,
        fontSize   = 18.sp,
        color      = TextPrimary
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize   = 15.sp,
        color      = TextPrimary
    ),
    bodyMedium = TextStyle(
        fontSize    = 14.sp,
        lineHeight  = 21.sp,
        color       = TextSecondary
    ),
    labelSmall = TextStyle(
        fontSize   = 11.sp,
        fontWeight = FontWeight.Bold,
        color      = TextSecondary
    )
)
