package com.dhakhirat.talib.data

class LibraryRepository(private val database: LibraryDatabase) {

    fun getWords(): List<WordEntry> = database.getAllWords()

    fun getFavorites(): List<WordEntry> = database.getFavoriteWords()

    fun saveWord(word: WordEntry) = database.saveWord(word)

    fun deleteWord(id: String) = database.deleteWord(id)

    fun searchWords(query: String): List<WordEntry> {
        return getWords().filter { word ->
            ArabicText.matches(word.arabicWord, query) ||
            ArabicText.matches(word.urduMeaning, query) ||
            ArabicText.matches(word.root, query) ||
            ArabicText.matches(word.bab, query) ||
            ArabicText.matches(word.notes, query)
        }
    }

    fun getExpressions(): List<ExpressionEntry> =
        database.getAllExpressions()

    fun saveExpression(entry: ExpressionEntry) =
        database.saveExpression(entry)

    fun deleteExpression(id: String) =
        database.deleteExpression(id)

    fun searchExpressions(query: String): List<ExpressionEntry> {
        return getExpressions().filter { entry ->
            ArabicText.matches(entry.title, query) ||
            ArabicText.matches(entry.expression, query) ||
            ArabicText.matches(entry.meaning, query) ||
            ArabicText.matches(entry.notes, query)
        }
    }

    fun getShards(): List<ShardEntry> = database.getAllShards()

    fun saveShard(entry: ShardEntry) = database.saveShard(entry)

    fun deleteShard(id: String) = database.deleteShard(id)

    fun searchShards(query: String): List<ShardEntry> {
        return getShards().filter { entry ->
            ArabicText.matches(entry.title, query) ||
            ArabicText.matches(entry.content, query)
        }
    }

    fun close() {
        database.close()
    }
}
