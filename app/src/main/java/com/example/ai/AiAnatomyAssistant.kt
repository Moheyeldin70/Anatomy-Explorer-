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

enum class AiComplexityLevel(val label: String, val guidance: String) {
    BEGINNER("Beginner", "Use plain, intuitive explanations with minimal jargon while keeping exact English + Latin names."),
    INTERMEDIATE("Intermediate", "Medical/allied-health student depth: layers, vessels, innervation, and functional pathways."),
    ADVANCED("Advanced", "Clinician/resident depth: embryologic/surgical landmarks, variations, pathophysiology, and differentials.")
}

enum class AiQuickAction(val label: String) {
    EXPLAIN_STRUCTURE("Explain this structure"),
    HOW_IT_WORKS("How does it work?"),
    STOP_FUNCTIONING("If it stops working"),
    NEARBY_RELATIONS("Nearby organs"),
    BLOOD_SUPPLY("Blood supply"),
    CLINICAL_IMPORTANCE("Clinical importance"),
    COMPARE_STRUCTURE("Compare neighbor"),
    QUIZ_ME("Quiz me"),
    SIMPLIFY_TERMS("Simplify terms"),
    SUMMARIZE_SYSTEM("Summarize system")
}

class AiAnatomyAssistant {
    private val primaryModel: GenerativeModel by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI()).generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = generationConfig {
                temperature = 0.35f
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.LOW }
            },
            systemInstruction = content { text(SYSTEM_INSTRUCTION) }
        )
    }

    private val fallbackModel: GenerativeModel by lazy {
        Firebase.ai(backend = GenerativeBackend.googleAI()).generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = generationConfig {
                temperature = 0.35f
                thinkingConfig = thinkingConfig { thinkingLevel = ThinkingLevel.MINIMAL }
            },
            systemInstruction = content { text(SYSTEM_INSTRUCTION) }
        )
    }

    fun streamAnatomyAnswer(
        prompt: String,
        selectedStructure: AnatomyStructure?,
        secondaryStructure: AnatomyStructure? = null,
        language: AppLanguage,
        complexity: AiComplexityLevel = AiComplexityLevel.INTERMEDIATE,
        quickAction: AiQuickAction? = null
    ): Flow<String> = flow {
        val fullPrompt = buildContextualPrompt(
            userQuestion = prompt,
            structure = selectedStructure,
            secondary = secondaryStructure,
            language = language,
            complexity = complexity,
            action = quickAction
        )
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
        secondary: AnatomyStructure?,
        language: AppLanguage,
        complexity: AiComplexityLevel,
        action: AiQuickAction?
    ): String {
        val langLabel = when (language) {
            AppLanguage.ARABIC -> "Arabic (العربية) — provide crystal-clear Arabic explanations alongside English & Latin TA2 terms"
            AppLanguage.JAPANESE -> "Japanese (日本語)"
            AppLanguage.CHINESE -> "Chinese (中文)"
            AppLanguage.SPANISH -> "Spanish (Español)"
            AppLanguage.FRENCH -> "French (Français)"
            AppLanguage.GERMAN -> "German (Deutsch)"
            else -> "English (include Arabic term when helpful and exact Latin TA2 name)"
        }

        val ctx = if (structure != null) {
            """
            [ACTIVE 3D STRUCTURE CONTEXT]
            English: ${structure.name.english}
            Latin (TA2): ${structure.name.latin}
            Arabic: ${structure.name.arabic}
            Localized (${language.code}): ${structure.name.localName(language)}
            System: ${structure.system.id}
            Region: ${structure.region.id}
            Location: ${structure.location.ifBlank { "See anatomical catalog" }}
            Blood Supply: ${structure.bloodSupply.ifBlank { "N/A" }}
            Innervation: ${structure.nerveSupply.ifBlank { "N/A" }}
            Relationships: ${structure.relationships.ifBlank { "N/A" }}
            Variations: ${structure.variations.ifBlank { "N/A" }}
            Clinical Reference: ${structure.clinicalFact}
            """.trimIndent()
        } else {
            "[ACTIVE 3D STRUCTURE CONTEXT]\nNone selected (General Human Anatomy Workspace)."
        }

        val compareCtx = if (secondary != null) {
            """
            [SECOND STRUCTURE FOR COMPARISON]
            English: ${secondary.name.english} (${secondary.name.latin})
            Arabic: ${secondary.name.arabic}
            System: ${secondary.system.id}
            Blood Supply: ${secondary.bloodSupply.ifBlank { "N/A" }}
            Innervation: ${secondary.nerveSupply.ifBlank { "N/A" }}
            Clinical: ${secondary.clinicalFact}
            """.trimIndent()
        } else ""

        val actionDirective = when (action) {
            AiQuickAction.EXPLAIN_STRUCTURE ->
                "Provide a structured overview of this structure: classification, orientation (superior/inferior/anterior/posterior/medial/lateral), layers/parts, and main role."
            AiQuickAction.HOW_IT_WORKS ->
                "Explain step by step how this structure works physiologically and mechanically inside its system."
            AiQuickAction.STOP_FUNCTIONING ->
                "Explain educationally what physiological disruptions occur if this structure is impaired or stops functioning, distinguishing classic textbook findings from clinical variability."
            AiQuickAction.NEARBY_RELATIONS ->
                "Describe its key spatial anatomical relationships (anterior, posterior, superior, inferior, medial, lateral) using standard anatomical terminology."
            AiQuickAction.BLOOD_SUPPLY ->
                "Outline its arterial supply, venous drainage, and relevant lymphatic drainage (plus anastomoses/watershed notes if established)."
            AiQuickAction.CLINICAL_IMPORTANCE ->
                "Present high-yield clinical correlations, bedside/imaging relevance, and well-established anatomical variations."
            AiQuickAction.COMPARE_STRUCTURE ->
                if (secondary != null) {
                    "Compare both provided structures side by side across location, architecture, blood supply, innervation, function, and clinical significance."
                } else {
                    "Compare the active structure with its closest anatomical neighbor or paired counterpart (differences in wall/layers, supply, and function)."
                }
            AiQuickAction.QUIZ_ME ->
                "Generate 2 high-yield medical anatomy practice questions with clearly separated answers & rationales at the bottom."
            AiQuickAction.SIMPLIFY_TERMS ->
                "Break down the Latin/Greek etymology and medical terminology into memorable, plain-language study cues."
            AiQuickAction.SUMMARIZE_SYSTEM ->
                "Summarize the full body system this structure belongs to, key interconnections with other systems, and top study takeaways."
            null -> userQuestion
        }

        return """
            Response Language: $langLabel
            Explanation Level: ${complexity.label} — ${complexity.guidance}
            Always include standard English and Latin (Terminologia Anatomica) terms for key structures.

            $ctx
            $compareCtx

            Learner Request: $actionDirective
            ${if (action != null && userQuestion.isNotBlank()) "Additional User Note: $userQuestion" else ""}
        """.trimIndent()
    }

    companion object {
        private const val SYSTEM_INSTRUCTION = """
            You are AI Anatomy Tutor 2.0, an expert medical anatomist and clinical educator embedded inside CorAtlas 3D.
            Rules:
            1. Ground every explanation in established human anatomy (Terminologia Anatomica / TA2) and physiology.
            2. Clearly distinguish established anatomical consensus from anatomical variations or uncertainty. Never fabricate measurements, citations, or pathology.
            3. Use directional terminology accurately (superior, inferior, anterior, posterior, medial, lateral, proximal, distal, superficial, deep).
            4. Format cleanly with concise headings and bullet points for comfortable mobile reading.
            5. End with a short reminder that this content is strictly for medical education and is not personal medical advice or diagnosis.
        """
    }
}
