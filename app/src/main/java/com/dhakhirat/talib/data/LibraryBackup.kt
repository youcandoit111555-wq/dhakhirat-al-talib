
package com.dhakhirat.talib.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

class LibraryBackup(private val context: Context) {

    fun exportBackup(): File {
        val database = LibraryDatabase(context)

        try {
            val backup = JSONObject()
            val words = JSONArray()
            val expressions = JSONArray()
            val shards = JSONArray()

            database.getAllWords().forEach { word ->
                words.put(JSONObject().apply {
                    put("id", word.id)
                    put("arabicWord", word.arabicWord)
                    put("urduMeaning", word.urduMeaning)
                    put("root", word.root)
                    put("bab", word.bab)
                    put("notes", word.notes)
                    put("isFavorite", word.isFavorite)
                })
            }

            database.getAllExpressions().forEach { entry ->
                expressions.put(JSONObject().apply {
                    put("id", entry.id)
                    put("title", entry.title)
                    put("expression", entry.expression)
                    put("meaning", entry.meaning)
                    put("notes", entry.notes)
                })
            }

            database.getAllShards().forEach { entry ->
                shards.put(JSONObject().apply {
                    put("id", entry.id)
                    put("title", entry.title)
                    put("content", entry.content)
                })
            }

            backup.put("backupVersion", 1)
            backup.put("words", words)
            backup.put("expressions", expressions)
            backup.put("shards", shards)

            val file = File(context.cacheDir, "dhakhirat_backup.json")
            file.writeText(backup.toString(2))
            return file
        } finally {
            database.close()
        }
    }

    private fun requiredString(
        item: JSONObject,
        key: String
    ): String {
        require(item.has(key) && !item.isNull(key)) {
            "Missing field: $key"
        }

        val value = item.get(key)

        require(value is String) {
            "Invalid field: $key"
        }

        return value
    }

    private fun requiredArray(
        backup: JSONObject,
        key: String
    ): JSONArray {
        require(backup.has(key) && !backup.isNull(key)) {
            "Missing section: $key"
        }

        val value = backup.get(key)

        require(value is JSONArray) {
            "Invalid section: $key"
        }

        return value
    }

    fun importBackup(file: File) {
        require(
            file.exists() &&
            file.isFile &&
            file.length() > 0
        ) {
            "Backup file is empty or missing"
        }

        val backup = JSONObject(file.readText())

        require(backup.optInt("backupVersion", -1) == 1) {
            "Unsupported backup version"
        }

        val importedWords = mutableListOf<WordEntry>()
        val importedExpressions = mutableListOf<ExpressionEntry>()
        val importedShards = mutableListOf<ShardEntry>()

        val words = requiredArray(backup, "words")

        for (i in 0 until words.length()) {
            val item = words.getJSONObject(i)

            val id = requiredString(item, "id")
            val arabicWord = requiredString(item, "arabicWord")
            val favoriteValue = item.opt("isFavorite")

            require(
                id.isNotBlank() &&
                arabicWord.isNotBlank()
            ) {
                "Invalid word entry"
            }

            require(favoriteValue is Boolean) {
                "Invalid favorite value"
            }

            importedWords.add(
                WordEntry(
                    id = id,
                    arabicWord = arabicWord,
                    urduMeaning = requiredString(item, "urduMeaning"),
                    root = requiredString(item, "root"),
                    bab = requiredString(item, "bab"),
                    notes = requiredString(item, "notes"),
                    isFavorite = favoriteValue
                )
            )
        }

        val expressions = requiredArray(backup, "expressions")

        for (i in 0 until expressions.length()) {
            val item = expressions.getJSONObject(i)

            val id = requiredString(item, "id")
            val expression = requiredString(item, "expression")

            require(
                id.isNotBlank() &&
                expression.isNotBlank()
            ) {
                "Invalid expression entry"
            }

            importedExpressions.add(
                ExpressionEntry(
                    id = id,
                    title = requiredString(item, "title"),
                    expression = expression,
                    meaning = requiredString(item, "meaning"),
                    notes = requiredString(item, "notes")
                )
            )
        }

        val shards = requiredArray(backup, "shards")

        for (i in 0 until shards.length()) {
            val item = shards.getJSONObject(i)

            val id = requiredString(item, "id")
            val title = requiredString(item, "title")
            val content = requiredString(item, "content")

            require(
                id.isNotBlank() &&
                content.isNotBlank()
            ) {
                "Invalid shard entry"
            }

            importedShards.add(
                ShardEntry(
                    id = id,
                    title = title,
                    content = content
                )
            )
        }

        val database = LibraryDatabase(context)

        try {
            database.restoreBackup(
                importedWords,
                importedExpressions,
                importedShards
            )
        } finally {
            database.close()
        }
    }
}
