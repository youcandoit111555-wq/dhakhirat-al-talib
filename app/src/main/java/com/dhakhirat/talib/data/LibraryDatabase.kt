
package com.dhakhirat.talib.data

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class LibraryDatabase(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "dhakhirat_student.db"
        private const val DATABASE_VERSION = 1
        private const val WORDS = "words"
        private const val EXPRESSIONS = "expressions"
        private const val SHARDS = "shards"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE $WORDS (
                id TEXT PRIMARY KEY,
                arabicWord TEXT NOT NULL,
                urduMeaning TEXT NOT NULL,
                root TEXT NOT NULL,
                bab TEXT NOT NULL,
                notes TEXT NOT NULL,
                isFavorite INTEGER NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $EXPRESSIONS (
                id TEXT PRIMARY KEY,
                title TEXT NOT NULL,
                expression TEXT NOT NULL,
                meaning TEXT NOT NULL,
                notes TEXT NOT NULL
            )
        """.trimIndent())

        db.execSQL("""
            CREATE TABLE $SHARDS (
                id TEXT PRIMARY KEY,
                title TEXT NOT NULL,
                content TEXT NOT NULL
            )
        """.trimIndent())
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        // Future database upgrades will be handled here.
    }

    private fun Cursor.string(column: String): String =
        getString(getColumnIndexOrThrow(column)) ?: ""

    private fun wordValues(word: WordEntry) =
        ContentValues().apply {
            put("id", word.id)
            put("arabicWord", word.arabicWord)
            put("urduMeaning", word.urduMeaning)
            put("root", word.root)
            put("bab", word.bab)
            put("notes", word.notes)
            put("isFavorite", if (word.isFavorite) 1 else 0)
        }

    private fun expressionValues(entry: ExpressionEntry) =
        ContentValues().apply {
            put("id", entry.id)
            put("title", entry.title)
            put("expression", entry.expression)
            put("meaning", entry.meaning)
            put("notes", entry.notes)
        }

    private fun shardValues(entry: ShardEntry) =
        ContentValues().apply {
            put("id", entry.id)
            put("title", entry.title)
            put("content", entry.content)
        }

    private fun saveWithoutChangingOrder(
        db: SQLiteDatabase,
        table: String,
        id: String,
        values: ContentValues
    ) {
        val updated = db.update(table, values, "id = ?", arrayOf(id))
        if (updated == 0) {
            db.insertOrThrow(table, null, values)
        }
    }

    private fun saveSingle(
        table: String,
        id: String,
        values: ContentValues
    ) {
        val db = writableDatabase
        db.beginTransaction()
        try {
            saveWithoutChangingOrder(db, table, id, values)
            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }
    }

    fun saveWord(word: WordEntry) {
        saveSingle(WORDS, word.id, wordValues(word))
    }

    fun saveExpression(entry: ExpressionEntry) {
        saveSingle(
            EXPRESSIONS,
            entry.id,
            expressionValues(entry)
        )
    }

    fun saveShard(entry: ShardEntry) {
        saveSingle(SHARDS, entry.id, shardValues(entry))
    }

    fun restoreBackup(
        words: List<WordEntry>,
        expressions: List<ExpressionEntry>,
        shards: List<ShardEntry>
    ) {
        val db = writableDatabase
        db.beginTransaction()

        try {
            words.forEach { word ->
                saveWithoutChangingOrder(
                    db,
                    WORDS,
                    word.id,
                    wordValues(word)
                )
            }

            expressions.forEach { entry ->
                saveWithoutChangingOrder(
                    db,
                    EXPRESSIONS,
                    entry.id,
                    expressionValues(entry)
                )
            }

            shards.forEach { entry ->
                saveWithoutChangingOrder(
                    db,
                    SHARDS,
                    entry.id,
                    shardValues(entry)
                )
            }

            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }
    }

    fun getAllWords(): List<WordEntry> {
        val result = mutableListOf<WordEntry>()
        val cursor = readableDatabase.query(
            WORDS, null, null, null, null, null, "rowid ASC"
        )

        cursor.use {
            while (it.moveToNext()) {
                result.add(
                    WordEntry(
                        id = it.string("id"),
                        arabicWord = it.string("arabicWord"),
                        urduMeaning = it.string("urduMeaning"),
                        root = it.string("root"),
                        bab = it.string("bab"),
                        notes = it.string("notes"),
                        isFavorite = it.getInt(
                            it.getColumnIndexOrThrow("isFavorite")
                        ) == 1
                    )
                )
            }
        }
        return result
    }

    fun getFavoriteWords(): List<WordEntry> =
        getAllWords().filter { it.isFavorite }

    fun deleteWord(id: String) {
        writableDatabase.delete(WORDS, "id = ?", arrayOf(id))
    }

    fun getAllExpressions(): List<ExpressionEntry> {
        val result = mutableListOf<ExpressionEntry>()
        val cursor = readableDatabase.query(
            EXPRESSIONS, null, null, null, null, null, "rowid ASC"
        )

        cursor.use {
            while (it.moveToNext()) {
                result.add(
                    ExpressionEntry(
                        id = it.string("id"),
                        title = it.string("title"),
                        expression = it.string("expression"),
                        meaning = it.string("meaning"),
                        notes = it.string("notes")
                    )
                )
            }
        }
        return result
    }

    fun deleteExpression(id: String) {
        writableDatabase.delete(
            EXPRESSIONS, "id = ?", arrayOf(id)
        )
    }

    fun getAllShards(): List<ShardEntry> {
        val result = mutableListOf<ShardEntry>()
        val cursor = readableDatabase.query(
            SHARDS, null, null, null, null, null, "rowid ASC"
        )

        cursor.use {
            while (it.moveToNext()) {
                result.add(
                    ShardEntry(
                        id = it.string("id"),
                        title = it.string("title"),
                        content = it.string("content")
                    )
                )
            }
        }
        return result
    }

    fun deleteShard(id: String) {
        writableDatabase.delete(SHARDS, "id = ?", arrayOf(id))
    }
}
