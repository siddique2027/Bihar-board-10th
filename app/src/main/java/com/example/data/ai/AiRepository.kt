package com.example.data.ai

import android.net.Uri
import com.example.data.model.DoubtSolution
import com.example.data.model.ExtractedQuestion
import com.example.data.model.OwnerCommandOutcome
import com.example.data.model.SubjectId
import com.example.data.model.VisualDiagramSpec

/**
 * Single AI gateway interface for Bihar Board 2027.
 * All AI capabilities (Scan Doubt, 3D Visual Lab generation, Owner Voice/Text Commander,
 * and Photo-to-Question Importer) flow through this contract.
 */
interface AiRepository {
    val isLiveAiEnabled: Boolean

    suspend fun solveDoubt(
        questionText: String,
        imageUri: Uri?,
        subjectHint: SubjectId?
    ): DoubtSolution

    suspend fun generateVisualLabSpec(
        questionText: String,
        answerText: String,
        subjectId: SubjectId
    ): VisualDiagramSpec

    suspend fun executeOwnerCommand(
        commandText: String,
        targetSubject: SubjectId
    ): OwnerCommandOutcome

    suspend fun extractQuestionsFromPhoto(
        imageUri: Uri?,
        notesHint: String,
        subjectId: SubjectId
    ): List<ExtractedQuestion>
}
