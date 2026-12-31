package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "bb2027_prefs")

data class UserPreferences(
    val darkTheme: Boolean = false,
    val fontScale: Float = 1.0f,
    val allTimeScore: Int = 0,
    val currentQuizScore: Int = 0,
    val bestMockPercent: Int = 0,
    val dailyCompletedCount: Int = 0,
    val firebaseSyncUrl: String = "",
    val lastSyncTime: Long = 0L
)

class PreferencesManager(private val context: Context) {
    private object Keys {
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val ALL_TIME_SCORE = intPreferencesKey("all_time_score")
        val CURRENT_QUIZ_SCORE = intPreferencesKey("current_quiz_score")
        val BEST_MOCK_PERCENT = intPreferencesKey("best_mock_percent")
        val DAILY_COMPLETED = intPreferencesKey("daily_completed")
        val FIREBASE_SYNC_URL = stringPreferencesKey("firebase_sync_url")
        val LAST_SYNC_TIME = longPreferencesKey("last_sync_time")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        UserPreferences(
            darkTheme = prefs[Keys.DARK_THEME] ?: false,
            fontScale = prefs[Keys.FONT_SCALE] ?: 1.0f,
            allTimeScore = prefs[Keys.ALL_TIME_SCORE] ?: 0,
            currentQuizScore = prefs[Keys.CURRENT_QUIZ_SCORE] ?: 0,
            bestMockPercent = prefs[Keys.BEST_MOCK_PERCENT] ?: 0,
            dailyCompletedCount = prefs[Keys.DAILY_COMPLETED] ?: 0,
            firebaseSyncUrl = prefs[Keys.FIREBASE_SYNC_URL] ?: "",
            lastSyncTime = prefs[Keys.LAST_SYNC_TIME] ?: 0L
        )
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DARK_THEME] = enabled }
    }

    suspend fun adjustFontScale(delta: Float) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.FONT_SCALE] ?: 1.0f
            prefs[Keys.FONT_SCALE] = (current + delta).coerceIn(0.85f, 1.35f)
        }
    }

    suspend fun addQuizScore(points: Int) {
        context.dataStore.edit { prefs ->
            prefs[Keys.CURRENT_QUIZ_SCORE] = (prefs[Keys.CURRENT_QUIZ_SCORE] ?: 0) + points
            prefs[Keys.ALL_TIME_SCORE] = (prefs[Keys.ALL_TIME_SCORE] ?: 0) + points
        }
    }

    suspend fun resetCurrentQuizScore() {
        context.dataStore.edit { it[Keys.CURRENT_QUIZ_SCORE] = 0 }
    }

    suspend fun recordMockPercent(percent: Int) {
        context.dataStore.edit { prefs ->
            val best = prefs[Keys.BEST_MOCK_PERCENT] ?: 0
            if (percent > best) prefs[Keys.BEST_MOCK_PERCENT] = percent
        }
    }

    suspend fun incrementDailyCompleted() {
        context.dataStore.edit { prefs ->
            prefs[Keys.DAILY_COMPLETED] = (prefs[Keys.DAILY_COMPLETED] ?: 0) + 1
        }
    }

    suspend fun setFirebaseSyncUrl(url: String) {
        context.dataStore.edit { it[Keys.FIREBASE_SYNC_URL] = url.trim() }
    }

    suspend fun setLastSyncTime(time: Long) {
        context.dataStore.edit { it[Keys.LAST_SYNC_TIME] = time }
    }
}
