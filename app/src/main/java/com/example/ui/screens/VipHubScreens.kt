package com.example.ui.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.QuestionEntity
import com.example.data.model.MockTestResult
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId
import com.example.data.seed.SeedMeta
import com.example.ui.components.ConfettiOverlay
import com.example.ui.components.SubjectAwareText
import com.example.ui.theme.CorrectGreen
import com.example.ui.theme.CorrectGreenBg
import com.example.ui.theme.LedPanelBg
import com.example.ui.theme.MonoLedFont
import com.example.ui.theme.RoyalDisplayFont
import com.example.ui.theme.RoyalEmerald
import com.example.ui.theme.RoyalEmeraldDark
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldBright
import com.example.ui.theme.WrongRed
import com.example.ui.theme.WrongRedBg
import kotlinx.coroutines.delay

@Composable
fun MockTestHubScreen(
    allQuestions: List<QuestionEntity>,
    lastResult: MockTestResult?,
    onSaveResult: (MockTestResult) -> Unit,
    onClearResult: () -> Unit,
    onAddScore: (Int) -> Unit
) {
    val mcqPool = remember(allQuestions) {
        allQuestions.filter {
            it.category == QuestionCategory.OBJECTIVE_1M.name &&
                it.optionA.isNotBlank() && it.optionB.isNotBlank()
        }
    }

    var activeMode by remember { mutableStateOf<String?>(null) } // "RAPID" or "FULL"
    var testQuestions by remember { mutableStateOf<List<QuestionEntity>>(emptyList()) }
    var index by remember { mutableIntStateOf(0) }
    var correctCount by remember { mutableIntStateOf(0) }
    var skippedCount by remember { mutableIntStateOf(0) }
    var elapsedSec by remember { mutableIntStateOf(0) }
    var secondsLeft by remember { mutableIntStateOf(10) }
    var selectedOpt by remember { mutableIntStateOf(-1) }
    var confettiTrigger by remember { mutableIntStateOf(0) }

    fun finishExam(modeLabel: String, total: Int, correct: Int, skipped: Int, timeSec: Int) {
        val pct = if (total == 0) 0 else (correct * 100) / total
        val grade = when {
            pct >= 90 -> "A+ DISTINCTION"
            pct >= 75 -> "1st DIVISION"
            pct >= 60 -> "1st DIVISION"
            pct >= 45 -> "2nd DIVISION"
            else -> "KEEP PRACTICING"
        }
        if (pct >= 60) confettiTrigger++
        onSaveResult(MockTestResult(modeLabel, total, correct, skipped, timeSec, pct, grade))
        activeMode = null
    }

    fun startExam(mode: String) {
        onClearResult()
        val shuffled = mcqPool.shuffled()
        testQuestions = if (mode == "RAPID") shuffled.take(10) else shuffled
        index = 0
        correctCount = 0
        skippedCount = 0
        elapsedSec = 0
        selectedOpt = -1
        secondsLeft = if (mode == "RAPID") 10 else 60
        activeMode = mode
    }

    // Countdown timer loop
    LaunchedEffect(activeMode, index, selectedOpt) {
        if (activeMode == null || selectedOpt != -1 || testQuestions.isEmpty()) return@LaunchedEffect
        secondsLeft = if (activeMode == "RAPID") 10 else 60
        while (secondsLeft > 0) {
            delay(1000)
            secondsLeft--
            elapsedSec++
        }
        // Time up -> skip & move next
        val nextSkip = skippedCount + 1
        skippedCount = nextSkip
        if (index + 1 < testQuestions.size) {
            index++
            selectedOpt = -1
        } else {
            finishExam(
                if (activeMode == "RAPID") "10-Sec Rapid Fire" else "Full Board Exam",
                testQuestions.size, correctCount, nextSkip, elapsedSec
            )
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        when {
            lastResult != null && activeMode == null -> {
                DigitalResultCard(
                    result = lastResult,
                    onRetryRapid = { startExam("RAPID") },
                    onRetryFull = { startExam("FULL") }
                )
            }
            activeMode != null && testQuestions.isNotEmpty() -> {
                val current = testQuestions[index]
                val subject = SubjectId.fromName(current.subjectId)
                val opts = listOf(current.optionA, current.optionB, current.optionC, current.optionD)
                val limit = if (activeMode == "RAPID") 10f else 60f

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Q ${index + 1} / ${testQuestions.size} • ${subject.titleEn}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = LedPanelBg,
                            border = BorderStroke(1.dp, if (secondsLeft <= 3) WrongRed else RoyalGold)
                        ) {
                            Text(
                                text = "${secondsLeft}s",
                                fontFamily = MonoLedFont,
                                fontWeight = FontWeight.Bold,
                                color = if (secondsLeft <= 3) Color(0xFFF87171) else RoyalGoldBright,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                            )
                        }
                    }

                    LinearProgressIndicator(
                        progress = { (secondsLeft / limit).coerceIn(0f, 1f) },
                        color = if (secondsLeft <= 3) WrongRed else RoyalEmerald,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(6.dp))
                    )

                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        SubjectAwareText(
                            text = current.questionText,
                            subjectId = subject,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(16.dp)
                        )
                    }

                    opts.forEachIndexed { optIdx, text ->
                        val letter = ('A' + optIdx).toString()
                        val isCorrect = optIdx == current.correctOptionIndex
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
                                        correctCount++
                                        onAddScore(10)
                                    }
                                }
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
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

                    Spacer(Modifier.weight(1f))

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(
                            onClick = {
                                finishExam(
                                    if (activeMode == "RAPID") "10-Sec Rapid Fire" else "Full Board Exam",
                                    testQuestions.size, correctCount, skippedCount + (testQuestions.size - index - if (selectedOpt == -1) 0 else 1), elapsedSec
                                )
                            },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Submit Early")
                        }
                        Button(
                            onClick = {
                                if (selectedOpt == -1) skippedCount++
                                if (index + 1 < testQuestions.size) {
                                    index++
                                    selectedOpt = -1
                                } else {
                                    finishExam(
                                        if (activeMode == "RAPID") "10-Sec Rapid Fire" else "Full Board Exam",
                                        testQuestions.size, correctCount, skippedCount, elapsedSec
                                    )
                                }
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(if (index + 1 < testQuestions.size) "Next Question" else "Finish & Result")
                        }
                    }
                }
            }
            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        Text(
                            text = "Pro Mock Test Arena",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${mcqPool.size} verified 1-mark questions across all 6 subjects.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    item {
                        MockModeCard(
                            title = "10-Second Rapid Fire",
                            subtitle = "10 mixed VVI questions • 10 seconds per question • Speed training",
                            icon = Icons.Rounded.Bolt,
                            accent = RoyalGold,
                            tag = "mock_rapid_fire_button",
                            onClick = { startExam("RAPID") }
                        )
                    }
                    item {
                        MockModeCard(
                            title = "Full Board Exam Simulation",
                            subtitle = "All ${mcqPool.size} MCQs • 60s per question • Digital Royal Result Card",
                            icon = Icons.Rounded.Timer,
                            accent = RoyalEmerald,
                            tag = "mock_full_exam_button",
                            onClick = { startExam("FULL") }
                        )
                    }
                }
            }
        }
        ConfettiOverlay(trigger = confettiTrigger)
    }
}

@Composable
private fun MockModeCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    tag: String,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.65f)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag(tag)
    ) {
        Row(modifier = Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(30.dp))
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}

@Composable
private fun DigitalResultCard(
    result: MockTestResult,
    onRetryRapid: () -> Unit,
    onRetryFull: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Surface(
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(2.dp, RoyalGold),
                color = Color.Transparent,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(Brush.verticalGradient(listOf(RoyalEmerald, RoyalEmeraldDark)))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Rounded.EmojiEvents, contentDescription = "Result Trophy", tint = RoyalGoldBright, modifier = Modifier.size(52.dp))
                    Spacer(Modifier.height(8.dp))
                    Text("DIGITAL RESULT CARD", fontFamily = MonoLedFont, color = RoyalGoldBright, fontSize = 11.sp, letterSpacing = 1.6.sp)
                    Spacer(Modifier.height(4.dp))
                    Text(result.modeLabel, fontFamily = RoyalDisplayFont, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(14.dp))
                    Text(
                        text = "${result.scorePercent}%",
                        fontFamily = MonoLedFont,
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold,
                        color = RoyalGoldBright
                    )
                    Surface(shape = RoundedCornerShape(10.dp), color = RoyalGoldBright.copy(alpha = 0.22f)) {
                        Text(
                            text = result.grade,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                        )
                    }
                    Spacer(Modifier.height(18.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                        StatBadge("CORRECT", "${result.correctCount}/${result.totalQuestions}")
                        StatBadge("SKIPPED", "${result.skippedCount}")
                        StatBadge("TIME", "${result.timeTakenSeconds}s")
                    }
                }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = onRetryRapid,
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalGold),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Rapid Fire Again")
                }
                Button(
                    onClick = onRetryFull,
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Full Exam")
                }
            }
        }
    }
}

@Composable
private fun StatBadge(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontFamily = MonoLedFont, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Text(label, fontSize = 10.sp, color = Color.White.copy(alpha = 0.75f))
    }
}

@Composable
fun PyqPapersScreen(
    pyqQuestions: List<QuestionEntity>,
    onToggleSave: (QuestionEntity) -> Unit
) {
    val years = listOf("ALL", "2026", "2025", "2024", "2023", "2022")
    var selectedYear by remember { mutableStateOf("ALL") }
    var selectedSubject by remember { mutableStateOf<SubjectId?>(null) }

    val filtered = remember(pyqQuestions, selectedYear, selectedSubject) {
        pyqQuestions.filter {
            (selectedYear == "ALL" || it.yearTag == selectedYear) &&
                (selectedSubject == null || it.subjectId == selectedSubject?.name)
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text("2022–2026 PYQ Papers", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(years) { yr ->
                    FilterChip(
                        selected = selectedYear == yr,
                        onClick = { selectedYear = yr },
                        label = { Text(if (yr == "ALL") "All Years" else yr) }
                    )
                }
            }
            Spacer(Modifier.height(4.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = selectedSubject == null,
                        onClick = { selectedSubject = null },
                        label = { Text("All 6 Subjects") }
                    )
                }
                items(SubjectId.entries) { sub ->
                    FilterChip(
                        selected = selectedSubject == sub,
                        onClick = { selectedSubject = sub },
                        label = { Text(sub.titleEn) }
                    )
                }
            }
        }
        items(filtered, key = { it.id }) { q ->
            SimpleQuestionAnswerCard(q = q, onToggleSave = onToggleSave)
        }
    }
}

@Composable
fun SimpleCollectionScreen(
    title: String,
    subtitle: String,
    items: List<QuestionEntity>,
    onToggleSave: (QuestionEntity) -> Unit,
    showCompleteButton: Boolean = false,
    onMarkComplete: (() -> Unit)? = null
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text(title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (showCompleteButton && onMarkComplete != null) {
                Spacer(Modifier.height(8.dp))
                Button(
                    onClick = onMarkComplete,
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald)
                ) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null)
                    Spacer(Modifier.width(6.dp))
                    Text("Mark Today's 5 VVI Complete")
                }
            }
        }
        if (items.isEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Rounded.School, contentDescription = null, tint = RoyalGold, modifier = Modifier.size(44.dp))
                        Spacer(Modifier.height(8.dp))
                        Text("No items saved yet", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(
                            "Tap the bookmark icon on any question to keep it in your offline Vault.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        } else {
            items(items, key = { it.id }) { q ->
                SimpleQuestionAnswerCard(q = q, onToggleSave = onToggleSave)
            }
        }
    }
}

@Composable
fun TopperTipsScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Bihar Board Topper Tips", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
            Text("Proven presentation & time strategy for 450+ marks in Class 10th.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        items(SeedMeta.topperTips) { (heading, detail) ->
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(RoyalGold.copy(alpha = 0.16f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = RoyalGold)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(heading, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(4.dp))
                        Text(detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun SimpleQuestionAnswerCard(
    q: QuestionEntity,
    onToggleSave: (QuestionEntity) -> Unit
) {
    val subject = SubjectId.fromName(q.subjectId)
    var showAns by remember { mutableStateOf(false) }

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                Surface(shape = RoundedCornerShape(6.dp), color = subject.accentColor.copy(alpha = 0.14f)) {
                    Text(
                        text = buildString {
                            append(subject.titleEn)
                            if (q.yearTag.isNotBlank()) append(" • ${q.yearTag}")
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = subject.accentColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = { onToggleSave(q) }) {
                    Icon(
                        imageVector = if (q.isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = if (q.isSaved) "Remove bookmark" else "Save to Vault",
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
            Spacer(Modifier.height(8.dp))
            if (showAns) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SubjectAwareText(
                        text = q.answerText,
                        subjectId = subject,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(10.dp)
                    )
                }
            } else {
                OutlinedButton(onClick = { showAns = true }) {
                    Text("Show Answer")
                }
            }
        }
    }
}
