package com.dhakhirat.talib

import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.dhakhirat.talib.data.*
import com.dhakhirat.talib.ui.*
import java.io.File
import java.io.FileOutputStream

@Composable
fun AppNavigation() {
    val context = LocalContext.current
    val repository = remember { LibraryRepository(LibraryDatabase(context)) }
    val preferences = remember { AppPreferences(context) }
    val backup = remember { LibraryBackup(context) }

    var darkMode by remember { mutableStateOf(preferences.isDarkMode) }
    var fontSize by remember { mutableStateOf(preferences.fontSize) }

    var page by remember { mutableStateOf("home") }
    var returnPage by remember { mutableStateOf("home") }
    var searchText by remember { mutableStateOf("") }
    var searchMode by remember { mutableStateOf("all") }
    var selectedSection by remember { mutableStateOf("") }

    var words by remember { mutableStateOf(emptyList<WordEntry>()) }
    var expressions by remember { mutableStateOf(emptyList<ExpressionEntry>()) }
    var shards by remember { mutableStateOf(emptyList<ShardEntry>()) }

    var selectedWord by remember { mutableStateOf<WordEntry?>(null) }
    var selectedExpression by remember { mutableStateOf<ExpressionEntry?>(null) }
    var selectedShard by remember { mutableStateOf<ShardEntry?>(null) }

    var editingWord by remember { mutableStateOf<WordEntry?>(null) }
    var editingExpression by remember { mutableStateOf<ExpressionEntry?>(null) }
    var editingShard by remember { mutableStateOf<ShardEntry?>(null) }

    var pendingWord by remember { mutableStateOf<WordEntry?>(null) }
    var showDuplicateDialog by remember { mutableStateOf(false) }

    var deleteType by remember { mutableStateOf("") }
    var deleteId by remember { mutableStateOf("") }
    var deleteTitle by remember { mutableStateOf("") }
    var showDeleteDialog by remember { mutableStateOf(false) }

    fun refresh() {
        words = repository.getWords()
        expressions = repository.getExpressions()
        shards = repository.getShards()
    }

    fun goBack() {
        page = when (page) {
            "alphabet" -> "home"
            "wordList" -> "alphabet"
            "wordDetail" -> returnPage
            "wordForm" -> {
                if (editingWord != null) "wordDetail" else returnPage
            }
            "favorites", "expressions", "shards", "search", "settings" -> "home"
            "expressionDetail" -> returnPage
            "expressionForm" -> {
                if (editingExpression != null) "expressionDetail" else returnPage
            }
            "shardDetail" -> returnPage
            "shardForm" -> {
                if (editingShard != null) "shardDetail" else returnPage
            }
            else -> "home"
        }
    }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                val file = backup.exportBackup()
                val output = context.contentResolver.openOutputStream(uri)
                    ?: throw IllegalStateException("Output stream unavailable")

                output.use { stream ->
                    file.inputStream().use { input ->
                        input.copyTo(stream)
                    }
                }

                Toast.makeText(
                    context,
                    "تم إنشاء النسخة الاحتياطية",
                    Toast.LENGTH_SHORT
                ).show()
            } catch (exception: Exception) {
                Toast.makeText(
                    context,
                    "تعذر إنشاء النسخة الاحتياطية",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                val input = context.contentResolver.openInputStream(uri)
                    ?: throw IllegalStateException("Input stream unavailable")

                val file = File(context.cacheDir, "dhakhirat_import.json")

                input.use { source ->
                    FileOutputStream(file).use { output ->
                        source.copyTo(output)
                    }
                }

                backup.importBackup(file)
                refresh()

                Toast.makeText(
                    context,
                    "تمت استعادة البيانات",
                    Toast.LENGTH_SHORT
                ).show()
            } catch (exception: Exception) {
                Toast.makeText(
                    context,
                    "تعذرت استعادة النسخة",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    LaunchedEffect(Unit) {
        refresh()
    }

    val homeSuggestions = remember(
        searchText,
        searchMode,
        words,
        expressions,
        shards
    ) {
        SearchSuggestions.build(
            searchText,
            words,
            expressions,
            shards,
            searchMode
        ).take(7)
    }

    val searchMatches = remember(
        searchText,
        searchMode,
        words,
        expressions,
        shards
    ) {
        SearchSuggestions.build(
            searchText,
            words,
            expressions,
            shards,
            searchMode
        )
    }

    val matchedWordIds = searchMatches
        .filter { it.section == "الألفاظ" }
        .map { it.entryId }
        .toSet()

    val matchedExpressionIds = searchMatches
        .filter { it.section == "التعبيرات" }
        .map { it.entryId }
        .toSet()

    val matchedShardIds = searchMatches
        .filter { it.section == "الشذرات" }
        .map { it.entryId }
        .toSet()

    BackHandler(enabled = page != "home") {
        goBack()
    }

    NotebookTheme(darkTheme = darkMode, fontSize = fontSize) {
        CompositionLocalProvider(
            LocalLayoutDirection provides LayoutDirection.Rtl
        ) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    if (page != "home") {
                        val title = when (page) {
                            "alphabet" -> "ذخيرة الألفاظ"
                            "wordList" -> selectedSection
                            "wordDetail" -> "تفاصيل اللفظ"
                            "wordForm" -> "إضافة أو تعديل لفظ"
                            "favorites" -> "الكلمات المفضلة"
                            "expressions" -> "التعبيرات"
                            "expressionDetail" -> "تفاصيل التعبير"
                            "expressionForm" -> "إضافة أو تعديل تعبير"
                            "shards" -> "الشذرات"
                            "shardDetail" -> "تفاصيل الشذرة"
                            "shardForm" -> "إضافة أو تعديل شذرة"
                            "search" -> "نتائج البحث"
                            "settings" -> "الإعدادات"
                            else -> "ذخيرة الطالب"
                        }

                        NotebookTopBar(
                            title = title,
                            onBack = { goBack() }
                        )

                        Spacer(Modifier.height(12.dp))
                    }

                    when (page) {
                        "home" -> HomeScreen(
                            searchQuery = searchText,
                            suggestions = homeSuggestions,
                            searchMode = searchMode,
                            onSearchModeChange = {
                                searchMode = it
                            },
                            onSearchChange = {
                                searchText = it
                            },
                            onSearch = {
                                refresh()
                                page = "search"
                            },
                            onSuggestionClick = { suggestion ->
                                when (suggestion.section) {
                                    "الألفاظ" -> {
                                        words.firstOrNull {
                                            it.id == suggestion.entryId
                                        }?.let {
                                            selectedWord = it
                                            returnPage = "home"
                                            page = "wordDetail"
                                        }
                                    }

                                    "التعبيرات" -> {
                                        expressions.firstOrNull {
                                            it.id == suggestion.entryId
                                        }?.let {
                                            selectedExpression = it
                                            returnPage = "home"
                                            page = "expressionDetail"
                                        }
                                    }

                                    "الشذرات" -> {
                                        shards.firstOrNull {
                                            it.id == suggestion.entryId
                                        }?.let {
                                            selectedShard = it
                                            returnPage = "home"
                                            page = "shardDetail"
                                        }
                                    }
                                }
                            },
                            onAddWord = {
                                editingWord = null
                                returnPage = "home"
                                page = "wordForm"
                            },
                            onWords = {
                                page = "alphabet"
                            },
                            onExpressions = {
                                page = "expressions"
                            },
                            onFavorites = {
                                refresh()
                                page = "favorites"
                            },
                            onShards = {
                                page = "shards"
                            },
                            onSettings = {
                                page = "settings"
                            }
                        )

                        "alphabet" -> AlphabetScreen(
                            onSelect = {
                                selectedSection = it
                                refresh()
                                page = "wordList"
                            }
                        )

                        "wordList" -> WordListScreen(
                            words = DictionaryOrganizer.wordsForSection(
                                words,
                                selectedSection
                            ),
                            onSelect = {
                                selectedWord = it
                                returnPage = "wordList"
                                page = "wordDetail"
                            },
                            onAdd = {
                                editingWord = null
                                returnPage = "wordList"
                                page = "wordForm"
                            }
                        )

                        "favorites" -> WordListScreen(
                            words = repository.getFavorites(),
                            onSelect = {
                                selectedWord = it
                                returnPage = "favorites"
                                page = "wordDetail"
                            },
                            onAdd = {},
                            showAddButton = false
                        )

                        "wordDetail" -> {
                            val word = selectedWord

                            if (word != null) {
                                WordDetailScreen(
                                    word = word,
                                    onEdit = {
                                        editingWord = word
                                        page = "wordForm"
                                    },
                                    onDelete = {
                                        deleteType = "word"
                                        deleteId = word.id
                                        deleteTitle = word.arabicWord
                                        showDeleteDialog = true
                                    },
                                    onFavorite = {
                                        val updated = word.copy(
                                            isFavorite = !word.isFavorite
                                        )

                                        repository.saveWord(updated)
                                        selectedWord = updated
                                        refresh()
                                    },
                                    onAddAnother = {
                                        editingWord = null
                                        page = "wordForm"
                                    }
                                )
                            }
                        }

                        "wordForm" -> {
                            val word = editingWord

                            WordForm(
                                initialWord = word?.arabicWord ?: "",
                                initialMeaning = word?.urduMeaning ?: "",
                                initialRoot = word?.root ?: "",
                                initialBab = word?.bab ?: "",
                                initialNotes = word?.notes ?: ""
                            ) { arabic, meaning, root, bab, notes ->

                                val newWord = WordEntry(
                                    id = word?.id
                                        ?: java.util.UUID.randomUUID().toString(),
                                    arabicWord = arabic,
                                    urduMeaning = meaning,
                                    root = root,
                                    bab = bab,
                                    notes = notes,
                                    isFavorite = word?.isFavorite ?: false
                                )

                                pendingWord = newWord

                                if (
                                    DictionaryRules.hasDuplicate(
                                        newWord,
                                        repository.getWords()
                                    )
                                ) {
                                    showDuplicateDialog = true
                                } else {
                                    repository.saveWord(newWord)
                                    selectedWord = newWord
                                    refresh()

                                    page = if (
                                        word == null &&
                                        returnPage == "wordList"
                                    ) {
                                        "wordList"
                                    } else {
                                        "wordDetail"
                                    }
                                }
                            }
                        }

                        "expressions" -> ExpressionListScreen(
                            entries = expressions,
                            onSelect = {
                                selectedExpression = it
                                returnPage = "expressions"
                                page = "expressionDetail"
                            },
                            onAdd = {
                                editingExpression = null
                                returnPage = "expressions"
                                page = "expressionForm"
                            }
                        )

                        "expressionDetail" -> {
                            val entry = selectedExpression

                            if (entry != null) {
                                SimpleDetailScreen(
                                    title = entry.title.ifBlank {
                                        entry.expression
                                    },
                                    content = buildString {
                                        append(entry.expression)

                                        if (entry.meaning.isNotBlank()) {
                                            append("\n\n" + entry.meaning)
                                        }

                                        if (entry.notes.isNotBlank()) {
                                            append("\n\n" + entry.notes)
                                        }
                                    },
                                    onEdit = {
                                        editingExpression = entry
                                        page = "expressionForm"
                                    },
                                    onDelete = {
                                        deleteType = "expression"
                                        deleteId = entry.id
                                        deleteTitle = entry.title.ifBlank {
                                            entry.expression
                                        }
                                        showDeleteDialog = true
                                    }
                                )
                            }
                        }

                        "expressionForm" -> {
                            val entry = editingExpression

                            ExpressionForm(
                                initialTitle = entry?.title ?: "",
                                initialExpression = entry?.expression ?: "",
                                initialMeaning = entry?.meaning ?: "",
                                initialNotes = entry?.notes ?: ""
                            ) { title, expression, meaning, notes ->

                                val saved = ExpressionEntry(
                                    id = entry?.id
                                        ?: java.util.UUID.randomUUID().toString(),
                                    title = title,
                                    expression = expression,
                                    meaning = meaning,
                                    notes = notes
                                )

                                repository.saveExpression(saved)
                                selectedExpression = saved
                                refresh()
                                page = "expressionDetail"
                            }
                        }

                        "shards" -> ShardListScreen(
                            entries = shards,
                            onSelect = {
                                selectedShard = it
                                returnPage = "shards"
                                page = "shardDetail"
                            },
                            onAdd = {
                                editingShard = null
                                returnPage = "shards"
                                page = "shardForm"
                            }
                        )

                        "shardDetail" -> {
                            val entry = selectedShard

                            if (entry != null) {
                                SimpleDetailScreen(
                                    title = entry.title.ifBlank {
                                        entry.content.trim().take(60)
                                    },
                                    content = entry.content,
                                    onEdit = {
                                        editingShard = entry
                                        page = "shardForm"
                                    },
                                    onDelete = {
                                        deleteType = "shard"
                                        deleteId = entry.id
                                        deleteTitle = entry.title.ifBlank {
                                            entry.content.trim().take(60)
                                        }
                                        showDeleteDialog = true
                                    }
                                )
                            }
                        }

                        "shardForm" -> {
                            val entry = editingShard

                            ShardForm(
                                initialTitle = entry?.title ?: "",
                                initialContent = entry?.content ?: ""
                            ) { title, content ->

                                val saved = ShardEntry(
                                    id = entry?.id
                                        ?: java.util.UUID.randomUUID().toString(),
                                    title = title,
                                    content = content
                                )

                                repository.saveShard(saved)
                                selectedShard = saved
                                refresh()
                                page = "shardDetail"
                            }
                        }

                        "search" -> SearchScreen(
                            query = searchText,
                            onQueryChange = {
                                searchText = it
                            },
                            words = words.filter {
                                it.id in matchedWordIds
                            },
                            expressions = expressions.filter {
                                it.id in matchedExpressionIds
                            },
                            shards = shards.filter {
                                it.id in matchedShardIds
                            },
                            onWordClick = {
                                selectedWord = it
                                returnPage = "search"
                                page = "wordDetail"
                            },
                            onExpressionClick = {
                                selectedExpression = it
                                returnPage = "search"
                                page = "expressionDetail"
                            },
                            onShardClick = {
                                selectedShard = it
                                returnPage = "search"
                                page = "shardDetail"
                            }
                        )

                        "settings" -> SettingsScreen(
                            darkMode = darkMode,
                            fontSize = fontSize,
                            onDarkModeChange = {
                                darkMode = it
                                preferences.isDarkMode = it
                            },
                            onFontSizeChange = {
                                fontSize = it
                                preferences.fontSize = it
                            },
                            onExportBackup = {
                                exportLauncher.launch(
                                    "dhakhirat_backup.json"
                                )
                            },
                            onImportBackup = {
                                importLauncher.launch(
                                    arrayOf(
                                        "application/json",
                                        "text/*"
                                    )
                                )
                            }
                        )
                    }
                }
            }
        }
    }

    if (showDuplicateDialog && pendingWord != null) {
        DuplicateWordDialog(
            word = pendingWord!!.arabicWord,
            onSaveAnyway = {
                val word = pendingWord!!

                repository.saveWord(word)
                selectedWord = word
                pendingWord = null
                showDuplicateDialog = false
                refresh()

                page = if (
                    editingWord == null &&
                    returnPage == "wordList"
                ) {
                    "wordList"
                } else {
                    "wordDetail"
                }
            },
            onCancel = {
                pendingWord = null
                showDuplicateDialog = false
            }
        )
    }

    if (showDeleteDialog) {
        DeleteConfirmDialog(
            title = deleteTitle,
            onConfirm = {
                when (deleteType) {
                    "word" -> repository.deleteWord(deleteId)
                    "expression" -> repository.deleteExpression(deleteId)
                    "shard" -> repository.deleteShard(deleteId)
                }

                showDeleteDialog = false
                refresh()
                page = returnPage
            },
            onDismiss = {
                showDeleteDialog = false
            }
        )
    }
}
