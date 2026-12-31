package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.TextDecrease
import androidx.compose.material.icons.rounded.TextIncrease
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.SubjectId
import com.example.ui.theme.DevanagariFont
import com.example.ui.theme.LedAmber
import com.example.ui.theme.LedGreen
import com.example.ui.theme.LedPanelBg
import com.example.ui.theme.LedPanelBorder
import com.example.ui.theme.MonoLedFont
import com.example.ui.theme.RoyalDisplayFont
import com.example.ui.theme.RoyalEmerald
import com.example.ui.theme.RoyalEmeraldDark
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldBright
import com.example.ui.theme.RoyalGoldSoft
import com.example.ui.theme.UrduArabicFont
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun RoyalTopUtilityBar(
    darkTheme: Boolean,
    onToggleDark: () -> Unit,
    onFontDecrease: () -> Unit,
    onFontIncrease: () -> Unit,
    showBack: Boolean = false,
    onBack: (() -> Unit)? = null,
    title: String? = null
) {
    Surface(
        color = RoyalEmeraldDark,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                if (showBack && onBack != null) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("top_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                }
                if (title != null) {
                    Text(
                        text = title,
                        color = RoyalGoldSoft,
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(start = if (showBack) 0.dp else 8.dp)
                    )
                } else {
                    Text(
                        text = "BSEB • OFFLINE-FIRST",
                        color = RoyalGoldBright,
                        style = MaterialTheme.typography.labelSmall,
                        letterSpacing = 1.2.sp,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onFontDecrease,
                    modifier = Modifier.testTag("font_decrease_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.TextDecrease,
                        contentDescription = "Decrease font size A minus",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
                IconButton(
                    onClick = onFontIncrease,
                    modifier = Modifier.testTag("font_increase_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.TextIncrease,
                        contentDescription = "Increase font size A plus",
                        tint = Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
                IconButton(
                    onClick = onToggleDark,
                    modifier = Modifier.testTag("theme_toggle_button")
                ) {
                    Icon(
                        imageVector = if (darkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                        contentDescription = if (darkTheme) "Switch to Light Mode" else "Switch to Dark Mode",
                        tint = RoyalGoldBright,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun RoyalHeaderBoard(
    onFiveTapLogo: () -> Unit,
    modifier: Modifier = Modifier
) {
    var tapCount by remember { mutableIntStateOf(0) }
    var lastTapMs by remember { mutableLongStateOf(0L) }

    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_royal_header_bg_1798654759618)
    } else null

    Surface(
        shape = RoundedCornerShape(22.dp),
        border = BorderStroke(1.5.dp, RoyalGold),
        shadowElevation = 6.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(166.dp)
        ) {
            AsyncImage(
                model = R.drawable.img_royal_header_bg_1798654759618,
                contentDescription = "Royal emerald filigree banner background",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                RoyalEmeraldDark.copy(alpha = 0.25f),
                                RoyalEmeraldDark.copy(alpha = 0.55f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(54.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.radialGradient(
                                listOf(RoyalGoldBright, RoyalGold)
                            )
                        )
                        .border(2.dp, Color.White.copy(alpha = 0.85f), CircleShape)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) {
                            val now = System.currentTimeMillis()
                            if (now - lastTapMs > 1800L) {
                                tapCount = 1
                            } else {
                                tapCount++
                            }
                            lastTapMs = now
                            if (tapCount >= 5) {
                                tapCount = 0
                                onFiveTapLogo()
                            }
                        }
                        .testTag("royal_header_logo")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.School,
                        contentDescription = "Bihar Board Graduation Cap Logo",
                        tint = RoyalEmeraldDark,
                        modifier = Modifier.size(30.dp)
                    )
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    text = "BIHAR BOARD 2027",
                    fontFamily = RoyalDisplayFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    letterSpacing = 1.4.sp,
                    color = Color(0xFFFFF8E1),
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(3.dp))
                Text(
                    text = "Class 10th Examination Preparation",
                    style = MaterialTheme.typography.bodySmall,
                    color = RoyalGoldBright,
                    fontWeight = FontWeight.SemiBold,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun LiveNoticeBanner(
    message: String,
    isUrgent: Boolean = false
) {
    val pulse by rememberInfiniteTransition(label = "noticePulse").animateFloat(
        initialValue = 0.55f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(tween(900, easing = LinearEasing), RepeatMode.Reverse),
        label = "pulseAlpha"
    )
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = if (isUrgent) Color(0xFF7C2D12) else MaterialTheme.colorScheme.secondaryContainer,
        border = BorderStroke(1.dp, if (isUrgent) RoyalGoldBright else RoyalGold.copy(alpha = 0.6f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(RoyalGold.copy(alpha = 0.22f))
                    .alpha(pulse),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Campaign,
                    contentDescription = "Live Notice",
                    tint = if (isUrgent) RoyalGoldBright else RoyalEmerald,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(Modifier.width(10.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodySmall,
                color = if (isUrgent) Color.White else MaterialTheme.colorScheme.onSecondaryContainer,
                fontWeight = FontWeight.Medium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun AiFirebaseNoticePill(modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = RoyalEmeraldDark,
        border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.75f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = "Live Gemini AI",
                tint = RoyalGoldBright,
                modifier = Modifier.size(18.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Live Gemini AI Active — Powered by Firebase AI Logic & App Check.",
                style = MaterialTheme.typography.labelSmall,
                color = LedGreen,
                lineHeight = 15.sp
            )
        }
    }
}

@Composable
fun DualLedScoreboard(
    currentScore: Int,
    allTimeScore: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        LedScoreCard(
            label = "CURRENT SCORE",
            value = currentScore.toString().padStart(4, '0'),
            valueColor = LedGreen,
            modifier = Modifier.weight(1f)
        )
        LedScoreCard(
            label = "ALL-TIME SCORE",
            value = allTimeScore.toString().padStart(4, '0'),
            valueColor = LedAmber,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun LedScoreCard(
    label: String,
    value: String,
    valueColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = LedPanelBg,
        border = BorderStroke(1.5.dp, LedPanelBorder.copy(alpha = 0.85f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                fontFamily = MonoLedFont,
                fontSize = 9.5.sp,
                letterSpacing = 1.sp,
                color = Color(0xFF9CA3AF),
                maxLines = 1
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = value,
                fontFamily = MonoLedFont,
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                letterSpacing = 2.sp,
                color = valueColor
            )
        }
    }
}

@Composable
fun SubjectAwareText(
    text: String,
    subjectId: SubjectId,
    style: androidx.compose.ui.text.TextStyle = MaterialTheme.typography.bodyMedium,
    color: Color = MaterialTheme.colorScheme.onSurface,
    fontWeight: FontWeight? = null,
    modifier: Modifier = Modifier
) {
    val direction = if (subjectId.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
    val scriptFont = when {
        subjectId.isRtl -> UrduArabicFont
        subjectId.isDevanagari -> DevanagariFont
        else -> style.fontFamily
    }
    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        Text(
            text = text,
            style = style.copy(
                fontFamily = scriptFont,
                lineHeight = if (subjectId.isRtl) style.lineHeight * 1.18f else style.lineHeight
            ),
            color = color,
            fontWeight = fontWeight,
            modifier = modifier
        )
    }
}

@Composable
fun TtsSpeakIconButton(
    onClick: () -> Unit,
    contentDescription: String = "Read aloud"
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier.testTag("tts_speak_button")
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
            contentDescription = contentDescription,
            tint = RoyalGold,
            modifier = Modifier.size(22.dp)
        )
    }
}

private data class ConfettiParticle(
    val xFraction: Float,
    val startY: Float,
    val fallSpeed: Float,
    val swayAmplitude: Float,
    val swayFreq: Float,
    val color: Color,
    val sizeDp: Float,
    val isCircle: Boolean,
    val spinSpeed: Float,
    val phase: Float
)

@Composable
fun ConfettiOverlay(
    trigger: Int,
    modifier: Modifier = Modifier
) {
    if (trigger <= 0) return
    val particles = remember(trigger) {
        val palette = listOf(
            Color(0xFFF59E0B), // Gold
            Color(0xFF10B981), // Emerald
            Color(0xFF3B82F6), // Royal Blue
            Color(0xFFEF4444), // Crimson
            Color(0xFFA855F7), // Imperial Purple
            Color(0xFFFDE047), // Bright Yellow
            Color(0xFFEC4899), // Magenta
            Color(0xFF14B8A6)  // Teal
        )
        List(85) {
            ConfettiParticle(
                xFraction = Random.nextFloat(),
                startY = -Random.nextFloat() * 0.4f,
                fallSpeed = 0.9f + Random.nextFloat() * 0.85f,
                swayAmplitude = 22f + Random.nextFloat() * 44f,
                swayFreq = 2f + Random.nextFloat() * 4f,
                color = palette[it % palette.size],
                sizeDp = 7f + Random.nextFloat() * 9f,
                isCircle = it % 4 == 0,
                spinSpeed = (if (it % 2 == 0) 1f else -1f) * (180f + Random.nextFloat() * 320f),
                phase = Random.nextFloat() * 6.28f
            )
        }
    }
    val progressAnim = remember(trigger) { Animatable(0f) }
    LaunchedEffect(trigger) {
        progressAnim.snapTo(0f)
        progressAnim.animateTo(1f, animationSpec = tween(durationMillis = 1900, easing = LinearEasing))
    }
    val progress = progressAnim.value
    if (progress >= 1f) return
    val alpha = if (progress > 0.72f) ((1f - progress) / 0.28f).coerceIn(0f, 1f) else 1f

    Box(modifier = modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            particles.forEach { p ->
                val x = (p.xFraction * size.width) +
                    sin(progress * p.swayFreq * Math.PI.toFloat() + p.phase) * p.swayAmplitude
                val y = (p.startY + progress * p.fallSpeed * 1.35f) * size.height
                val pieceColor = p.color.copy(alpha = alpha)
                if (y > -40f && y < size.height + 40f) {
                    if (p.isCircle) {
                        drawCircle(
                            color = pieceColor,
                            radius = p.sizeDp * 0.65f,
                            center = Offset(x, y)
                        )
                    } else {
                        val wobbleW = p.sizeDp * (0.4f + 0.6f * kotlin.math.abs(cos(progress * p.spinSpeed * 0.03f + p.phase)))
                        drawRect(
                            color = pieceColor,
                            topLeft = Offset(x - wobbleW / 2f, y - p.sizeDp / 2f),
                            size = Size(wobbleW * 1.7f, p.sizeDp * 0.9f)
                        )
                    }
                }
            }
        }
        // Floating "+10 POINTS" Celebration Pill
        val badgeAlpha = if (progress < 0.15f) progress / 0.15f else ((1f - progress) / 0.85f).coerceIn(0f, 1f)
        val badgeLift = (progress * 110f).dp
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = RoyalEmeraldDark.copy(alpha = 0.95f),
            border = BorderStroke(2.dp, RoyalGoldBright),
            shadowElevation = 8.dp,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = (90.dp - badgeLift / 2f).coerceAtLeast(20.dp))
                .alpha(badgeAlpha)
        ) {
            Text(
                text = "🎉 CORRECT! +10 PTS",
                fontFamily = MonoLedFont,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = LedGreen,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
            )
        }
    }
}
