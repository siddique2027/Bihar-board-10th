package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.KeyboardArrowDown
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.QuestionEntity
import com.example.data.model.DiagramType
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId
import com.example.data.model.VisualDiagramSpec
import com.example.ui.components.AiFirebaseNoticePill
import com.example.ui.theme.LedAmber
import com.example.ui.theme.LedGreen
import com.example.ui.theme.LedPanelBg
import com.example.ui.theme.MonoLedFont
import com.example.ui.theme.RoyalEmerald
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldBright
import com.example.viewmodel.AsyncUiState
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun VisualLabContent(
    selectedSubject: SubjectId,
    allQuestions: List<QuestionEntity>,
    visualLabState: AsyncUiState<VisualDiagramSpec>,
    onSelectSubject: (SubjectId) -> Unit,
    onGenerateSpec: (String, String, SubjectId) -> Unit,
    onSpeak: (String, String) -> Unit
) {
    val subjectiveSynced = remember(allQuestions, selectedSubject) {
        allQuestions.filter {
            it.subjectId == selectedSubject.name &&
                it.category in listOf(
                    QuestionCategory.SUBJECTIVE_2M.name,
                    QuestionCategory.SUBJECTIVE_5M.name,
                    QuestionCategory.LONG_10M.name,
                    QuestionCategory.GRAMMAR_SUTR.name
                )
        }
    }

    var subjectMenuExpanded by remember { mutableStateOf(false) }
    var jumpMenuExpanded by remember { mutableStateOf(false) }
    var customQuestion by remember { mutableStateOf("") }
    var activeQuestionTitle by remember { mutableStateOf("") }
    var activeAnswerText by remember { mutableStateOf("") }

    // Initial auto-sync diagram when subject changes
    LaunchedEffect(selectedSubject, subjectiveSynced.size) {
        if (subjectiveSynced.isNotEmpty()) {
            val first = subjectiveSynced.first()
            activeQuestionTitle = first.questionText
            activeAnswerText = first.answerText
            onGenerateSpec(first.questionText, first.answerText, selectedSubject)
        } else {
            activeQuestionTitle = selectedSubject.titleEn
            activeAnswerText = selectedSubject.subtitle
            onGenerateSpec(selectedSubject.titleEn, selectedSubject.subtitle, selectedSubject)
        }
    }

    // 3D rotation & zoom state
    var rotY by remember { mutableFloatStateOf(0.45f) }
    var rotX by remember { mutableFloatStateOf(0.28f) }
    var zoom by remember { mutableFloatStateOf(1.0f) }

    // Animated step-by-step working playback
    var isPlaying by remember { mutableStateOf(true) }
    var activeStep by remember { mutableIntStateOf(0) }

    val spec = (visualLabState as? AsyncUiState.Success)?.data
    val stepCount = spec?.steps?.size ?: 4

    LaunchedEffect(isPlaying, stepCount) {
        while (isPlaying) {
            delay(2200)
            activeStep = (activeStep + 1) % stepCount.coerceAtLeast(1)
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Top Subject Dropdown Switcher + Jump Button
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    OutlinedButton(
                        onClick = { subjectMenuExpanded = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("lab_subject_switcher")
                    ) {
                        Text(selectedSubject.titleEn, modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
                        Icon(Icons.Rounded.KeyboardArrowDown, contentDescription = "Switch Subject")
                    }
                    DropdownMenu(expanded = subjectMenuExpanded, onDismissRequest = { subjectMenuExpanded = false }) {
                        SubjectId.entries.forEach { s ->
                            DropdownMenuItem(
                                text = { Text("${s.titleEn} (${s.nativeScript})") },
                                onClick = {
                                    subjectMenuExpanded = false
                                    onSelectSubject(s)
                                }
                            )
                        }
                    }
                }

                Box {
                    Button(
                        onClick = { jumpMenuExpanded = true },
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalGold),
                        modifier = Modifier.testTag("lab_jump_button")
                    ) {
                        Text("Jump (${subjectiveSynced.size})")
                    }
                    DropdownMenu(expanded = jumpMenuExpanded, onDismissRequest = { jumpMenuExpanded = false }) {
                        subjectiveSynced.forEachIndexed { idx, q ->
                            DropdownMenuItem(
                                text = { Text("${idx + 1}. ${q.questionText.take(42)}...") },
                                onClick = {
                                    jumpMenuExpanded = false
                                    activeQuestionTitle = q.questionText
                                    activeAnswerText = q.answerText
                                    activeStep = 0
                                    onGenerateSpec(q.questionText, q.answerText, selectedSubject)
                                }
                            )
                        }
                    }
                }
            }
        }

        // External Question Box
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = customQuestion,
                        onValueChange = { customQuestion = it },
                        label = { Text("Type any external question for 3D Visual Lab") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("lab_external_input")
                    )
                    Button(
                        onClick = {
                            if (customQuestion.isNotBlank()) {
                                activeQuestionTitle = customQuestion
                                activeAnswerText = ""
                                activeStep = 0
                                onGenerateSpec(customQuestion, "", selectedSubject)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                        modifier = Modifier.fillMaxWidth().testTag("lab_generate_button")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                        Spacer(Modifier.width(8.dp))
                        Text("Generate 3D Diagram & Animation")
                    }
                }
            }
        }

        item { AiFirebaseNoticePill() }

        // Interactive Rotatable 3D-Style Canvas Viewport
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = LedPanelBg,
                border = BorderStroke(2.dp, RoyalGold),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(290.dp)
            ) {
                if (visualLabState is AsyncUiState.Loading) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            CircularProgressIndicator(color = RoyalGoldBright)
                            Text("Generating live 3D visual...", color = Color.White, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                } else if (visualLabState is AsyncUiState.Error) {
                    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize().padding(16.dp)) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = visualLabState.message,
                                color = Color(0xFFFCA5A5),
                                style = MaterialTheme.typography.bodySmall
                            )
                            Button(
                                onClick = {
                                    val qText = activeQuestionTitle.ifBlank { selectedSubject.titleEn }
                                    onGenerateSpec(qText, activeAnswerText, selectedSubject)
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalGold),
                                modifier = Modifier.testTag("lab_retry_button")
                            ) {
                                Text("Retry AI 3D Lab")
                            }
                        }
                    }
                } else {
                    val activeSpec = spec
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .pointerInput(Unit) {
                                detectDragGestures { change, dragAmount ->
                                    change.consume()
                                    rotY += dragAmount.x * 0.012f
                                    rotX = (rotX + dragAmount.y * 0.01f).coerceIn(-0.9f, 0.9f)
                                }
                            }
                    ) {
                        if (activeSpec != null) {
                            Interactive3DDiagramCanvas(
                                spec = activeSpec,
                                rotX = rotX,
                                rotY = rotY,
                                zoom = zoom,
                                activeStep = activeStep,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                        // Top overlay badge
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = Color.Black.copy(alpha = 0.55f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Rounded.ViewInAr, contentDescription = null, tint = RoyalGoldBright, modifier = Modifier.size(14.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("Drag to Rotate 3D", fontSize = 10.sp, color = Color.White)
                                }
                            }
                            if (activeSpec != null) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = RoyalEmerald.copy(alpha = 0.9f)
                                ) {
                                    Text(
                                        text = "STEP ${activeStep + 1}/${activeSpec.steps.size}",
                                        fontFamily = MonoLedFont,
                                        fontSize = 10.sp,
                                        color = RoyalGoldBright,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }

                        // Bottom Formula Strip
                        if (activeSpec != null) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = Color.Black.copy(alpha = 0.72f),
                                border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.5f)),
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .padding(10.dp)
                            ) {
                                Text(
                                    text = activeSpec.keyFormulaOrFact,
                                    fontFamily = MonoLedFont,
                                    fontSize = 12.sp,
                                    color = LedGreen,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Playback Controls + Zoom Slider + TTS Voice
        if (spec != null) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = { isPlaying = !isPlaying },
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, contentDescription = null)
                        Spacer(Modifier.width(4.dp))
                        Text(if (isPlaying) "Pause" else "Play")
                    }
                    OutlinedButton(
                        onClick = {
                            rotX = 0.28f; rotY = 0.45f; zoom = 1.0f; activeStep = 0
                        }
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "Reset 3D View")
                    }
                    Button(
                        onClick = {
                            val speech = "${spec.title}. ${spec.narration}. ${spec.steps.joinToString(". ")}"
                            onSpeak(speech, selectedSubject.ttsLangTag)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalGold),
                        modifier = Modifier.testTag("lab_tts_voice_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Voice Explanation")
                        Spacer(Modifier.width(4.dp))
                        Text("Voice")
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Zoom", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.width(8.dp))
                    Slider(value = zoom, onValueChange = { zoom = it }, valueRange = 0.7f..1.45f, modifier = Modifier.weight(1f))
                }
            }

            // Active Root-to-End Working Steps Card
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(spec.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        if (activeQuestionTitle.isNotBlank()) {
                            Text(activeQuestionTitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        spec.steps.forEachIndexed { idx, step ->
                            val active = idx == activeStep
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = if (active) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                                border = if (active) BorderStroke(1.5.dp, RoyalGold) else null,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = step,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = if (active) FontWeight.Bold else FontWeight.Normal,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        Text("Labeled Parts: " + spec.labels.joinToString(" • "), style = MaterialTheme.typography.labelSmall, color = RoyalGold)
                    }
                }
            }
        }
    }
}

@Composable
private fun Interactive3DDiagramCanvas(
    spec: VisualDiagramSpec,
    rotX: Float,
    rotY: Float,
    zoom: Float,
    activeStep: Int,
    modifier: Modifier = Modifier
) {
    val pulse by rememberInfiniteTransition(label = "flow").animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1800, easing = LinearEasing), RepeatMode.Restart),
        label = "pulse"
    )

    Canvas(modifier = modifier) {
        val cx = size.width / 2f
        val cy = size.height / 2f - 10f
        val unit = minOf(size.width, size.height) * 0.28f * zoom

        fun project(x: Float, y: Float, z: Float): Offset {
            // Rotate Y then X with subtle perspective
            val cosY = cos(rotY); val sinY = sin(rotY)
            val rx = x * cosY - z * sinY
            val rz1 = x * sinY + z * cosY
            val cosX = cos(rotX); val sinX = sin(rotX)
            val ry = y * cosX - rz1 * sinX
            val rz = y * sinX + rz1 * cosX
            val scale = 3.2f / (3.2f + rz * 0.45f)
            return Offset(cx + rx * unit * scale, cy + ry * unit * scale)
        }

        // Subtle emerald holographic grid floor
        for (i in -3..3) {
            val g = i * 0.45f
            drawLine(
                Color(0xFF14532D).copy(alpha = 0.4f),
                project(g, 1.0f, -1.2f),
                project(g, 1.0f, 1.2f),
                strokeWidth = 1f
            )
            drawLine(
                Color(0xFF14532D).copy(alpha = 0.4f),
                project(-1.35f, 1.0f, g),
                project(1.35f, 1.0f, g),
                strokeWidth = 1f
            )
        }

        when (spec.diagramType) {
            DiagramType.TRIGONOMETRY_TRIANGLE, DiagramType.PYRAMID_3D -> {
                val a = project(-0.8f, -0.85f, 0f)
                val b = project(-0.8f, 0.8f, 0f)
                val c = project(0.95f, 0.8f, 0f)
                val dBack = project(-0.35f, 0.8f, -0.9f)
                // Extruded 3D depth edges
                drawLine(RoyalGold.copy(alpha = 0.55f), a, dBack, strokeWidth = 2f)
                drawLine(RoyalGold.copy(alpha = 0.55f), b, dBack, strokeWidth = 2f)
                drawLine(RoyalGold.copy(alpha = 0.55f), c, dBack, strokeWidth = 2f)
                val triPath = Path().apply {
                    moveTo(a.x, a.y); lineTo(b.x, b.y); lineTo(c.x, c.y); close()
                }
                drawPath(triPath, Brush.linearGradient(listOf(RoyalGoldBright.copy(alpha = 0.25f), LedGreen.copy(alpha = 0.22f))))
                drawPath(triPath, if (activeStep >= 2) LedGreen else RoyalGoldBright, style = Stroke(width = 4f))
                // Right angle marker
                val r1 = project(-0.8f, 0.55f, 0f)
                val r2 = project(-0.55f, 0.55f, 0f)
                val r3 = project(-0.55f, 0.8f, 0f)
                drawLine(Color.White, r1, r2, 3f); drawLine(Color.White, r2, r3, 3f)
                // Glowing traveling marker along hypotenuse
                val dotX = a.x + (c.x - a.x) * pulse
                val dotY = a.y + (c.y - a.y) * pulse
                drawCircle(RoyalGoldBright, radius = 7f, center = Offset(dotX, dotY))
                listOf(a, b, c).forEach { drawCircle(LedGreen, radius = 8f, center = it) }
            }
            DiagramType.PH_SCALE_LAB -> {
                // 3D Beaker Spectrum Bars (0 to 14)
                val colors = listOf(
                    0xFFDC2626, 0xFFEA580C, 0xFFF97316, 0xFFFB923C, 0xFFFACC15,
                    0xFFA3E635, 0xFF22C55E, 0xFF14B8A6, 0xFF06B6D4, 0xFF3B82F6, 0xFF7C3AED
                )
                colors.forEachIndexed { i, col ->
                    val x = -1.2f + i * 0.24f
                    val h = if (i == (activeStep * 3) % colors.size) 0.95f else 0.55f + 0.15f * sin(pulse * 6.28f + i)
                    val top = project(x, 0.7f - h, 0f)
                    val bot = project(x, 0.8f, 0f)
                    drawLine(Color(col), top, bot, strokeWidth = 18f * zoom)
                }
            }
            DiagramType.OHM_CIRCUIT -> {
                val p1 = project(-1.0f, -0.55f, 0f)
                val p2 = project(1.0f, -0.55f, 0f)
                val p3 = project(1.0f, 0.65f, 0f)
                val p4 = project(-1.0f, 0.65f, 0f)
                val loop = listOf(p1, p2, p3, p4, p1)
                for (i in 0..3) {
                    drawLine(LedGreen, loop[i], loop[i + 1], strokeWidth = 4f)
                }
                // Moving electrons around circuit
                repeat(4) { k ->
                    val t = (pulse + k * 0.25f) % 1f
                    val seg = (t * 4).toInt().coerceIn(0, 3)
                    val localT = (t * 4) - seg
                    val ex = loop[seg].x + (loop[seg + 1].x - loop[seg].x) * localT
                    val ey = loop[seg].y + (loop[seg + 1].y - loop[seg].y) * localT
                    drawCircle(LedAmber, radius = 7f, center = Offset(ex, ey))
                }
                // Resistor box on top edge
                val rMid = project(0f, -0.55f, 0f)
                drawRoundRect(
                    color = RoyalGold,
                    topLeft = Offset(rMid.x - 36f, rMid.y - 16f),
                    size = Size(72f, 32f),
                    cornerRadius = CornerRadius(8f, 8f)
                )
            }
            DiagramType.LIGHT_PRISM -> {
                val apex = project(0f, -0.8f, 0f)
                val bl = project(-0.6f, 0.65f, 0f)
                val br = project(0.6f, 0.65f, 0f)
                val prism = Path().apply { moveTo(apex.x, apex.y); lineTo(bl.x, bl.y); lineTo(br.x, br.y); close() }
                drawPath(prism, Color.Cyan.copy(alpha = 0.22f))
                drawPath(prism, Color.White, style = Stroke(3f))
                // White ray in
                drawLine(Color.White, project(-1.45f, -0.05f, 0f), project(-0.32f, 0f, 0f), strokeWidth = 5f)
                // Rainbow spectrum out
                val vib = listOf(Color(0xFFEF4444), Color(0xFFF97316), Color(0xFFEAB308), Color(0xFF22C55E), Color(0xFF3B82F6), Color(0xFFA855F7))
                vib.forEachIndexed { idx, c ->
                    drawLine(
                        c,
                        project(0.28f, -0.05f + idx * 0.04f, 0f),
                        project(1.45f, -0.3f + idx * 0.19f, 0f),
                        strokeWidth = if (activeStep >= 2) 5f else 3f
                    )
                }
            }
            DiagramType.QUADRATIC_PARABOLA -> {
                // Axes
                drawLine(Color.White.copy(alpha = 0.5f), project(-1.2f, 0.4f, 0f), project(1.2f, 0.4f, 0f), 2f)
                drawLine(Color.White.copy(alpha = 0.5f), project(0f, -0.95f, 0f), project(0f, 0.9f, 0f), 2f)
                val curve = Path()
                for (i in -20..20) {
                    val x = i / 20f
                    val y = 0.65f - 1.35f * x * x
                    val pt = project(x, -y + 0.15f, 0f)
                    if (i == -20) curve.moveTo(pt.x, pt.y) else curve.lineTo(pt.x, pt.y)
                }
                drawPath(curve, LedGreen, style = Stroke(4.5f))
                drawCircle(RoyalGoldBright, radius = 8f, center = project(-0.69f, 0.4f, 0f))
                drawCircle(RoyalGoldBright, radius = 8f, center = project(0.69f, 0.4f, 0f))
            }
            else -> {
                // Rotatable 3D wireframe cube representing structure/timeline/chambers
                val s = 0.68f
                val vertices = listOf(
                    Triple(-s, -s, -s), Triple(s, -s, -s), Triple(s, s, -s), Triple(-s, s, -s),
                    Triple(-s, -s, s), Triple(s, -s, s), Triple(s, s, s), Triple(-s, s, s)
                ).map { project(it.first, it.second, it.third) }
                val edges = listOf(
                    0 to 1, 1 to 2, 2 to 3, 3 to 0,
                    4 to 5, 5 to 6, 6 to 7, 7 to 4,
                    0 to 4, 1 to 5, 2 to 6, 3 to 7
                )
                edges.forEach { (i, j) ->
                    drawLine(if (activeStep % 2 == 0) RoyalGoldBright else LedGreen, vertices[i], vertices[j], strokeWidth = 3.5f)
                }
                vertices.forEachIndexed { idx, pt ->
                    drawCircle(
                        color = if (idx == activeStep % vertices.size) RoyalGoldBright else LedGreen,
                        radius = if (idx == activeStep % vertices.size) 11f else 6f,
                        center = pt
                    )
                }
                drawCircle(RoyalEmerald.copy(alpha = 0.55f), radius = 16f + 6f * pulse, center = project(0f, 0f, 0f))
            }
        }
    }
}
