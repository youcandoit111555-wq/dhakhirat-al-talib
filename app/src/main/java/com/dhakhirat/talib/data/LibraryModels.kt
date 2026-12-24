
package com.dhakhirat.talib.data

import java.util.UUID

data class WordEntry(
    val id: String = UUID.randomUUID().toString(),
    val arabicWord: String,
    val urduMeaning: String = "",
    val root: String = "",
    val bab: String = "",
    val notes: String = "",
    val isFavorite: Boolean = false
)

data class ExpressionEntry(
    val id: String = UUID.randomUUID().toString(),
    val title: String = "",
    val expression: String,
    val meaning: String = "",
    val notes: String = ""
)

data class ShardEntry(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val content: String
)
