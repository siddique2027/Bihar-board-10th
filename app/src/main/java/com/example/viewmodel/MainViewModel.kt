package com.example.viewmodel

import android.app.Application
import android.net.Uri
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ai.AiRepository
import com.example.data.ai.FirebaseAiRepository
import com.example.data.local.AppDatabase
import com.example.data.local.AppNoticeEntity
import com.example.data.local.FeatureToggleEntity
import com.example.data.local.PreferencesManager
import com.example.data.local.QuarantineEntity
import com.example.data.local.QuestionEntity
import com.example.data.local.UserPreferences
import com.example.data.model.AppScreen
import com.example.data.model.DoubtSolution
import com.example.data.model.ExtractedQuestion
import com.example.data.model.MockTestResult
import com.example.data.model.OwnerCommandOutcome
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectColumn
import com.example.data.model.SubjectId
import com.example.data.model.VisualDiagramSpec
import com.example.data.repository.BiharBoardRepository
import com.example.data.repository.ImportSummary
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val VM_TAG = "MainViewModel"

sealed interface AsyncUiState<out T> {
    data object Idle : AsyncUiState<Nothing>
    data object Loading : AsyncUiState<Nothing>
    data class Success<T>(val data: T) : AsyncUiState<T>
    data class Error(val message: String) : AsyncUiState<Nothing>
}

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    private val prefs = PreferencesManager(application)
    val repository = BiharBoardRepository(db, prefs)
    val aiRepository: AiRepository = FirebaseAiRepository(application)

    private val _currentScreen = MutableStateFlow<AppScreen>(AppScreen.Home)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    private val screenBackStack = mutableListOf<AppScreen>()

    val preferences: StateFlow<UserPreferences> = repository.preferencesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserPreferences())

    val allQuestions: StateFlow<List<QuestionEntity>> = repository.allQuestions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val savedQuestions: StateFlow<List<QuestionEntity>> = repository.savedQuestions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val dailyFive: StateFlow<List<QuestionEntity>> = repository.dailyFiveQuestions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val modelSet2027: StateFlow<List<QuestionEntity>> = repository.modelSet2027
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val pyqQuestions: StateFlow<List<QuestionEntity>> = repository.pyqQuestions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quarantineItems: StateFlow<List<QuarantineEntity>> = repository.quarantineItems
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val featureToggles: StateFlow<List<FeatureToggleEntity>> = repository.featureToggles
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val toggleMap: StateFlow<Map<String, Boolean>> = featureToggles
        .map { list -> list.associate { it.key to it.isEnabled } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    val liveNotice: StateFlow<AppNoticeEntity?> = repository.noticeFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // AI Feature States
    private val _doubtState = MutableStateFlow<AsyncUiState<DoubtSolution>>(AsyncUiState.Idle)
    val doubtState: StateFlow<AsyncUiState<DoubtSolution>> = _doubtState.asStateFlow()

    private val _visualLabState = MutableStateFlow<AsyncUiState<VisualDiagramSpec>>(AsyncUiState.Idle)
    val visualLabState: StateFlow<AsyncUiState<VisualDiagramSpec>> = _visualLabState.asStateFlow()

    private val _commanderState = MutableStateFlow<AsyncUiState<OwnerCommandOutcome>>(AsyncUiState.Idle)
    val commanderState: StateFlow<AsyncUiState<OwnerCommandOutcome>> = _commanderState.asStateFlow()

    private val _photoImportState = MutableStateFlow<AsyncUiState<ImportSummary>>(AsyncUiState.Idle)
    val photoImportState: StateFlow<AsyncUiState<ImportSummary>> = _photoImportState.asStateFlow()

    private val _statusBanner = MutableStateFlow<String?>(null)
    val statusBanner: StateFlow<String?> = _statusBanner.asStateFlow()

    private val _lastMockResult = MutableStateFlow<MockTestResult?>(null)
    val lastMockResult: StateFlow<MockTestResult?> = _lastMockResult.asStateFlow()

    private val _controlRoomUnlocked = MutableStateFlow(false)
    val controlRoomUnlocked: StateFlow<Boolean> = _controlRoomUnlocked.asStateFlow()

    private val _exportedVaultJson = MutableStateFlow("")
    val exportedVaultJson: StateFlow<String> = _exportedVaultJson.asStateFlow()

    private val _syncMessage = MutableStateFlow<String?>(null)
    val syncMessage: StateFlow<String?> = _syncMessage.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    fun isEnabled(key: String): Boolean = toggleMap.value[key] ?: true

    fun navigateTo(screen: AppScreen) {
        if (_currentScreen.value != screen) {
            screenBackStack.add(_currentScreen.value)
            _currentScreen.value = screen
        }
    }

    fun navigateBack(): Boolean {
        return if (screenBackStack.isNotEmpty()) {
            _currentScreen.value = screenBackStack.removeAt(screenBackStack.lastIndex)
            true
        } else if (_currentScreen.value != AppScreen.Home) {
            _currentScreen.value = AppScreen.Home
            true
        } else {
            false
        }
    }

    fun jumpToVisualLab(subjectId: SubjectId, questionText: String, answerText: String) {
        generateVisualDiagram(questionText, answerText, subjectId)
        navigateTo(AppScreen.VisualLabStandalone(subjectId = subjectId))
    }

    fun openSubject(subjectId: SubjectId, column: SubjectColumn = SubjectColumn.OBJECTIVE) {
        navigateTo(AppScreen.SubjectHub(subjectId = subjectId, initialColumn = column))
    }

    fun clearStatusBanner() {
        _statusBanner.value = null
    }

    fun showStatus(msg: String) {
        _statusBanner.value = msg
    }

    fun toggleDarkTheme() {
        viewModelScope.launch {
            repository.setDarkTheme(!preferences.value.darkTheme)
        }
    }

    fun increaseFontSize() {
        viewModelScope.launch { repository.adjustFontScale(0.08f) }
    }

    fun decreaseFontSize() {
        viewModelScope.launch { repository.adjustFontScale(-0.08f) }
    }

    fun toggleSaved(question: QuestionEntity) {
        viewModelScope.launch {
            val next = !question.isSaved
            repository.toggleSaved(question.id, next)
            _statusBanner.value = if (next) "Saved to Vault" else "Removed from Vault"
        }
    }

    fun addQuizCorrectScore(points: Int = 10) {
        viewModelScope.launch { repository.addQuizScore(points) }
    }

    fun resetCurrentQuiz() {
        viewModelScope.launch { repository.resetCurrentQuizScore() }
    }

    fun saveMockResult(result: MockTestResult) {
        _lastMockResult.value = result
        viewModelScope.launch { repository.recordMockPercent(result.scorePercent) }
    }

    fun clearMockResult() {
        _lastMockResult.value = null
    }

    fun markDailyQuestionDone() {
        viewModelScope.launch { repository.incrementDailyCompleted() }
    }

    fun solveDoubt(questionText: String, imageUri: Uri?, subjectHint: SubjectId?) {
        viewModelScope.launch {
            _doubtState.value = AsyncUiState.Loading
            try {
                val solution = aiRepository.solveDoubt(questionText, imageUri, subjectHint)
                _doubtState.value = AsyncUiState.Success(solution)
            } catch (e: TimeoutCancellationException) {
                Log.w(VM_TAG, "solveDoubt timed out", e)
                _doubtState.value = AsyncUiState.Error("Gemini AI timed out. Please check your internet and try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(VM_TAG, "solveDoubt failed", e)
                _doubtState.value = AsyncUiState.Error(e.localizedMessage ?: "Could not solve doubt.")
            }
        }
    }

    fun clearDoubtState() {
        _doubtState.value = AsyncUiState.Idle
    }

    fun saveDoubtToVault(solution: DoubtSolution) {
        viewModelScope.launch {
            val item = ExtractedQuestion(
                subjectId = solution.subjectId,
                category = QuestionCategory.CUSTOM_EXTRA,
                questionText = solution.question,
                answerText = solution.steps.joinToString("\n") + "\n\nAnswer: " + solution.finalAnswer,
                topicTag = "Scan Doubt"
            )
            val inserted = repository.insertWithDuplicateShield(item, "Scan Doubt")
            _statusBanner.value = if (inserted) {
                "Saved solution into ${solution.subjectId.titleEn} Custom Vault!"
            } else {
                "Duplicate Shield: similar question moved to Quarantine Box."
            }
        }
    }

    fun generateVisualDiagram(questionText: String, answerText: String, subjectId: SubjectId) {
        viewModelScope.launch {
            _visualLabState.value = AsyncUiState.Loading
            try {
                val spec = aiRepository.generateVisualLabSpec(questionText, answerText, subjectId)
                _visualLabState.value = AsyncUiState.Success(spec)
            } catch (e: TimeoutCancellationException) {
                Log.w(VM_TAG, "generateVisualDiagram timed out", e)
                _visualLabState.value = AsyncUiState.Error("3D Visual Lab AI timed out. Please retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(VM_TAG, "generateVisualDiagram failed", e)
                _visualLabState.value = AsyncUiState.Error(e.localizedMessage ?: "Failed to load 3D Visual Lab.")
            }
        }
    }

    // Master Control Room PIN "2707"
    fun unlockControlRoom(pin: String): Boolean {
        return if (pin.trim() == "2707") {
            _controlRoomUnlocked.value = true
            true
        } else {
            false
        }
    }

    fun lockControlRoom() {
        _controlRoomUnlocked.value = false
    }

    fun setFeatureToggle(key: String, enabled: Boolean) {
        viewModelScope.launch {
            repository.setFeatureEnabled(key, enabled)
        }
    }

    fun pushOfficialNotice(message: String, isUrgent: Boolean) {
        if (message.isBlank()) return
        viewModelScope.launch {
            repository.pushOfficialNotice(message, isUrgent)
            _statusBanner.value = "Official Live Notice pushed to all screens!"
        }
    }

    fun addManualQuestion(
        subjectId: SubjectId,
        category: QuestionCategory,
        questionText: String,
        answerText: String,
        options: List<String> = emptyList(),
        correctIndex: Int = 0,
        topicTag: String = "Custom"
    ) {
        if (questionText.isBlank()) return
        viewModelScope.launch {
            val inserted = repository.insertWithDuplicateShield(
                ExtractedQuestion(subjectId, category, questionText, answerText, options, correctIndex, topicTag),
                sourceLabel = "Owner Manual"
            )
            _statusBanner.value = if (inserted) {
                "Added to ${subjectId.titleEn} • ${category.shortTitle}"
            } else {
                "Zero-Duplicate Shield: blocked & sent to Quarantine Box."
            }
        }
    }

    fun updateQuestion(entity: QuestionEntity) {
        viewModelScope.launch {
            repository.updateQuestion(entity)
            _statusBanner.value = "Question updated live."
        }
    }

    fun deleteQuestion(id: Long) {
        viewModelScope.launch {
            repository.deleteQuestion(id)
            _statusBanner.value = "Question removed."
        }
    }

    fun runOwnerCommand(command: String, targetSubject: SubjectId) {
        if (command.isBlank()) return
        viewModelScope.launch {
            _commanderState.value = AsyncUiState.Loading
            try {
                val outcome = aiRepository.executeOwnerCommand(command, targetSubject)
                outcome.newNoticeText?.let { repository.pushOfficialNotice(it, true) }
                if (outcome.toggleKey != null && outcome.toggleNewValue != null) {
                    repository.setFeatureEnabled(outcome.toggleKey, outcome.toggleNewValue)
                }
                if (outcome.generatedQuestions.isNotEmpty()) {
                    val summary = repository.importBatchWithShield(outcome.generatedQuestions, "AI Commander")
                    _statusBanner.value = "Commander: ${summary.insertedCount} inserted, ${summary.quarantinedCount} quarantined."
                }
                _commanderState.value = AsyncUiState.Success(outcome)
            } catch (e: TimeoutCancellationException) {
                Log.w(VM_TAG, "runOwnerCommand timed out", e)
                _commanderState.value = AsyncUiState.Error("AI Commander timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(VM_TAG, "runOwnerCommand failed", e)
                _commanderState.value = AsyncUiState.Error(e.localizedMessage ?: "Command failed.")
            }
        }
    }

    fun importFromPhoto(imageUri: Uri?, notesHint: String, subjectId: SubjectId) {
        viewModelScope.launch {
            _photoImportState.value = AsyncUiState.Loading
            try {
                val extracted = aiRepository.extractQuestionsFromPhoto(imageUri, notesHint, subjectId)
                val summary = repository.importBatchWithShield(extracted, "Photo Importer")
                _photoImportState.value = AsyncUiState.Success(summary)
                _statusBanner.value = "Photo Import: ${summary.insertedCount} added, ${summary.quarantinedCount} blocked as duplicates."
            } catch (e: TimeoutCancellationException) {
                Log.w(VM_TAG, "importFromPhoto timed out", e)
                _photoImportState.value = AsyncUiState.Error("Photo extraction timed out. Try a clearer photo and retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(VM_TAG, "importFromPhoto failed", e)
                _photoImportState.value = AsyncUiState.Error(e.localizedMessage ?: "Photo extraction failed.")
            }
        }
    }

    fun importBulkPaste(rawText: String, subjectId: SubjectId, category: QuestionCategory) {
        if (rawText.isBlank()) return
        viewModelScope.launch {
            val summary = repository.importBulkPaste(rawText, subjectId, category)
            _statusBanner.value = "Bulk Import: ${summary.insertedCount} added, ${summary.quarantinedCount} sent to Quarantine."
        }
    }

    fun approveQuarantine(item: QuarantineEntity) {
        viewModelScope.launch {
            repository.approveQuarantineItem(item)
            _statusBanner.value = "Approved & moved into subject bank."
        }
    }

    fun discardQuarantine(item: QuarantineEntity) {
        viewModelScope.launch {
            repository.discardQuarantineItem(item)
            _statusBanner.value = "Duplicate discarded."
        }
    }

    fun generateVaultBackup() {
        viewModelScope.launch {
            _exportedVaultJson.value = repository.exportVaultJson()
            _statusBanner.value = "Vault JSON backup generated."
        }
    }

    fun restoreVaultBackup(jsonText: String) {
        viewModelScope.launch {
            try {
                val summary = repository.restoreVaultJson(jsonText)
                _statusBanner.value = "Restore complete: ${summary.insertedCount} added, ${summary.quarantinedCount} duplicates blocked."
            } catch (e: Exception) {
                _statusBanner.value = "Restore error: Invalid JSON format."
            }
        }
    }

    fun saveSyncUrl(url: String) {
        viewModelScope.launch {
            repository.setFirebaseSyncUrl(url)
            _syncMessage.value = "Realtime DB Sync URL saved."
        }
    }

    fun pushRealtimeSync(url: String) {
        viewModelScope.launch {
            _syncMessage.value = "Pushing vault to Realtime DB..."
            val result = repository.pushToRealtimeDb(url)
            _syncMessage.value = result.fold(
                onSuccess = { it },
                onFailure = { "Sync Push Failed: ${it.localizedMessage}" }
            )
        }
    }

    fun pullRealtimeSync(url: String) {
        viewModelScope.launch {
            _syncMessage.value = "Pulling vault from Realtime DB..."
            val result = repository.pullFromRealtimeDb(url)
            _syncMessage.value = result.fold(
                onSuccess = { "Pulled ${it.insertedCount} new items (${it.quarantinedCount} duplicates blocked)." },
                onFailure = { "Sync Pull Failed: ${it.localizedMessage}" }
            )
        }
    }
}
