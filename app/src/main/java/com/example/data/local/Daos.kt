package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface QuestionDao {
    @Query("SELECT * FROM questions ORDER BY id ASC")
    fun observeAll(): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE subjectId = :subjectId ORDER BY id ASC")
    fun observeBySubject(subjectId: String): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE isSaved = 1 ORDER BY createdAt DESC")
    fun observeSaved(): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE isDailyFive = 1 ORDER BY subjectId ASC")
    fun observeDailyFive(): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE isModelSet2027 = 1 ORDER BY subjectId ASC")
    fun observeModelSet2027(): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions WHERE yearTag != '' ORDER BY yearTag DESC, subjectId ASC")
    fun observePyq(): Flow<List<QuestionEntity>>

    @Query("SELECT * FROM questions")
    suspend fun getAllSnapshot(): List<QuestionEntity>

    @Query("SELECT COUNT(*) FROM questions")
    suspend fun countAll(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<QuestionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: QuestionEntity): Long

    @Update
    suspend fun update(item: QuestionEntity)

    @Query("UPDATE questions SET isSaved = :saved WHERE id = :id")
    suspend fun setSaved(id: Long, saved: Boolean)

    @Query("DELETE FROM questions WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM questions")
    suspend fun deleteAll()
}

@Dao
interface QuarantineDao {
    @Query("SELECT * FROM quarantine_items ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<QuarantineEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: QuarantineEntity): Long

    @Delete
    suspend fun delete(item: QuarantineEntity)

    @Query("DELETE FROM quarantine_items")
    suspend fun clearAll()
}

@Dao
interface FeatureToggleDao {
    @Query("SELECT * FROM feature_toggles ORDER BY groupName ASC, label ASC")
    fun observeAll(): Flow<List<FeatureToggleEntity>>

    @Query("SELECT COUNT(*) FROM feature_toggles")
    suspend fun countAll(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<FeatureToggleEntity>)

    @Query("UPDATE feature_toggles SET isEnabled = :enabled WHERE key = :key")
    suspend fun setEnabled(key: String, enabled: Boolean)
}

@Dao
interface NoticeDao {
    @Query("SELECT * FROM app_notices WHERE id = 1 LIMIT 1")
    fun observeNotice(): Flow<AppNoticeEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(notice: AppNoticeEntity)
}
