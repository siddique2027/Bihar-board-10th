package com.example.data.ai

import android.net.Uri
import com.example.data.model.DiagramType
import com.example.data.model.DoubtSolution
import com.example.data.model.ExtractedQuestion
import com.example.data.model.OwnerCommandOutcome
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId
import com.example.data.model.VisualDiagramSpec
import kotlinx.coroutines.delay

/**
 * Placeholder offline implementation used when Firebase AI Logic is not enabled.
 * Always flags outputs with `isSampleOffline = true` so the UI displays the
 * required notice explaining that live Gemini AI requires Firebase AI Logic.
 */
class OfflinePlaceholderAiRepository : AiRepository {
    override val isLiveAiEnabled: Boolean = false

    private fun detectDiagram(text: String, subjectId: SubjectId): DiagramType {
        val lower = text.lowercase()
        return when {
            "ph" in lower || "acid" in lower || "base" in lower || "salt" in lower -> DiagramType.PH_SCALE_LAB
            "ohm" in lower || "circuit" in lower || "voltage" in lower || "current" in lower || "resistan" in lower -> DiagramType.OHM_CIRCUIT
            "prism" in lower || "light" in lower || "refract" in lower || "lens" in lower || "mirror" in lower -> DiagramType.LIGHT_PRISM
            "heart" in lower || "blood" in lower || "circulation" in lower || "organ" in lower -> DiagramType.HUMAN_HEART_CIRCUIT
            "atom" in lower || "electron" in lower || "bohr" in lower -> DiagramType.ATOM_BOHR
            "sin" in lower || "cos" in lower || "tan" in lower || "trig" in lower || "angle" in lower || "tower" in lower -> DiagramType.TRIGONOMETRY_TRIANGLE
            "quadratic" in lower || "x²" in lower || "x^2" in lower || "parabola" in lower || "root" in lower -> DiagramType.QUADRATIC_PARABOLA
            "circle" in lower || "chord" in lower || "tangent" in lower -> DiagramType.CIRCLE_CHORD
            "pythagoras" in lower || "triangle" in lower || "theorem" in lower -> DiagramType.PYRAMID_3D
            "history" in lower || "1917" in lower || "1942" in lower || "gandhi" in lower || "movement" in lower || "champaran" in lower -> DiagramType.INDIA_TIMELINE
            subjectId == SubjectId.URDU -> DiagramType.URDU_SCRIPT_TREE
            subjectId == SubjectId.MATHEMATICS -> DiagramType.TRIGONOMETRY_TRIANGLE
            subjectId == SubjectId.SCIENCE -> DiagramType.OHM_CIRCUIT
            subjectId == SubjectId.SOCIAL_SCIENCE -> DiagramType.INDIA_TIMELINE
            else -> DiagramType.ESSAY_STRUCTURE_3D
        }
    }

    private fun detectSubject(text: String, hint: SubjectId?): SubjectId {
        if (hint != null) return hint
        val lower = text.lowercase()
        return when {
            Regex("[\\u0600-\\u06FF]").containsMatchIn(text) -> SubjectId.URDU
            Regex("[\\u0900-\\u097F]").containsMatchIn(text) -> SubjectId.NON_HINDI
            listOf("sin", "cos", "tan", "x²", "equation", "triangle", "circle", "ap").any { it in lower } -> SubjectId.MATHEMATICS
            listOf("ohm", "ph", "acid", "prism", "heart", "cell", "mirror", "volt").any { it in lower } -> SubjectId.SCIENCE
            listOf("gandhi", "champaran", "revolution", "river", "democracy", "rbi", "1917").any { it in lower } -> SubjectId.SOCIAL_SCIENCE
            else -> SubjectId.ENGLISH
        }
    }

    override suspend fun solveDoubt(
        questionText: String,
        imageUri: Uri?,
        subjectHint: SubjectId?
    ): DoubtSolution {
        delay(550)
        val cleanQuestion = questionText.ifBlank {
            if (imageUri != null) "Uploaded question photo (${imageUri.lastPathSegment ?: "image"})"
            else "Sample Bihar Board Question"
        }
        val subject = detectSubject(cleanQuestion, subjectHint)
        val diagram = detectDiagram(cleanQuestion, subject)

        val steps = when (diagram) {
            DiagramType.TRIGONOMETRY_TRIANGLE -> listOf(
                "Step 1 (Sample): Identify the right-angled triangle and mark Perpendicular (p), Base (b), and Hypotenuse (h).",
                "Step 2 (Sample): Apply the relevant ratio (sin θ = p/h, cos θ = b/h, tan θ = p/b) or identity sin²θ + cos²θ = 1.",
                "Step 3 (Sample): Substitute standard Bihar Board values (30°, 45°, 60°) and rationalize the denominator if needed."
            )
            DiagramType.OHM_CIRCUIT -> listOf(
                "Step 1 (Sample): Extract given electrical values: Voltage (V), Current (I), and Resistance (R) in SI units.",
                "Step 2 (Sample): Apply Ohm's Law V = I × R (or Power P = V × I).",
                "Step 3 (Sample): State the final numerical value clearly with the proper unit (Ω, A, or V)."
            )
            DiagramType.PH_SCALE_LAB -> listOf(
                "Step 1 (Sample): Recall pH = 7 is neutral, pH < 7 is acidic (higher H⁺), and pH > 7 is basic (higher OH⁻).",
                "Step 2 (Sample): Match the given substance against the 0–14 NCERT universal indicator chart.",
                "Step 3 (Sample): Mention one practical daily-life impact (e.g., tooth decay below pH 5.5)."
            )
            else -> listOf(
                "Step 1 (Sample): Underline the key concept, definition, or formula demanded in the question.",
                "Step 2 (Sample): Organize your board-ready answer into crisp numbered points or labeled steps.",
                "Step 3 (Sample): Conclude with a one-line summary, formula box, or pencil diagram reference."
            )
        }

        val answer = if (imageUri != null) {
            "[Sample Offline Output] Photo attached successfully. Connect Firebase AI Logic to unlock real vision OCR & live Gemini step-by-step solving for your exact photo."
        } else {
            "[Sample Offline Output] Structured ${subject.titleEn} solution outline prepared for: \"$cleanQuestion\". Enable Firebase AI Logic for live Gemini derivation."
        }

        return DoubtSolution(
            question = cleanQuestion,
            subjectId = subject,
            steps = steps,
            finalAnswer = answer,
            boardTip = "Always underline your final answer and write units clearly for full step marks.",
            suggestedDiagram = diagram,
            isSampleOffline = true
        )
    }

    override suspend fun generateVisualLabSpec(
        questionText: String,
        answerText: String,
        subjectId: SubjectId
    ): VisualDiagramSpec {
        delay(350)
        val type = detectDiagram("$questionText $answerText", subjectId)
        return when (type) {
            DiagramType.TRIGONOMETRY_TRIANGLE -> VisualDiagramSpec(
                title = "3D Trigonometry & Elevation Lab",
                diagramType = type,
                subjectId = subjectId,
                labels = listOf("Vertex A (Top)", "Base B (90°)", "Observer C (θ)", "Height (p)", "Hypotenuse (h)", "Shadow (b)"),
                steps = listOf(
                    "Root: Fix right angle at B (90°) and observer angle θ at C.",
                    "Mid: Measure adjacent base shadow BC and vertical height AB.",
                    "Ratio: Apply tan θ = AB / BC and Pythagoras AC² = AB² + BC².",
                    "End: Verify with sin²θ + cos²θ = 1 for exact board answer."
                ),
                narration = "Right triangle A B C with right angle at B. Tangent theta equals perpendicular divided by base.",
                keyFormulaOrFact = "sin²θ + cos²θ = 1  |  tan θ = p / b",
                isSampleOffline = true
            )
            DiagramType.QUADRATIC_PARABOLA -> VisualDiagramSpec(
                title = "3D Quadratic Parabola Lab",
                diagramType = type,
                subjectId = subjectId,
                labels = listOf("Vertex (min/max)", "Root α", "Root β", "Axis of Symmetry", "Y-Intercept (c)"),
                steps = listOf(
                    "Root: Write standard form ax² + bx + c = 0.",
                    "Mid: Compute Discriminant D = b² - 4ac to check real roots.",
                    "Plot: Mark symmetric parabola crossing X-axis at roots α and β.",
                    "End: Verify α + β = -b/a and αβ = c/a."
                ),
                narration = "A quadratic equation forms a smooth parabola. Where it crosses the horizontal axis gives the roots alpha and beta.",
                keyFormulaOrFact = "x = [-b ± √(b² - 4ac)] / 2a",
                isSampleOffline = true
            )
            DiagramType.PH_SCALE_LAB -> VisualDiagramSpec(
                title = "3D Universal pH Color Lab",
                diagramType = type,
                subjectId = subjectId,
                labels = listOf("pH 0-2 Strong Acid", "pH 3-6 Weak Acid", "pH 7 Neutral (Water)", "pH 8-11 Weak Base", "pH 12-14 Strong Base"),
                steps = listOf(
                    "Root: Pure water sits at pH 7 (Green, balanced H⁺ = OH⁻).",
                    "Left Shift: More H⁺ ions turn the beaker Orange → Red (pH 0–6).",
                    "Right Shift: More OH⁻ ions turn the beaker Cyan → Violet (pH 8–14).",
                    "End: Match tooth decay (5.5), baking soda (8.3), gastric juice (1.2)."
                ),
                narration = "The pH scale runs from zero to fourteen. Seven is neutral green, below seven is acidic red, and above seven is basic blue violet.",
                keyFormulaOrFact = "pH < 7 Acid  |  pH = 7 Neutral  |  pH > 7 Base",
                isSampleOffline = true
            )
            DiagramType.OHM_CIRCUIT -> VisualDiagramSpec(
                title = "3D Ohm's Law Circuit Flow",
                diagramType = type,
                subjectId = subjectId,
                labels = listOf("Battery (V)", "Ammeter (I)", "Resistor (R)", "Voltmeter (∥)", "Electron Flow"),
                steps = listOf(
                    "Root: Battery pushes potential difference V across the closed loop.",
                    "Mid: Current I flows through series Ammeter into Resistor R.",
                    "Parallel: Voltmeter measures voltage drop directly across R.",
                    "End: Verify linear slope V / I = R (constant Ohms)."
                ),
                narration = "In a closed circuit, voltage drives current through resistance. According to Ohm's law, voltage equals current multiplied by resistance.",
                keyFormulaOrFact = "V = I × R  |  P = V × I",
                isSampleOffline = true
            )
            DiagramType.LIGHT_PRISM -> VisualDiagramSpec(
                title = "3D Glass Prism Dispersion",
                diagramType = type,
                subjectId = subjectId,
                labels = listOf("White Ray", "Incident Face", "Red (Least Bend)", "Green (Mid)", "Violet (Most Bend)"),
                steps = listOf(
                    "Root: Narrow beam of white sunlight hits the triangular prism face.",
                    "Mid: Light slows down and bends toward the normal at refraction.",
                    "Split: Shorter violet wavelength bends sharpest; red bends least.",
                    "End: VIBGYOR spectrum projects cleanly onto the screen."
                ),
                narration = "When white light enters a glass prism, it splits into seven colors from red to violet because each wavelength bends at a different angle.",
                keyFormulaOrFact = "Red = Longest λ (Least bend)  |  Violet = Shortest λ",
                isSampleOffline = true
            )
            DiagramType.HUMAN_HEART_CIRCUIT -> VisualDiagramSpec(
                title = "3D Human Heart Double Circulation",
                diagramType = type,
                subjectId = subjectId,
                labels = listOf("Right Atrium", "Right Ventricle", "Lungs (O₂)", "Left Atrium", "Left Ventricle", "Aorta → Body"),
                steps = listOf(
                    "Root: Deoxygenated blood enters Right Atrium via Vena Cava.",
                    "Pulmonary: Right Ventricle pumps blood to lungs for oxygen.",
                    "Return: Oxygen-rich blood enters Left Atrium via Pulmonary Vein.",
                    "End: Thick Left Ventricle pumps blood through Aorta to the body."
                ),
                narration = "Blood passes through the human heart twice per cycle. The right side handles deoxygenated blood, and the left side pumps oxygenated blood to the body.",
                keyFormulaOrFact = "4 Chambers  |  Double Circulation = High Energy",
                isSampleOffline = true
            )
            DiagramType.INDIA_TIMELINE -> VisualDiagramSpec(
                title = "3D History Milestone Axis",
                diagramType = type,
                subjectId = subjectId,
                labels = listOf("1905 Bengal", "1917 Champaran", "1920 Non-Coop.", "1930 Dandi", "1942 Quit India", "1950 Republic"),
                steps = listOf(
                    "Root: 1917 Champaran Satyagraha marks Gandhi's Bihar victory.",
                    "Mid: 1920 Non-Cooperation & 1930 Salt March mobilize millions.",
                    "Peak: 1942 Quit India calls 'Do or Die' across Patna & India.",
                    "End: 1947 Independence & 1950 Constitution enacted."
                ),
                narration = "Key milestones from 1905 through 1950 trace India's freedom journey, with Bihar's Champaran Satyagraha in 1917 as a turning point.",
                keyFormulaOrFact = "1917 Champaran → 1930 Dandi → 1942 Quit India",
                isSampleOffline = true
            )
            DiagramType.PYRAMID_3D -> VisualDiagramSpec(
                title = "3D Pythagoras & Geometry Solid",
                diagramType = type,
                subjectId = subjectId,
                labels = listOf("Apex A", "Base B", "Corner C", "Altitude h", "Diagonal d"),
                steps = listOf(
                    "Root: Define solid right-triangle vertices A, B, and C.",
                    "Mid: Drop perpendicular altitude BD onto hypotenuse AC.",
                    "Similarity: ΔADB ~ ΔABC and ΔBDC ~ ΔABC yield squared ratios.",
                    "End: Sum gives AB² + BC² = AC²."
                ),
                narration = "By dropping a perpendicular altitude from the right angle, similar triangles prove that base squared plus perpendicular squared equals hypotenuse squared.",
                keyFormulaOrFact = "h² = p² + b²",
                isSampleOffline = true
            )
            DiagramType.URDU_SCRIPT_TREE -> VisualDiagramSpec(
                title = "3D Urdu Adab & Qawaid Structure",
                diagramType = type,
                subjectId = subjectId,
                labels = listOf("نظم (Nazm)", "حمد (Hamd)", "نعت (Naat)", "غزل (Ghazal)", "نثر (Nasr)", "افسانہ (Afsana)"),
                steps = listOf(
                    "Root: Urdu literature branches into Nazm (poetry) and Nasr (prose).",
                    "Branch 1: Hamd praises Allah; Naat praises the Prophet ﷺ.",
                    "Branch 2: Ghazal expresses timeless thought (Ghalib, Iqbal).",
                    "End: Nasr includes Afsana, Mazmoon & Khat formats."
                ),
                narration = "Urdu literature is organized into two main trunks: poetry and prose, connecting Hamd, Naat, Ghazal, Afsana, and formal essays.",
                keyFormulaOrFact = "نظم + نثر = اردو ادب کی بنیاد",
                isSampleOffline = true
            )
            else -> VisualDiagramSpec(
                title = "3D Answer & Essay Blueprint",
                diagramType = DiagramType.ESSAY_STRUCTURE_3D,
                subjectId = subjectId,
                labels = listOf("1. Hook Intro", "2. Core Point", "3. Evidence", "4. Diagram/Quote", "5. Conclusion"),
                steps = listOf(
                    "Root: Open with a strong definition or theme line.",
                    "Core: Develop 2–3 crisp numbered board arguments.",
                    "Boost: Add one quote, date, or labeled pencil box.",
                    "End: Close cleanly with a 1-sentence conclusion."
                ),
                narration = "Rotate this blueprint cube to inspect each pillar of a full-mark Bihar Board answer: introduction, key points, evidence, and conclusion.",
                keyFormulaOrFact = "Intro → Points → Proof/Example → Conclusion",
                isSampleOffline = true
            )
        }
    }

    override suspend fun executeOwnerCommand(
        commandText: String,
        targetSubject: SubjectId
    ): OwnerCommandOutcome {
        delay(450)
        val trimmed = commandText.trim()
        val lower = trimmed.lowercase()

        // Support real local command triggers for instant live control preview!
        if (lower.startsWith("notice:") || "update notice" in lower) {
            val newNotice = trimmed.substringAfter(":").trim()
                .ifBlank { "Official Update: Bihar Board 2027 Model Set revised!" }
            return OwnerCommandOutcome(
                summary = "[Offline Commander] Live Notice Banner updated.",
                newNoticeText = newNotice,
                isSampleOffline = true
            )
        }

        if ("hide quiz" in lower || "turn off quiz" in lower) {
            return OwnerCommandOutcome(
                summary = "[Offline Commander] Switched Col 2 (Quiz) OFF.",
                toggleKey = "col_2",
                toggleNewValue = false,
                isSampleOffline = true
            )
        }

        if ("show quiz" in lower || "turn on quiz" in lower) {
            return OwnerCommandOutcome(
                summary = "[Offline Commander] Switched Col 2 (Quiz) ON.",
                toggleKey = "col_2",
                toggleNewValue = true,
                isSampleOffline = true
            )
        }

        val marksCategory = when {
            "10" in lower -> QuestionCategory.LONG_10M
            "5" in lower -> QuestionCategory.SUBJECTIVE_5M
            "2" in lower -> QuestionCategory.SUBJECTIVE_2M
            else -> QuestionCategory.OBJECTIVE_1M
        }

        val sampleQuestion = ExtractedQuestion(
            subjectId = targetSubject,
            category = marksCategory,
            questionText = "[Sample 2027 VVI] ${trimmed.ifBlank { "Important ${targetSubject.titleEn} Question" }}",
            answerText = "[Sample Offline Output] Board-ready structured answer placeholder. Enable Firebase AI Logic for real Gemini generation from 12-year PYQ trends.",
            options = if (marksCategory == QuestionCategory.OBJECTIVE_1M) {
                listOf("Option A (Correct Sample)", "Option B", "Option C", "Option D")
            } else emptyList(),
            correctOptionIndex = 0,
            topicTag = "AI Commander (Sample)"
        )

        return OwnerCommandOutcome(
            summary = "[Sample Offline Response] Generated 1 ${marksCategory.shortTitle} card for ${targetSubject.titleEn}. Connect Firebase AI Logic for live Gemini synthesis.",
            generatedQuestions = listOf(sampleQuestion),
            isSampleOffline = true
        )
    }

    override suspend fun extractQuestionsFromPhoto(
        imageUri: Uri?,
        notesHint: String,
        subjectId: SubjectId
    ): List<ExtractedQuestion> {
        delay(600)
        val label = notesHint.ifBlank { imageUri?.lastPathSegment ?: "Book Page Photo" }
        return listOf(
            ExtractedQuestion(
                subjectId = subjectId,
                category = QuestionCategory.OBJECTIVE_1M,
                questionText = "[Sample Photo OCR] Key 1-mark question extracted from: $label",
                answerText = "Correct Sample Answer (connect Firebase AI Logic for real photo OCR).",
                options = listOf("Sample A", "Sample B", "Sample C", "Sample D"),
                correctOptionIndex = 0,
                topicTag = "Photo Import (Sample)"
            ),
            ExtractedQuestion(
                subjectId = subjectId,
                category = QuestionCategory.SUBJECTIVE_2M,
                questionText = "[Sample Photo OCR] Short 2-mark board question from: $label",
                answerText = "Sample 2-mark structured definition extracted from the uploaded image.",
                topicTag = "Photo Import (Sample)"
            )
        )
    }
}
