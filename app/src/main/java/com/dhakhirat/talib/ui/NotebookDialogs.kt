package com.dhakhirat.talib.ui

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun DeleteConfirmDialog(
    title: String,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("تأكيد الحذف") },
        text = { Text("هل تريد حذف: $title ؟") },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text("حذف") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("إلغاء") }
        }
    )
}

@Composable
fun DuplicateWordDialog(
    word: String,
    onSaveAnyway: () -> Unit,
    onCancel: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onCancel,
        title = { Text("لفظ مكرر") },
        text = { Text("هذا اللفظ موجود من قبل: $word. هل تريد حفظه على أي حال؟") },
        confirmButton = {
            TextButton(onClick = onSaveAnyway) { Text("حفظ على أي حال") }
        },
        dismissButton = {
            TextButton(onClick = onCancel) { Text("إلغاء") }
        }
    )
}
