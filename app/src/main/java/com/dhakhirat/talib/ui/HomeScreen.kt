package com.dhakhirat.talib.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    searchQuery: String,
    onSearchChange: (String) -> Unit,
    onSearch: () -> Unit,
    onAddWord: () -> Unit,
    onWords: () -> Unit,
    onExpressions: () -> Unit,
    onFavorites: () -> Unit,
    onShards: () -> Unit,
    onSettings: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("ذخيرة الطالب", style = MaterialTheme.typography.headlineMedium)
        }
        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = onSearchChange,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                label = { Text("ابحث في الذخيرة") },
                trailingIcon = {
                    IconButton(onClick = onSearch) {
                        Icon(Icons.Default.Search, contentDescription = "بحث")
                    }
                }
            )
        }
        item {
            Button(onClick = onAddWord, modifier = Modifier.fillMaxWidth()) {
                Text("إضافة لفظ جديد")
            }
        }
        item { HomeSectionCard("ذخيرة الألفاظ", onWords) }
        item { HomeSectionCard("التعبيرات", onExpressions) }
        item { HomeSectionCard("الكلمات المفضلة", onFavorites) }
        item { HomeSectionCard("الشذرات", onShards) }
        item { HomeSectionCard("الإعدادات", onSettings) }
    }
}

@Composable
private fun HomeSectionCard(title: String, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Text(
            text = title,
            modifier = Modifier.padding(20.dp),
            style = MaterialTheme.typography.titleLarge
        )
    }
}
