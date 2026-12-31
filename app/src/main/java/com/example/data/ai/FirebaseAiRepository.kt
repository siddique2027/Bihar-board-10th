package com.example.data.ai

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Log
import com.example.data.model.DiagramType
import com.example.data.model.DoubtSolution
import com.example.data.model.ExtractedQuestion
import com.example.data.model.OwnerCommandOutcome
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId
import com.example.data.model.VisualDiagramSpec
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "FirebaseAiRepository"
private const val PRIMARY_MODEL = "gemini-4-hydrogen"
private const val FALLBACK_MODEL = "gemini-3.5-flash-lite"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_PHRASES = listOf(
    "unavailable", "overloaded", "high demand", "resource exhausted",
    "resource_exhausted", "quota", "rate limit", "too many requests", "deadline exceeded"
)

class FirebaseAiRepository(private val context: Context) : AiRepository {
    override val isLiveAiEnabled: Boolean = true

    private val diagramTypeNames = DiagramType.entries.map { it.name }
    private val subjectNames = SubjectId.entries.map { it.name }
    private val categoryNames = QuestionCategory.entries.map { it.name }

    // Structured JSON Schemas using Schema.obj(...)
    private val doubtSchema = Schema.obj(
        properties = mapOf(
            "subjectId" to Schema.enumeration(values = subjectNames, description = "Best matching subject"),
            "questionSummary" to Schema.string(description = "Concise restatement of the question"),
            "steps" to Schema.array(items = Schema.string(), description = "Clear step-by-step Bihar Board solution"),
            "finalAnswer" to Schema.string(description = "Final exact answer"),
            "boardTip" to Schema.string(description = "One crisp Class 10th exam scoring tip"),
            "suggestedDiagram" to Schema.enumeration(values = diagramTypeNames, description = "Closest 3D diagram type")
        )
    )

    private val visualLabSchema = Schema.obj(
        properties = mapOf(
            "title" to Schema.string(description = "Short 3D visual lab title"),
            "diagramType" to Schema.enumeration(values = diagramTypeNames, description = "Best 3D canvas diagram"),
            "labels" to Schema.array(items = Schema.string(), description = "4 to 6 key labeled parts"),
            "steps" to Schema.array(items = Schema.string(), description = "4 root-to-end working animation steps"),
            "narration" to Schema.string(description = "Concise spoken TTS explanation"),
            "keyFormulaOrFact" to Schema.string(description = "Single key formula, pH rule, date, or core fact")
        )
    )

    private val extractedListItemSchema = Schema.obj(
        properties = mapOf(
            "category" to Schema.enumeration(values = categoryNames, description = "Question category"),
            "questionText" to Schema.string(description = "Exact Bihar Board question"),
            "answerText" to Schema.string(description = "Board-ready answer"),
            "options" to Schema.array(items = Schema.string(), description = "4 MCQ options if OBJECTIVE_1M else empty"),
            "correctOptionIndex" to Schema.integer(description = "0 to 3 for OBJECTIVE_1M else 0"),
            "topicTag" to Schema.string(description = "Chapter or topic tag")
        ),
        optionalProperties = listOf("options", "correctOptionIndex", "topicTag")
    )

    private val ownerCommandSchema = Schema.obj(
        properties = mapOf(
            "summary" to Schema.string(description = "Short confirmation of action performed"),
            "generatedQuestions" to Schema.array(items = extractedListItemSchema, description = "Generated 2027 VVI cards"),
            "newNoticeText" to Schema.string(description = "New notice banner text if owner asked to update notice", nullable = true),
            "toggleKey" to Schema.string(description = "Toggle key if owner asked to enable/disable feature", nullable = true),
            "toggleNewValue" to Schema.boolean(description = "true or false if toggleKey is set", nullable = true)
        ),
        optionalProperties = listOf("newNoticeText", "toggleKey", "toggleNewValue")
    )

    private val photoImportSchema = Schema.obj(
        properties = mapOf(
            "questions" to Schema.array(items = extractedListItemSchema, description = "Extracted questions from photo")
        )
    )

    private fun buildModel(modelName: String, level: ThinkingLevel, schema: Schema, maxTokens: Int = 4096): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = schema
                maxOutputTokens = maxTokens
                thinkingConfig = thinkingConfig { thinkingLevel = level }
            }
        )

    // Lazy models initialized on first call (never eagerly in constructor)
    private val primaryDoubtModel by lazy { buildModel(PRIMARY_MODEL, ThinkingLevel.LOW, doubtSchema, 4096) }
    private val fallbackDoubtModel by lazy { buildModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, doubtSchema, 4096) }

    private val primaryLabModel by lazy { buildModel(PRIMARY_MODEL, ThinkingLevel.LOW, visualLabSchema, 4096) }
    private val fallbackLabModel by lazy { buildModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, visualLabSchema, 4096) }

    private val primaryCmdModel by lazy { buildModel(PRIMARY_MODEL, ThinkingLevel.LOW, ownerCommandSchema, 8192) }
    private val fallbackCmdModel by lazy { buildModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, ownerCommandSchema, 8192) }

    private val primaryImportModel by lazy { buildModel(PRIMARY_MODEL, ThinkingLevel.LOW, photoImportSchema, 8192) }
    private val fallbackImportModel by lazy { buildModel(FALLBACK_MODEL, ThinkingLevel.MINIMAL, photoImportSchema, 8192) }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val msg = e.message.orEmpty().lowercase()
            if ("app check" in msg || NON_TRANSIENT_HTTP_REGEX.containsMatchIn(msg)) return false
            return TRANSIENT_HTTP_REGEX.containsMatchIn(msg) || TRANSIENT_PHRASES.any { it in msg }
        }
        return false
    }

    private suspend fun streamJsonWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        prompt: Content
    ): String {
        suspend fun runStream(model: GenerativeModel): String {
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) buffer.append(delta)
            }
            return buffer.toString()
        }

        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { runStream(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out; failing over to $FALLBACK_MODEL", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model transient error; failing over to $FALLBACK_MODEL", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { runStream(fallback) }
    }

    private suspend fun loadScaledBitmap(uri: Uri?): Bitmap? = withContext(Dispatchers.IO) {
        if (uri == null) return@withContext null
        runCatching {
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            context.contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, bounds) }
            val maxDim = 1280
            var sample = 1
            while (bounds.outWidth / sample > maxDim || bounds.outHeight / sample > maxDim) {
                sample *= 2
            }
            val opts = BitmapFactory.Options().apply { inSampleSize = sample }
            context.contentResolver.openInputStream(uri)?.use { BitmapFactory.decodeStream(it, null, opts) }
        }.getOrElse {
            Log.e(TAG, "Failed to decode bitmap from URI", it)
            null
        }
    }

    override suspend fun solveDoubt(
        questionText: String,
        imageUri: Uri?,
        subjectHint: SubjectId?
    ): DoubtSolution {
        val bitmap = loadScaledBitmap(imageUri)
        val instruction = buildString {
            appendLine("You are an expert Bihar Board Class 10th teacher. Solve the student's question completely and clearly.")
            if (subjectHint != null) appendLine("Preferred subject: ${subjectHint.titleEn} (${subjectHint.nativeScript}).")
            appendLine("If the question is in Urdu or Hindi, reply in the SAME script/language.")
            appendLine("Provide crisp numbered step-by-step derivations suitable for full board marks.")
            if (questionText.isNotBlank()) appendLine("Student question: $questionText")
            else if (bitmap != null) appendLine("Read the attached photo carefully and solve every question visible in it.")
        }
        val prompt = content {
            if (bitmap != null) image(bitmap)
            text(instruction)
        }
        val raw = streamJsonWithFallback(primaryDoubtModel, fallbackDoubtModel, prompt)
        if (raw.isBlank()) error("Gemini returned an empty response.")
        val json = JSONObject(raw)
        val stepsArr = json.getJSONArray("steps")
        val steps = (0 until stepsArr.length()).map { stepsArr.getString(it) }
        return DoubtSolution(
            question = json.optString("questionSummary", questionText.ifBlank { "Photo Question" }),
            subjectId = SubjectId.fromName(json.optString("subjectId", subjectHint?.name ?: "MATHEMATICS")),
            steps = steps,
            finalAnswer = json.getString("finalAnswer"),
            boardTip = json.optString("boardTip", "Write units clearly and box your final answer."),
            suggestedDiagram = runCatching { DiagramType.valueOf(json.optString("suggestedDiagram")) }
                .getOrDefault(DiagramType.TRIGONOMETRY_TRIANGLE),
            isSampleOffline = false
        )
    }

    override suspend fun generateVisualLabSpec(
        questionText: String,
        answerText: String,
        subjectId: SubjectId
    ): VisualDiagramSpec {
        val prompt = content {
            text(
                "Create an interactive 3D Visual Lab specification for this Bihar Board Class 10th " +
                    "${subjectId.titleEn} question.\nQuestion: $questionText\n" +
                    (if (answerText.isNotBlank()) "Reference Answer: $answerText\n" else "") +
                    "Return a matching diagramType, 4-6 concise labels, 4 root-to-end animation steps, " +
                    "spoken narration text, and one short keyFormulaOrFact."
            )
        }
        val raw = streamJsonWithFallback(primaryLabModel, fallbackLabModel, prompt)
        if (raw.isBlank()) error("Gemini returned an empty Visual Lab response.")
        val json = JSONObject(raw)
        val labelsArr = json.getJSONArray("labels")
        val stepsArr = json.getJSONArray("steps")
        return VisualDiagramSpec(
            title = json.getString("title"),
            diagramType = runCatching { DiagramType.valueOf(json.getString("diagramType")) }
                .getOrDefault(DiagramType.TRIGONOMETRY_TRIANGLE),
            subjectId = subjectId,
            labels = (0 until labelsArr.length()).map { labelsArr.getString(it) },
            steps = (0 until stepsArr.length()).map { stepsArr.getString(it) },
            narration = json.getString("narration"),
            keyFormulaOrFact = json.getString("keyFormulaOrFact"),
            isSampleOffline = false
        )
    }

    override suspend fun executeOwnerCommand(
        commandText: String,
        targetSubject: SubjectId
    ): OwnerCommandOutcome {
        val prompt = content {
            text(
                "You are the Bihar Board 2027 Owner Master Control Room AI Commander.\n" +
                    "Target Subject: ${targetSubject.titleEn} (${targetSubject.name}).\n" +
                    "Available feature toggle keys: subj_URDU, subj_NON_HINDI, subj_MATHEMATICS, subj_SCIENCE, subj_SOCIAL_SCIENCE, subj_ENGLISH, feat_notice_banner, feat_scan_doubt, feat_mock_test, feat_pyq, feat_model_2027, feat_daily_five, feat_saved_vault, feat_topper_tips, col_1..col_8, feat_tts_voice, feat_confetti.\n" +
                    "If the owner asks to generate questions, populate generatedQuestions with authentic 2027 VVI cards matching NCERT/12-year BSEB trends (include 4 options & correctOptionIndex 0-3 for OBJECTIVE_1M).\n" +
                    "If the owner asks to update the notice banner, set newNoticeText.\n" +
                    "If the owner asks to turn a feature ON/OFF, set toggleKey and toggleNewValue.\n" +
                    "Owner command: $commandText"
            )
        }
        val raw = streamJsonWithFallback(primaryCmdModel, fallbackCmdModel, prompt)
        if (raw.isBlank()) error("Gemini returned an empty command response.")
        val json = JSONObject(raw)
        val qArr = json.optJSONArray("generatedQuestions")
        val extracted = if (qArr != null) parseExtractedArray(qArr, targetSubject) else emptyList()
        return OwnerCommandOutcome(
            summary = json.optString("summary", "Command executed by Gemini AI."),
            generatedQuestions = extracted,
            toggleKey = if (json.isNull("toggleKey")) null else json.optString("toggleKey").ifBlank { null },
            toggleNewValue = if (json.isNull("toggleNewValue")) null else json.optBoolean("toggleNewValue"),
            newNoticeText = if (json.isNull("newNoticeText")) null else json.optString("newNoticeText").ifBlank { null },
            isSampleOffline = false
        )
    }

    override suspend fun extractQuestionsFromPhoto(
        imageUri: Uri?,
        notesHint: String,
        subjectId: SubjectId
    ): List<ExtractedQuestion> {
        val bitmap = loadScaledBitmap(imageUri)
        val prompt = content {
            if (bitmap != null) image(bitmap)
            text(
                "Extract all Bihar Board Class 10th ${subjectId.titleEn} exam questions from this photo/notes " +
                    "and format them into exact study cards (OBJECTIVE_1M with 4 options + correctOptionIndex, " +
                    "SUBJECTIVE_2M, SUBJECTIVE_5M, or LONG_10M).\n" +
                    (if (notesHint.isNotBlank()) "Chapter/Hint: $notesHint" else "")
            )
        }
        val raw = streamJsonWithFallback(primaryImportModel, fallbackImportModel, prompt)
        if (raw.isBlank()) error("Gemini returned an empty extraction response.")
        val json = JSONObject(raw)
        val arr = json.getJSONArray("questions")
        return parseExtractedArray(arr, subjectId)
    }

    private fun parseExtractedArray(arr: org.json.JSONArray, subjectId: SubjectId): List<ExtractedQuestion> {
        val list = mutableListOf<ExtractedQuestion>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            val optsArr = obj.optJSONArray("options")
            val opts = if (optsArr != null) {
                (0 until optsArr.length()).map { optsArr.getString(it) }
            } else emptyList()
            list.add(
                ExtractedQuestion(
                    subjectId = subjectId,
                    category = QuestionCategory.fromName(obj.optString("category", "OBJECTIVE_1M")),
                    questionText = obj.getString("questionText"),
                    answerText = obj.optString("answerText"),
                    options = opts,
                    correctOptionIndex = obj.optInt("correctOptionIndex", 0).coerceIn(0, 3),
                    topicTag = obj.optString("topicTag", "Gemini AI")
                )
            )
        }
        return list
    }
}
