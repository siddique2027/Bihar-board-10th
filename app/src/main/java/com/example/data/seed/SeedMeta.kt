package com.example.data.seed

import com.example.data.local.FeatureToggleEntity
import com.example.data.local.QuestionEntity
import com.example.data.model.PhScaleItem
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId

object FingerprintUtil {
    fun normalize(text: String): String =
        text.lowercase()
            .replace(Regex("[^\\p{L}\\p{N}\\s]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()

    fun wordSimilarity(a: String, b: String): Double {
        val na = normalize(a)
        val nb = normalize(b)
        if (na == nb && na.isNotEmpty()) return 1.0
        val setA = na.split(" ").filter { it.length > 1 }.toSet()
        val setB = nb.split(" ").filter { it.length > 1 }.toSet()
        if (setA.isEmpty() || setB.isEmpty()) return 0.0
        val intersection = setA.intersect(setB).size.toDouble()
        val union = setA.union(setB).size.toDouble()
        return intersection / union
    }
}

internal fun q(
    subject: SubjectId,
    category: QuestionCategory,
    question: String,
    answer: String,
    options: List<String> = emptyList(),
    correctIndex: Int = 0,
    topic: String = "VVI 2027",
    year: String = "",
    dailyFive: Boolean = false,
    model2027: Boolean = false,
    diagram: String = ""
): QuestionEntity = QuestionEntity(
    subjectId = subject.name,
    category = category.name,
    questionText = question,
    answerText = answer,
    optionA = options.getOrNull(0).orEmpty(),
    optionB = options.getOrNull(1).orEmpty(),
    optionC = options.getOrNull(2).orEmpty(),
    optionD = options.getOrNull(3).orEmpty(),
    correctOptionIndex = correctIndex,
    topicTag = topic,
    yearTag = year,
    isVvi = true,
    isDailyFive = dailyFive,
    isModelSet2027 = model2027,
    diagramType = diagram,
    normalizedFingerprint = FingerprintUtil.normalize(question)
)

object SeedMeta {
    val phChart: List<PhScaleItem> = listOf(
        PhScaleItem(0, "Concentrated HCl", "Strong Acid", 0xFFDC2626),
        PhScaleItem(1, "Gastric Juice (Stomach)", "Strong Acid", 0xFFEA580C),
        PhScaleItem(2, "Lemon Juice (Citric)", "Strong Acid", 0xFFF97316),
        PhScaleItem(3, "Vinegar (Acetic Acid)", "Moderate Acid", 0xFFFB923C),
        PhScaleItem(4, "Tomato Juice / Acid Rain", "Weak Acid", 0xFFFACC15),
        PhScaleItem(5, "Black Coffee / Rain", "Weak Acid", 0xFFEAB308),
        PhScaleItem(6, "Fresh Milk / Urine", "Very Weak Acid", 0xFFA3E635),
        PhScaleItem(7, "Pure Water / NaCl", "Neutral", 0xFF22C55E),
        PhScaleItem(8, "Sea Water / Baking Soda", "Weak Base", 0xFF14B8A6),
        PhScaleItem(9, "Toothpaste", "Weak Base", 0xFF06B6D4),
        PhScaleItem(10, "Milk of Magnesia", "Moderate Base", 0xFF0EA5E9),
        PhScaleItem(11, "Ammonia Solution", "Base", 0xFF3B82F6),
        PhScaleItem(12, "Soapy Water", "Strong Base", 0xFF6366F1),
        PhScaleItem(13, "Bleaching Solution", "Strong Base", 0xFF7C3AED),
        PhScaleItem(14, "NaOH (Caustic Soda)", "Strongest Base", 0xFF581C87)
    )

    val topperTips: List<Pair<String, String>> = listOf(
        "Rule 1: Write 100% Neat 1-Line Gaps" to "Leave 2 lines after every 2-Mark and 5-Mark answer. Draw a clean gold or black underline below every proof heading so examiners award full step marks instantly.",
        "Rule 2: Attempt 50 Objective First" to "Out of 100 MCQ questions (in Maths/Hindi/Urdu/English) and 80 MCQ (in Science/SST), scan carefully and pick your 50 strongest answers in the first 35 minutes.",
        "Rule 3: Draw Labeled Diagrams" to "Even in 2-Mark and 5-Mark Science answers (Heart, Nephron, Prism, Ohm's Circuit), a small labeled pencil diagram boosts marks by 1–2 points effortlessly.",
        "Rule 4: Master 10M Proofs & Heights" to "Practice Trigonometry identities, Thales Theorem, and Height & Distance problems daily. Write 'Given', 'To Prove', 'Construction', and 'Proof' clearly.",
        "Rule 5: Score 95+ in Languages" to "Memorize official Khat/Darkhwast/Patra box formats and exact Zid-Azdad, Wahid-Jama, Sandhi, Samas, and Tense rules. Language subjects are the easiest percentage boosters.",
        "Rule 6: 3-Pass Time Management" to "First 15 min: Read paper calmly. Next 40 min: OMR Objectives. Next 95 min: 2M, 5M & 10M structured answers. Last 15 min: Double-check units, roll code & missed parts."
    )

    fun defaultFeatureToggles(): List<FeatureToggleEntity> = listOf(
        // Subjects
        FeatureToggleEntity("subj_URDU", "Subject: Urdu (اردو)", "Subjects", true),
        FeatureToggleEntity("subj_NON_HINDI", "Subject: Non-Hindi (नॉन-हिंदी)", "Subjects", true),
        FeatureToggleEntity("subj_MATHEMATICS", "Subject: Mathematics (गणित)", "Subjects", true),
        FeatureToggleEntity("subj_SCIENCE", "Subject: Science (विज्ञान)", "Subjects", true),
        FeatureToggleEntity("subj_SOCIAL_SCIENCE", "Subject: Social Science", "Subjects", true),
        FeatureToggleEntity("subj_ENGLISH", "Subject: English (अंग्रेज़ी)", "Subjects", true),
        // Home & VIP Features
        FeatureToggleEntity("feat_notice_banner", "Live Notice Banner", "Home Features", true),
        FeatureToggleEntity("feat_scan_doubt", "Scan Doubt (AI Photo Solver)", "Home Features", true),
        FeatureToggleEntity("feat_mock_test", "VIP: Pro Mock Test", "VIP Student Hub", true),
        FeatureToggleEntity("feat_pyq", "VIP: 2022–2026 PYQ Papers", "VIP Student Hub", true),
        FeatureToggleEntity("feat_model_2027", "VIP: Model Set 2027", "VIP Student Hub", true),
        FeatureToggleEntity("feat_daily_five", "VIP: Daily 5 VVI", "VIP Student Hub", true),
        FeatureToggleEntity("feat_saved_vault", "VIP: Saved Vault", "VIP Student Hub", true),
        FeatureToggleEntity("feat_topper_tips", "VIP: Topper Tips", "VIP Student Hub", true),
        // Subject Columns
        FeatureToggleEntity("col_1", "Col 1: Objective (1-Mark)", "Subject Columns", true),
        FeatureToggleEntity("col_2", "Col 2: Quiz & LED Scoreboard", "Subject Columns", true),
        FeatureToggleEntity("col_3", "Col 3: Subjective (2M & 5M)", "Subject Columns", true),
        FeatureToggleEntity("col_4", "Col 4: 10 Marks VVI", "Subject Columns", true),
        FeatureToggleEntity("col_5", "Col 5: 3D Visual Lab", "Subject Columns", true),
        FeatureToggleEntity("col_6", "Col 6: Grammar, Sutr & pH", "Subject Columns", true),
        FeatureToggleEntity("col_7", "Col 7: Formats & 5-Type Lekh", "Subject Columns", true),
        FeatureToggleEntity("col_8", "Col 8: Saved & Custom Extra", "Subject Columns", true),
        // Tools
        FeatureToggleEntity("feat_tts_voice", "Text-to-Speech Narration", "Accessibility", true),
        FeatureToggleEntity("feat_confetti", "Quiz Confetti Celebration", "Accessibility", true)
    )

    fun allSeedQuestions(): List<QuestionEntity> =
        SeedSubjectsPart1.urdu +
            SeedSubjectsPart1.nonHindi +
            SeedSubjectsPart1.mathematics +
            SeedSubjectsPart2.science +
            SeedSubjectsPart2.socialScience +
            SeedSubjectsPart2.english

    fun allPyqExpansionQuestions(): List<QuestionEntity> =
        SeedPyqPart1.urdu +
            SeedPyqPart1.nonHindi +
            SeedPyqPart1.mathematics +
            SeedPyqPart2.science +
            SeedPyqPart2.socialScience +
            SeedPyqPart2.english +
            SeedFullBankExtra.allExtra()
}
