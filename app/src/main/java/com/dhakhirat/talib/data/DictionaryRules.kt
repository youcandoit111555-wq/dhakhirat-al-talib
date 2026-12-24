package com.dhakhirat.talib.data

object DictionaryRules {

    fun findDuplicate(
        word: WordEntry,
        existingWords: List<WordEntry>
    ): WordEntry? {
        return existingWords.firstOrNull { existing ->
            existing.id != word.id &&
            ArabicText.areSame(existing.arabicWord, word.arabicWord)
        }
    }

    fun hasDuplicate(
        word: WordEntry,
        existingWords: List<WordEntry>
    ): Boolean {
        return findDuplicate(word, existingWords) != null
    }
}
