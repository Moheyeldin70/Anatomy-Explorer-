package com.example.data

import com.example.model.BodySystem
import com.example.model.PhysiologySimType

enum class LessonDifficulty {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED
}

data class AnatomyLesson(
    val id: String,
    val title: String,
    val subtitle: String,
    val difficulty: LessonDifficulty,
    val system: BodySystem,
    val durationMinutes: Int,
    val summary: String,
    val keyPoints: List<String>,
    val linkedStructureIds: List<String>
)

data class PhysiologySimulationSpec(
    val type: PhysiologySimType,
    val title: String,
    val latinSubtitle: String,
    val system: BodySystem,
    val summary: String,
    val primaryMetricLabel: String,
    val secondaryMetricLabel: String,
    val controlLabel: String,
    val minRate: Float,
    val maxRate: Float,
    val defaultRate: Float,
    val unit: String,
    val clinicalNote: String
)

object LearningCurriculum {
    val lessons: List<AnatomyLesson> = listOf(
        AnatomyLesson(
            id = "les_cardio_basics",
            title = "Four-Chambered Heart & Flow",
            subtitle = "Cor • Systemic vs Pulmonary Circuits",
            difficulty = LessonDifficulty.BEGINNER,
            system = BodySystem.CARDIOVASCULAR,
            durationMinutes = 6,
            summary = "Trace deoxygenated blood from the venae cavae through the right chambers to the lungs, and oxygenated blood from pulmonary veins into the aorta.",
            keyPoints = listOf(
                "Right atrium houses the SA node (natural pacemaker).",
                "Left ventricle wall is ~3× thicker to generate ~120 mmHg systolic pressure.",
                "Tricuspid (right) and Mitral/Bicuspid (left) valves prevent backflow during systole.",
                "Aortic & pulmonary semilunar valves close during diastole producing S2 ('dub')."
            ),
            linkedStructureIds = listOf("heart_lv", "heart_rv", "heart_ra", "heart_la", "heart_aorta")
        ),
        AnatomyLesson(
            id = "les_axial_skeleton",
            title = "Axial Skeleton & Protection",
            subtitle = "Skeleton axiale • Cranium, Spine & Thoracic Cage",
            difficulty = LessonDifficulty.BEGINNER,
            system = BodySystem.SKELETAL,
            durationMinutes = 5,
            summary = "Explore the 80 axial bones protecting the central nervous system and cardiopulmonary viscera while anchoring appendicular limbs.",
            keyPoints = listOf(
                "Cranium contains 22 fused cranial and facial bones plus the movable mandible.",
                "Vertebral column: 7 cervical, 12 thoracic, 5 lumbar, 5 sacral (fused), 4 coccygeal.",
                "True ribs (1–7), false ribs (8–10), and floating ribs (11–12) form the rib cage."
            ),
            linkedStructureIds = listOf("bone_cranium", "bone_mandible", "bone_spine", "skel_hand_foot")
        ),
        AnatomyLesson(
            id = "les_resp_mechanics",
            title = "Ventilation & Alveolar Exchange",
            subtitle = "Systema respiratorium • Airway Tree to Acinus",
            difficulty = LessonDifficulty.INTERMEDIATE,
            system = BodySystem.RESPIRATORY,
            durationMinutes = 7,
            summary = "Understand conducting vs respiratory zones, negative-pressure diaphragmatic mechanics, and Type I/II pneumocyte gas exchange.",
            keyPoints = listOf(
                "Right main bronchus is wider, shorter, and more vertical than the left.",
                "Diaphragm contraction (phrenic nerve C3–C5) creates negative intrathoracic pressure.",
                "Type II pneumocytes secrete surfactant to lower alveolar surface tension."
            ),
            linkedStructureIds = listOf("resp_nasal_pharynx_larynx", "resp_bronchi_alveoli")
        ),
        AnatomyLesson(
            id = "les_gi_hepatobiliary",
            title = "GI Tract & Hepatobiliary Axis",
            subtitle = "Systema digestorium • Peristalsis to Absorption",
            difficulty = LessonDifficulty.INTERMEDIATE,
            system = BodySystem.DIGESTIVE,
            durationMinutes = 8,
            summary = "Follow mechanical and enzymatic breakdown from the salivary glands through the esophagus, stomach, pancreas, and biliary tree.",
            keyPoints = listOf(
                "CN VII traverses the parotid gland without innervating it.",
                "Common bile duct and pancreatic duct join at the hepatopancreatic ampulla.",
                "Appendix functions as a mucosal immune and microbiome reservoir."
            ),
            linkedStructureIds = listOf("dig_salivary_mouth", "dig_esophagus", "dig_gallbladder_pancreas", "dig_appendix_rectum")
        ),
        AnatomyLesson(
            id = "les_endo_axis",
            title = "Hypothalamic-Pituitary Axis",
            subtitle = "Systema endocrinum • Neuroendocrine Control",
            difficulty = LessonDifficulty.ADVANCED,
            system = BodySystem.ENDOCRINE,
            durationMinutes = 9,
            summary = "Examine feedback loops linking the adenohypophysis, thyroid, parathyroid, adrenal cortex/medulla, and pineal circadian signaling.",
            keyPoints = listOf(
                "Optic chiasm sits immediately superior to the sella turcica / pituitary gland.",
                "Recurrent laryngeal nerve travels in the tracheoesophageal groove behind the thyroid.",
                "Right adrenal vein drains directly into IVC; left drains into the left renal vein."
            ),
            linkedStructureIds = listOf("endo_pituitary", "endo_pineal", "endo_thyroid", "endo_parathyroid", "endo_adrenal")
        ),
        AnatomyLesson(
            id = "les_neuro_sensory",
            title = "Brainstem, Tracts & Special Senses",
            subtitle = "Systema nervosum • Pathways, Eye & Inner Ear",
            difficulty = LessonDifficulty.ADVANCED,
            system = BodySystem.NERVOUS,
            durationMinutes = 10,
            summary = "Connect cranial nerve nuclei (III–XII), spinal ascending/descending tracts, retinal phototransduction, and cochlear mechanics.",
            keyPoints = listOf(
                "Corticospinal motor fibers decussate in the medullary pyramids.",
                "Adult spinal cord ends at L1–L2 (conus medullaris), continuing as cauda equina.",
                "Malleus, incus, and stapes amplify vibrations to the oval window of the cochlea."
            ),
            linkedStructureIds = listOf("nerv_cerebellum_brainstem", "nerv_spinal_peripheral", "sens_eye", "sens_ear")
        ),
        AnatomyLesson(
            id = "les_pelvic_repro",
            title = "Pelvic, Renal & Reproductive Anatomy",
            subtitle = "Pelvis • Urinary & Reproductive Correlations",
            difficulty = LessonDifficulty.ADVANCED,
            system = BodySystem.REPRODUCTIVE,
            durationMinutes = 8,
            summary = "Compare educational male and female pelvic floor structures, ureteral landmarks, and vascular supplies using the NIH HRA and Z-Anatomy packs.",
            keyPoints = listOf(
                "Physiological ureteral constrictions: UPJ, pelvic brim, and UVJ.",
                "In females, the ureter passes inferior to the uterine artery near the cervix.",
                "Parasympathetic pelvic splanchnics (S2–S4) drive detrusor bladder contraction."
            ),
            linkedStructureIds = listOf("urin_bladder_urethra", "repro_male_tract", "repro_female_tract")
        )
    )

    val simulations: List<PhysiologySimulationSpec> = listOf(
        PhysiologySimulationSpec(
            type = PhysiologySimType.CARDIAC_CYCLE,
            title = "Cardiac Cycle & Circulation",
            latinSubtitle = "Cyclus cardiacus • Wiggers / ECG Trace",
            system = BodySystem.CARDIOVASCULAR,
            summary = "Interactive arterial pressure wave and electrical depolarization synced to adjustable heart rate.",
            primaryMetricLabel = "Cardiac Output",
            secondaryMetricLabel = "Est. BP",
            controlLabel = "Heart Rate",
            minRate = 40f,
            maxRate = 180f,
            defaultRate = 72f,
            unit = "BPM",
            clinicalNote = "Simplified educational model assuming ~70 mL resting stroke volume."
        ),
        PhysiologySimulationSpec(
            type = PhysiologySimType.LUNG_VENTILATION,
            title = "Lung Ventilation Mechanics",
            latinSubtitle = "Ventilatio pulmonalis • Tidal Volume",
            system = BodySystem.RESPIRATORY,
            summary = "Visualizes diaphragmatic inspiratory excursion, alveolar pressure swing, and minute ventilation.",
            primaryMetricLabel = "Minute Vent.",
            secondaryMetricLabel = "Alveolar ΔP",
            controlLabel = "Resp. Rate",
            minRate = 8f,
            maxRate = 36f,
            defaultRate = 14f,
            unit = "br/min",
            clinicalNote = "Educational simulation assuming ~500 mL tidal volume (150 mL anatomic dead space)."
        ),
        PhysiologySimulationSpec(
            type = PhysiologySimType.DIGESTIVE_PERISTALSIS,
            title = "Digestive Peristalsis Wave",
            latinSubtitle = "Peristaltica • Smooth Muscle Propagation",
            system = BodySystem.DIGESTIVE,
            summary = "Shows coordinated circular muscle contraction pushing a bolus ahead of distal relaxation.",
            primaryMetricLabel = "Wave Velocity",
            secondaryMetricLabel = "Transit Mode",
            controlLabel = "Motility Rate",
            minRate = 1f,
            maxRate = 6f,
            defaultRate = 3f,
            unit = "cycles/min",
            clinicalNote = "Stomach paces near 3 slow waves/min via interstitial cells of Cajal."
        ),
        PhysiologySimulationSpec(
            type = PhysiologySimType.RENAL_FILTRATION,
            title = "Renal Glomerular Filtration",
            latinSubtitle = "Filtratio glomerularis • Starling Forces",
            system = BodySystem.URINARY,
            summary = "Explores how afferent/efferent tone and systemic perfusion modulate net filtration pressure and GFR.",
            primaryMetricLabel = "Est. GFR",
            secondaryMetricLabel = "Net Press.",
            controlLabel = "Perfusion Index",
            minRate = 50f,
            maxRate = 140f,
            defaultRate = 95f,
            unit = "mmHg",
            clinicalNote = "Autoregulation keeps GFR near ~100–125 mL/min across typical MAP ranges."
        ),
        PhysiologySimulationSpec(
            type = PhysiologySimType.NEURAL_CONDUCTION,
            title = "Neural Action Potential",
            latinSubtitle = "Potentiale actionis • Na⁺/K⁺ Flux",
            system = BodySystem.NERVOUS,
            summary = "Displays depolarization, overshoot, repolarization, and refractory hyperpolarization along an axon.",
            primaryMetricLabel = "Peak mV",
            secondaryMetricLabel = "Phase",
            controlLabel = "Firing Freq.",
            minRate = 10f,
            maxRate = 120f,
            defaultRate = 45f,
            unit = "Hz",
            clinicalNote = "Educational Hodgkin-Huxley-inspired trace; resting membrane ≈ −70 mV, threshold ≈ −55 mV."
        ),
        PhysiologySimulationSpec(
            type = PhysiologySimType.MUSCLE_CONTRACTION,
            title = "Sarcomere & Joint Flexion",
            latinSubtitle = "Contractio musculi • Twitch to Tetanus",
            system = BodySystem.MUSCULAR,
            summary = "Illustrates single twitch vs summation and isometric/isotonic tension across stimulation frequency.",
            primaryMetricLabel = "Force Index",
            secondaryMetricLabel = "Joint Angle",
            controlLabel = "Stim. Rate",
            minRate = 5f,
            maxRate = 60f,
            defaultRate = 22f,
            unit = "Hz",
            clinicalNote = "Higher motor unit firing rates summate twitches toward smooth fused tetanus."
        )
    )
}
