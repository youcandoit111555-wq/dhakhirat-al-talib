package com.dhakhirat.talib.data

object DictionaryOrganizer {

    val arabicLetters = listOf(
        "ا", "ب", "ت", "ث", "ج", "ح", "خ",
        "د", "ذ", "ر", "ز", "س", "ش", "ص",
        "ض", "ط", "ظ", "ع", "غ", "ف", "ق",
        "ك", "ل", "م", "ن", "ه", "و", "ي"
    )

    const val NO_ROOT = "بلا جذر"

    fun sectionFor(root: String): String {
        val normalized = ArabicText.normalize(root)

        if (normalized.isBlank()) return NO_ROOT

        val firstLetter = normalized.first().toString()

        return if (firstLetter in arabicLetters) {
            firstLetter
        } else {
            NO_ROOT
        }
    }

    fun wordsForSection(
        words: List<WordEntry>,
        section: String
    ): List<WordEntry> {
        return words.filter {
            sectionFor(it.root) == section
        }
    }
}
