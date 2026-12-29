package com.dhakhirat.talib.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dhakhirat.talib.data.DictionaryOrganizer
import com.dhakhirat.talib.data.WordEntry

@Composable
fun AlphabetScreen(
    onSelect: (String) -> Unit
) {
    val sections =
        DictionaryOrganizer.arabicLetters + DictionaryOrganizer.NO_ROOT

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(sections) { section ->
            Card(
                onClick = { onSelect(section) },
                modifier = Modifier.height(76.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Box(
                    Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        section,
                        style = MaterialTheme.typography.titleLarge
                    )
                }
            }
        }
    }
}

@Composable
fun WordListScreen(
    words: List<WordEntry>,
    onSelect: (WordEntry) -> Unit,
    onAdd: () -> Unit,
    showAddButton: Boolean = true
) {
    Column(Modifier.fillMaxSize()) {
        if (showAddButton) {
            Button(
                onClick = onAdd,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("إضافة لفظ جديد")
            }
            Spacer(Modifier.height(8.dp))
        }

        if (words.isEmpty()) {
            Text(
                "لا توجد ألفاظ في هذا القسم",
                modifier = Modifier.padding(16.dp)
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(words, key = { it.id }) { word ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelect(word) },
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                word.arabicWord,
                                style = MaterialTheme.typography.titleLarge
                            )
                            if (word.urduMeaning.isNotBlank()) {
                                Text(
                                    word.urduMeaning,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun WordDetailScreen(
    word: WordEntry,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onFavorite: () -> Unit,
    onAddAnother: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            word.arabicWord,
            style = MaterialTheme.typography.headlineMedium
        )

        if (word.urduMeaning.isNotBlank()) {
            Text("المعنى: ${word.urduMeaning}")
        }

        if (word.root.isNotBlank()) {
            Text("الجذر / المادة: ${word.root}")
        }

        if (word.bab.isNotBlank()) {
            Text("الباب: ${word.bab}")
        }

        if (word.notes.isNotBlank()) {
            Text("ملاحظات: ${word.notes}")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = onFavorite,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(
                    horizontal = 4.dp,
                    vertical = 8.dp
                )
            ) {
                Text(
                    if (word.isFavorite) "إزالة المفضلة" else "المفضلة",
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1
                )
            }

            Button(
                onClick = onEdit,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(
                    horizontal = 4.dp,
                    vertical = 8.dp
                )
            ) {
                Text(
                    "تعديل",
                    style = MaterialTheme.typography.labelSmall
                )
            }

            TextButton(
                onClick = onDelete,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(
                    horizontal = 4.dp,
                    vertical = 8.dp
                )
            ) {
                Text(
                    "حذف",
                    style = MaterialTheme.typography.labelSmall
                )
            }

            OutlinedButton(
                onClick = onAddAnother,
                contentPadding = PaddingValues(0.dp),
                modifier = Modifier.size(44.dp)
            ) {
                Text(
                    "＋",
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    }
}
