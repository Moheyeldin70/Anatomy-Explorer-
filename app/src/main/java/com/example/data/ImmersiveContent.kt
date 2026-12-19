package com.example.data

import androidx.annotation.DrawableRes
import com.example.R
import com.example.model.BodySystem

data class ClinicalCase(
    val id: String,
    val title: String,
    val specialty: String,
    val difficulty: String,
    val presentation: String,
    val keyAnatomyIds: List<String>,
    val anatomicalReasoning: List<String>,
    val educationalTakeaway: String,
    val promptQuestion: String,
    val promptAnswer: String
)

data class HistologySpecimen(
    val id: String,
    val title: String,
    val latinName: String,
    val arabicName: String,
    @DrawableRes val imageRes: Int,
    val magnification: String,
    val system: BodySystem,
    val summary: String,
    val landmarks: List<String>,
    val clinicalLink: String
)

data class TourStop(
    val structureId: String,
    val title: String,
    val narration: String,
    val recommendedDissectionDepth: Int = 0
)

data class AnatomicalTour(
    val id: String,
    val title: String,
    val subtitle: String,
    val system: BodySystem,
    val durationMinutes: Int,
    val stops: List<TourStop>
)

data class GlossaryTerm(
    val term: String,
    val latin: String,
    val arabic: String,
    val definition: String,
    val example: String
)

object ImmersiveContent {
    val clinicalCases: List<ClinicalCase> = listOf(
        ClinicalCase(
            id = "case_lv_hypertrophy",
            title = "Exertional Dyspnea & Concentric Hypertrophy",
            specialty = "Cardiology",
            difficulty = "Intermediate",
            presentation = "A 58-year-old adult with longstanding elevated arterial pressure develops exertional shortness of breath. Echocardiography reveals thickened left ventricular walls with preserved chamber radius.",
            keyAnatomyIds = listOf("heart_lv", "heart_aorta", "heart_mitral"),
            anatomicalReasoning = listOf(
                "Chronic systemic afterload forces the left ventricle (ventriculus sinister) to generate higher systolic pressure.",
                "Parallel sarcomere addition increases wall thickness relative to the right ventricle.",
                "Stiffened myocardium impairs diastolic filling, raising left atrial pressure behind the mitral valve."
            ),
            educationalTakeaway = "Educational scenario illustrating pressure-overload remodeling vs normal ~3:1 LV-to-RV wall thickness ratio.",
            promptQuestion = "Which valve lies immediately upstream of the left ventricle and guards against systolic backflow into the left atrium?",
            promptAnswer = "The mitral (bicuspid / left atrioventricular) valve."
        ),
        ClinicalCase(
            id = "case_aspiration_bronchus",
            title = "Airway Orientation & Foreign-Body Aspiration",
            specialty = "Pulmonology",
            difficulty = "Beginner",
            presentation = "A patient accidentally inhales a small peanut fragment while eating upright. Chest imaging localizes the obstruction predominantly to the right lung.",
            keyAnatomyIds = listOf("resp_nasal_pharynx_larynx", "resp_bronchi_alveoli"),
            anatomicalReasoning = listOf(
                "The trachea bifurcates at the carina (approximately T4–T5 vertebral level).",
                "The right main bronchus is wider, shorter, and more vertically oriented than the left.",
                "Gravity therefore guides aspirated objects preferentially toward the right main bronchus and inferior lobe."
            ),
            educationalTakeaway = "Gross airway asymmetry directly explains classic right-sided aspiration distribution.",
            promptQuestion = "Which nerve provides primary motor supply to the diaphragm for negative-pressure inspiration?",
            promptAnswer = "The phrenic nerve (C3–C5 roots — 'C3, 4, 5 keeps the diaphragm alive')."
        ),
        ClinicalCase(
            id = "case_biliary_colic",
            title = "Postprandial Right Upper Quadrant Pain",
            specialty = "Gastroenterology",
            difficulty = "Intermediate",
            presentation = "Following a high-fat meal, an adult experiences episodic pain beneath the right costal margin radiating toward the right scapula.",
            keyAnatomyIds = listOf("dig_gallbladder_pancreas", "dig_appendix_rectum"),
            anatomicalReasoning = listOf(
                "Cholecystokinin (CCK) released by duodenal mucosa triggers gallbladder contraction against a stone-obstructed cystic duct.",
                "Inflammation irritating the right hemidiaphragm can refer pain via phrenic afferents (C3–C5) to the right shoulder/scapula."
            ),
            educationalTakeaway = "Highlights the shared hepatopancreatic drainage axis and viscerosomatic referred pain pathways.",
            promptQuestion = "Which structure unites the common bile duct and main pancreatic duct before entering the duodenum?",
            promptAnswer = "The hepatopancreatic ampulla (ampulla of Vater)."
        ),
        ClinicalCase(
            id = "case_pituitary_vision",
            title = "Sellar Mass & Visual Field Crossing",
            specialty = "Neurology",
            difficulty = "Advanced",
            presentation = "A learner reviews an MRI showing a benign sellar enlargement pressing upward directly above the sella turcica.",
            keyAnatomyIds = listOf("endo_pituitary", "nerv_cerebellum_brainstem", "sens_eye"),
            anatomicalReasoning = listOf(
                "The pituitary gland (hypophysis) rests within the sella turcica of the sphenoid bone.",
                "Immediately superior sits the optic chiasm, where nasal retinal fibers carrying temporal visual fields decussate.",
                "Upward compression classically disrupts crossing nasal fibers before lateral temporal fibers."
            ),
            educationalTakeaway = "Demonstrates why intimate osseous-neural relationships predict classic neurologic findings.",
            promptQuestion = "Which cranial nerve fibers cross inside the optic chiasm directly superior to the pituitary?",
            promptAnswer = "Nasal retinal ganglion cell fibers from both eyes (CN II)."
        ),
        ClinicalCase(
            id = "case_ureteral_landmarks",
            title = "Physiological Narrowings Along the Ureter",
            specialty = "Urology",
            difficulty = "Intermediate",
            presentation = "A student studies flank-to-groin pain patterns caused by a small urinary stone descending from the renal pelvis toward the bladder.",
            keyAnatomyIds = listOf("urin_bladder_urethra", "repro_female_tract"),
            anatomicalReasoning = listOf(
                "Three natural narrowings slow stone passage: ureteropelvic junction (UPJ), crossing of the iliac vessels at the pelvic brim, and ureterovesical junction (UVJ).",
                "In female pelvic anatomy, the ureter passes inferior to the uterine artery ('water under the bridge') near the cervix."
            ),
            educationalTakeaway = "Understanding ureteral constrictions and pelvic vascular crossings is foundational in surgical anatomy.",
            promptQuestion = "Name the three anatomical sites where the ureter is physiologically narrowed.",
            promptAnswer = "1) Ureteropelvic junction (UPJ), 2) Pelvic brim / iliac vessel crossing, and 3) Ureterovesical junction (UVJ)."
        )
    )

    val histologySpecimens: List<HistologySpecimen> = listOf(
        HistologySpecimen(
            id = "histo_neuron",
            title = "Multipolar Neuron & Myelin",
            latinName = "Neuron multipolare",
            arabicName = "خلية عصبية متعددة الأقطاب",
            imageRes = R.drawable.img_histology_neuron_1797667366423,
            magnification = "400× Schematic",
            system = BodySystem.NERVOUS,
            summary = "Primary electrically excitable signaling unit integrating dendritic inputs at the soma and conducting rapid action potentials via saltatory conduction.",
            landmarks = listOf(
                "Soma (perikaryon) with large euchromatic nucleus & Nissl bodies",
                "Dendritic spines receiving excitatory & inhibitory synapses",
                "Myelin sheath segments accelerating impulse velocity",
                "Nodes of Ranvier densely packed with voltage-gated Na⁺ channels"
            ),
            clinicalLink = "Demyelination slows or blocks saltatory conduction along white-matter tracts."
        ),
        HistologySpecimen(
            id = "histo_muscle",
            title = "Skeletal Muscle Fiber",
            latinName = "Myocytus striatus skeletalis",
            arabicName = "ألياف العضلات الهيكلية",
            imageRes = R.drawable.img_histology_muscle_1797667367264,
            magnification = "400× Schematic",
            system = BodySystem.MUSCULAR,
            summary = "Multinucleated cylindrical cells with peripherally displaced nuclei and tightly ordered actin-myosin sarcomeres producing voluntary force.",
            landmarks = listOf(
                "Z-discs anchoring thin actin filaments at sarcomere borders",
                "Dark A-bands containing overlapping thick myosin filaments",
                "Light I-bands shortening during cross-bridge cycling",
                "Rich endomysial capillary plexus supporting aerobic ATP supply"
            ),
            clinicalLink = "Unlike cardiac myocytes, adult skeletal fibers lack intercalated discs and do not spontaneously depolarize."
        ),
        HistologySpecimen(
            id = "histo_blood",
            title = "Blood Cells & Capillary Lumen",
            latinName = "Haemocyti",
            arabicName = "خلايا الدم",
            imageRes = R.drawable.img_histology_blood_1797667368429,
            magnification = "1200× SEM-Style",
            system = BodySystem.CARDIOVASCULAR,
            summary = "Specialized fluid connective tissue transporting O₂/CO₂, mediating innate and adaptive immunity, and driving hemostasis.",
            landmarks = listOf(
                "Erythrocytes: biconcave, anucleate discs maximizing hemoglobin diffusion",
                "Leukocytes: nucleated spherical immune defenders with surface microvilli",
                "Platelets (thrombocytes): small cytoplasmic fragments initiating clot plugs",
                "Endothelial capillary lining regulating permeability & vascular tone"
            ),
            clinicalLink = "Biconcave shape lets red blood cells flex through capillaries narrower than their ~7.5 µm diameter."
        ),
        HistologySpecimen(
            id = "histo_epithelium",
            title = "Ciliated Respiratory Epithelium",
            latinName = "Epithelium pseudostratificatum ciliatum",
            arabicName = "النسيج الطلائي المهدب",
            imageRes = R.drawable.img_histology_epithelium_1797667366538,
            magnification = "400× Schematic",
            system = BodySystem.RESPIRATORY,
            summary = "Protective mucosal barrier lining the trachea and bronchi; every cell contacts the basement membrane despite staggered nuclei heights.",
            landmarks = listOf(
                "Motile apical cilia sweeping mucus upward (mucociliary escalator)",
                "Goblet cells secreting mucin to trap inhaled dust and microbes",
                "Basement membrane anchoring epithelium to lamina propria",
                "Underlying capillary bed warming and humidifying inspired air"
            ),
            clinicalLink = "Chronic airway irritation can replace ciliated epithelium with stratified squamous cells (metaplasia)."
        ),
        HistologySpecimen(
            id = "histo_connective",
            title = "Collagen & Elastic Connective Matrix",
            latinName = "Textus connectivus",
            arabicName = "النسيج الضام",
            imageRes = R.drawable.img_histology_connective_1797667366594,
            magnification = "250× Schematic",
            system = BodySystem.INTEGUMENTARY,
            summary = "Structural scaffold combining high-tensile collagen bundles, recoil-capable elastic fibers, and fibroblasts suspended in ground substance.",
            landmarks = listOf(
                "Thick Type I collagen bundles resisting tensile stretch",
                "Fine branching elastic fibers enabling shape recoil after deformation",
                "Spindle-shaped fibroblasts synthesizing extracellular matrix proteins",
                "Hydrated ground substance permitting nutrient and immune diffusion"
            ),
            clinicalLink = "Dense regular orientation defines tendons and ligaments; irregular weaving reinforces dermis and organ capsules."
        )
    )

    val tours: List<AnatomicalTour> = listOf(
        AnatomicalTour(
            id = "tour_cardiac_flow",
            title = "Journey of a Heartbeat",
            subtitle = "Follow blood through the four chambers and valves",
            system = BodySystem.CARDIOVASCULAR,
            durationMinutes = 3,
            stops = listOf(
                TourStop("heart_ra", "1. Right Atrium", "Deoxygenated venous blood enters from superior and inferior venae cavae; the SA node initiates electrical pacing here."),
                TourStop("heart_tricuspid", "2. Tricuspid Valve", "Three cusps open during diastole so blood drops passively and via atrial kick into the right ventricle."),
                TourStop("heart_rv", "3. Right Ventricle", "Contracts gently (~25 mmHg) to drive blood through the pulmonary trunk toward both lungs for oxygenation."),
                TourStop("heart_la", "4. Left Atrium", "Four pulmonary veins deliver freshly oxygenated blood back to the heart into the smooth posterior wall."),
                TourStop("heart_mitral", "5. Mitral (Bicuspid) Valve", "Dual-leaflet valve reinforced by chordae tendineae prevents regurgitation during strong ventricular systole."),
                TourStop("heart_lv", "6. Left Ventricle", "Thickest myocardium (~3× RV) ejects oxygenated blood under ~120 mmHg systolic pressure."),
                TourStop("heart_aorta", "7. Aorta & Arch", "Distributes systemic arterial blood to the coronary, cerebral, thoracic, and abdominal circulations.")
            )
        ),
        AnatomicalTour(
            id = "tour_respiratory_path",
            title = "Pathway of a Breath",
            subtitle = "From nasal cavity down to alveolar gas exchange",
            system = BodySystem.RESPIRATORY,
            durationMinutes = 2,
            stops = listOf(
                TourStop("resp_nasal_pharynx_larynx", "1. Upper Airway & Larynx", "Inspired air is warmed, humidified, and filtered before passing the vocal folds through the glottis.", 7),
                TourStop("resp_bronchi_alveoli", "2. Bronchial Tree & Alveoli", "Trachea branches through ~23 generations to alveolar sacs where O₂ and CO₂ diffuse across thin respiratory membranes.", 7)
            )
        ),
        AnatomicalTour(
            id = "tour_gi_axis",
            title = "Digestive Tract Tour",
            subtitle = "Ingestion, peristalsis, biliary secretion & absorption",
            system = BodySystem.DIGESTIVE,
            durationMinutes = 3,
            stops = listOf(
                TourStop("dig_salivary_mouth", "1. Oral Cavity & Salivary Glands", "Parotid, submandibular, and sublingual glands initiate enzymatic starch digestion and bolus lubrication.", 7),
                TourStop("dig_esophagus", "2. Esophagus", "Peristaltic muscular waves transport the bolus through the posterior mediastinum and diaphragmatic hiatus.", 7),
                TourStop("dig_gallbladder_pancreas", "3. Hepatobiliary & Pancreas", "Concentrated bile emulsifies dietary lipids while pancreatic acini release proteases, lipases, and bicarbonate.", 7),
                TourStop("dig_appendix_rectum", "4. Lower GI & Rectum", "Water and electrolytes are reclaimed across the colon before storage and regulated elimination.", 7)
            )
        ),
        AnatomicalTour(
            id = "tour_neuro_senses",
            title = "Brain, Cord & Special Senses",
            subtitle = "Central integration, reflex pathways, vision & hearing",
            system = BodySystem.NERVOUS,
            durationMinutes = 3,
            stops = listOf(
                TourStop("nerv_cerebellum_brainstem", "1. Cerebellum & Brainstem", "Coordinates balance, fine motor calibration, autonomic respiration, and cranial nerve nuclei III–XII.", 6),
                TourStop("nerv_spinal_peripheral", "2. Spinal Cord & Peripheral Nerves", "Relays ascending sensory and descending corticospinal pathways plus rapid spinal reflex arcs.", 6),
                TourStop("sens_eye", "3. Eye & Retina", "Refracts photons through cornea and lens onto retinal photoreceptors signaling via CN II.", 7),
                TourStop("sens_ear", "4. Inner Ear & Balance", "Ossicles amplify pressure waves into cochlear hair cells while semicircular canals detect angular acceleration.", 7)
            )
        )
    )

    val glossaryTerms: List<GlossaryTerm> = listOf(
        GlossaryTerm("Superior (Cranial)", "Superior", "علوي", "Closer to the head or upper part of a structure.", "The heart is superior to the diaphragm."),
        GlossaryTerm("Inferior (Caudal)", "Inferior", "سفلي", "Away from the head; toward the lower part of the body.", "The liver lies inferior to the right lung."),
        GlossaryTerm("Anterior (Ventral)", "Anterior", "أمامي", "Toward the front surface of the body.", "The sternum is anterior to the heart."),
        GlossaryTerm("Posterior (Dorsal)", "Posterior", "خلفي", "Toward the back surface of the body.", "The esophagus lies posterior to the trachea."),
        GlossaryTerm("Medial", "Medialis", "إنسي / وسطي", "Closer to the midline of the body.", "The nose is medial to the eyes."),
        GlossaryTerm("Lateral", "Lateralis", "وحشي / جانبي", "Farther away from the midline of the body.", "The lungs are lateral to the mediastinum."),
        GlossaryTerm("Proximal", "Proximalis", "قريب", "Closer to the trunk or point of limb attachment.", "The humerus is proximal to the radius."),
        GlossaryTerm("Distal", "Distalis", "بعيد", "Farther from the trunk or point of limb attachment.", "The phalanges are distal to the wrist."),
        GlossaryTerm("Superficial", "Superficialis", "سطحي", "Closer to the skin or body surface.", "The dermis is superficial to deep fascia."),
        GlossaryTerm("Deep", "Profundus", "عميق", "Farther away from the skin surface, toward the interior.", "The heart is deep to the rib cage."),
        GlossaryTerm("Ipsilateral", "Ipsilateralis", "في نفس الجانب", "Located on the same side of the body.", "Right lung and liver are largely ipsilateral."),
        GlossaryTerm("Contralateral", "Contralateralis", "في الجانب المقابل", "Located on the opposite side of the body.", "Motor cortex controls contralateral limbs.")
    )
}
