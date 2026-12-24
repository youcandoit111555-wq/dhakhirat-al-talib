package com.dhakhirat.talib.data

object ArabicText {

    fun normalize(text: String): String {
        return text
            .replace(Regex("[\\u064B-\\u065F\\u0670\\u06D6-\\u06ED]"), "")
            .replace("ـ", "")
            .replace(Regex("[أإآٱ]"), "ا")
            .replace("ى", "ي")
            .trim()
            .replace(Regex("\\s+"), " ")
    }

    fun matches(text: String, query: String): Boolean {
        val normalizedQuery = normalize(query)

        if (normalizedQuery.isBlank()) return false

        return normalize(text).contains(normalizedQuery)
    }

    fun areSame(first: String, second: String): Boolean {
        return normalize(first) == normalize(second)
    }
}
