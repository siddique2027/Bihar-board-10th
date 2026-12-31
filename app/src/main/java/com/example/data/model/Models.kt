package com.example.data.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.SubjectEnglishColor
import com.example.ui.theme.SubjectMathsColor
import com.example.ui.theme.SubjectNonHindiColor
import com.example.ui.theme.SubjectScienceColor
import com.example.ui.theme.SubjectSocialColor
import com.example.ui.theme.SubjectUrduColor

enum class SubjectId(
    val titleEn: String,
    val nativeScript: String,
    val subtitle: String,
    val accentColor: Color,
    val isRtl: Boolean = false,
    val isDevanagari: Boolean = false,
    val ttsLangTag: String = "en-IN"
) {
    URDU(
        titleEn = "Urdu",
        nativeScript = "اردو",
        subtitle = "Darakhshan, Roshni, Qawaid & Mazmoon",
        accentColor = SubjectUrduColor,
        isRtl = true,
        ttsLangTag = "ur-IN"
    ),
    NON_HINDI(
        titleEn = "Non-Hindi",
        nativeScript = "नॉन-हिंदी",
        subtitle = "किसलय भाग-3, व्याकरण, पत्र एवं निबंध",
        accentColor = SubjectNonHindiColor,
        isDevanagari = true,
        ttsLangTag = "hi-IN"
    ),
    MATHEMATICS(
        titleEn = "Mathematics",
        nativeScript = "गणित",
        subtitle = "Trigonometry, Algebra, Geometry & 10M Proofs",
        accentColor = SubjectMathsColor,
        ttsLangTag = "en-IN"
    ),
    SCIENCE(
        titleEn = "Science",
        nativeScript = "विज्ञान",
        subtitle = "Physics, Chemistry pH Lab & Biology Diagrams",
        accentColor = SubjectScienceColor,
        ttsLangTag = "en-IN"
    ),
    SOCIAL_SCIENCE(
        titleEn = "Social Science",
        nativeScript = "सामाजिक विज्ञान",
        subtitle = "History Dates, Geography, Civics & Economics",
        accentColor = SubjectSocialColor,
        ttsLangTag = "en-IN"
    ),
    ENGLISH(
        titleEn = "English",
        nativeScript = "अंग्रेज़ी",
        subtitle = "Panorama II, Grammar, Letters & Essays",
        accentColor = SubjectEnglishColor,
        ttsLangTag = "en-IN"
    );

    companion object {
        fun fromName(name: String): SubjectId =
            entries.firstOrNull { it.name.equals(name, ignoreCase = true) } ?: MATHEMATICS
    }
}

enum class QuestionCategory(
    val shortTitle: String,
    val fullTitle: String,
    val columnNumber: Int
) {
    OBJECTIVE_1M("Objective", "1-Mark VVI Objectives", 1),
    SUBJECTIVE_2M("2 Marks", "2-Mark Short Answers", 3),
    SUBJECTIVE_5M("5 Marks", "5-Mark Board Answers", 3),
    LONG_10M("10 Marks VVI", "10-Mark Proofs & Long Answers", 4),
    GRAMMAR_SUTR("Grammar / Sutr", "Grammar, Sutr & pH Chart", 6),
    FORMAT_LEKH("Formats & Lekh", "Formats & 5-Type Lekh", 7),
    CUSTOM_EXTRA("Custom Extra", "Saved & Custom Extra Slot", 8);

    companion object {
        fun fromName(name: String): QuestionCategory =
            entries.firstOrNull { it.name.equals(name, ignoreCase = true) } ?: OBJECTIVE_1M
    }
}

enum class SubjectColumn(val number: Int, val label: String) {
    OBJECTIVE(1, "Objective (1 Mark VVI)"),
    QUIZ(2, "Quiz & LED Scoreboard"),
    SUBJECTIVE(3, "Subjective (2M & 5M)"),
    LONG_10M(4, "10 Marks VVI Questions"),
    VISUAL_LAB(5, "AI 3D Visual Lab"),
    GRAMMAR_SUTR(6, "Grammar, Sutr & pH"),
    FORMATS_LEKH(7, "Formats & 5-Type Lekh"),
    SAVED_EXTRA(8, "Saved & Custom Extra")
}

enum class DiagramType {
    TRIGONOMETRY_TRIANGLE,
    QUADRATIC_PARABOLA,
    CIRCLE_CHORD,
    PYRAMID_3D,
    OHM_CIRCUIT,
    PH_SCALE_LAB,
    HUMAN_HEART_CIRCUIT,
    LIGHT_PRISM,
    ATOM_BOHR,
    INDIA_TIMELINE,
    URDU_SCRIPT_TREE,
    ESSAY_STRUCTURE_3D
}

data class VisualDiagramSpec(
    val title: String,
    val diagramType: DiagramType,
    val subjectId: SubjectId,
    val labels: List<String>,
    val steps: List<String>,
    val narration: String,
    val keyFormulaOrFact: String,
    val isSampleOffline: Boolean = true
)

data class DoubtSolution(
    val question: String,
    val subjectId: SubjectId,
    val steps: List<String>,
    val finalAnswer: String,
    val boardTip: String,
    val suggestedDiagram: DiagramType,
    val isSampleOffline: Boolean = true
)

data class ExtractedQuestion(
    val subjectId: SubjectId,
    val category: QuestionCategory,
    val questionText: String,
    val answerText: String,
    val options: List<String> = emptyList(),
    val correctOptionIndex: Int = 0,
    val topicTag: String = "Imported"
)

data class OwnerCommandOutcome(
    val summary: String,
    val generatedQuestions: List<ExtractedQuestion> = emptyList(),
    val toggleKey: String? = null,
    val toggleNewValue: Boolean? = null,
    val newNoticeText: String? = null,
    val isSampleOffline: Boolean = true
)

data class MockTestResult(
    val modeLabel: String,
    val totalQuestions: Int,
    val correctCount: Int,
    val skippedCount: Int,
    val timeTakenSeconds: Int,
    val scorePercent: Int,
    val grade: String,
    val completedAt: Long = System.currentTimeMillis()
)

data class PhScaleItem(
    val ph: Int,
    val substance: String,
    val nature: String,
    val colorHex: Long
)

sealed class AppScreen {
    data object Home : AppScreen()
    data class SubjectHub(
        val subjectId: SubjectId,
        val initialColumn: SubjectColumn = SubjectColumn.OBJECTIVE,
        val focusQuestionId: Long? = null
    ) : AppScreen()
    data object ScanDoubt : AppScreen()
    data object MockTestHub : AppScreen()
    data object PyqPapers : AppScreen()
    data object ModelSet2027 : AppScreen()
    data object DailyFive : AppScreen()
    data object SavedVault : AppScreen()
    data object TopperTips : AppScreen()
    data class VisualLabStandalone(
        val subjectId: SubjectId = SubjectId.MATHEMATICS,
        val questionId: Long? = null
    ) : AppScreen()
    data object ControlRoom : AppScreen()
}
