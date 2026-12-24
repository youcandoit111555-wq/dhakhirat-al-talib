package com.dhakhirat.talib.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen(
    darkMode: Boolean,
    fontSize: String,
    onDarkModeChange: (Boolean) -> Unit,
    onFontSizeChange: (String) -> Unit,
    onExportBackup: () -> Unit,
    onImportBackup: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("الوضع الليلي", style = MaterialTheme.typography.titleMedium)
            Switch(checked = darkMode, onCheckedChange = onDarkModeChange)
        }

        Text("حجم الخط", style = MaterialTheme.typography.titleMedium)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("small" to "صغير", "medium" to "متوسط", "large" to "كبير").forEach { option ->
                FilterChip(
                    selected = fontSize == option.first,
                    onClick = { onFontSizeChange(option.first) },
                    label = { Text(option.second) }
                )
            }
        }

        HorizontalDivider()
        Text("النسخ الاحتياطي", style = MaterialTheme.typography.titleMedium)
        Button(onClick = onExportBackup, modifier = Modifier.fillMaxWidth()) {
            Text("إنشاء نسخة احتياطية")
        }
        OutlinedButton(onClick = onImportBackup, modifier = Modifier.fillMaxWidth()) {
            Text("استعادة نسخة احتياطية")
        }
    }
}
