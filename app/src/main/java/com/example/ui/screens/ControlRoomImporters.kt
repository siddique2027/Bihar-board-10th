package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CloudDownload
import androidx.compose.material.icons.rounded.CloudUpload
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PhotoLibrary
import androidx.compose.material.icons.rounded.UploadFile
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import coil.compose.AsyncImage
import com.example.data.local.QuarantineEntity
import com.example.data.model.OwnerCommandOutcome
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId
import com.example.data.repository.ImportSummary
import com.example.ui.components.AiFirebaseNoticePill
import com.example.ui.theme.MonoLedFont
import com.example.ui.theme.RoyalEmerald
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.WrongRed
import com.example.viewmodel.AsyncUiState

@Composable
fun ControlRoomImportersTab(
    commanderState: AsyncUiState<OwnerCommandOutcome>,
    photoImportState: AsyncUiState<ImportSummary>,
    onRunCommand: (String, SubjectId) -> Unit,
    onImportPhoto: (Uri?, String, SubjectId) -> Unit,
    onImportBulkPaste: (String, SubjectId, QuestionCategory) -> Unit
) {
    val context = LocalContext.current
    var targetSubject by remember { mutableStateOf(SubjectId.MATHEMATICS) }
    var targetCategory by remember { mutableStateOf(QuestionCategory.OBJECTIVE_1M) }
    var commandText by remember { mutableStateOf("") }
    var photoHint by remember { mutableStateOf("") }
    var photoUri by remember { mutableStateOf<Uri?>(null) }
    var bulkText by remember { mutableStateOf("") }
    var micNotice by remember { mutableStateOf<String?>(null) }

    val speechLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        val matches = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
        val spoken = matches?.firstOrNull().orEmpty()
        if (spoken.isNotBlank()) commandText = spoken
    }

    val audioPermLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            micNotice = null
            runCatching {
                speechLauncher.launch(
                    Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                        putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                        putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak owner command for Bihar Board 2027")
                    }
                )
            }.onFailure { micNotice = "Speech recognition unavailable on this device." }
        } else {
            micNotice = "Microphone permission denied. Type your command below instead."
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri -> if (uri != null) photoUri = uri }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("Target Subject for Imports", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(4.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(SubjectId.entries) { sub ->
                    FilterChip(
                        selected = targetSubject == sub,
                        onClick = { targetSubject = sub },
                        label = { Text(sub.titleEn) }
                    )
                }
            }
        }

        item { AiFirebaseNoticePill() }

        // A) Owner Voice & Text AI Commander
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.5.dp, RoyalGold),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("A) Owner Voice & Text AI Commander", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text(
                        "Try: \"Generate 5 Marks Trigonometry VVI\", \"Notice: Model Set Updated!\", or \"Hide Quiz\".",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = commandText,
                        onValueChange = { commandText = it },
                        label = { Text("Speak or type command...") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth().testTag("commander_input")
                    )
                    if (micNotice != null) {
                        Text(micNotice!!, style = MaterialTheme.typography.bodySmall, color = WrongRed)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = {
                                val granted = ContextCompat.checkSelfPermission(
                                    context, Manifest.permission.RECORD_AUDIO
                                ) == PackageManager.PERMISSION_GRANTED
                                if (granted) {
                                    runCatching {
                                        speechLauncher.launch(
                                            Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                                                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                                                putExtra(RecognizerIntent.EXTRA_PROMPT, "Speak owner command")
                                            }
                                        )
                                    }.onFailure { micNotice = "Speech recognition unavailable on this device." }
                                } else {
                                    audioPermLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                }
                            },
                            modifier = Modifier.testTag("commander_voice_btn")
                        ) {
                            Icon(Icons.Rounded.Mic, contentDescription = "Voice Input")
                            Spacer(Modifier.width(4.dp))
                            Text("Voice")
                        }
                        Button(
                            onClick = { onRunCommand(commandText, targetSubject) },
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                            modifier = Modifier.weight(1f).testTag("commander_run_btn")
                        ) {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null)
                            Spacer(Modifier.width(6.dp))
                            Text("Run Command")
                        }
                    }
                    when (commanderState) {
                        is AsyncUiState.Loading -> CircularProgressIndicator(modifier = Modifier.size(22.dp))
                        is AsyncUiState.Success -> Text(commanderState.data.summary, style = MaterialTheme.typography.bodySmall, color = RoyalEmerald, fontWeight = FontWeight.SemiBold)
                        is AsyncUiState.Error -> Text(commanderState.message, style = MaterialTheme.typography.bodySmall, color = WrongRed)
                        AsyncUiState.Idle -> Unit
                    }
                }
            }
        }

        // B) Photo-to-Question AI Importer
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("B) Photo-to-Question AI Importer", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    if (photoUri != null) {
                        AsyncImage(
                            model = photoUri,
                            contentDescription = "Selected book page",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxWidth().height(120.dp).clip(RoundedCornerShape(12.dp))
                        )
                    }
                    OutlinedTextField(
                        value = photoHint,
                        onValueChange = { photoHint = it },
                        label = { Text("Chapter / Guess paper label (optional)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = { galleryLauncher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.PhotoLibrary, contentDescription = null)
                            Spacer(Modifier.width(4.dp))
                            Text("Pick Photo")
                        }
                        Button(
                            onClick = { onImportPhoto(photoUri, photoHint, targetSubject) },
                            enabled = photoImportState !is AsyncUiState.Loading && (photoUri != null || photoHint.isNotBlank()),
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalGold),
                            modifier = Modifier.weight(1f).testTag("photo_import_extract_btn")
                        ) {
                            Icon(Icons.Rounded.UploadFile, contentDescription = null)
                            Spacer(Modifier.width(4.dp))
                            Text("Extract Cards")
                        }
                    }
                    when (photoImportState) {
                        is AsyncUiState.Loading -> Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp))
                            Text("Gemini AI is reading photo...", style = MaterialTheme.typography.bodySmall)
                        }
                        is AsyncUiState.Success -> Text(
                            "Imported ${photoImportState.data.insertedCount} card(s) • ${photoImportState.data.quarantinedCount} blocked by Duplicate Shield.",
                            style = MaterialTheme.typography.bodySmall,
                            color = RoyalEmerald,
                            fontWeight = FontWeight.SemiBold
                        )
                        is AsyncUiState.Error -> Text(
                            photoImportState.message,
                            style = MaterialTheme.typography.bodySmall,
                            color = WrongRed
                        )
                        AsyncUiState.Idle -> Unit
                    }
                }
            }
        }

        // C) External Bulk Copy-Paste Box
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("C) External Bulk Copy-Paste Box", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text(
                        "One line per card: Question | Answer | OptA | OptB | OptC | OptD | CorrectIndex(0-3)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        items(QuestionCategory.entries) { cat ->
                            FilterChip(
                                selected = targetCategory == cat,
                                onClick = { targetCategory = cat },
                                label = { Text(cat.shortTitle) }
                            )
                        }
                    }
                    OutlinedTextField(
                        value = bulkText,
                        onValueChange = { bulkText = it },
                        label = { Text("Paste bulk questions/notes here...") },
                        minLines = 4,
                        modifier = Modifier.fillMaxWidth().testTag("bulk_paste_input")
                    )
                    Button(
                        onClick = {
                            onImportBulkPaste(bulkText, targetSubject, targetCategory)
                            bulkText = ""
                        },
                        enabled = bulkText.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                        modifier = Modifier.fillMaxWidth().testTag("bulk_import_btn")
                    ) {
                        Text("Import Live with Zero-Duplicate Shield")
                    }
                }
            }
        }
    }
}

@Composable
fun ControlRoomQuarantineTab(
    items: List<QuarantineEntity>,
    onApprove: (QuarantineEntity) -> Unit,
    onDiscard: (QuarantineEntity) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text("Strict Zero-Duplicate Shield", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(
                "${items.size} blocked duplicate(s) isolated for owner review.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        if (items.isEmpty()) {
            item {
                Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.primaryContainer, modifier = Modifier.fillMaxWidth()) {
                    Text("Shield Active: Zero duplicates pending review.", modifier = Modifier.padding(16.dp), fontWeight = FontWeight.SemiBold)
                }
            }
        } else {
            items(items, key = { it.id }) { q ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.5.dp, WrongRed.copy(alpha = 0.6f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text("${q.reason} • ${q.sourceLabel}", style = MaterialTheme.typography.labelSmall, color = WrongRed, fontWeight = FontWeight.Bold)
                        Text(q.questionText, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        Text("Matched existing: \"${q.matchedSnippet}\"", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = { onApprove(q) },
                                colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Rounded.Check, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Approve")
                            }
                            OutlinedButton(
                                onClick = { onDiscard(q) },
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Rounded.Delete, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Discard")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ControlRoomVaultSyncTab(
    exportedJson: String,
    savedSyncUrl: String,
    syncMessage: String?,
    onGenerateBackup: () -> Unit,
    onRestoreBackup: (String) -> Unit,
    onSaveSyncUrl: (String) -> Unit,
    onPushSync: (String) -> Unit,
    onPullSync: (String) -> Unit
) {
    val clipboard = LocalClipboardManager.current
    var restoreInput by remember { mutableStateOf("") }
    var urlInput by remember(savedSyncUrl) { mutableStateOf(savedSyncUrl) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Full Vault Backup & Restore
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.65f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Full Vault JSON Backup / Restore", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = onGenerateBackup,
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Generate Backup")
                        }
                        OutlinedButton(
                            onClick = {
                                if (exportedJson.isNotBlank()) clipboard.setText(AnnotatedString(exportedJson))
                            },
                            enabled = exportedJson.isNotBlank(),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Copy JSON")
                        }
                    }
                    if (exportedJson.isNotBlank()) {
                        Surface(shape = RoundedCornerShape(8.dp), color = MaterialTheme.colorScheme.surfaceVariant, modifier = Modifier.fillMaxWidth()) {
                            Text(
                                text = exportedJson.take(420) + if (exportedJson.length > 420) "\n... (${exportedJson.length} chars ready)" else "",
                                fontFamily = MonoLedFont,
                                style = MaterialTheme.typography.labelSmall,
                                modifier = Modifier.padding(8.dp)
                            )
                        }
                    }
                    OutlinedTextField(
                        value = restoreInput,
                        onValueChange = { restoreInput = it },
                        label = { Text("Paste JSON Backup to Restore") },
                        minLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Button(
                        onClick = { onRestoreBackup(restoreInput) },
                        enabled = restoreInput.isNotBlank(),
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalGold),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Restore Vault")
                    }
                }
            }
        }

        // Firebase Realtime Database Sync URL
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Firebase Realtime Database Sync URL", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text(
                        "Connect your own HTTPS Realtime DB REST node (e.g., https://your-db.firebaseio.com/bb2027).",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = urlInput,
                        onValueChange = { urlInput = it },
                        label = { Text("https://...firebaseio.com/bb2027") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedButton(onClick = { onSaveSyncUrl(urlInput) }, modifier = Modifier.fillMaxWidth()) {
                        Text("Save Sync URL")
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            onClick = { onPushSync(urlInput) },
                            enabled = urlInput.startsWith("https://"),
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalEmerald),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.CloudUpload, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Push Sync")
                        }
                        Button(
                            onClick = { onPullSync(urlInput) },
                            enabled = urlInput.startsWith("https://"),
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalGold),
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.CloudDownload, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Pull Sync")
                        }
                    }
                    if (!syncMessage.isNullOrBlank()) {
                        Text(syncMessage, style = MaterialTheme.typography.bodySmall, color = Color(0xFF15803D), fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}
