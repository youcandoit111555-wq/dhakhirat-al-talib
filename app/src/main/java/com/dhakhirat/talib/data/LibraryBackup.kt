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

            backup.put("words", words)
            backup.put("expressions", expressions)
            backup.put("shards", shards)
            backup.put("backupVersion", 1)

            val file = File(context.cacheDir, "dhakhirat_backup.json")
            file.writeText(backup.toString(2))
            return file
        } finally {
            database.close()
        }
    }

    fun importBackup(file: File) {
        require(file.exists()) { "Backup file not found" }

        val backup = JSONObject(file.readText())
        val database = LibraryDatabase(context)

        try {
            val importedWords = mutableListOf<WordEntry>()
            val importedExpressions = mutableListOf<ExpressionEntry>()
            val importedShards = mutableListOf<ShardEntry>()

            val words = backup.optJSONArray("words") ?: JSONArray()

            for (i in 0 until words.length()) {
                val item = words.getJSONObject(i)

                importedWords.add(
                    WordEntry(
                        id = item.getString("id"),
                        arabicWord = item.getString("arabicWord"),
                        urduMeaning = item.optString("urduMeaning"),
                        root = item.optString("root"),
                        bab = item.optString("bab"),
                        notes = item.optString("notes"),
                        isFavorite = item.optBoolean("isFavorite")
                    )
                )
            }

            val expressions =
                backup.optJSONArray("expressions") ?: JSONArray()

            for (i in 0 until expressions.length()) {
                val item = expressions.getJSONObject(i)

                importedExpressions.add(
                    ExpressionEntry(
                        id = item.getString("id"),
                        title = item.optString("title"),
                        expression = item.getString("expression"),
                        meaning = item.optString("meaning"),
                        notes = item.optString("notes")
                    )
                )
            }

            val shards = backup.optJSONArray("shards") ?: JSONArray()

            for (i in 0 until shards.length()) {
                val item = shards.getJSONObject(i)

                importedShards.add(
                    ShardEntry(
                        id = item.getString("id"),
                        title = item.getString("title"),
                        content = item.getString("content")
                    )
                )
            }

            importedWords.forEach { database.saveWord(it) }
            importedExpressions.forEach {
                database.saveExpression(it)
            }
            importedShards.forEach { database.saveShard(it) }

        } finally {
            database.close()
        }
    }
}
