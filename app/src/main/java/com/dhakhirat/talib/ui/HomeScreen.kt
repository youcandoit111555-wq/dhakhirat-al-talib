package com.dhakhirat.talib.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.dhakhirat.talib.data.SearchSuggestion

@Composable
fun HomeScreen(
    searchQuery: String,
    suggestions: List<SearchSuggestion>,
    searchMode: String,
    onSearchModeChange: (String) -> Unit,
    onSearchChange: (String) -> Unit,
    onSearch: () -> Unit,
    onSuggestionClick: (SearchSuggestion) -> Unit,
    onAddWord: () -> Unit,
    onWords: () -> Unit,
    onExpressions: () -> Unit,
    onFavorites: () -> Unit,
    onShards: () -> Unit,
    onSettings: () -> Unit
) {
    Box(modifier = Modifier.fillMaxSize()) {

        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 12.dp,
                end = 12.dp,
                top = 12.dp,
                bottom = 76.dp
            ),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            item(span = { GridItemSpan(3) }) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "ذخيرة الطالب",
                        style = MaterialTheme.typography.headlineMedium
                    )
                }
            }

            item(span = { GridItemSpan(3) }) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    label = {
                        Text("ابحث في الذخيرة")
                    },
                    trailingIcon = {
                        IconButton(onClick = onSearch) {
                            Icon(
                                Icons.Default.Search,
                                contentDescription = "بحث"
                            )
                        }
                    }
                )
            }

            item(span = { GridItemSpan(3) }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(
                        "عربی" to "arabic",
                        "اردو" to "urdu",
                        "جامع" to "all"
                    ).forEach { (label, value) ->

                        val selected = searchMode == value

                        Card(
                            onClick = {
                                onSearchModeChange(value)
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(24.dp),
                            colors = CardDefaults.cardColors(
                                containerColor =
                                    if (selected) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.surface
                                    }
                            ),
                            border = if (selected) null else
                                androidx.compose.foundation.BorderStroke(
                                    1.dp,
                                    MaterialTheme.colorScheme.outline
                                )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp),
                                horizontalArrangement =
                                    Arrangement.Center,
                                verticalAlignment =
                                    Alignment.CenterVertically
                            ) {
                                if (selected) {
                                    Text(
                                        "● ",
                                        color =
                                            MaterialTheme.colorScheme.onPrimary
                                    )
                                }

                                Text(
                                    text = label,
                                    color =
                                        if (selected) {
                                            MaterialTheme.colorScheme.onPrimary
                                        } else {
                                            MaterialTheme.colorScheme.onSurface
                                        },
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                        }
                    }
                }
            }

            // Add new word button
            item(span = { GridItemSpan(3) }) {
                Button(
                    onClick = onAddWord,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("إضافة كلمة جديدة")
                }
            }

            if (searchQuery.isNotBlank()) {
                items(
                    suggestions,
                    key = { "${it.section}-${it.entryId}" },
                    span = { GridItemSpan(3) }
                ) { suggestion ->
                    Card(
                        onClick = {
                            onSuggestionClick(suggestion)
                        },
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor =
                                MaterialTheme.colorScheme.surface
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Text(
                                suggestion.title,
                                style = MaterialTheme.typography.titleMedium
                            )

                            if (suggestion.subtitle.isNotBlank()) {
                                Text(
                                    suggestion.subtitle,
                                    style = MaterialTheme.typography.bodyMedium,
                                    maxLines = 2
                                )
                            }

                            Text(
                                suggestion.section,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }

            item(span = { GridItemSpan(3) }) {
                Card(
                    onClick = onWords,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(112.dp),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "ذخيرة الألفاظ",
                            color = MaterialTheme.colorScheme.onPrimary,
                            style = MaterialTheme.typography.headlineSmall
                        )
                    }
                }
            }

            item {
                HomeSectionCard(
                    title = "الكلمات المفضلة",
                    onClick = onFavorites
                )
            }

            item {
                HomeSectionCard(
                    title = "التعبيرات",
                    onClick = onExpressions
                )
            }

            item {
                HomeSectionCard(
                    title = "الشذرات",
                    onClick = onShards
                )
            }
        }

        IconButton(
            onClick = onSettings,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(12.dp)
                .size(48.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = "الإعدادات",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(30.dp)
            )
        }
    }
}

@Composable
private fun HomeSectionCard(
    title: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}
