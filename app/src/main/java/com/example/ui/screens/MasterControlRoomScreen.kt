package com.example.ui.screens

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.local.AppNoticeEntity
import com.example.data.local.FeatureToggleEntity
import com.example.data.local.QuarantineEntity
import com.example.data.local.QuestionEntity
import com.example.data.model.OwnerCommandOutcome
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId
import com.example.data.repository.ImportSummary
import com.example.ui.theme.RoyalEmerald
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.WrongRed
import com.example.viewmodel.AsyncUiState

@Composable
fun MasterControlRoomScreen(
    isUnlocked: Boolean,
    toggles: List<FeatureToggleEntity>,
    allQuestions: List<QuestionEntity>,
    quarantineItems: List<QuarantineEntity>,
    notice: AppNoticeEntity?,
    commanderState: AsyncUiState<OwnerCommandOutcome>,
    photoImportState: AsyncUiState<ImportSummary>,
    exportedJson: String,
    syncUrl: String,
    syncMessage: String?,
    onUnlock: (String) -> Boolean,
    onLock: () -> Unit,
    onToggleFeature: (String, Boolean) -> Unit,
    onPushNotice: (String, Boolean) -> Unit,
    onAddQuestion: (SubjectId, QuestionCategory, String, String) -> Unit,
    onUpdateQuestion: (QuestionEntity) -> Unit,
    onDeleteQuestion: (Long) -> Unit,
    onRunCommand: (String, SubjectId) -> Unit,
    onImportPhoto: (Uri?, String, SubjectId) -> Unit,
    onImportBulkPaste: (String, SubjectId, QuestionCategory) -> Unit,
    onApproveQuarantine: (QuarantineEntity) -> Unit,
    onDiscardQuarantine: (QuarantineEntity) -> Unit,
    onGenerateBackup: () -> Unit,
    onRestoreBackup: (String) -> Unit,
    onSaveSyncUrl: (String) -> Unit,
    onPushSync: (String) -> Unit,
    onPullSync: (String) -> Unit
) {
    if (!isUnlocked) {
        PinLockScreen(onUnlock = onUnlock)
        return
    }

    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Command", "Importers", "Shield (${quarantineItems.size})", "Vault/Sync")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Surface(color = RoyalEmerald, modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.AdminPanelSettings, contentDescription = null, tint = RoyalGold)
                    Spacer(Modifier.width(8.dp))
                    Text("Royal Master Control Room", style = MaterialTheme.typography.titleMedium, color = androidx.compose.ui.graphics.Color.White, fontWeight = FontWeight.Bold)
                }
                TextButton(onClick = onLock) {
                    Text("LOCK", color = RoyalGold, fontWeight = FontWeight.Bold)
                }
            }
        }

        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { idx, label ->
                Tab(
                    selected = selectedTab == idx,
                    onClick = { selectedTab = idx },
                    text = { Text(label, maxLines = 1, style = MaterialTheme.typography.labelMedium) }
                )
            }
        }

        when (selectedTab) {
            0 -> CommandCenterTab(
                toggles = toggles,
                allQuestions = allQuestions,
                currentNotice = notice,
                onToggleFeature = onToggleFeature,
                onPushNotice = onPushNotice,
                onAddQuestion = onAddQuestion,
                onUpdateQuestion = onUpdateQuestion,
                onDeleteQuestion = onDeleteQuestion
            )
            1 -> ControlRoomImportersTab(
                commanderState = commanderState,
                photoImportState = photoImportState,
                onRunCommand = onRunCommand,
                onImportPhoto = onImportPhoto,
                onImportBulkPaste = onImportBulkPaste
            )
            2 -> ControlRoomQuarantineTab(
                items = quarantineItems,
                onApprove = onApproveQuarantine,
                onDiscard = onDiscardQuarantine
            )
            3 -> ControlRoomVaultSyncTab(
                exportedJson = exportedJson,
                savedSyncUrl = syncUrl,
                syncMessage = syncMessage,
                onGenerateBackup = onGenerateBackup,
                onRestoreBackup = onRestoreBackup,
                onSaveSyncUrl = onSaveSyncUrl,
                onPushSync = onPushSync,
                onPullSync = onPullSync
            )
        }
    }
}

@Composable
private fun PinLockScreen(onUnlock: (String) -> Boolean) {
    var pin by remember { mutableStateOf("") }
    var error by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(28.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Rounded.Lock, contentDescription = "PIN Lock", tint = RoyalGold, modifier = Modifier.size(56.dp))
        Spacer(Modifier.height(12.dp))
        Text("Royal Master Control Room", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(6.dp))
        Text("Enter Owner Security PIN to unlock command controls.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(18.dp))
        OutlinedTextField(
            value = pin,
            onValueChange = { if (it.length <= 4) { pin = it; error = false } },
            label = { Text("4-Digit PIN") },
            visualTransformation = PasswordVisualTransformation(),
            singleLine = true,
            isError = error,
            modifier = Modifier.fillMaxWidth().testTag("control_room_pin_input")
        )
        if (error) {
            Spacer(Modifier.height(6.dp))
            Text("Incorrect PIN. Please try again.", color = WrongRed, style = MaterialTheme.typography.bodySmall)
        }
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = { if (!onUnlock(pin)) error = true },
            colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
            modifier = Modifier.fillMaxWidth().testTag("control_room_unlock_button")
        ) {
            Text("Unlock Control Room")
        }
    }
}

@Composable
private fun CommandCenterTab(
    toggles: List<FeatureToggleEntity>,
    allQuestions: List<QuestionEntity>,
    currentNotice: AppNoticeEntity?,
    onToggleFeature: (String, Boolean) -> Unit,
    onPushNotice: (String, Boolean) -> Unit,
    onAddQuestion: (SubjectId, QuestionCategory, String, String) -> Unit,
    onUpdateQuestion: (QuestionEntity) -> Unit,
    onDeleteQuestion: (Long) -> Unit
) {
    var noticeText by remember(currentNotice?.message) { mutableStateOf(currentNotice?.message.orEmpty()) }
    var urgentNotice by remember { mutableStateOf(currentNotice?.isUrgent ?: false) }

    var newSub by remember { mutableStateOf(SubjectId.MATHEMATICS) }
    var newCat by remember { mutableStateOf(QuestionCategory.OBJECTIVE_1M) }
    var newQ by remember { mutableStateOf("") }
    var newA by remember { mutableStateOf("") }

    var editingItem by remember { mutableStateOf<QuestionEntity?>(null) }

    val groupedToggles = remember(toggles) { toggles.groupBy { it.groupName } }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Push Official Update Banner
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.5.dp, RoyalGold),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Campaign, contentDescription = null, tint = RoyalGold)
                        Spacer(Modifier.width(6.dp))
                        Text("Push Official Update Banner", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    }
                    OutlinedTextField(
                        value = noticeText,
                        onValueChange = { noticeText = it },
                        label = { Text("Live notice message for Home Screen") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("Urgent Alert Style", style = MaterialTheme.typography.bodySmall)
                        Switch(checked = urgentNotice, onCheckedChange = { urgentNotice = it })
                    }
                    Button(
                        onClick = { onPushNotice(noticeText, urgentNotice) },
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalGold),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Push Live Banner")
                    }
                }
            }
        }

        // Single-Click ON/OFF Feature Toggles
        groupedToggles.forEach { (group, items) ->
            item {
                Text(group, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = RoyalEmerald)
            }
            items(items, key = { it.key }) { t ->
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(t.label, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                        Switch(
                            checked = t.isEnabled,
                            onCheckedChange = { onToggleFeature(t.key, it) }
                        )
                    }
                }
            }
        }

        // Quick Add Question
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, RoyalEmerald.copy(alpha = 0.6f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Quick Add Question (With Duplicate Shield)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(SubjectId.entries) { sub ->
                            FilterChip(selected = newSub == sub, onClick = { newSub = sub }, label = { Text(sub.titleEn) })
                        }
                    }
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(QuestionCategory.entries) { cat ->
                            FilterChip(selected = newCat == cat, onClick = { newCat = cat }, label = { Text(cat.shortTitle) })
                        }
                    }
                    OutlinedTextField(value = newQ, onValueChange = { newQ = it }, label = { Text("Question") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = newA, onValueChange = { newA = it }, label = { Text("Answer") }, minLines = 2, modifier = Modifier.fillMaxWidth())
                    Button(
                        onClick = {
                            onAddQuestion(newSub, newCat, newQ, newA)
                            newQ = ""; newA = ""
                        },
                        enabled = newQ.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Add Card")
                    }
                }
            }
        }

        // Manage Existing Questions (Edit / Delete)
        item {
            Text("Manage Question Vault (${allQuestions.size})", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        }
        items(allQuestions.take(30), key = { it.id }) { q ->
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${SubjectId.fromName(q.subjectId).titleEn} • ${QuestionCategory.fromName(q.category).shortTitle}", style = MaterialTheme.typography.labelSmall, color = RoyalGold)
                        Text(q.questionText, style = MaterialTheme.typography.bodySmall, maxLines = 2, fontWeight = FontWeight.SemiBold)
                    }
                    IconButton(onClick = { editingItem = q }) {
                        Icon(Icons.Rounded.Edit, contentDescription = "Edit Question", tint = RoyalEmerald)
                    }
                    IconButton(onClick = { onDeleteQuestion(q.id) }) {
                        Icon(Icons.Rounded.Delete, contentDescription = "Delete Question", tint = WrongRed)
                    }
                }
            }
        }
    }

    editingItem?.let { item ->
        var editQ by remember(item.id) { mutableStateOf(item.questionText) }
        var editA by remember(item.id) { mutableStateOf(item.answerText) }
        AlertDialog(
            onDismissRequest = { editingItem = null },
            title = { Text("Edit Question") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(value = editQ, onValueChange = { editQ = it }, label = { Text("Question") })
                    OutlinedTextField(value = editA, onValueChange = { editA = it }, label = { Text("Answer") }, minLines = 3)
                }
            },
            confirmButton = {
                Button(onClick = {
                    onUpdateQuestion(item.copy(questionText = editQ, answerText = editA))
                    editingItem = null
                }) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { editingItem = null }) { Text("Cancel") }
            }
        )
    }
}
