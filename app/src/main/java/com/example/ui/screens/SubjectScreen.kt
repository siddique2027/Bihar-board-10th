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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.EditNote
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.QuestionEntity
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectColumn
import com.example.data.model.SubjectId
import com.example.data.model.VisualDiagramSpec
import com.example.ui.components.ConfettiOverlay
import com.example.ui.components.DualLedScoreboard
import com.example.ui.components.SubjectAwareText
import com.example.ui.components.TtsSpeakIconButton
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.RoyalEmerald
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.WrongRed
import com.example.ui.theme.WrongRedBg
import com.example.viewmodel.AsyncUiState

@Composable
fun SubjectHubScreen(
    subject: SubjectId,
    initialColumn: SubjectColumn?,
    allQuestions: List<QuestionEntity>,
    currentQuizScore: Int,
    allTimeQuizScore: Int,
    toggleMap: Map<String, Boolean>,
    visualLabState: AsyncUiState<VisualDiagramSpec>,
    onToggleSave: (QuestionEntity) -> Unit,
    onAddQuizScore: (Int) -> Unit,
    onResetCurrentQuiz: () -> Unit,
    onJumpToVisualLab: (SubjectId, String, String) -> Unit,
    onGenerateVisualSpec: (String, String, SubjectId) -> Unit,
    onAddCustomExtra: (SubjectId, String, String) -> Unit,
    onSpeak: (String, String) -> Unit
) {
    fun colEnabled(col: SubjectColumn): Boolean = toggleMap["col_${col.number}"] ?: true
    val availableCols = remember(toggleMap) { SubjectColumn.entries.filter { colEnabled(it) } }

    // Default to null -> show ALL 8 columns as large full-width vertical cards (1 per row)!
    var activeCol by remember(subject, initialColumn) {
        mutableStateOf(if (initialColumn != null && colEnabled(initialColumn)) initialColumn else null)
    }
    var labSubject by remember(subject) { mutableStateOf(subject) }

    // Back press returns to the 8-column menu first before exiting Subject
    BackHandler(enabled = activeCol != null) {
        activeCol = null
    }

    val subjectQuestions = remember(allQuestions, subject) {
        allQuestions.filter { it.subjectId == subject.name }
    }
    val objectives = remember(subjectQuestions) {
        subjectQuestions.filter { it.category == QuestionCategory.OBJECTIVE_1M.name }
    }
    val subj2M = remember(subjectQuestions) {
        subjectQuestions.filter { it.category == QuestionCategory.SUBJECTIVE_2M.name }
    }
    val subj5M = remember(subjectQuestions) {
        subjectQuestions.filter { it.category == QuestionCategory.SUBJECTIVE_5M.name }
    }
    val long10M = remember(subjectQuestions) {
        subjectQuestions.filter { it.category == QuestionCategory.LONG_10M.name }
    }
    val grammarItems = remember(subjectQuestions) {
        subjectQuestions.filter { it.category == QuestionCategory.GRAMMAR_SUTR.name }
    }
    val formatItems = remember(subjectQuestions) {
        subjectQuestions.filter { it.category == QuestionCategory.FORMAT_LEKH.name }
    }
    val savedItems = remember(subjectQuestions) {
        subjectQuestions.filter { it.isSaved }
    }
    val customItems = remember(subjectQuestions) {
        subjectQuestions.filter { it.category == QuestionCategory.CUSTOM_EXTRA.name }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        if (activeCol == null) {
            // 1 BOX PER LINE: All 8 columns displayed as large, full-width vertical cards!
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = subject.accentColor.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, subject.accentColor.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "${subject.titleEn} (${subject.nativeScript})",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold,
                                color = subject.accentColor
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = "${subject.subtitle} • ${subjectQuestions.size} Pre-loaded Questions",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                items(availableCols, key = { it.number }) { col ->
                    val meta = getColumnCardMeta(
                        col = col,
                        accent = subject.accentColor,
                        objCount = objectives.size,
                        subjCount = subj2M.size + subj5M.size,
                        long10Count = long10M.size,
                        grammarCount = grammarItems.size,
                        formatCount = formatItems.size,
                        savedCount = (savedItems + customItems).distinctBy { it.id }.size
                    )
                    SubjectColumnFullCard(
                        title = meta.title,
                        subtitle = meta.subtitle,
                        badgeText = meta.badge,
                        icon = meta.icon,
                        tint = meta.tint,
                        tag = "subject_col_card_${col.number}",
                        onClick = { activeCol = col }
                    )
                }
            }
        } else {
            // Inside selected column with crisp back-to-8-columns header bar
            Surface(
                color = MaterialTheme.colorScheme.surface,
                tonalElevation = 2.dp,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = { activeCol = null },
                        modifier = Modifier.testTag("column_back_to_menu")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back to 8 Columns",
                            tint = RoyalEmerald
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = activeCol!!.label,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Tap back to view all 8 columns of ${subject.titleEn}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            when (activeCol!!) {
                SubjectColumn.OBJECTIVE -> ObjectiveColumnView(
                    subject = subject,
                    items = objectives,
                    ttsEnabled = toggleMap["feat_tts_voice"] ?: true,
                    onToggleSave = onToggleSave,
                    onSpeak = onSpeak
                )
                SubjectColumn.QUIZ -> QuizColumnView(
                    subject = subject,
                    objectiveQuestions = objectives,
                    currentScore = currentQuizScore,
                    allTimeScore = allTimeQuizScore,
                    confettiEnabled = toggleMap["feat_confetti"] ?: true,
                    onAddScore = onAddQuizScore,
                    onResetCurrent = onResetCurrentQuiz
                )
                SubjectColumn.SUBJECTIVE -> SubjectiveColumnView(
                    subject = subject,
                    items2M = subj2M,
                    items5M = subj5M,
                    ttsEnabled = toggleMap["feat_tts_voice"] ?: true,
                    onToggleSave = onToggleSave,
                    onOpenLab = onJumpToVisualLab,
                    onSpeak = onSpeak
                )
                SubjectColumn.LONG_10M -> LongMarksColumnView(
                    subject = subject,
                    items = long10M,
                    ttsEnabled = toggleMap["feat_tts_voice"] ?: true,
                    onToggleSave = onToggleSave,
                    onOpenLab = onJumpToVisualLab,
                    onSpeak = onSpeak
                )
                SubjectColumn.VISUAL_LAB -> VisualLabContent(
                    selectedSubject = labSubject,
                    allQuestions = allQuestions,
                    visualLabState = visualLabState,
                    onSelectSubject = { labSubject = it },
                    onGenerateSpec = onGenerateVisualSpec,
                    onSpeak = onSpeak
                )
                SubjectColumn.GRAMMAR_SUTR -> GrammarSutrPhColumnView(
                    subject = subject,
                    items = grammarItems,
                    onToggleSave = onToggleSave
                )
                SubjectColumn.FORMATS_LEKH -> FormatsLekhColumnView(
                    subject = subject,
                    items = formatItems,
                    onToggleSave = onToggleSave
                )
                SubjectColumn.SAVED_EXTRA -> SavedAndCustomExtraColumnView(
                    subject = subject,
                    savedItems = savedItems,
                    customItems = customItems,
                    onToggleSave = onToggleSave,
                    onAddCustomExtra = onAddCustomExtra
                )
            }
        }
    }
}

private data class ColumnCardMeta(
    val title: String,
    val subtitle: String,
    val badge: String,
    val icon: ImageVector,
    val tint: Color
)

private fun getColumnCardMeta(
    col: SubjectColumn,
    accent: Color,
    objCount: Int,
    subjCount: Int,
    long10Count: Int,
    grammarCount: Int,
    formatCount: Int,
    savedCount: Int
): ColumnCardMeta = when (col) {
    SubjectColumn.OBJECTIVE -> ColumnCardMeta(
        title = "Objective (1 Mark VVI)",
        subtitle = "Active recall questions with Show Answer button (4 options hidden)",
        badge = "$objCount Questions",
        icon = Icons.Rounded.CheckCircle,
        tint = RoyalEmerald
    )
    SubjectColumn.QUIZ -> ColumnCardMeta(
        title = "Quiz & LED Scoreboard",
        subtitle = "Shuffled A/B/C/D options, Dual LED scoreboards & falling confetti",
        badge = "$objCount MCQs",
        icon = Icons.Rounded.Quiz,
        tint = RoyalGold
    )
    SubjectColumn.SUBJECTIVE -> ColumnCardMeta(
        title = "Subjective (2M & 5M)",
        subtitle = "Split tabs for board-ready 2 Marks and 5 Marks model answers",
        badge = "$subjCount Answers",
        icon = Icons.Rounded.Description,
        tint = accent
    )
    SubjectColumn.LONG_10M -> ColumnCardMeta(
        title = "10 Marks VVI Questions",
        subtitle = "Dedicated proofs, trigonometry proofs & high-weight long answers",
        badge = "$long10Count Proofs",
        icon = Icons.Rounded.EmojiEvents,
        tint = Color(0xFFB45309)
    )
    SubjectColumn.VISUAL_LAB -> ColumnCardMeta(
        title = "AI 3D Visual Lab",
        subtitle = "Rotatable 3D diagrams, step-by-step animation & voice narration",
        badge = "Interactive 3D",
        icon = Icons.Rounded.ViewInAr,
        tint = Color(0xFF0F766E)
    )
    SubjectColumn.GRAMMAR_SUTR -> ColumnCardMeta(
        title = "Grammar, Sutr & pH",
        subtitle = "Topic-tagged formulas, Zid/Azdad, Grammar rules & Science pH chart",
        badge = "$grammarCount Charts",
        icon = Icons.Rounded.Functions,
        tint = Color(0xFF1D4ED8)
    )
    SubjectColumn.FORMATS_LEKH -> ColumnCardMeta(
        title = "Formats & 5-Type Lekh",
        subtitle = "Official Khat/Application box formats + 5 essay/mazmoon topics",
        badge = "$formatCount Formats",
        icon = Icons.AutoMirrored.Rounded.MenuBook,
        tint = Color(0xFF6D28D9)
    )
    SubjectColumn.SAVED_EXTRA -> ColumnCardMeta(
        title = "Saved & Custom Extra",
        subtitle = "Bookmarked items + add your own personal revision questions",
        badge = "$savedCount Saved",
        icon = Icons.Rounded.EditNote,
        tint = Color(0xFF9A3412)
    )
}

@Composable
private fun SubjectColumnFullCard(
    title: String,
    subtitle: String,
    badgeText: String,
    icon: ImageVector,
    tint: Color,
    tag: String,
    onClick: () -> Unit
) {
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
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(tint.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = tint,
                    modifier = Modifier.size(27.dp)
                )
            }
            Spacer(Modifier.width(14.dp))
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(3.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = badgeText,
                    style = MaterialTheme.typography.labelSmall,
                    color = tint,
                    fontWeight = FontWeight.Bold
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = "Open $title",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

/**
 * Column 1: Objective (1-Mark VVI with ONLY a "Show Answer" button — 4 options stay hidden!)
 */
@Composable
private fun ObjectiveColumnView(
    subject: SubjectId,
    items: List<QuestionEntity>,
    ttsEnabled: Boolean,
    onToggleSave: (QuestionEntity) -> Unit,
    onSpeak: (String, String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = "Active recall — options stay hidden here. Switch to Column 2 (Quiz) for shuffled A/B/C/D options.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        itemsIndexed(items, key = { _, it -> it.id }) { idx, q ->
            var revealed by remember(q.id) { mutableStateOf(false) }
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                        Surface(shape = RoundedCornerShape(6.dp), color = subject.accentColor.copy(alpha = 0.14f)) {
                            Text(
                                text = "Q${idx + 1} • ${q.topicTag}${if (q.yearTag.isNotBlank()) " • ${q.yearTag}" else ""}",
                                style = MaterialTheme.typography.labelSmall,
                                color = subject.accentColor,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Spacer(Modifier.weight(1f))
                        if (ttsEnabled) {
                            TtsSpeakIconButton(onClick = { onSpeak("${q.questionText}. ${if (revealed) q.answerText else ""}", subject.ttsLangTag) })
                        }
                        IconButton(onClick = { onToggleSave(q) }) {
                            Icon(
                                imageVector = if (q.isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = "Bookmark",
                                tint = RoyalGold
                            )
                        }
                    }

                    SubjectAwareText(
                        text = q.questionText,
                        subjectId = subject,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )

                    if (revealed) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = CorrectGreenBg,
                            border = BorderStroke(1.dp, CorrectGreen),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            SubjectAwareText(
                                text = q.answerText,
                                subjectId = subject,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF14532D),
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    } else {
                        Button(
                            onClick = { revealed = true },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                            modifier = Modifier.testTag("show_answer_btn_$idx")
                        ) {
                            Text("Show Answer")
                        }
                    }
                }
            }
        }
    }
}

/**
 * Column 2: Quiz (uses exact same Objective questions shuffled, 4 A/B/C/D options,
 * dual digital LED scoreboards, Jump button, and FULL-SCREEN FALLING confetti celebration!)
 */
@Composable
private fun QuizColumnView(
    subject: SubjectId,
    objectiveQuestions: List<QuestionEntity>,
    currentScore: Int,
    allTimeScore: Int,
    confettiEnabled: Boolean,
    onAddScore: (Int) -> Unit,
    onResetCurrent: () -> Unit
) {
    val withOptions = remember(objectiveQuestions) {
        objectiveQuestions.filter { it.optionA.isNotBlank() && it.optionB.isNotBlank() }
    }
    var shuffleSeed by remember(subject) { mutableIntStateOf(1) }
    val shuffled = remember(withOptions, shuffleSeed) { withOptions.shuffled() }
    var currentIndex by remember(shuffleSeed) { mutableIntStateOf(0) }
    var selectedOpt by remember(currentIndex, shuffleSeed) { mutableIntStateOf(-1) }
    var confettiTrigger by remember { mutableIntStateOf(0) }
    var jumpExpanded by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                DualLedScoreboard(currentScore = currentScore, allTimeScore = allTimeScore)
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box {
                        OutlinedButton(
                            onClick = { jumpExpanded = true },
                            modifier = Modifier.testTag("quiz_jump_button")
                        ) {
                            Text("Jump #${currentIndex + 1}")
                        }
                        DropdownMenu(expanded = jumpExpanded, onDismissRequest = { jumpExpanded = false }) {
                            shuffled.forEachIndexed { idx, _ ->
                                DropdownMenuItem(
                                    text = { Text("Jump to Question ${idx + 1}") },
                                    onClick = {
                                        currentIndex = idx
                                        selectedOpt = -1
                                        jumpExpanded = false
                                    }
                                )
                            }
                        }
                    }
                    OutlinedButton(onClick = { shuffleSeed++ }) {
                        Icon(Icons.Rounded.Shuffle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Shuffle")
                    }
                    OutlinedButton(onClick = onResetCurrent) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "Reset current score", modifier = Modifier.size(18.dp))
                    }
                }
            }

            if (shuffled.isEmpty()) {
                item {
                    Text("No quiz options available for this subject yet.", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            } else {
                val q = shuffled[currentIndex.coerceIn(0, shuffled.lastIndex)]
                val options = listOf(q.optionA, q.optionB, q.optionC, q.optionD)

                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.5.dp, RoyalGold.copy(alpha = 0.65f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Quiz Q${currentIndex + 1} of ${shuffled.size}",
                                style = MaterialTheme.typography.labelSmall,
                                color = RoyalGold,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(6.dp))
                            SubjectAwareText(
                                text = q.questionText,
                                subjectId = subject,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                itemsIndexed(options) { optIdx, text ->
                    val letter = ('A' + optIdx).toString()
                    val isCorrect = optIdx == q.correctOptionIndex
                    val bg = when {
                        selectedOpt == -1 -> MaterialTheme.colorScheme.surface
                        isCorrect -> CorrectGreenBg
                        selectedOpt == optIdx -> WrongRedBg
                        else -> MaterialTheme.colorScheme.surface
                    }
                    val border = when {
                        selectedOpt == -1 -> MaterialTheme.colorScheme.outline
                        isCorrect -> CorrectGreen
                        selectedOpt == optIdx -> WrongRed
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = bg,
                        border = BorderStroke(1.5.dp, border),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(enabled = selectedOpt == -1) {
                                selectedOpt = optIdx
                                if (isCorrect) {
                                    onAddScore(10)
                                    if (confettiEnabled) confettiTrigger++
                                }
                            }
                            .testTag("quiz_option_$optIdx")
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(subject.accentColor.copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(letter, fontWeight = FontWeight.Bold, color = subject.accentColor)
                            }
                            Spacer(Modifier.width(12.dp))
                            SubjectAwareText(
                                text = text,
                                subjectId = subject,
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (selectedOpt != -1 && (isCorrect || selectedOpt == optIdx)) Color(0xFF111827) else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                if (selectedOpt != -1) {
                    item {
                        Button(
                            onClick = {
                                currentIndex = (currentIndex + 1) % shuffled.size
                                selectedOpt = -1
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (currentIndex + 1 < shuffled.size) "Next Question" else "Restart Shuffled Quiz")
                        }
                    }
                }
            }
        }
        // Full-screen colorful falling confetti + "+10 PTS" badge overlay
        ConfettiOverlay(trigger = confettiTrigger)
    }
}

@Composable
private fun SubjectiveColumnView(
    subject: SubjectId,
    items2M: List<QuestionEntity>,
    items5M: List<QuestionEntity>,
    ttsEnabled: Boolean,
    onToggleSave: (QuestionEntity) -> Unit,
    onOpenLab: (SubjectId, String, String) -> Unit,
    onSpeak: (String, String) -> Unit
) {
    var selectedMarks by remember { mutableIntStateOf(2) }
    val activeList = if (selectedMarks == 2) items2M else items5M

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                FilterChip(
                    selected = selectedMarks == 2,
                    onClick = { selectedMarks = 2 },
                    label = { Text("2 Marks (${items2M.size})") },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = RoyalEmerald, selectedLabelColor = Color.White),
                    modifier = Modifier.weight(1f)
                )
                FilterChip(
                    selected = selectedMarks == 5,
                    onClick = { selectedMarks = 5 },
                    label = { Text("5 Marks (${items5M.size})") },
                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = RoyalGold, selectedLabelColor = Color.White),
                    modifier = Modifier.weight(1f)
                )
            }
        }
        items(activeList, key = { it.id }) { q ->
            BoardAnswerCard(
                subject = subject,
                question = q,
                badge = "$selectedMarks Marks${if (q.yearTag.isNotBlank()) " • ${q.yearTag}" else ""}",
                ttsEnabled = ttsEnabled,
                onToggleSave = onToggleSave,
                onOpenLab = onOpenLab,
                onSpeak = onSpeak
            )
        }
    }
}

@Composable
private fun LongMarksColumnView(
    subject: SubjectId,
    items: List<QuestionEntity>,
    ttsEnabled: Boolean,
    onToggleSave: (QuestionEntity) -> Unit,
    onOpenLab: (SubjectId, String, String) -> Unit,
    onSpeak: (String, String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items, key = { it.id }) { q ->
            BoardAnswerCard(
                subject = subject,
                question = q,
                badge = "10 Marks VVI",
                ttsEnabled = ttsEnabled,
                onToggleSave = onToggleSave,
                onOpenLab = onOpenLab,
                onSpeak = onSpeak
            )
        }
    }
}

@Composable
private fun BoardAnswerCard(
    subject: SubjectId,
    question: QuestionEntity,
    badge: String,
    ttsEnabled: Boolean,
    onToggleSave: (QuestionEntity) -> Unit,
    onOpenLab: (SubjectId, String, String) -> Unit,
    onSpeak: (String, String) -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Surface(shape = RoundedCornerShape(6.dp), color = RoyalGold.copy(alpha = 0.16f)) {
                    Text(badge, style = MaterialTheme.typography.labelSmall, color = RoyalGold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                }
                Spacer(Modifier.weight(1f))
                if (ttsEnabled) {
                    TtsSpeakIconButton(onClick = { onSpeak("${question.questionText}. ${question.answerText}", subject.ttsLangTag) })
                }
                IconButton(onClick = { onToggleSave(question) }) {
                    Icon(
                        imageVector = if (question.isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = "Save",
                        tint = RoyalGold
                    )
                }
            }
            SubjectAwareText(text = question.questionText, subjectId = subject, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth()
            ) {
                SubjectAwareText(
                    text = question.answerText,
                    subjectId = subject,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(12.dp)
                )
            }
            OutlinedButton(
                onClick = { onOpenLab(subject, question.questionText, question.answerText) },
                modifier = Modifier.align(Alignment.End)
            ) {
                Icon(Icons.Rounded.ViewInAr, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Visualize in 3D Lab")
            }
        }
    }
}
