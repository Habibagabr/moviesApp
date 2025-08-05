package com.habiba.moviesapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.habiba.moviesapp.R

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        fontFamily = FontFamily(
            Font(R.font.akatab)
        )
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Medium,
        fontSize = 16.sp,
        fontFamily = FontFamily(
            Font(R.font.akatab)
        )

    ),
    bodySmall = TextStyle(
        fontWeight = FontWeight.Thin,
        fontSize = 16.sp,
        fontFamily = FontFamily(
            Font(R.font.akatab)
        )

    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 36.sp,
        fontFamily = FontFamily(
            Font(R.font.adlam_display)
        )

    )

)