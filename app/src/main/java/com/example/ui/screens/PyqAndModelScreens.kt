package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.QuestionEntity
import com.example.data.model.SubjectId
import com.example.data.seed.FullPaperBuilder
import com.example.ui.theme.DevanagariFont
import com.example.ui.theme.RoyalEmerald
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.UrduArabicFont

/**
 * Full A-to-Z 2022–2026 PYQ Papers:
 * Every subject & every year (2026, 2025, 2024, 2023, 2022) displays a complete
 * 39-question Bihar Board paper: 26 Objective + 8 Two-Mark + 5 Five/Ten-Mark questions.
 */
@Composable
fun PyqFullPapersScreen(
    allQuestions: List<QuestionEntity>,
    onToggleSave: (QuestionEntity) -> Unit
) {
    var selectedSubject by remember { mutableStateOf<SubjectId?>(null) }
    var selectedYear by remember { mutableStateOf("2026") }
    var sectionFilter by remember { mutableStateOf("ALL") } // ALL, OBJ, 2M, 5M

    BackHandler(enabled = selectedSubject != null) {
        selectedSubject = null
    }

    if (selectedSubject == null) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "2022–2026 PYQ Papers",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Full A-to-Z Bihar Board exam papers for every single year (26 Objective + 8 Two-Marks + 5 Long).",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            items(SubjectId.entries, key = { it.name }) { sub ->
                BigSubjectPaperCard(
                    subject = sub,
                    summaryLine = "5 Full Papers (2022–2026) • 26 Obj + 8 (2M) + 5 (5M/10M) each",
                    badgeText = "39 Qs per Year • 195 Total",
                    tag = "pyq_subject_${sub.name.lowercase()}",
                    onClick = {
                        selectedSubject = sub
                        selectedYear = "2026"
                        sectionFilter = "ALL"
                    }
                )
            }
        }
    } else {
        val sub = selectedSubject!!
        val years = listOf("2026", "2025", "2024", "2023", "2022")
        val paper = remember(allQuestions, sub, selectedYear) {
            FullPaperBuilder.buildPaper(sub, selectedYear, allQuestions)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            PaperBackHeader(
                title = paper.title,
                subtitle = "${paper.objectives.size} Obj + ${paper.shortAnswers2M.size} (2M) + ${paper.longAnswers5M10M.size} (5M/10M) = ${paper.totalCount} Qs",
                onBack = { selectedSubject = null }
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(years) { yr ->
                            FilterChip(
                                selected = selectedYear == yr,
                                onClick = { selectedYear = yr },
                                label = { Text("Paper $yr") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = RoyalEmerald,
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                    Spacer(Modifier.height(4.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item { FilterChip(selected = sectionFilter == "ALL", onClick = { sectionFilter = "ALL" }, label = { Text("Full (${paper.totalCount})") }) }
                        item { FilterChip(selected = sectionFilter == "OBJ", onClick = { sectionFilter = "OBJ" }, label = { Text("Objective (${paper.objectives.size})") }) }
                        item { FilterChip(selected = sectionFilter == "2M", onClick = { sectionFilter = "2M" }, label = { Text("2 Marks (${paper.shortAnswers2M.size})") }) }
                        item { FilterChip(selected = sectionFilter == "5M", onClick = { sectionFilter = "5M" }, label = { Text("5M/10M (${paper.longAnswers5M10M.size})") }) }
                    }
                }

                if (sectionFilter == "ALL" || sectionFilter == "OBJ") {
                    item { PaperSectionBadge("SECTION A • 1-MARK OBJECTIVE (${paper.objectives.size})", RoyalEmerald) }
                    itemsIndexed(paper.objectives, key = { idx, it -> "pyq_o_${selectedYear}_${idx}_${it.id}" }) { idx, q ->
                        SimpleQuestionAnswerCard(
                            q = q.copy(topicTag = "Q${idx + 1} • ${q.topicTag}"),
                            onToggleSave = onToggleSave
                        )
                    }
                }
                if (sectionFilter == "ALL" || sectionFilter == "2M") {
                    item { PaperSectionBadge("SECTION B • 2-MARK SHORT ANSWERS (${paper.shortAnswers2M.size})", RoyalGold) }
                    itemsIndexed(paper.shortAnswers2M, key = { idx, it -> "pyq_2_${selectedYear}_${idx}_${it.id}" }) { idx, q ->
                        SimpleQuestionAnswerCard(
                            q = q.copy(topicTag = "2M Q${idx + 1} • ${q.topicTag}"),
                            onToggleSave = onToggleSave
                        )
                    }
                }
                if (sectionFilter == "ALL" || sectionFilter == "5M") {
                    item { PaperSectionBadge("SECTION C • 5M / 10M LONG ANSWERS (${paper.longAnswers5M10M.size})", sub.accentColor) }
                    itemsIndexed(paper.longAnswers5M10M, key = { idx, it -> "pyq_5_${selectedYear}_${idx}_${it.id}" }) { idx, q ->
                        SimpleQuestionAnswerCard(
                            q = q.copy(topicTag = "Long Q${idx + 1} • ${q.topicTag}"),
                            onToggleSave = onToggleSave
                        )
                    }
                }
            }
        }
    }
}

/**
 * Upgraded Model Set 2027:
 * Subject-wise vertical cards with complete official pattern (26 Obj + 8 Two-Marks + 5 Long).
 */
@Composable
fun ModelSet2027Screen(
    allQuestions: List<QuestionEntity>,
    onToggleSave: (QuestionEntity) -> Unit
) {
    var selectedSubject by remember { mutableStateOf<SubjectId?>(null) }
    var sectionFilter by remember { mutableStateOf("ALL") }

    BackHandler(enabled = selectedSubject != null) {
        selectedSubject = null
    }

    if (selectedSubject == null) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = RoyalEmerald,
                    border = BorderStroke(1.5.dp, RoyalGold),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Verified, contentDescription = null, tint = RoyalGold, modifier = Modifier.size(34.dp))
                        Spacer(Modifier.width(12.dp))
                        Column {
                            Text("Official Pattern Model Set 2027", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = Color.White)
                            Text("Full 39-question board prediction paper for every subject (26 Obj + 8 2M + 5 Long).", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.85f))
                        }
                    }
                }
            }
            items(SubjectId.entries, key = { it.name }) { sub ->
                BigSubjectPaperCard(
                    subject = sub,
                    summaryLine = "26 Objective • 8 Two-Mark • 5 Long / Proof Answers",
                    badgeText = "MODEL SET 2027 • 39 Qs",
                    tag = "model_subject_${sub.name.lowercase()}",
                    onClick = {
                        selectedSubject = sub
                        sectionFilter = "ALL"
                    }
                )
            }
        }
    } else {
        val sub = selectedSubject!!
        val paper = remember(allQuestions, sub) {
            FullPaperBuilder.buildPaper(sub, "MODEL_2027", allQuestions)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
        ) {
            PaperBackHeader(
                title = paper.title,
                subtitle = "Official Pattern • ${paper.totalCount} Full VVI Questions",
                onBack = { selectedSubject = null }
            )
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item { FilterChip(selected = sectionFilter == "ALL", onClick = { sectionFilter = "ALL" }, label = { Text("Full Paper (${paper.totalCount})") }) }
                        item { FilterChip(selected = sectionFilter == "OBJ", onClick = { sectionFilter = "OBJ" }, label = { Text("Objective (${paper.objectives.size})") }) }
                        item { FilterChip(selected = sectionFilter == "2M", onClick = { sectionFilter = "2M" }, label = { Text("2 Marks (${paper.shortAnswers2M.size})") }) }
                        item { FilterChip(selected = sectionFilter == "5M", onClick = { sectionFilter = "5M" }, label = { Text("5M/10M (${paper.longAnswers5M10M.size})") }) }
                    }
                }
                if (sectionFilter == "ALL" || sectionFilter == "OBJ") {
                    item { PaperSectionBadge("OBJECTIVE • 1 MARK VVI (${paper.objectives.size})", RoyalEmerald) }
                    itemsIndexed(paper.objectives, key = { idx, it -> "m27_o_${idx}_${it.id}" }) { idx, q ->
                        SimpleQuestionAnswerCard(
                            q = q.copy(topicTag = "Q${idx + 1} • ${q.topicTag}"),
                            onToggleSave = onToggleSave
                        )
                    }
                }
                if (sectionFilter == "ALL" || sectionFilter == "2M") {
                    item { PaperSectionBadge("SHORT ANSWER • 2 MARKS VVI (${paper.shortAnswers2M.size})", RoyalGold) }
                    itemsIndexed(paper.shortAnswers2M, key = { idx, it -> "m27_2_${idx}_${it.id}" }) { idx, q ->
                        SimpleQuestionAnswerCard(
                            q = q.copy(topicTag = "2M Q${idx + 1} • ${q.topicTag}"),
                            onToggleSave = onToggleSave
                        )
                    }
                }
                if (sectionFilter == "ALL" || sectionFilter == "5M") {
                    item { PaperSectionBadge("LONG ANSWER • 5M / 10M VVI (${paper.longAnswers5M10M.size})", sub.accentColor) }
                    itemsIndexed(paper.longAnswers5M10M, key = { idx, it -> "m27_5_${idx}_${it.id}" }) { idx, q ->
                        SimpleQuestionAnswerCard(
                            q = q.copy(topicTag = "Long Q${idx + 1} • ${q.topicTag}"),
                            onToggleSave = onToggleSave
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BigSubjectPaperCard(
    subject: SubjectId,
    summaryLine: String,
    badgeText: String,
    tag: String,
    onClick: () -> Unit
) {
    val icon = when (subject) {
        SubjectId.URDU -> Icons.AutoMirrored.Rounded.MenuBook
        SubjectId.NON_HINDI -> Icons.Rounded.Translate
        SubjectId.MATHEMATICS -> Icons.Rounded.Calculate
        SubjectId.SCIENCE -> Icons.Rounded.Science
        SubjectId.SOCIAL_SCIENCE -> Icons.Rounded.Public
        SubjectId.ENGLISH -> Icons.Rounded.HistoryEdu
    }
    val nativeFont = if (subject.isRtl) UrduArabicFont else DevanagariFont

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag(tag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(subject.accentColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = subject.titleEn, tint = subject.accentColor, modifier = Modifier.size(28.dp))
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(subject.titleEn, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("(${subject.nativeScript})", fontFamily = nativeFont, fontSize = 14.sp, fontWeight = FontWeight.SemiBold, color = subject.accentColor)
                }
                Text(summaryLine, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Surface(shape = RoundedCornerShape(6.dp), color = RoyalGold.copy(alpha = 0.15f)) {
                    Text(badgeText, style = MaterialTheme.typography.labelSmall, color = RoyalGold, modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp))
                }
            }
            Icon(Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = "Open ${subject.titleEn}", tint = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun PaperBackHeader(title: String, subtitle: String, onBack: () -> Unit) {
    Surface(
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back to Subjects", tint = RoyalEmerald)
            }
            Column {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(subtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun PaperSectionBadge(label: String, tint: Color) {
    Surface(
        shape = RoundedCornerShape(10.dp),
        color = tint.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, tint.copy(alpha = 0.5f)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = tint,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
        )
    }
}
