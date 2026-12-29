
package com.dhakhirat.talib.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WordForm(
    initialWord: String = "",
    initialMeaning: String = "",
    initialRoot: String = "",
    initialBab: String = "",
    initialNotes: String = "",
    onSave: (String, String, String, String, String) -> Unit
) {
    var word by remember { mutableStateOf(initialWord) }
    var meaning by remember { mutableStateOf(initialMeaning) }
    var root by remember { mutableStateOf(initialRoot) }
    var bab by remember { mutableStateOf(initialBab) }
    var notes by remember { mutableStateOf(initialNotes) }

    Column(
        modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(word, { word = it }, label = { Text("اللفظ العربي") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(meaning, { meaning = it }, label = { Text("المعنى بالأردية") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(root, { root = it }, label = { Text("الجذر / المادة") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(bab, { bab = it }, label = { Text("الباب") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(notes, { notes = it }, label = { Text("ملاحظات") }, modifier = Modifier.fillMaxWidth(), minLines = 3)

        Button(
            onClick = { onSave(word.trim(), meaning.trim(), root.trim(), bab.trim(), notes.trim()) },
            enabled = word.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("حفظ اللفظ")
        }
    }
}

@Composable
fun ExpressionForm(
    initialTitle: String = "",
    initialExpression: String = "",
    initialMeaning: String = "",
    initialNotes: String = "",
    onSave: (String, String, String, String) -> Unit
) {
    var title by remember { mutableStateOf(initialTitle) }
    var expression by remember { mutableStateOf(initialExpression) }
    var meaning by remember { mutableStateOf(initialMeaning) }
    var notes by remember { mutableStateOf(initialNotes) }

    Column(
        modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(title, { title = it }, label = { Text("العنوان (اختياري)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(expression, { expression = it }, label = { Text("التعبير") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
        OutlinedTextField(meaning, { meaning = it }, label = { Text("المعنى") }, modifier = Modifier.fillMaxWidth(), minLines = 2)
        OutlinedTextField(notes, { notes = it }, label = { Text("ملاحظات") }, modifier = Modifier.fillMaxWidth(), minLines = 3)

        Button(
            onClick = { onSave(title.trim(), expression.trim(), meaning.trim(), notes.trim()) },
            enabled = expression.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("حفظ التعبير")
        }
    }
}

@Composable
fun ShardForm(
    initialTitle: String = "",
    initialContent: String = "",
    onSave: (String, String) -> Unit
) {
    var title by remember { mutableStateOf(initialTitle) }
    var content by remember { mutableStateOf(initialContent) }

    Column(
        modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            title,
            { title = it },
            label = { Text("العنوان (اختياري)") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            content,
            { content = it },
            label = { Text("المحتوى") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 6
        )

        Button(
            onClick = { onSave(title.trim(), content.trim()) },
            enabled = content.isNotBlank(),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("حفظ الشذرة")
        }
    }
}
