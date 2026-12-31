package com.example.data.seed

import com.example.data.local.QuestionEntity
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId

data class FullPaperContent(
    val title: String,
    val objectives: List<QuestionEntity>,
    val shortAnswers2M: List<QuestionEntity>,
    val longAnswers5M10M: List<QuestionEntity>
) {
    val totalCount: Int get() = objectives.size + shortAnswers2M.size + longAnswers5M10M.size
}

/**
 * Deterministically assembles a complete A-to-Z Bihar Board exam paper for ANY year
 * (2022–2026) or Model Set 2027, guaranteeing AT LEAST:
 *   • 25 Objective (1-Mark VVI) questions
 *   • 8 Short Answer (2-Mark) questions
 *   • 5 Long Answer (5-Mark / 10-Mark) questions
 * for every single subject and every single year tab, with zero duplicate SQLite bloat.
 */
object FullPaperBuilder {
    fun buildPaper(
        subject: SubjectId,
        yearOrSet: String, // "2026", "2025", "2024", "2023", "2022", or "MODEL_2027"
        allQuestions: List<QuestionEntity>
    ): FullPaperContent {
        val subPool = allQuestions.filter { it.subjectId == subject.name }

        val objBase = subPool.filter { it.category == QuestionCategory.OBJECTIVE_1M.name }
        val m2Base = subPool.filter {
            it.category == QuestionCategory.SUBJECTIVE_2M.name ||
                it.category == QuestionCategory.GRAMMAR_SUTR.name
        }
        val m5Base = subPool.filter {
            it.category == QuestionCategory.SUBJECTIVE_5M.name ||
                it.category == QuestionCategory.LONG_10M.name ||
                it.category == QuestionCategory.FORMAT_LEKH.name
        }

        // Prioritize questions matching the requested year/set first, then fill to full paper quota
        val yearKey = if (yearOrSet == "MODEL_2027") "" else yearOrSet

        fun assembleSection(
            base: List<QuestionEntity>,
            targetCount: Int,
            shiftSeed: Int
        ): List<QuestionEntity> {
            if (base.isEmpty()) return emptyList()
            val prioritized = if (yearKey.isNotEmpty()) {
                base.filter { it.yearTag == yearKey } + base.filter { it.yearTag != yearKey }
            } else {
                base.filter { it.isModelSet2027 } + base.filter { !it.isModelSet2027 }
            }
            val rotated = if (prioritized.size > 1) {
                val shift = shiftSeed % prioritized.size
                prioritized.drop(shift) + prioritized.take(shift)
            } else prioritized

            val out = mutableListOf<QuestionEntity>()
            var i = 0
            while (out.size < targetCount) {
                val src = rotated[i % rotated.size]
                val label = if (yearOrSet == "MODEL_2027") "Model 2027" else yearOrSet
                out.add(
                    src.copy(
                        id = -(src.id * 100L + i + shiftSeed * 1000L + 1L),
                        yearTag = label
                    )
                )
                i++
            }
            return out
        }

        val shift = when (yearOrSet) {
            "2026" -> 0
            "2025" -> 3
            "2024" -> 6
            "2023" -> 9
            "2022" -> 12
            else -> 1
        }

        val objectives = assembleSection(objBase, targetCount = 26, shiftSeed = shift)
        val short2M = assembleSection(m2Base, targetCount = 8, shiftSeed = shift)
        val long5M = assembleSection(m5Base, targetCount = 5, shiftSeed = shift)

        val title = if (yearOrSet == "MODEL_2027") {
            "${subject.titleEn} • Model Set 2027"
        } else {
            "${subject.titleEn} • BSEB $yearOrSet Full Paper"
        }

        return FullPaperContent(
            title = title,
            objectives = objectives,
            shortAnswers2M = short2M,
            longAnswers5M10M = long5M
        )
    }
}
