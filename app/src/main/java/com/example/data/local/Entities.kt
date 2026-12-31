package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "questions")
data class QuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val subjectId: String,
    val category: String,
    val questionText: String,
    val answerText: String,
    val optionA: String = "",
    val optionB: String = "",
    val optionC: String = "",
    val optionD: String = "",
    val correctOptionIndex: Int = 0,
    val topicTag: String = "VVI 2027",
    val yearTag: String = "",
    val isVvi: Boolean = true,
    val isDailyFive: Boolean = false,
    val isModelSet2027: Boolean = false,
    val isSaved: Boolean = false,
    val diagramType: String = "",
    val normalizedFingerprint: String,
    val sourceLabel: String = "Preloaded NCERT",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quarantine_items")
data class QuarantineEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val subjectId: String,
    val category: String,
    val questionText: String,
    val answerText: String,
    val optionA: String = "",
    val optionB: String = "",
    val optionC: String = "",
    val optionD: String = "",
    val correctOptionIndex: Int = 0,
    val topicTag: String = "Duplicate Shield",
    val reason: String,
    val matchedSnippet: String,
    val similarityPercent: Int,
    val sourceLabel: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "feature_toggles")
data class FeatureToggleEntity(
    @PrimaryKey val key: String,
    val label: String,
    val groupName: String,
    val isEnabled: Boolean = true
)

@Entity(tableName = "app_notices")
data class AppNoticeEntity(
    @PrimaryKey val id: Int = 1,
    val message: String,
    val isUrgent: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)
