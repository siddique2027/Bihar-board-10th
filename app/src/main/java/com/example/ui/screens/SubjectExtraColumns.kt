package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.QuestionEntity
import com.example.data.model.SubjectId
import com.example.data.seed.SeedMeta
import com.example.ui.components.SubjectAwareText
import com.example.ui.theme.MonoLedFont
import com.example.ui.theme.RoyalEmerald
import com.example.ui.theme.RoyalGold

/**
 * Column 6: Grammar, Sutr & interactive pH Chart (0-14)
 */
@Composable
fun GrammarSutrPhColumnView(
    subject: SubjectId,
    items: List<QuestionEntity>,
    onToggleSave: (QuestionEntity) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Grammar, Sutr & pH Chart", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        items(items, key = { it.id }) { q ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, subject.accentColor.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Surface(shape = RoundedCornerShape(6.dp), color = subject.accentColor.copy(alpha = 0.14f)) {
                            Text(q.topicTag, style = MaterialTheme.typography.labelSmall, color = subject.accentColor, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                        }
                        Spacer(Modifier.weight(1f))
                        IconButton(onClick = { onToggleSave(q) }) {
                            Icon(if (q.isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder, contentDescription = "Bookmark", tint = RoyalGold)
                        }
                    }
                    SubjectAwareText(q.questionText, subject, MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    SubjectAwareText(q.answerText, subject, MaterialTheme.typography.bodySmall)
                }
            }
        }

        // Visual pH Scale Chart 0-14 for Science
        if (subject == SubjectId.SCIENCE) {
            item {
                Spacer(Modifier.height(4.dp))
                Text("Interactive Universal pH Chart (0 – 14)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            }
            items(SeedMeta.phChart, key = { it.ph }) { ph ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, Color(ph.colorHex).copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .background(Color(ph.colorHex)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(ph.ph.toString(), fontFamily = MonoLedFont, fontWeight = FontWeight.Bold, color = Color.White)
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(ph.substance, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                            Text(ph.nature, style = MaterialTheme.typography.labelSmall, color = Color(ph.colorHex))
                        }
                    }
                }
            }
        }
    }
}

/**
 * Column 7: Formats & 5-Type Lekh (bordered official box formats + 5 essay topics)
 */
@Composable
fun FormatsLekhColumnView(
    subject: SubjectId,
    items: List<QuestionEntity>,
    onToggleSave: (QuestionEntity) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Official Formats & 5-Type Lekh", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        items(items, key = { it.id }) { q ->
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(2.dp, RoyalGold.copy(alpha = 0.7f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Surface(shape = RoundedCornerShape(6.dp), color = RoyalGold.copy(alpha = 0.16f)) {
                            Text(q.topicTag, style = MaterialTheme.typography.labelSmall, color = RoyalGold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                        }
                        Spacer(Modifier.weight(1f))
                        IconButton(onClick = { onToggleSave(q) }) {
                            Icon(if (q.isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder, contentDescription = "Bookmark", tint = RoyalGold)
                        }
                    }
                    SubjectAwareText(q.questionText, subject, MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.background,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        SubjectAwareText(q.answerText, subject, MaterialTheme.typography.bodySmall, modifier = Modifier.padding(12.dp))
                    }
                }
            }
        }
    }
}

/**
 * Column 8: Saved & Custom Extra Slot
 */
@Composable
fun SavedAndCustomExtraColumnView(
    subject: SubjectId,
    savedItems: List<QuestionEntity>,
    customItems: List<QuestionEntity>,
    onToggleSave: (QuestionEntity) -> Unit,
    onAddCustomExtra: (SubjectId, String, String) -> Unit
) {
    var titleInput by remember { mutableStateOf("") }
    var noteInput by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Saved & Custom Extra", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, RoyalEmerald.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Add Custom Note / Extra Question", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    OutlinedTextField(
                        value = titleInput,
                        onValueChange = { titleInput = it },
                        label = { Text("Heading / Question") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = noteInput,
                        onValueChange = { noteInput = it },
                        label = { Text("Answer / Revision Note") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = {
                            if (titleInput.isNotBlank()) {
                                onAddCustomExtra(subject, titleInput, noteInput.ifBlank { "Personal revision note" })
                                titleInput = ""
                                noteInput = ""
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Save to Custom Slot")
                    }
                }
            }
        }

        val combined = (customItems + savedItems).distinctBy { it.id }
        if (combined.isEmpty()) {
            item {
                Text(
                    text = "No saved or custom notes in ${subject.titleEn} yet.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            items(combined, key = { it.id }) { q ->
                SimpleQuestionAnswerCard(q = q, onToggleSave = onToggleSave)
            }
        }
    }
}
