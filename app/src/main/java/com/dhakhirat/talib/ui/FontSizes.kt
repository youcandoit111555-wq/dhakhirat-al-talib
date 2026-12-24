package com.dhakhirat.talib.ui

import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

object FontSizes {
    fun text(baseSize: Int, preference: String): TextUnit {
        val multiplier = when (preference) {
            "small" -> 0.85f
            "large" -> 1.2f
            else -> 1.0f
        }
        return (baseSize * multiplier).sp
    }
}
