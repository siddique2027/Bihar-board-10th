package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.ai.configureAppCheck
import com.example.data.model.AppScreen
import com.example.data.model.QuestionCategory
import com.example.ui.components.RoyalTopUtilityBar
import com.example.ui.components.TtsController
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MasterControlRoomScreen
import com.example.ui.screens.MockTestHubScreen
import com.example.ui.screens.ModelSet2027Screen
import com.example.ui.screens.PyqFullPapersScreen
import com.example.ui.screens.ScanDoubtScreen
import com.example.ui.screens.SimpleCollectionScreen
import com.example.ui.screens.SubjectHubScreen
import com.example.ui.screens.TopperTipsScreen
import com.example.ui.screens.VisualLabContent
import com.example.ui.theme.BiharBoardTheme
import com.example.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureAppCheck(this, intent)
        enableEdgeToEdge()
        setContent {
            BiharBoardApp()
        }
    }
}

@Composable
fun BiharBoardApp(viewModel: MainViewModel = viewModel()) {
    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val currentScreen by viewModel.currentScreen.collectAsStateWithLifecycle()
    val allQuestions by viewModel.allQuestions.collectAsStateWithLifecycle()
    val savedQuestions by viewModel.savedQuestions.collectAsStateWithLifecycle()
    val dailyFive by viewModel.dailyFive.collectAsStateWithLifecycle()
    val modelSet2027 by viewModel.modelSet2027.collectAsStateWithLifecycle()
    val pyqQuestions by viewModel.pyqQuestions.collectAsStateWithLifecycle()
    val quarantineItems by viewModel.quarantineItems.collectAsStateWithLifecycle()
    val featureToggles by viewModel.featureToggles.collectAsStateWithLifecycle()
    val toggleMap by viewModel.toggleMap.collectAsStateWithLifecycle()
    val liveNotice by viewModel.liveNotice.collectAsStateWithLifecycle()
    val doubtState by viewModel.doubtState.collectAsStateWithLifecycle()
    val visualLabState by viewModel.visualLabState.collectAsStateWithLifecycle()
    val commanderState by viewModel.commanderState.collectAsStateWithLifecycle()
    val photoImportState by viewModel.photoImportState.collectAsStateWithLifecycle()
    val statusBanner by viewModel.statusBanner.collectAsStateWithLifecycle()
    val lastMockResult by viewModel.lastMockResult.collectAsStateWithLifecycle()
    val controlRoomUnlocked by viewModel.controlRoomUnlocked.collectAsStateWithLifecycle()
    val exportedVaultJson by viewModel.exportedVaultJson.collectAsStateWithLifecycle()
    val syncMessage by viewModel.syncMessage.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val tts = remember { TtsController(context) }
    DisposableEffect(Unit) {
        onDispose { tts.release() }
    }

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(statusBanner) {
        statusBanner?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearStatusBanner()
        }
    }

    // BackHandler for every secondary screen
    BackHandler(enabled = currentScreen != AppScreen.Home) {
        viewModel.navigateBack()
    }

    val topTitle = when (val s = currentScreen) {
        AppScreen.Home -> null
        is AppScreen.SubjectHub -> "${s.subjectId.titleEn} (${s.subjectId.nativeScript})"
        AppScreen.ScanDoubt -> "Scan Doubt • AI Solver"
        AppScreen.MockTestHub -> "Pro Mock Test"
        AppScreen.PyqPapers -> "2022–2026 PYQ Papers"
        AppScreen.ModelSet2027 -> "Model Set 2027"
        AppScreen.DailyFive -> "Daily 5 VVI"
        AppScreen.SavedVault -> "Saved Vault"
        AppScreen.TopperTips -> "Topper Tips"
        is AppScreen.VisualLabStandalone -> "3D Visual Lab"
        AppScreen.ControlRoom -> "Master Control Room"
    }

    BiharBoardTheme(
        darkTheme = prefs.darkTheme,
        fontScale = prefs.fontScale
    ) {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                RoyalTopUtilityBar(
                    darkTheme = prefs.darkTheme,
                    onToggleDark = viewModel::toggleDarkTheme,
                    onFontDecrease = viewModel::decreaseFontSize,
                    onFontIncrease = viewModel::increaseFontSize,
                    showBack = currentScreen != AppScreen.Home,
                    onBack = { viewModel.navigateBack() },
                    title = topTitle
                )

                // Adaptive centered container for tablets/foldables
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .widthIn(max = 760.dp)
                    ) {
                        when (val screen = currentScreen) {
                            AppScreen.Home -> HomeScreen(
                                notice = liveNotice,
                                allQuestions = allQuestions,
                                savedCount = savedQuestions.size,
                                bestMockPercent = prefs.bestMockPercent,
                                toggleMap = toggleMap,
                                onFiveTapLogo = { viewModel.navigateTo(AppScreen.ControlRoom) },
                                onOpenSubject = { viewModel.openSubject(it) },
                                onNavigate = { viewModel.navigateTo(it) }
                            )

                            is AppScreen.SubjectHub -> SubjectHubScreen(
                                subject = screen.subjectId,
                                initialColumn = null,
                                allQuestions = allQuestions,
                                currentQuizScore = prefs.currentQuizScore,
                                allTimeQuizScore = prefs.allTimeScore,
                                toggleMap = toggleMap,
                                visualLabState = visualLabState,
                                onToggleSave = viewModel::toggleSaved,
                                onAddQuizScore = viewModel::addQuizCorrectScore,
                                onResetCurrentQuiz = viewModel::resetCurrentQuiz,
                                onJumpToVisualLab = { sub, q, a -> viewModel.jumpToVisualLab(sub, q, a) },
                                onGenerateVisualSpec = { q, a, sub -> viewModel.generateVisualDiagram(q, a, sub) },
                                onAddCustomExtra = { sub, title, note ->
                                    viewModel.addManualQuestion(
                                        subjectId = sub,
                                        category = QuestionCategory.CUSTOM_EXTRA,
                                        questionText = title,
                                        answerText = note,
                                        topicTag = "Custom Slot"
                                    )
                                },
                                onSpeak = { text, lang -> tts.speak(text, lang) }
                            )

                            AppScreen.ScanDoubt -> ScanDoubtScreen(
                                doubtState = doubtState,
                                onSolveDoubt = viewModel::solveDoubt,
                                onSaveSolution = viewModel::saveDoubtToVault,
                                onOpenVisualLab = { sub, q, a -> viewModel.jumpToVisualLab(sub, q, a) },
                                onSpeak = { text, lang -> tts.speak(text, lang) }
                            )

                            AppScreen.MockTestHub -> MockTestHubScreen(
                                allQuestions = allQuestions,
                                lastResult = lastMockResult,
                                onSaveResult = viewModel::saveMockResult,
                                onClearResult = viewModel::clearMockResult,
                                onAddScore = viewModel::addQuizCorrectScore
                            )

                            AppScreen.PyqPapers -> PyqFullPapersScreen(
                                allQuestions = allQuestions,
                                onToggleSave = viewModel::toggleSaved
                            )

                            AppScreen.ModelSet2027 -> ModelSet2027Screen(
                                allQuestions = allQuestions,
                                onToggleSave = viewModel::toggleSaved
                            )

                            AppScreen.DailyFive -> SimpleCollectionScreen(
                                title = "Daily 5 VVI",
                                subtitle = "Focused high-yield daily practice • Completed sessions: ${prefs.dailyCompletedCount}",
                                items = dailyFive,
                                onToggleSave = viewModel::toggleSaved,
                                showCompleteButton = true,
                                onMarkComplete = {
                                    viewModel.markDailyQuestionDone()
                                    viewModel.showStatus("Daily 5 VVI session marked complete!")
                                }
                            )

                            AppScreen.SavedVault -> SimpleCollectionScreen(
                                title = "Saved Vault",
                                subtitle = "${savedQuestions.size} bookmarked questions stored offline.",
                                items = savedQuestions,
                                onToggleSave = viewModel::toggleSaved
                            )

                            AppScreen.TopperTips -> TopperTipsScreen()

                            is AppScreen.VisualLabStandalone -> {
                                var labSub by remember(screen.subjectId) { mutableStateOf(screen.subjectId) }
                                VisualLabContent(
                                    selectedSubject = labSub,
                                    allQuestions = allQuestions,
                                    visualLabState = visualLabState,
                                    onSelectSubject = { labSub = it },
                                    onGenerateSpec = { q, a, sub -> viewModel.generateVisualDiagram(q, a, sub) },
                                    onSpeak = { text, lang -> tts.speak(text, lang) }
                                )
                            }

                            AppScreen.ControlRoom -> MasterControlRoomScreen(
                                isUnlocked = controlRoomUnlocked,
                                toggles = featureToggles,
                                allQuestions = allQuestions,
                                quarantineItems = quarantineItems,
                                notice = liveNotice,
                                commanderState = commanderState,
                                photoImportState = photoImportState,
                                exportedJson = exportedVaultJson,
                                syncUrl = prefs.firebaseSyncUrl,
                                syncMessage = syncMessage,
                                onUnlock = viewModel::unlockControlRoom,
                                onLock = viewModel::lockControlRoom,
                                onToggleFeature = viewModel::setFeatureToggle,
                                onPushNotice = viewModel::pushOfficialNotice,
                                onAddQuestion = { sub, cat, q, a ->
                                    viewModel.addManualQuestion(sub, cat, q, a)
                                },
                                onUpdateQuestion = viewModel::updateQuestion,
                                onDeleteQuestion = viewModel::deleteQuestion,
                                onRunCommand = viewModel::runOwnerCommand,
                                onImportPhoto = viewModel::importFromPhoto,
                                onImportBulkPaste = viewModel::importBulkPaste,
                                onApproveQuarantine = viewModel::approveQuarantine,
                                onDiscardQuarantine = viewModel::discardQuarantine,
                                onGenerateBackup = viewModel::generateVaultBackup,
                                onRestoreBackup = viewModel::restoreVaultBackup,
                                onSaveSyncUrl = viewModel::saveSyncUrl,
                                onPushSync = viewModel::pushRealtimeSync,
                                onPullSync = viewModel::pullRealtimeSync
                            )
                        }
                    }
                }
            }
        }
    }
}
