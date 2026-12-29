
package com.dhakhirat.talib.data

data class SearchSuggestion(
    val title: String,
    val subtitle: String,
    val section: String,
    val entryId: String
)

object SearchSuggestions {

    fun build(
        query: String,
        words: List<WordEntry>,
        expressions: List<ExpressionEntry>,
        shards: List<ShardEntry>,
        mode: String = "all"
    ): List<SearchSuggestion> {

        if (query.isBlank()) return emptyList()

        val results = mutableListOf<SearchSuggestion>()

        words.forEach { word ->

            val matches = when (mode) {
                "arabic" -> {
                    ArabicText.matches(word.arabicWord, query) ||
                    ArabicText.matches(word.root, query) ||
                    ArabicText.matches(word.bab, query)
                }

                "urdu" -> {
                    ArabicText.matches(word.urduMeaning, query)
                }

                else -> {
                    ArabicText.matches(word.arabicWord, query) ||
                    ArabicText.matches(word.urduMeaning, query) ||
                    ArabicText.matches(word.root, query) ||
                    ArabicText.matches(word.bab, query) ||
                    ArabicText.matches(word.notes, query)
                }
            }

            if (matches) {
                results.add(
                    SearchSuggestion(
                        title = word.arabicWord,
                        subtitle = word.urduMeaning.ifBlank { word.root },
                        section = "الألفاظ",
                        entryId = word.id
                    )
                )
            }
        }

        expressions.forEach { entry ->

            val matches = when (mode) {
                "arabic" -> {
                    ArabicText.matches(entry.title, query) ||
                    ArabicText.matches(entry.expression, query)
                }

                "urdu" -> {
                    ArabicText.matches(entry.meaning, query)
                }

                else -> {
                    ArabicText.matches(entry.title, query) ||
                    ArabicText.matches(entry.expression, query) ||
                    ArabicText.matches(entry.meaning, query) ||
                    ArabicText.matches(entry.notes, query)
                }
            }

            if (matches) {
                results.add(
                    SearchSuggestion(
                        title = entry.title.ifBlank { entry.expression },
                        subtitle = entry.meaning,
                        section = "التعبيرات",
                        entryId = entry.id
                    )
                )
            }
        }

        shards.forEach { entry ->

            val matches = when (mode) {
                "arabic" -> {
                    ArabicText.matches(entry.title, query) ||
                    ArabicText.matches(entry.content, query)
                }

                "urdu" -> {
                    ArabicText.matches(entry.title, query) ||
                    ArabicText.matches(entry.content, query)
                }

                else -> {
                    ArabicText.matches(entry.title, query) ||
                    ArabicText.matches(entry.content, query)
                }
            }

            if (matches) {
                results.add(
                    SearchSuggestion(
                        title = entry.title.ifBlank {
                            entry.content.trim().take(60)
                        },
                        subtitle = entry.content,
                        section = "الشذرات",
                        entryId = entry.id
                    )
                )
            }
        }

        return results
    }
}
