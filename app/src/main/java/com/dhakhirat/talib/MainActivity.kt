
package com.dhakhirat.talib

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Cream = Color(0xFFF7F0E3)
private val Brown = Color(0xFF76543A)
private val DarkBrown = Color(0xFF493322)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DhakhiratApp()
        }
    }
}

@Composable
fun DhakhiratApp() {
    var currentPage by remember { mutableStateOf("الرئيسية") }
    var searchText by remember { mutableStateOf("") }

    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Cream
        ) {
            CompositionLocalProvider(
                LocalLayoutDirection provides androidx.compose.ui.unit.LayoutDirection.Rtl
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(20.dp)
                ) {
                    if (currentPage == "الرئيسية") {
                        Text(
                            text = "ذخيرة الطالب",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold,
                            color = DarkBrown
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        OutlinedTextField(
                            value = searchText,
                            onValueChange = { searchText = it },
                            modifier = Modifier.fillMaxWidth(),
                            placeholder = { Text("ابحث في جميع الأقسام") },
                            leadingIcon = {
                                Icon(Icons.Default.Search, contentDescription = null)
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp)
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        Button(
                            onClick = { currentPage = "إضافة لفظ" },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Brown
                            )
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("إضافة لفظ جديد")
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        val sections = listOf(
                            "ذخيرة الألفاظ" to Icons.Default.MenuBook,
                            "التعبيرات" to Icons.Default.Description,
                            "الكلمات المفضلة" to Icons.Default.Star,
                            "الشذرات" to Icons.Default.Lightbulb,
                            "الإعدادات" to Icons.Default.Settings
                        )

                        LazyColumn(
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(sections.size) { index ->
                                val section = sections[index]
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            currentPage = section.first
                                        },
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = Color.White
                                    ),
                                    elevation = CardDefaults.cardElevation(3.dp)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(20.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            section.second,
                                            contentDescription = null,
                                            tint = Brown,
                                            modifier = Modifier.size(28.dp)
                                        )
                                        Spacer(modifier = Modifier.width(16.dp))
                                        Text(
                                            section.first,
                                            fontSize = 20.sp,
                                            fontWeight = FontWeight.SemiBold,
                                            color = DarkBrown
                                        )
                                    }
                                }
                            }
                        }
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(
                                onClick = { currentPage = "الرئيسية" }
                            ) {
                                Icon(
                                    Icons.Default.ArrowBack,
                                    contentDescription = "رجوع"
                                )
                            }

                            Text(
                                currentPage,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = DarkBrown
                            )
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            "سيتم تجهيز هذا القسم في المرحلة القادمة.",
                            fontSize = 18.sp,
                            color = Brown
                        )
                    }
                }
            }
        }
    }
}
