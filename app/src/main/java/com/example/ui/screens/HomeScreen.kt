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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.AppNoticeEntity
import com.example.data.local.QuestionEntity
import com.example.data.model.AppScreen
import com.example.data.model.SubjectId
import com.example.ui.components.LiveNoticeBanner
import com.example.ui.components.RoyalHeaderBoard
import com.example.ui.theme.DevanagariFont
import com.example.ui.theme.RoyalEmerald
import com.example.ui.theme.RoyalEmeraldDark
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldBright
import com.example.ui.theme.UrduArabicFont

@Composable
fun HomeScreen(
    notice: AppNoticeEntity?,
    allQuestions: List<QuestionEntity>,
    savedCount: Int,
    bestMockPercent: Int,
    toggleMap: Map<String, Boolean>,
    onFiveTapLogo: () -> Unit,
    onOpenSubject: (SubjectId) -> Unit,
    onNavigate: (AppScreen) -> Unit
) {
    fun enabled(key: String): Boolean = toggleMap[key] ?: true

    val visibleSubjects = SubjectId.entries.filter { enabled("subj_${it.name}") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // 1. Center Royal Header Board (5-tap logo unlocks Master Control Room)
        item {
            RoyalHeaderBoard(onFiveTapLogo = onFiveTapLogo)
        }

        // 2. Live Notice Banner
        if (enabled("feat_notice_banner")) {
            item {
                LiveNoticeBanner(
                    message = notice?.message
                        ?: "BIHAR BOARD 2027: All 6 subjects, 2022–2026 PYQ Papers & 3D Visual Lab ready offline!",
                    isUrgent = notice?.isUrgent ?: false
                )
            }
        }

        // 3. Primary Scan Doubt CTA (Full-width Hero Action)
        if (enabled("feat_scan_doubt")) {
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = Color.Transparent,
                    shadowElevation = 4.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .background(
                            Brush.horizontalGradient(
                                listOf(RoyalEmerald, RoyalEmeraldDark)
                            )
                        )
                        .clickable { onNavigate(AppScreen.ScanDoubt) }
                        .testTag("home_scan_doubt_cta")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(RoyalGoldBright),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CameraAlt,
                                contentDescription = "Scan Doubt Camera",
                                tint = RoyalEmeraldDark,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Spacer(Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Scan Doubt",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(Modifier.width(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = RoyalGoldBright.copy(alpha = 0.25f)
                                ) {
                                    Text(
                                        text = "AI SOLVER",
                                        fontSize = 9.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = RoyalGoldBright,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = "Snap photo, upload gallery or type any question",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.White.copy(alpha = 0.85f),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                            contentDescription = "Open Scan Doubt",
                            tint = RoyalGoldBright
                        )
                    }
                }
            }
        }

        // 4. Section Title: 6 Subjects
        item {
            SectionHeaderRow(
                title = "Class 10th Subjects",
                badge = "${visibleSubjects.size} Subjects • 8 Columns Each"
            )
        }

        // Single-Column Layout: 1 full-width card per row, 3 lines tall, with '>' arrow
        items(visibleSubjects, key = { it.name }) { subject ->
            val count = allQuestions.count { it.subjectId == subject.name }
            SubjectFullWidthCard(
                subject = subject,
                questionCount = count,
                onClick = { onOpenSubject(subject) }
            )
        }

        // 5. Quick Shortcut to Standalone 3D Visual Lab
        if (enabled("col_5")) {
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.55f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigate(AppScreen.VisualLabStandalone(SubjectId.MATHEMATICS)) }
                        .testTag("home_3d_visual_lab_card")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(RoyalEmerald),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ViewInAr,
                                contentDescription = "3D Visual Lab",
                                tint = RoyalGoldBright,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Interactive 3D Visual Lab",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Rotate diagrams, step-by-step animation & voice",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                            contentDescription = "Open 3D Visual Lab",
                            tint = RoyalGold
                        )
                    }
                }
            }
        }

        // 6. VIP Student Hub
        item {
            Spacer(Modifier.height(4.dp))
            SectionHeaderRow(
                title = "VIP Student Hub",
                badge = "EXAM POWER TOOLS"
            )
        }

        val vipItems = buildList {
            if (enabled("feat_mock_test")) {
                add(VipItemData("Pro Mock Test", "10-sec rapid fire & full board exam${if (bestMockPercent > 0) " • Best $bestMockPercent%" else ""}", Icons.Rounded.Quiz, Color(0xFFB45309), AppScreen.MockTestHub, "vip_mock_test"))
            }
            if (enabled("feat_pyq")) {
                add(VipItemData("2022–2026 PYQ Papers", "Pre-loaded previous year questions for all 6 subjects", Icons.Rounded.Description, Color(0xFF1D4ED8), AppScreen.PyqPapers, "vip_pyq"))
            }
            if (enabled("feat_model_2027")) {
                add(VipItemData("Model Set 2027", "High-probability official pattern prediction set", Icons.Rounded.Verified, RoyalEmerald, AppScreen.ModelSet2027, "vip_model_2027"))
            }
            if (enabled("feat_daily_five")) {
                add(VipItemData("Daily 5 VVI", "Curated high-yield rapid revision for daily mastery", Icons.Rounded.Star, Color(0xFFD97706), AppScreen.DailyFive, "vip_daily_five"))
            }
            if (enabled("feat_saved_vault")) {
                add(VipItemData("Saved Vault", "$savedCount bookmarked questions & custom notes", Icons.Rounded.Bookmark, Color(0xFF6D28D9), AppScreen.SavedVault, "vip_saved_vault"))
            }
            if (enabled("feat_topper_tips")) {
                add(VipItemData("Topper Tips", "Presentation, OMR strategy & 95+ scoring rules", Icons.Rounded.Lightbulb, Color(0xFF0F766E), AppScreen.TopperTips, "vip_topper_tips"))
            }
        }

        items(vipItems, key = { it.tag }) { item ->
            VipRowCard(item = item, onClick = { onNavigate(item.screen) })
        }

        item {
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Bihar Board 2027 • Optimized Offline-First Study Companion\nTap the Graduation Cap logo 5 times for Owner Master Control",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                lineHeight = 16.sp
            )
            Spacer(Modifier.height(16.dp))
        }
    }
}

@Composable
private fun SectionHeaderRow(title: String, badge: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 6.dp, bottom = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold
        )
        Surface(
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.secondaryContainer
        ) {
            Text(
                text = badge,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSecondaryContainer,
                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
            )
        }
    }
}

@Composable
private fun SubjectFullWidthCard(
    subject: SubjectId,
    questionCount: Int,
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
    val nativeFont = when {
        subject.isRtl -> UrduArabicFont
        subject.isDevanagari -> DevanagariFont
        else -> DevanagariFont
    }

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag("subject_card_${subject.name.lowercase()}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(15.dp))
                    .background(subject.accentColor.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = subject.titleEn,
                    tint = subject.accentColor,
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(Modifier.width(14.dp))
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                // Line 1: English + Native Script
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = subject.titleEn,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "(${subject.nativeScript})",
                        fontFamily = nativeFont,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = subject.accentColor
                    )
                }
                // Line 2: Subtitle / syllabus scope
                Text(
                    text = subject.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                // Line 3: Columns & count chip
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = RoyalGold,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = "8 Columns • $questionCount Pre-loaded Cards • 3D Lab",
                        style = MaterialTheme.typography.labelSmall,
                        color = RoyalGold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = "Open ${subject.titleEn}",
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

private data class VipItemData(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val tint: Color,
    val screen: AppScreen,
    val tag: String
)

@Composable
private fun VipRowCard(item: VipItemData, onClick: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag(item.tag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(item.tint.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = item.icon,
                    contentDescription = item.title,
                    tint = item.tint,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = item.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                contentDescription = "Open ${item.title}",
                tint = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
