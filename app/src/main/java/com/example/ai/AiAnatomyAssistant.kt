package com.example.ai

import com.example.model.AnatomyStructure
import com.example.model.AppLanguage
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerativeBackend
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

enum class AiQuickAction {
    EXPLAIN_PHYSIOLOGY,
    COMPARE_STRUCTURE,
    CLINICAL_CORRELATES,
    QUIZ_ME,
    SIMPLIFY_TERMS,
    SUMMARIZE_SYSTEM
}

class AiAnatomyAssistant {
    private val primaryModel: GenerativeModel by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI()).generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = generationConfig {
                temperature = 0.4f
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            },
            systemInstruction = content { text(SYSTEM_INSTRUCTION) }
        )
    }

    private val fallbackModel: GenerativeModel by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI()).generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = generationConfig {
                temperature = 0.4f
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            },
            systemInstruction = content { text(SYSTEM_INSTRUCTION) }
        )
    }

    fun streamAnatomyAnswer(
        prompt: String,
        selectedStructure: AnatomyStructure?,
        language: AppLanguage,
        quickAction: AiQuickAction? = null
    ): Flow<String> = flow {
        val fullPrompt = buildContextualPrompt(prompt, selectedStructure, language, quickAction)
        val inputContent = content { text(fullPrompt) }
        var emittedPrimary = false
        try {
            withTimeout(25_000L) {
                primaryModel.generateContentStream(inputContent).collect { chunk ->
                    val piece = chunk.text
                    if (!piece.isNullOrEmpty()) {
                        emittedPrimary = true
                        emit(piece)
                    }
                }
            }
        } catch (e: CancellationException) {
            throw e
        } catch (primaryErr: Exception) {
            if (emittedPrimary) {
                throw primaryErr
            }
            withTimeout(35_000L) {
                fallbackModel.generateContentStream(inputContent).collect { chunk ->
                    val piece = chunk.text
                    if (!piece.isNullOrEmpty()) {
                        emit(piece)
                    }
                }
            }
        }
    }

    private fun buildContextualPrompt(
        userQuestion: String,
        structure: AnatomyStructure?,
        language: AppLanguage,
        action: AiQuickAction?
    ): String {
        val langLabel = when (language) {
            AppLanguage.ARABIC -> "Arabic (العربية)"
            AppLanguage.JAPANESE -> "Japanese (日本語)"
            AppLanguage.CHINESE -> "Chinese (中文)"
            AppLanguage.SPANISH -> "Spanish (Español)"
            AppLanguage.FRENCH -> "French (Français)"
            AppLanguage.GERMAN -> "German (Deutsch)"
            else -> "English"
        }

        val ctx = if (structure != null) {
            """
            [ACTIVE 3D STRUCTURE CONTEXT]
            English: ${structure.name.english}
            Latin (TA): ${structure.name.latin}
            Localized (${language.code}): ${structure.name.localName(language)}
            System: ${structure.system.id}
            Region: ${structure.region.id}
            Location: ${structure.location.ifBlank { "See anatomical catalog" }}
            Blood Supply: ${structure.bloodSupply.ifBlank { "N/A" }}
            Nerve Supply: ${structure.nerveSupply.ifBlank { "N/A" }}
            Relationships: ${structure.relationships.ifBlank { "N/A" }}
            Clinical Reference: ${structure.clinicalFact}
            """.trimIndent()
        } else {
            "[ACTIVE 3D STRUCTURE CONTEXT]\nNone selected (General Human Anatomy Workspace)."
        }

        val actionDirective = when (action) {
            AiQuickAction.EXPLAIN_PHYSIOLOGY ->
                "Explain the detailed physiological mechanism and functional role of the active structure step by step."
            AiQuickAction.COMPARE_STRUCTURE ->
                "Compare the active structure with its closest anatomical neighbor or paired counterpart (differences in wall/layers, supply, and function)."
            AiQuickAction.CLINICAL_CORRELATES ->
                "Provide key educational clinical correlations and anatomical variations relevant to this structure."
            AiQuickAction.QUIZ_ME ->
                "Generate 2 high-yield medical anatomy practice questions (with hidden/separated answers & rationale at the bottom) on this structure."
            AiQuickAction.SIMPLIFY_TERMS ->
                "Translate and break down the Latin/medical terminology into clear, beginner-friendly anatomical concepts."
            AiQuickAction.SUMMARIZE_SYSTEM ->
                "Summarize the full body system this structure belongs to, how structures interconnect, and key study takeaways."
            null -> userQuestion
        }

        return """
            Respond primarily in: $langLabel.
            Always include standard English and Latin (Terminologia Anatomica) terms for key structures.
            
            $ctx
            
            Learner Request: $actionDirective
            ${if (action != null && userQuestion.isNotBlank()) "Additional User Note: $userQuestion" else ""}
        """.trimIndent()
    }

    companion object {
        private const val SYSTEM_INSTRUCTION = """
            You are an expert medical anatomist and clinical educator embedded inside CorAtlas 3D.
            Rules:
            1. Ground every explanation in established human anatomy (Terminologia Anatomica) and physiology.
            2. Clearly distinguish established anatomical consensus from anatomical variations or areas of ongoing clinical uncertainty. Never invent measurements, citations, or pathology.
            3. Adapt to the learner's requested language while retaining accurate English + Latin anatomical terms.
            4. Keep explanations well-structured with concise headings or bullet points suited for mobile reading.
            5. Include a brief closing reminder that this is for medical education only and does not constitute medical diagnosis or clinical advice.
        """
    }
}
