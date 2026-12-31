package com.example.data.repository

import com.example.data.local.AppDatabase
import com.example.data.local.AppNoticeEntity
import com.example.data.local.FeatureToggleEntity
import com.example.data.local.PreferencesManager
import com.example.data.local.QuarantineEntity
import com.example.data.local.QuestionEntity
import com.example.data.local.UserPreferences
import com.example.data.model.ExtractedQuestion
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId
import com.example.data.seed.FingerprintUtil
import com.example.data.seed.SeedMeta
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONArray
import org.json.JSONObject
import java.util.concurrent.TimeUnit

data class ImportSummary(
    val insertedCount: Int,
    val quarantinedCount: Int
)

class BiharBoardRepository(
    private val db: AppDatabase,
    private val prefs: PreferencesManager
) {
    private val questionDao = db.questionDao()
    private val quarantineDao = db.quarantineDao()
    private val toggleDao = db.featureToggleDao()
    private val noticeDao = db.noticeDao()

    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(12, TimeUnit.SECONDS)
        .readTimeout(15, TimeUnit.SECONDS)
        .build()

    val allQuestions: Flow<List<QuestionEntity>> = questionDao.observeAll()
    val savedQuestions: Flow<List<QuestionEntity>> = questionDao.observeSaved()
    val dailyFiveQuestions: Flow<List<QuestionEntity>> = questionDao.observeDailyFive()
    val modelSet2027: Flow<List<QuestionEntity>> = questionDao.observeModelSet2027()
    val pyqQuestions: Flow<List<QuestionEntity>> = questionDao.observePyq()
    val quarantineItems: Flow<List<QuarantineEntity>> = quarantineDao.observeAll()
    val featureToggles: Flow<List<FeatureToggleEntity>> = toggleDao.observeAll()
    val noticeFlow: Flow<AppNoticeEntity?> = noticeDao.observeNotice()
    val preferencesFlow: Flow<UserPreferences> = prefs.preferencesFlow

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        if (questionDao.countAll() == 0) {
            questionDao.insertAll(SeedMeta.allSeedQuestions())
        }
        // Non-destructively insert the expanded A-to-Z PYQ & Model Set 2027 bank
        val existingFingerprints = questionDao.getAllSnapshot()
            .map { it.normalizedFingerprint }
            .toSet()
        val missingExpansion = SeedMeta.allPyqExpansionQuestions()
            .filter { it.normalizedFingerprint !in existingFingerprints }
        if (missingExpansion.isNotEmpty()) {
            questionDao.insertAll(missingExpansion)
        }
        if (toggleDao.countAll() == 0) {
            toggleDao.insertAll(SeedMeta.defaultFeatureToggles())
        }
        noticeDao.upsert(
            AppNoticeEntity(
                id = 1,
                message = "BIHAR BOARD 2027: Full 2022–2026 PYQ Papers, Model Set 2027 & 3D Visual Lab ready across all 6 subjects!",
                isUrgent = false
            )
        )
    }

    /**
     * Strict Zero-Duplicate Shield:
     * Checks normalized exact match OR Jaccard word similarity >= 0.78 against all existing questions.
     * Duplicates are quarantined automatically into Quarantine Review Box.
     */
    suspend fun insertWithDuplicateShield(
        item: ExtractedQuestion,
        sourceLabel: String
    ): Boolean = withContext(Dispatchers.IO) {
        val existing = questionDao.getAllSnapshot()
        val norm = FingerprintUtil.normalize(item.questionText)
        var bestMatch: QuestionEntity? = null
        var bestSim = 0.0

        for (q in existing) {
            val sim = if (q.normalizedFingerprint == norm && norm.isNotEmpty()) {
                1.0
            } else {
                FingerprintUtil.wordSimilarity(q.questionText, item.questionText)
            }
            if (sim > bestSim) {
                bestSim = sim
                bestMatch = q
            }
        }

        if (bestSim >= 0.78 && bestMatch != null) {
            quarantineDao.insert(
                QuarantineEntity(
                    subjectId = item.subjectId.name,
                    category = item.category.name,
                    questionText = item.questionText.trim(),
                    answerText = item.answerText.trim(),
                    optionA = item.options.getOrNull(0).orEmpty(),
                    optionB = item.options.getOrNull(1).orEmpty(),
                    optionC = item.options.getOrNull(2).orEmpty(),
                    optionD = item.options.getOrNull(3).orEmpty(),
                    correctOptionIndex = item.correctOptionIndex,
                    topicTag = item.topicTag,
                    reason = if (bestSim >= 0.99) "Exact duplicate blocked" else "High word overlap (${(bestSim * 100).toInt()}%)",
                    matchedSnippet = bestMatch.questionText.take(100),
                    similarityPercent = (bestSim * 100).toInt(),
                    sourceLabel = sourceLabel
                )
            )
            false
        } else {
            questionDao.insert(
                QuestionEntity(
                    subjectId = item.subjectId.name,
                    category = item.category.name,
                    questionText = item.questionText.trim(),
                    answerText = item.answerText.trim(),
                    optionA = item.options.getOrNull(0).orEmpty(),
                    optionB = item.options.getOrNull(1).orEmpty(),
                    optionC = item.options.getOrNull(2).orEmpty(),
                    optionD = item.options.getOrNull(3).orEmpty(),
                    correctOptionIndex = item.correctOptionIndex,
                    topicTag = item.topicTag,
                    isVvi = true,
                    normalizedFingerprint = norm,
                    sourceLabel = sourceLabel
                )
            )
            true
        }
    }

    suspend fun importBatchWithShield(
        items: List<ExtractedQuestion>,
        sourceLabel: String
    ): ImportSummary = withContext(Dispatchers.IO) {
        var inserted = 0
        var quarantined = 0
        for (item in items) {
            if (insertWithDuplicateShield(item, sourceLabel)) inserted++ else quarantined++
        }
        ImportSummary(insertedCount = inserted, quarantinedCount = quarantined)
    }

    /**
     * Parses external bulk copy-paste lines.
     * Supports format: `Question | Answer` OR `Question | Answer | OptA | OptB | OptC | OptD | CorrectIndex(0-3)`
     */
    suspend fun importBulkPaste(
        rawText: String,
        subjectId: SubjectId,
        category: QuestionCategory
    ): ImportSummary {
        val lines = rawText.lines().map { it.trim() }.filter { it.isNotEmpty() }
        val extracted = mutableListOf<ExtractedQuestion>()
        for (line in lines) {
            val parts = line.split("|").map { it.trim() }
            if (parts.size >= 2) {
                val options = if (parts.size >= 6) parts.subList(2, 6) else emptyList()
                val correctIdx = parts.getOrNull(6)?.toIntOrNull()?.coerceIn(0, 3) ?: 0
                extracted.add(
                    ExtractedQuestion(
                        subjectId = subjectId,
                        category = category,
                        questionText = parts[0],
                        answerText = parts[1],
                        options = options,
                        correctOptionIndex = correctIdx,
                        topicTag = "Bulk Paste"
                    )
                )
            } else {
                // Single-line quick question note
                extracted.add(
                    ExtractedQuestion(
                        subjectId = subjectId,
                        category = category,
                        questionText = line,
                        answerText = "Imported note — tap Edit in Control Room to add detailed answer.",
                        topicTag = "Bulk Paste"
                    )
                )
            }
        }
        return importBatchWithShield(extracted, "Bulk Paste")
    }

    suspend fun approveQuarantineItem(item: QuarantineEntity) = withContext(Dispatchers.IO) {
        questionDao.insert(
            QuestionEntity(
                subjectId = item.subjectId,
                category = item.category,
                questionText = item.questionText,
                answerText = item.answerText,
                optionA = item.optionA,
                optionB = item.optionB,
                optionC = item.optionC,
                optionD = item.optionD,
                correctOptionIndex = item.correctOptionIndex,
                topicTag = item.topicTag,
                normalizedFingerprint = FingerprintUtil.normalize(item.questionText),
                sourceLabel = "Approved Override"
            )
        )
        quarantineDao.delete(item)
    }

    suspend fun discardQuarantineItem(item: QuarantineEntity) = withContext(Dispatchers.IO) {
        quarantineDao.delete(item)
    }

    suspend fun toggleSaved(id: Long, saved: Boolean) = questionDao.setSaved(id, saved)
    suspend fun deleteQuestion(id: Long) = questionDao.deleteById(id)
    suspend fun updateQuestion(entity: QuestionEntity) = questionDao.update(
        entity.copy(normalizedFingerprint = FingerprintUtil.normalize(entity.questionText))
    )

    suspend fun setFeatureEnabled(key: String, enabled: Boolean) = toggleDao.setEnabled(key, enabled)

    suspend fun pushOfficialNotice(message: String, isUrgent: Boolean) {
        noticeDao.upsert(AppNoticeEntity(id = 1, message = message.trim(), isUrgent = isUrgent))
    }

    suspend fun setDarkTheme(enabled: Boolean) = prefs.setDarkTheme(enabled)
    suspend fun adjustFontScale(delta: Float) = prefs.adjustFontScale(delta)
    suspend fun addQuizScore(points: Int) = prefs.addQuizScore(points)
    suspend fun resetCurrentQuizScore() = prefs.resetCurrentQuizScore()
    suspend fun recordMockPercent(percent: Int) = prefs.recordMockPercent(percent)
    suspend fun incrementDailyCompleted() = prefs.incrementDailyCompleted()
    suspend fun setFirebaseSyncUrl(url: String) = prefs.setFirebaseSyncUrl(url)

    suspend fun exportVaultJson(): String = withContext(Dispatchers.IO) {
        val questions = questionDao.getAllSnapshot()
        val root = JSONObject()
        root.put("app", "BIHAR BOARD 2027")
        root.put("exportedAt", System.currentTimeMillis())
        val arr = JSONArray()
        for (q in questions) {
            arr.put(
                JSONObject().apply {
                    put("subjectId", q.subjectId)
                    put("category", q.category)
                    put("questionText", q.questionText)
                    put("answerText", q.answerText)
                    put("optionA", q.optionA)
                    put("optionB", q.optionB)
                    put("optionC", q.optionC)
                    put("optionD", q.optionD)
                    put("correctOptionIndex", q.correctOptionIndex)
                    put("topicTag", q.topicTag)
                    put("yearTag", q.yearTag)
                    put("isSaved", q.isSaved)
                    put("diagramType", q.diagramType)
                }
            )
        }
        root.put("questions", arr)
        root.toString(2)
    }

    suspend fun restoreVaultJson(jsonText: String): ImportSummary = withContext(Dispatchers.IO) {
        val root = JSONObject(jsonText)
        val arr = root.getJSONArray("questions")
        val batch = mutableListOf<ExtractedQuestion>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            val opts = listOf(
                obj.optString("optionA"),
                obj.optString("optionB"),
                obj.optString("optionC"),
                obj.optString("optionD")
            ).filter { it.isNotEmpty() }
            batch.add(
                ExtractedQuestion(
                    subjectId = SubjectId.fromName(obj.optString("subjectId")),
                    category = QuestionCategory.fromName(obj.optString("category")),
                    questionText = obj.getString("questionText"),
                    answerText = obj.optString("answerText"),
                    options = opts,
                    correctOptionIndex = obj.optInt("correctOptionIndex", 0),
                    topicTag = obj.optString("topicTag", "Restored")
                )
            )
        }
        importBatchWithShield(batch, "Vault Restore")
    }

    /**
     * Real HTTP REST sync to a user-provided Firebase Realtime Database URL (e.g. https://...firebaseio.com/bb2027).
     */
    suspend fun pushToRealtimeDb(baseUrl: String): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val cleaned = baseUrl.trim().trimEnd('/')
            require(cleaned.startsWith("https://")) { "Sync URL must start with https://" }
            val endpoint = if (cleaned.endsWith(".json")) cleaned else "$cleaned.json"
            val json = exportVaultJson()
            val body = json.toRequestBody("application/json; charset=utf-8".toMediaType())
            val req = Request.Builder().url(endpoint).put(body).build()
            httpClient.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) error("HTTP ${resp.code}: ${resp.message}")
                prefs.setLastSyncTime(System.currentTimeMillis())
                "Pushed vault backup successfully (HTTP ${resp.code})."
            }
        }
    }

    suspend fun pullFromRealtimeDb(baseUrl: String): Result<ImportSummary> = withContext(Dispatchers.IO) {
        runCatching {
            val cleaned = baseUrl.trim().trimEnd('/')
            require(cleaned.startsWith("https://")) { "Sync URL must start with https://" }
            val endpoint = if (cleaned.endsWith(".json")) cleaned else "$cleaned.json"
            val req = Request.Builder().url(endpoint).get().build()
            httpClient.newCall(req).execute().use { resp ->
                if (!resp.isSuccessful) error("HTTP ${resp.code}: ${resp.message}")
                val body = resp.body?.string().orEmpty()
                if (body.isBlank() || body == "null") error("Database node is empty.")
                val summary = restoreVaultJson(body)
                prefs.setLastSyncTime(System.currentTimeMillis())
                summary
            }
        }
    }
}
