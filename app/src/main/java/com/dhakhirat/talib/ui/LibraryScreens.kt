
package com.dhakhirat.talib.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dhakhirat.talib.data.ExpressionEntry
import com.dhakhirat.talib.data.ShardEntry

@Composable
fun ExpressionListScreen(
    entries: List<ExpressionEntry>,
    onSelect: (ExpressionEntry) -> Unit,
    onAdd: () -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        Button(onClick = onAdd, modifier = Modifier.fillMaxWidth()) {
            Text("إضافة تعبير جديد")
        }
        Spacer(Modifier.height(8.dp))
        if (entries.isEmpty()) {
            Text("لا توجد تعبيرات", modifier = Modifier.padding(16.dp))
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(entries, key = { it.id }) { entry ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onSelect(entry) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(entry.title.ifBlank { entry.expression }, style = MaterialTheme.typography.titleLarge)
                            if (entry.title.isNotBlank()) Text(entry.expression)
                            if (entry.meaning.isNotBlank()) Text(entry.meaning)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ShardListScreen(
    entries: List<ShardEntry>,
    onSelect: (ShardEntry) -> Unit,
    onAdd: () -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        Button(onClick = onAdd, modifier = Modifier.fillMaxWidth()) {
            Text("إضافة شذرة جديدة")
        }
        Spacer(Modifier.height(8.dp))
        if (entries.isEmpty()) {
            Text("لا توجد شذرات", modifier = Modifier.padding(16.dp))
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(entries, key = { it.id }) { entry ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { onSelect(entry) },
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                entry.title.ifBlank {
                                    entry.content.trim().take(60)
                                },
                                style = MaterialTheme.typography.titleLarge
                            )
                            Text(entry.content, maxLines = 3)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SimpleDetailScreen(
    title: String,
    content: String,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(title, style = MaterialTheme.typography.headlineSmall)
        Text(content, style = MaterialTheme.typography.bodyLarge)
        Button(onClick = onEdit, modifier = Modifier.fillMaxWidth()) {
            Text("تعديل")
        }
        TextButton(onClick = onDelete, modifier = Modifier.fillMaxWidth()) {
            Text("حذف")
        }
    }
}
