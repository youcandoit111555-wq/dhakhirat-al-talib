
package com.dhakhirat.talib.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dhakhirat.talib.data.*

@Composable
fun SearchScreen(
    query: String,
    onQueryChange: (String) -> Unit,
    words: List<WordEntry>,
    expressions: List<ExpressionEntry>,
    shards: List<ShardEntry>,
    onWordClick: (WordEntry) -> Unit,
    onExpressionClick: (ExpressionEntry) -> Unit,
    onShardClick: (ShardEntry) -> Unit
) {
    val searchIsEmpty = ArabicText.normalize(query).isBlank()

    Column(modifier = Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            label = { Text("ابحث في الذخيرة") }
        )

        Spacer(Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            if (searchIsEmpty) {
                item {
                    Text(
                        "اكتب كلمة للبحث",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            } else if (
                words.isEmpty() &&
                expressions.isEmpty() &&
                shards.isEmpty()
            ) {
                item {
                    Text(
                        "لا توجد نتائج",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            if (words.isNotEmpty()) {
                item {
                    Text("الألفاظ", style = MaterialTheme.typography.titleMedium)
                }

                items(words, key = { it.id }) { word ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onWordClick(word) }
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Text(
                                word.arabicWord,
                                style = MaterialTheme.typography.titleMedium
                            )
                            if (word.urduMeaning.isNotBlank()) {
                                Text(word.urduMeaning)
                            }
                            if (word.root.isNotBlank()) {
                                Text("الجذر: ${word.root}")
                            }
                        }
                    }
                }
            }

            if (expressions.isNotEmpty()) {
                item {
                    Text("التعبيرات", style = MaterialTheme.typography.titleMedium)
                }

                items(expressions, key = { it.id }) { entry ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onExpressionClick(entry) }
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Text(
                                entry.title.ifBlank { entry.expression },
                                style = MaterialTheme.typography.titleMedium
                            )
                            if (entry.meaning.isNotBlank()) {
                                Text(entry.meaning)
                            }
                        }
                    }
                }
            }

            if (shards.isNotEmpty()) {
                item {
                    Text("الشذرات", style = MaterialTheme.typography.titleMedium)
                }

                items(shards, key = { it.id }) { entry ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onShardClick(entry) }
                    ) {
                        Column(Modifier.padding(14.dp)) {
                            Text(
                                entry.title.ifBlank {
                                    entry.content.trim().take(60)
                                },
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(entry.content, maxLines = 3)
                        }
                    }
                }
            }
        }
    }
}
