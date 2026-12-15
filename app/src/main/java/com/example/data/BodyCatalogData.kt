package com.example.data

import com.example.model.AnatomicalName
import com.example.model.AnatomySceneMode
import com.example.model.AnatomyStructure
import com.example.model.BodySystem
import com.example.model.LocalizedText
import com.example.model.StructureCategory

object BodyCatalogData {
    val structures: List<AnatomyStructure> = listOf(
        // ================= SKELETAL SYSTEM (BONES) =================
        AnatomyStructure(
            id = "bone_cranium",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Cranium (Skull)",
                latin = "Cranium",
                arabic = "الجمجمة",
                japanese = "頭蓋骨",
                chinese = "颅骨",
                spanish = "Cráneo",
                french = "Crâne",
                german = "Schädel"
            ),
            summary = LocalizedText(
                en = "Bony framework of the head formed by 22 fused cranial and facial bones protecting the brain.",
                ar = "الهيكل العظمي للرأس المكون من ٢٢ عظمة تحمي الدماغ وتدعم الوجه.",
                ja = "脳を保護し顔面の骨格を形成する22個の骨からなる頭部の骨格です。",
                zh = "由22块颅骨和面骨组成的头部骨性支架，保护大脑并支撑面部。",
                es = "Estructura ósea de la cabeza formada por 22 huesos que protegen el encéfalo.",
                fr = "Charpente osseuse de la tête protégeant l'encéphale et soutenant la face.",
                de = "Knöcherne Kapsel des Kopfes aus 22 Knochen zum Schutz des Gehirns."
            ),
            functionNote = LocalizedText(
                en = "Encases the cerebrum, cerebellum, brainstem, and sensory organs.",
                ar = "يحيط بالمخ والمخيخ وجذع الدماغ وأعضاء الحواس.",
                ja = "大脳・小脳・脳幹および感覚器を保護します。",
                zh = "包裹并保护大脑、小脑、脑干及感觉器官。",
                es = "Protege el cerebro, cerebelo, tronco encefálico y órganos sensoriales.",
                fr = "Protège le cerveau, le cervelet, le tronc cérébral et les organes des sens.",
                de = "Schützt Großhirn, Kleinhirn, Hirnstamm und Sinnesorgane."
            ),
            clinicalFact = "22 Bones • Sutures: Coronal, Sagittal, Lambdoid",
            anchorX = 0f, anchorY = 1.50f, anchorZ = 0.04f,
            explodeY = 0.25f,
            accentHex = 0xFFE2E8F0L
        ),
        AnatomyStructure(
            id = "bone_mandible",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Mandible",
                latin = "Mandibula",
                arabic = "الفك السفلي",
                japanese = "下顎骨",
                chinese = "下颌骨",
                spanish = "Mandíbula",
                french = "Mandibule",
                german = "Unterkiefer"
            ),
            summary = LocalizedText(
                en = "The largest, strongest, and only movable bone of the human facial skeleton.",
                ar = "أكبر وأقوى عظمة في الوجه والعظمة الوحيدة المتحركة في الجمجمة.",
                ja = "顔面頭蓋の中で最大かつ唯一の可動性を持つ骨です。",
                zh = "面部骨骼中最大、最坚固且唯一可活动的骨。",
                es = "El hueso más grande, fuerte y único móvil del esqueleto facial.",
                fr = "Le plus grand et unique os mobile du squelette facial.",
                de = "Größter, stärkster und einziger beweglicher Knochen des Gesichtsschädels."
            ),
            functionNote = LocalizedText(
                en = "Articulates at the temporomandibular joint (TMJ) for mastication and speech.",
                ar = "يتمفصل عند المفصل الصدغي الفكي للمضغ والنطق.",
                ja = "顎関節で頭蓋と連結し、咀嚼と発声を担います。",
                zh = "通过颞下颌关节活动，完成咀嚼和言语功能。",
                es = "Se articula en la ATM para la masticación y el habla.",
                fr = "S'articule à l'ATM pour la mastication et la phonation.",
                de = "Bildet das Kiefergelenk für Kauen und Sprechen."
            ),
            clinicalFact = "Temporomandibular joint (TMJ) • Holds lower dentition",
            anchorX = 0f, anchorY = 1.32f, anchorZ = 0.11f,
            explodeY = 0.16f, explodeZ = 0.12f,
            accentHex = 0xFFCBD5E1L
        ),
        AnatomyStructure(
            id = "bone_spine",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Vertebral Column (Spine)",
                latin = "Columna vertebralis",
                arabic = "العمود الفقري",
                japanese = "脊柱 (背骨)",
                chinese = "脊柱",
                spanish = "Columna vertebral",
                french = "Colonne vertébrale",
                german = "Wirbelsäule"
            ),
            summary = LocalizedText(
                en = "Segmented axial column of 33 vertebrae supporting posture and shielding the spinal cord.",
                ar = "محور عظمي مرن يتكون من ٣٣ فقرة يدعم القوام ويحمي الحبل الشوكي.",
                ja = "姿勢を支え脊髄を保護する33個の椎骨からなる体軸骨格です。",
                zh = "由33块椎骨构成的中轴支柱，支撑躯干并保护脊髓。",
                es = "Eje óseo segmentado de 33 vértebras que protege la médula espinal.",
                fr = "Axe osseux de 33 vertèbres soutenant le tronc et protégeant la moelle épinière.",
                de = "Segmentierte Achse aus 33 Wirbeln zum Schutz des Rückenmarks."
            ),
            functionNote = LocalizedText(
                en = "Divided into 7 Cervical, 12 Thoracic, 5 Lumbar, 5 Sacral (fused), and 4 Coccygeal vertebrae.",
                ar = "ينقسم إلى ٧ عنقية و١٢ صدرية و٥ قطنية و٥ عجزية و٤ عصعصية.",
                ja = "頚椎7・胸椎12・腰椎5・仙椎5・尾椎4から構成されます。",
                zh = "分为7块颈椎、12块胸椎、5块腰椎、5块骶椎及4块尾椎。",
                es = "7 cervicales, 12 torácicas, 5 lumbares, sacro y cóccix.",
                fr = "7 cervicales, 12 thoraciques, 5 lombaires, sacrum et coccyx.",
                de = "7 Hals-, 12 Brust-, 5 Lenden-, 5 Kreuz- und 4 Steißwirbel."
            ),
            clinicalFact = "33 Vertebrae • Intervertebral fibrocartilage discs",
            anchorX = 0f, anchorY = 0.56f, anchorZ = -0.16f,
            explodeZ = -0.26f,
            accentHex = 0xFFE2E8F0L
        ),
        AnatomyStructure(
            id = "bone_clavicle",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Clavicle (Collarbone)",
                latin = "Clavicula",
                arabic = "عظمة الترقوة",
                japanese = "鎖骨",
                chinese = "锁骨",
                spanish = "Clavícula",
                french = "Clavicule",
                german = "Schlüsselbein"
            ),
            summary = LocalizedText(
                en = "S-shaped strut connecting the sternum to the scapula to brace the shoulder joint laterally.",
                ar = "عظمة على شكل حرف S تربط القص بلوح الكتف وتدعم حركة الذراع.",
                ja = "胸骨と肩甲骨を結び、肩関節を外側に支持するS字状の骨です。",
                zh = "呈S形的横行长骨，连接胸骨与肩胛骨并支撑肩关节。",
                es = "Hueso en forma de S que conecta el esternón con la escápula.",
                fr = "Os en S reliant le sternum à la scapula pour maintenir l'épaule.",
                de = "S-förmiger Knochen zwischen Brustbein und Schulterblatt."
            ),
            functionNote = LocalizedText(
                en = "Transmits mechanical forces from the upper limb to the axial skeleton.",
                ar = "تنقل القوى الميكانيكية من الطرف العلوي إلى الهيكل المحوري.",
                ja = "上肢からの力を体軸骨格へ伝達します。",
                zh = "将上肢的力学负荷传导至中轴骨骼。",
                es = "Transmite fuerzas del miembro superior al esqueleto axial.",
                fr = "Transmet les forces du membre supérieur au squelette axial.",
                de = "Überträgt Kräfte des Arms auf das Rumpfskelett."
            ),
            clinicalFact = "First bone to ossify in the embryo (week 5–6)",
            anchorX = 0.24f, anchorY = 1.07f, anchorZ = 0.11f,
            explodeY = 0.14f, explodeZ = 0.12f,
            accentHex = 0xFFE2E8F0L
        ),
        AnatomyStructure(
            id = "bone_sternum",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Sternum (Breastbone)",
                latin = "Sternum",
                arabic = "عظمة القص",
                japanese = "胸骨",
                chinese = "胸骨",
                spanish = "Esternón",
                french = "Sternum",
                german = "Brustbein"
            ),
            summary = LocalizedText(
                en = "Flat midline thoracic bone shielding the heart and anchoring the anterior rib cage.",
                ar = "عظمة مسطحة في منتصف الصدر تحمي القلب وتتصل بها الأضلاع الأمامية.",
                ja = "胸部正中に位置し、心臓を保護して肋骨を前方で固定する扁平骨です。",
                zh = "位于胸前壁正中的扁骨，保护心脏并连接两侧肋软骨。",
                es = "Hueso plano central del tórax que protege el corazón y une las costillas.",
                fr = "Os plat médian du thorax protégeant le cœur et unissant les côtes.",
                de = "Flacher Knochen in der Brustmitte zum Schutz des Herzens."
            ),
            functionNote = LocalizedText(
                en = "Consists of manubrium, body (gladiolus), and xiphoid process.",
                ar = "يتكون من قبضة القص والجسم والزائدة الخنجرية.",
                ja = "胸骨柄・胸骨体・剣状突起の3部からなります。",
                zh = "由胸骨柄、胸骨体和剑突三部分构成。",
                es = "Formado por manubrio, cuerpo y apófisis xifoides.",
                fr = "Composé du manubrium, du corps et du processus xiphoïde.",
                de = "Besteht aus Manubrium, Corpus sterni und Schwertfortsatz."
            ),
            clinicalFact = "Sternal angle (Louis) marks 2nd rib & T4/T5 disc",
            anchorX = 0f, anchorY = 0.84f, anchorZ = 0.21f,
            explodeZ = 0.28f,
            accentHex = 0xFFE2E8F0L
        ),
        AnatomyStructure(
            id = "bone_ribs",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Rib Cage (Thoracic Cage)",
                latin = "Cavea thoracis (Costae)",
                arabic = "القفص الصدري (الأضلاع)",
                japanese = "胸郭 (肋骨)",
                chinese = "胸廓 (肋骨)",
                spanish = "Caja torácica (Costillas)",
                french = "Cage thoracique (Côtes)",
                german = "Brustkorb (Rippen)"
            ),
            summary = LocalizedText(
                en = "12 pairs of curved ribs enclosing the heart and lungs while expanding during inhalation.",
                ar = "١٢ زوجاً من الأضلاع المقوسة تحيط بالقلب والرئتين وتتسع أثناء الشهيق.",
                ja = "心臓と肺を囲み、呼吸に合わせて拡張・収縮する12対の湾曲した肋骨です。",
                zh = "由12对弯曲肋骨组成，保护心肺并随呼吸运动扩张。",
                es = "12 pares de costillas curvas que protegen corazón y pulmones.",
                fr = "12 paires de côtes protégeant le cœur et les poumons.",
                de = "12 Rippenpaare zum Schutz von Herz und Lunge bei der Atmung."
            ),
            functionNote = LocalizedText(
                en = "True ribs (1–7), false ribs (8–10), and floating ribs (11–12).",
                ar = "تضم أضلاعاً حقيقية (١–٧) وكاذبة (٨–١٠) وعائمة (١١–١٢).",
                ja = "真肋（1〜7）、仮肋（8〜10）、浮遊肋（11〜12）に分類されます。",
                zh = "包括真肋（1-7对）、假肋（8-10对）和浮肋（11-12对）。",
                es = "Costillas verdaderas (1–7), falsas (8–10) y flotantes (11–12).",
                fr = "Vraies côtes (1–7), fausses côtes (8–10) et côtes flottantes (11–12).",
                de = "Echte Rippen (1–7), falsche Rippen (8–10) und freie Rippen (11–12)."
            ),
            clinicalFact = "24 Ribs total • Protects thoracic viscera",
            anchorX = -0.28f, anchorY = 0.76f, anchorZ = 0.14f,
            explodeX = -0.14f, explodeZ = 0.16f,
            accentHex = 0xFFE2E8F0L
        ),
        AnatomyStructure(
            id = "bone_scapula",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Scapula (Shoulder Blade)",
                latin = "Scapula",
                arabic = "عظمة لوح الكتف",
                japanese = "肩甲骨",
                chinese = "肩胛骨",
                spanish = "Escápula (Omóplato)",
                french = "Scapula (Omoplate)",
                german = "Schulterblatt"
            ),
            summary = LocalizedText(
                en = "Triangular flat dorsal bone providing attachment for rotator cuff muscles and glenoid socket.",
                ar = "عظمة مثلثة مسطحة في أعلى الظهر ترتكز عليها عضلات الكتف وتشكل تجويف المفصل.",
                ja = "背面上部にある三角形の扁平骨で、肩関節の関節窩を形成します。",
                zh = "位于背面上外侧的三角形扁骨，构成肩关节盂并附着肩袖肌群。",
                es = "Hueso triangular dorsal que forma la cavidad glenoidea del hombro.",
                fr = "Os plat triangulaire dorsal formant la cavité glénoïde de l'épaule.",
                de = "Dreieckiger Rückenknochen, der die Schultergelenkpfanne bildet."
            ),
            functionNote = LocalizedText(
                en = "Enables wide multi-planar shoulder elevation, protraction, and rotation.",
                ar = "تمنح مفصل الكتف مدى حركة واسعاً في جميع الاتجاهات.",
                ja = "肩の挙上・回旋など広範な可動域を可能にします。",
                zh = "赋予肩关节大范围的上举、外展与旋转活动度。",
                es = "Permite la amplia movilidad del complejo del hombro.",
                fr = "Permet la grande mobilité multidirectionnelle de l'épaule.",
                de = "Ermöglicht den großen Bewegungsumfang des Schultergürtels."
            ),
            clinicalFact = "Glenoid cavity • Acromion & Coracoid process",
            anchorX = -0.26f, anchorY = 0.88f, anchorZ = -0.18f,
            explodeX = -0.14f, explodeZ = -0.22f,
            accentHex = 0xFFCBD5E1L
        ),
        AnatomyStructure(
            id = "bone_humerus",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Humerus",
                latin = "Humerus",
                arabic = "عظمة العضد",
                japanese = "上腕骨",
                chinese = "肱骨",
                spanish = "Húmero",
                french = "Humérus",
                german = "Oberarmknochen"
            ),
            summary = LocalizedText(
                en = "Long bone of the upper arm extending from the shoulder joint to the elbow.",
                ar = "العظمة الطويلة للذراع العلوي الممتدة من مفصل الكتف إلى المرفق.",
                ja = "肩関節から肘関節まで伸びる上腕の長骨です。",
                zh = "上臂的长骨，上接肩关节，下连肘关节。",
                es = "Hueso largo del brazo que se extiende del hombro al codo.",
                fr = "Os long du bras s'étendant de l'épaule au coude.",
                de = "Langer Röhrenknochen des Oberarms zwischen Schulter und Ellbogen."
            ),
            functionNote = LocalizedText(
                en = "Serves as lever for deltoid, biceps, and triceps muscles.",
                ar = "تعمل كرافعة لعضلات الدالية والعضلة ذات الرأسين وثلاثية الرؤوس.",
                ja = "三角筋・上腕二頭筋・上腕三頭筋の付着部・てことして機能します。",
                zh = "为三角肌、肱二头肌和肱三头肌提供力学杠杆。",
                es = "Actúa como palanca para deltoides, bíceps y tríceps.",
                fr = "Sert de levier pour le deltoïde, le biceps et le triceps.",
                de = "Dient als Hebel für Deltoid-, Bizeps- und Trizepsmuskel."
            ),
            clinicalFact = "Proximal head • Distal trochlea & capitulum",
            anchorX = 0.50f, anchorY = 0.72f, anchorZ = 0.0f,
            explodeX = 0.24f,
            accentHex = 0xFFE2E8F0L
        ),
        AnatomyStructure(
            id = "bone_forearm",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Radius & Ulna",
                latin = "Radius et Ulna",
                arabic = "الكعبرة والزند",
                japanese = "橈骨・尺骨",
                chinese = "桡骨与尺骨",
                spanish = "Radio y Cúbito",
                french = "Radius et Ulna",
                german = "Speiche und Elle"
            ),
            summary = LocalizedText(
                en = "Paired forearm bones enabling pronation and supination rotation of the wrist and hand.",
                ar = "عظمتا الساعد المزدوجتان اللتان تمكّنان المعصم واليد من الدوران والانثناء.",
                ja = "手首と手の回内・回外運動を可能にする前腕の2本の長骨です。",
                zh = "构成前臂的双骨，配合旋转实现手腕与手掌的旋前和旋后。",
                es = "Huesos pares del antebrazo que permiten pronación y supinación.",
                fr = "Os pairs de l'avant-bras permettant la prono-supination de la main.",
                de = "Beide Unterarmknochen, die Umwendbewegungen der Hand ermöglichen."
            ),
            functionNote = LocalizedText(
                en = "Radius sits laterally (thumb side); ulna sits medially forming the olecranon elbow tip.",
                ar = "تقع الكعبرة في الجهة الوحشية (الإبهام) والزند في الجهة الإنسية.",
                ja = "橈骨は母指側、尺骨は小指側に位置し肘頭を形成します。",
                zh = "桡骨位于外侧（拇指侧），尺骨位于内侧并形成鹰嘴。",
                es = "El radio es lateral (pulgar) y el cúbito es medial.",
                fr = "Le radius est latéral (pouce) et l'ulna est médial.",
                de = "Speiche daumenseitig (lateral), Elle kleinfingerseitig (medial)."
            ),
            clinicalFact = "Connected by interosseous membrane",
            anchorX = 0.62f, anchorY = 0.24f, anchorZ = 0.06f,
            explodeX = 0.28f,
            accentHex = 0xFFE2E8F0L
        ),
        AnatomyStructure(
            id = "bone_pelvis",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Pelvis (Pelvic Girdle)",
                latin = "Pelvis (Os coxae)",
                arabic = "عظم الحوض",
                japanese = "骨盤",
                chinese = "骨盆",
                spanish = "Pelvis",
                french = "Bassin (Pelvis)",
                german = "Becken"
            ),
            summary = LocalizedText(
                en = "Basin-shaped ring of ilium, ischium, pubis, and sacrum transferring upper body weight to legs.",
                ar = "حلقة عظمية متينة تنقل وزن الجزء العلوي من الجسم إلى الطرفين السفليين وتحمي أحشاء الحوض.",
                ja = "上半身の体重を下肢に伝え、骨盤内臓器を保護する環状骨格です。",
                zh = "由髋骨和骶骨组成的骨环，将上身重量传导至双下肢并保护盆腔脏器。",
                es = "Anillo óseo que transfiere el peso corporal a las piernas.",
                fr = "Ceinture osseuse transmettant le poids du tronc aux membres inférieurs.",
                de = "Knöcherner Ring, der das Körpergewicht auf die Beine überträgt."
            ),
            functionNote = LocalizedText(
                en = "Houses the acetabulum hip sockets where both femoral heads articulate.",
                ar = "يحتوي على الحق الوركي حيث يتمفصل رأس عظمة الفخذ.",
                ja = "大腿骨頭がはまる寛骨臼（股関節ソケット）を形成します。",
                zh = "两侧髋臼与股骨头构成稳定的髋关节。",
                es = "Forma los acetábulos donde se articulan las cabezas femorales.",
                fr = "Forme les acétabulums accueillant les têtes fémorales.",
                de = "Bildet die Hüftpfannen (Acetabulum) für die Oberschenkelköpfe."
            ),
            clinicalFact = "Fused Ilium, Ischium, Pubis + Sacrum",
            anchorX = 0f, anchorY = 0.06f, anchorZ = 0.06f,
            explodeZ = 0.14f,
            accentHex = 0xFFE2E8F0L
        ),
        AnatomyStructure(
            id = "bone_femur",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Femur (Thigh Bone)",
                latin = "Os femoris",
                arabic = "عظمة الفخذ",
                japanese = "大腿骨",
                chinese = "股骨",
                spanish = "Fémur",
                french = "Fémur",
                german = "Oberschenkelknochen"
            ),
            summary = LocalizedText(
                en = "Longest, heaviest, and strongest bone in the human body spanning hip to knee.",
                ar = "أطول وأثقل وأقوى عظمة في جسم الإنسان، تمتد من الورك إلى الركبة.",
                ja = "人体で最も長く、重く、強靭な骨で、股関節から膝までを結びます。",
                zh = "人体最长、最重、最坚硬的骨，连接髋关节与膝关节。",
                es = "El hueso más largo, pesado y fuerte del cuerpo humano.",
                fr = "L'os le plus long, le plus lourd et le plus solide du corps humain.",
                de = "Längster, schwerster und stärkster Knochen des menschlichen Körpers."
            ),
            functionNote = LocalizedText(
                en = "Supports full upright locomotion and resists forces over 10x body weight.",
                ar = "تتحمل المشي والجري وتقاوم قوى تفوق وزن الجسم بأضعاف.",
                ja = "直立歩行を支え、体重の数倍以上の荷重に耐えます。",
                zh = "支撑直立行走与跑跳，可承受数倍于体重的力学负荷。",
                es = "Soporta la marcha bípeda y grandes cargas mecánicas.",
                fr = "Supporte la bipédie et d'importantes contraintes mécaniques.",
                de = "Trägt den aufrechten Gang und enorme Belastungskräfte."
            ),
            clinicalFact = "~25% of total height • Femoral head, neck, condyles",
            anchorX = 0.24f, anchorY = -0.45f, anchorZ = 0.03f,
            explodeX = 0.16f,
            accentHex = 0xFFE2E8F0L
        ),
        AnatomyStructure(
            id = "bone_patella",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Patella (Kneecap)",
                latin = "Patella",
                arabic = "عظمة الرضفة (صابونة الركبة)",
                japanese = "膝蓋骨",
                chinese = "髌骨",
                spanish = "Rótula",
                french = "Patella (Rotule)",
                german = "Kniescheibe"
            ),
            summary = LocalizedText(
                en = "Triangular sesamoid bone embedded in the quadriceps tendon protecting the anterior knee.",
                ar = "عظمة سمسمية مثلثة مغروسة في وتر العضلة الرباعية تحمي مفصل الركبة من الأمام.",
                ja = "大腿四頭筋腱の中に埋もれた最大の種子骨で、膝関節前面を保護します。",
                zh = "嵌于股四头肌腱内的最大籽骨，保护膝关节前方。",
                es = "Hueso sesamoideo triangular que protege la articulación de la rodilla.",
                fr = "Os sésamoïde triangulaire protégeant la face antérieure du genou.",
                de = "Dreieckiges Sesambein zum Schutz des vorderen Kniegelenks."
            ),
            functionNote = LocalizedText(
                en = "Increases quadriceps mechanical leverage by ~30% during knee extension.",
                ar = "تزيد الكفاءة الميكانيكية للعضلة الرباعية بنحو ٣٠٪ عند مد الركبة.",
                ja = "膝伸展時の大腿四頭筋のてこ比を約30%高めます。",
                zh = "在伸膝时使股四头肌力臂增加约30%。",
                es = "Aumenta el brazo de palanca del cuádriceps en un 30%.",
                fr = "Augmente le bras de levier du quadriceps d'environ 30%.",
                de = "Erhöht die Hebelwirkung des Quadrizeps um ca. 30 %."
            ),
            clinicalFact = "Largest sesamoid bone in the body",
            anchorX = 0.23f, anchorY = -0.84f, anchorZ = 0.11f,
            explodeX = 0.12f, explodeZ = 0.16f,
            accentHex = 0xFFE2E8F0L
        ),
        AnatomyStructure(
            id = "bone_tibia",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Tibia & Fibula",
                latin = "Tibia et Fibula",
                arabic = "الظنبوب والشظية",
                japanese = "脛骨・腓骨",
                chinese = "胫骨与腓骨",
                spanish = "Tibia y Peroné",
                french = "Tibia et Fibula",
                german = "Schienbein und Wadenbein"
            ),
            summary = LocalizedText(
                en = "Paired lower leg bones: the thick medial tibia bears weight while the slender fibula stabilizes the ankle.",
                ar = "عظمتا الساق السفلي؛ الظنبوب السميك يحمل الوزن والشظية النحيلة تثبت الكاحل.",
                ja = "体重を支える太い脛骨と、足関節を安定させる細い腓骨の対です。",
                zh = "小腿双骨：粗壮的胫骨承担体重，细长的腓骨协助稳定踝关节。",
                es = "Huesos de la pierna: la tibia soporta peso y el peroné estabiliza el tobillo.",
                fr = "Os de la jambe : le tibia porte le poids et la fibula stabilise la cheville.",
                de = "Unterschenkelknochen: Schienbein trägt Last, Wadenbein stabilisiert das Sprunggelenk."
            ),
            functionNote = LocalizedText(
                en = "Form the medial and lateral malleoli gripping the talus at the ankle joint.",
                ar = "يشكلان الكعبين الإنسي والوحشي لتثبيت مفصل الكاحل.",
                ja = "内果と外果を形成し、距骨を挟んで足関節を作ります。",
                zh = "下端形成内踝与外踝，共同夹持距骨构成踝关节。",
                es = "Forman los maléolos medial y lateral del tobillo.",
                fr = "Forment les malléoles médiale et latérale de la cheville.",
                de = "Bilden Innen- und Außenknöchel am oberen Sprunggelenk."
            ),
            clinicalFact = "Tibia bears ~85% of lower-leg axial load",
            anchorX = 0.22f, anchorY = -1.24f, anchorZ = 0.02f,
            explodeX = 0.14f,
            accentHex = 0xFFE2E8F0L
        ),
        AnatomyStructure(
            id = "bone_hand_foot",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            name = AnatomicalName(
                english = "Hand & Foot Bones",
                latin = "Ossa manus et pedis",
                arabic = "عظام اليد والقدم",
                japanese = "手骨・足骨",
                chinese = "手骨与足骨",
                spanish = "Huesos de mano y pie",
                french = "Os de la main et du pied",
                german = "Hand- und Fußknochen"
            ),
            summary = LocalizedText(
                en = "106 total distal bones (carpals, metacarpals, tarsals, metatarsals, phalanges) powering dexterity and gait.",
                ar = "١٠٦ عظمات دقيقة في اليدين والقدمين تمنح البراعة الحركية والتوازن أثناء المشي.",
                ja = "手と足を合わせた106個の骨が精緻な把持動作と二足歩行を可能にします。",
                zh = "手与足共106块精细骨（腕骨、掌骨、跗骨、跖骨、指/趾骨），实现灵巧抓握与步态平衡。",
                es = "106 huesos distales que permiten la destreza manual y el apoyo plantar.",
                fr = "106 os distaux assurant préhension fine et propulsion du pied.",
                de = "106 Knochen in Händen und Füßen für Feinmotorik und Gang."
            ),
            functionNote = LocalizedText(
                en = "Accounts for more than half of all 206 bones in the adult human skeleton.",
                ar = "تمثل أكثر من نصف عظام الهيكل العظمي البالغ (٢٠٦ عظمة).",
                ja = "成人の全206個の骨のうち半数以上を占めます。",
                zh = "占成人全身206块骨骼总数的一半以上。",
                es = "Representan más de la mitad de los 206 huesos del esqueleto adulto.",
                fr = "Représentent plus de la moitié des 206 os du squelette adulte.",
                de = "Stellen über die Hälfte der 206 Knochen des Erwachsenen."
            ),
            clinicalFact = "27 bones per hand • 26 bones per foot",
            anchorX = 0.68f, anchorY = -0.10f, anchorZ = 0.08f,
            explodeX = 0.30f,
            accentHex = 0xFFCBD5E1L
        ),

        // ================= MUSCULAR SYSTEM (MUSCLES) =================
        AnatomyStructure(
            id = "mus_scm",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.MUSCULAR,
            category = StructureCategory.MUSCLE,
            name = AnatomicalName(
                english = "Sternocleidomastoid",
                latin = "Musculus sternocleidomastoideus",
                arabic = "العضلة القصية الترقوية الخشائية",
                japanese = "胸鎖乳突筋",
                chinese = "胸锁乳突肌",
                spanish = "Esternocleidomastoideo",
                french = "Muscle sterno-cléido-mastoïdien",
                german = "Kopfwender"
            ),
            summary = LocalizedText(
                en = "Paired diagonal neck muscle rotating and flexing the head from sternum/clavicle to mastoid.",
                ar = "عضلة مائلة مزدوجة في العنق مسؤولة عن تدوير الرأس وثنيه للأمام.",
                ja = "胸骨・鎖骨から乳様突起へ走り、頭部の回旋と屈曲を行う首の筋肉です。",
                zh = "连接胸锁与乳突的斜行颈肌，负责头颈旋转与前屈。",
                es = "Músculo par del cuello que rota y flexiona la cabeza.",
                fr = "Muscle pair du cou permettant la rotation et la flexion de la tête.",
                de = "Paariger Halsmuskel zum Drehen und Neigen des Kopfes."
            ),
            functionNote = LocalizedText(
                en = "Innervated by the spinal accessory nerve (Cranial Nerve XI).",
                ar = "تُعصّب بالعصب الإضافي الشوكي (العصب القحفي الحادي عشر).",
                ja = "副神経（第11脳神経）によって支配されます。",
                zh = "受副神经（第11对脑神经）支配。",
                es = "Inervado por el nervio accesorio (XI par craneal).",
                fr = "Innervé par le nerf accessoire (XIe paire crânienne).",
                de = "Innerviert durch den Nervus accessorius (XI)."
            ),
            clinicalFact = "Action: Contralateral rotation & ipsilateral flexion",
            anchorX = -0.10f, anchorY = 1.18f, anchorZ = 0.08f,
            explodeX = -0.10f, explodeZ = 0.14f,
            accentHex = 0xFFFB7185L
        ),
        AnatomyStructure(
            id = "mus_deltoid",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.MUSCULAR,
            category = StructureCategory.MUSCLE,
            name = AnatomicalName(
                english = "Deltoid",
                latin = "Musculus deltoideus",
                arabic = "العضلة الدالية (الكتف)",
                japanese = "三角筋",
                chinese = "三角肌",
                spanish = "Deltoides",
                french = "Muscle deltoïde",
                german = "Deltamuskel"
            ),
            summary = LocalizedText(
                en = "Triangular three-headed shoulder muscle giving the shoulder its rounded contour.",
                ar = "عضلة مثلثة ذات ثلاثة رؤوس تغلف مفصل الكتف وتمنحه استدارته.",
                ja = "肩関節を覆い、前・中・後部の3つの線維束からなる三角形の筋肉です。",
                zh = "覆盖肩关节的三角形三头肌肉，使肩部呈现圆润轮廓。",
                es = "Músculo triangular de tres porciones que forma el contorno del hombro.",
                fr = "Muscle triangulaire à trois faisceaux formant le galbe de l'épaule.",
                de = "Dreiköpfiger Schultermuskel, der die Schulter rund formt."
            ),
            functionNote = LocalizedText(
                en = "Prime mover of arm abduction beyond 15 degrees via the axillary nerve.",
                ar = "العضلة الأساسية لرفع الذراع جانبياً (التبعيد) بتعصيب من العصب الإبطي.",
                ja = "腋窩神経支配で上腕の外転・屈曲・伸展を担います。",
                zh = "由腋神经支配，是上臂外展（超过15度）的主动肌。",
                es = "Abductor principal del brazo, inervado por el nervio axilar.",
                fr = "Principal abducteur du bras, innervé par le nerf axillaire.",
                de = "Hauptabduktor des Arms über den Nervus axillaris."
            ),
            clinicalFact = "Anterior, Lateral, Posterior heads • Axillary nerve (C5–C6)",
            anchorX = -0.46f, anchorY = 0.98f, anchorZ = 0.04f,
            explodeX = -0.26f, explodeY = 0.10f,
            accentHex = 0xFFF43F5EL
        ),
        AnatomyStructure(
            id = "mus_pectoralis",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.MUSCULAR,
            category = StructureCategory.MUSCLE,
            name = AnatomicalName(
                english = "Pectoralis Major",
                latin = "Musculus pectoralis major",
                arabic = "العضلة الصدرية الكبرى",
                japanese = "大胸筋",
                chinese = "胸大肌",
                spanish = "Pectoral mayor",
                french = "Grand pectoral",
                german = "Großer Brustmuskel"
            ),
            summary = LocalizedText(
                en = "Thick fan-shaped chest muscle converging onto the humerus to adduct and medially rotate the arm.",
                ar = "عضلة صدرية مروحية سميكة تقرّب الذراع نحو الجسم وتديره للداخل.",
                ja = "胸骨・鎖骨から上腕骨に広がる扇状の厚い胸部筋です。",
                zh = "呈扇形覆盖前胸壁的厚大肌肉，使上臂内收、内旋和前屈。",
                es = "Músculo en abanico del tórax que aduce y rota medialmente el brazo.",
                fr = "Muscle épais en éventail assurant l'adduction et la rotation médiale du bras.",
                de = "Fächerförmiger Brustmuskel zur Adduktion und Innenrotation des Arms."
            ),
            functionNote = LocalizedText(
                en = "Clavicular and sternocostal heads act together during horizontal pushing.",
                ar = "يعمل رأسها الترقوي والقصي معاً أثناء الدفع الأمامي.",
                ja = "鎖骨部と胸肋部が協調して腕の前方押し出しを行います。",
                zh = "锁骨部与胸肋部协同发力完成水平推举动作。",
                es = "Sus cabezas clavicular y esternocostal actúan al empujar.",
                fr = "Ses chefs claviculaire et sterno-costal agissent lors de la poussée.",
                de = "Klavikular- und Sternokostalteil wirken beim Drücken zusammen."
            ),
            clinicalFact = "Medial & lateral pectoral nerves",
            anchorX = -0.20f, anchorY = 0.88f, anchorZ = 0.24f,
            explodeX = -0.12f, explodeZ = 0.28f,
            accentHex = 0xFFE11D48L
        ),
        AnatomyStructure(
            id = "mus_abs",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.MUSCULAR,
            category = StructureCategory.MUSCLE,
            name = AnatomicalName(
                english = "Rectus Abdominis",
                latin = "Musculus rectus abdominis",
                arabic = "العضلة البطنية المستقيمة",
                japanese = "腹直筋",
                chinese = "腹直肌",
                spanish = "Recto abdominal",
                french = "Grand droit de l'abdomen",
                german = "Gerader Bauchmuskel"
            ),
            summary = LocalizedText(
                en = "Long segmented strap muscle along the anterior abdomen separated by tendinous intersections.",
                ar = "عضلة شريطية طويلة مقسمة على طول جدار البطن الأمامي وتثني الجذع للأمام.",
                ja = "白線と腱画によって区切られた腹壁前面の細長い筋肉です。",
                zh = "位于腹前壁正中两侧、被腱划分隔成长条状的核心肌群。",
                es = "Músculo largo segmentado del abdomen anterior que flexiona el tronco.",
                fr = "Muscle long segmenté de l'abdomen fléchissant le tronc.",
                de = "Langer, durch Zwischensehnen segmentierter Bauchmuskel."
            ),
            functionNote = LocalizedText(
                en = "Flexes the lumbar spine, stabilizes the pelvis, and assists forced expiration.",
                ar = "يثني العمود الفقري القطني ويثبت الحوض ويساعد في الزفير القسري.",
                ja = "体幹の前屈、骨盤の安定、強制呼気を助けます。",
                zh = "使脊柱前屈、稳定骨盆并辅助用力呼气。",
                es = "Flexiona la columna lumbar y estabiliza la pelvis.",
                fr = "Fléchit le rachis lombaire et stabilise le bassin.",
                de = "Beugt die Lendenwirbelsäule und stabilisiert das Becken."
            ),
            clinicalFact = "Linea alba midline • Thoracoabdominal nerves T7–T11",
            anchorX = 0.09f, anchorY = 0.36f, anchorZ = 0.22f,
            explodeZ = 0.28f,
            accentHex = 0xFFFB7185L
        ),
        AnatomyStructure(
            id = "mus_oblique",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.MUSCULAR,
            category = StructureCategory.MUSCLE,
            name = AnatomicalName(
                english = "External Oblique",
                latin = "Musculus obliquus externus abdominis",
                arabic = "العضلة المائلة البطنية الخارجية",
                japanese = "外腹斜筋",
                chinese = "腹外斜肌",
                spanish = "Oblicuo externo",
                french = "Oblique externe",
                german = "Äußerer schräger Bauchmuskel"
            ),
            summary = LocalizedText(
                en = "Broad superficial lateral abdominal muscle enabling torso twisting and lateral flexion.",
                ar = "عضلة جانبية عريضة في جدار البطن تتيح التواء الجذع وانثناءه الجانبي.",
                ja = "体幹の回旋と側屈を担う側腹部の広い表層筋です。",
                zh = "位于侧腹部的宽阔浅层肌，负责躯干旋转与侧屈。",
                es = "Músculo lateral del abdomen que permite la rotación del torso.",
                fr = "Muscle latéral superficiel assurant la rotation du tronc.",
                de = "Breiter seitlicher Bauchmuskel für Rumpfdrehung und Seitneigung."
            ),
            functionNote = LocalizedText(
                en = "Compresses abdominal viscera and forms the inguinal ligament inferiorly.",
                ar = "يضغط أحشاء البطن ويشكل الرباط الإربي في الأسفل.",
                ja = "腹圧を高め、下縁で鼠径靭帯を形成します。",
                zh = "维持腹内压，下缘形成腹股沟韧带。",
                es = "Comprime las vísceras y forma el ligamento inguinal.",
                fr = "Comprime les viscères et forme le ligament inguinal.",
                de = "Erhöht den Bauchdruck und bildet das Leistenband."
            ),
            clinicalFact = "Fibers run inferomedially ('hands in pockets')",
            anchorX = -0.26f, anchorY = 0.34f, anchorZ = 0.14f,
            explodeX = -0.22f, explodeZ = 0.18f,
            accentHex = 0xFFF43F5EL
        ),
        AnatomyStructure(
            id = "mus_biceps",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.MUSCULAR,
            category = StructureCategory.MUSCLE,
            name = AnatomicalName(
                english = "Biceps Brachii",
                latin = "Musculus biceps brachii",
                arabic = "العضلة ذات الرأسين العضدية",
                japanese = "上腕二頭筋",
                chinese = "肱二头肌",
                spanish = "Bíceps braquial",
                french = "Biceps brachial",
                german = "Zweiköpfiger Oberarmmuskel"
            ),
            summary = LocalizedText(
                en = "Two-headed anterior upper arm muscle that flexes the elbow and supinates the forearm.",
                ar = "عضلة أمامية ذات رأسين في العضد تثني المرفق وتدير الساعد للخارج.",
                ja = "肘の屈曲と前腕の回外を行う上腕前面の二頭筋です。",
                zh = "位于上臂前侧的双头肌肉，负责屈肘和前臂旋后。",
                es = "Músculo anterior del brazo de dos cabezas que flexiona el codo.",
                fr = "Muscle antérieur du bras à deux chefs fléchissant le coude.",
                de = "Zweiköpfiger vorderer Oberarmmuskel zum Beugen des Ellbogens."
            ),
            functionNote = LocalizedText(
                en = "Innervated by the musculocutaneous nerve (C5–C6); inserts on the radial tuberosity.",
                ar = "تُعصّب بالعصب العضلي الجلدي وترتكز على أحدوبة الكعبرة.",
                ja = "筋皮神経（C5–C6）に支配され、橈骨粗面に停止します。",
                zh = "受肌皮神经（C5-C6）支配，止于桡骨粗隆。",
                es = "Inervado por el nervio musculocutáneo; inserta en el radio.",
                fr = "Innervé par le nerf musculocutané; s'insère sur le radius.",
                de = "Innerviert durch den Nervus musculocutaneus."
            ),
            clinicalFact = "Short & Long heads • Crosses both shoulder & elbow",
            anchorX = -0.52f, anchorY = 0.72f, anchorZ = 0.10f,
            explodeX = -0.28f, explodeZ = 0.14f,
            accentHex = 0xFFE11D48L
        ),
        AnatomyStructure(
            id = "mus_triceps",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.MUSCULAR,
            category = StructureCategory.MUSCLE,
            name = AnatomicalName(
                english = "Triceps Brachii",
                latin = "Musculus triceps brachii",
                arabic = "العضلة ثلاثية الرؤوس العضدية",
                japanese = "上腕三頭筋",
                chinese = "肱三头肌",
                spanish = "Tríceps braquial",
                french = "Triceps brachial",
                german = "Dreiköpfiger Oberarmmuskel"
            ),
            summary = LocalizedText(
                en = "Three-headed posterior arm muscle acting as the primary extensor of the elbow joint.",
                ar = "عضلة خلفية ذات ثلاثة رؤوس في العضد تعمل على بسط مفصل المرفق.",
                ja = "上腕後面にあり、肘関節の主要な伸展筋として働く三頭筋です。",
                zh = "位于上臂后侧的三头肌肉，是伸展肘关节的主要肌肉。",
                es = "Músculo posterior del brazo de tres cabezas que extiende el codo.",
                fr = "Muscle postérieur du bras à trois chefs extenseur du coude.",
                de = "Dreiköpfiger hinterer Oberarmmuskel zur Streckung des Ellbogens."
            ),
            functionNote = LocalizedText(
                en = "Long, lateral, and medial heads insert onto the ulnar olecranon via radial nerve control.",
                ar = "ترتكز رؤوسها الثلاثة على نتوء الزند تحت سيطرة العصب الكعبري.",
                ja = "橈骨神経支配のもと尺骨肘頭に停止します。",
                zh = "由桡神经支配，三个头共同止于尺骨鹰嘴。",
                es = "Inervado por el nervio radial; se inserta en el olécranon.",
                fr = "Innervé par le nerf radial; s'insère sur l'olécrane.",
                de = "Durch den Nervus radialis innerviert; Ansatz am Olekranon."
            ),
            clinicalFact = "~60% of upper arm muscle mass • Radial nerve",
            anchorX = 0.52f, anchorY = 0.72f, anchorZ = -0.09f,
            explodeX = 0.28f, explodeZ = -0.14f,
            accentHex = 0xFFFB7185L
        ),
        AnatomyStructure(
            id = "mus_quads",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.MUSCULAR,
            category = StructureCategory.MUSCLE,
            name = AnatomicalName(
                english = "Quadriceps Femoris",
                latin = "Musculus quadriceps femoris",
                arabic = "العضلة الفخذية رباعية الرؤوس",
                japanese = "大腿四頭筋",
                chinese = "股四头肌",
                spanish = "Cuádriceps femoral",
                french = "Quadriceps fémoral",
                german = "Vierköpfiger Oberschenkelmuskel"
            ),
            summary = LocalizedText(
                en = "Massive four-muscle anterior thigh group powering knee extension, jumping, and stair climbing.",
                ar = "مجموعة عضلية ضخمة من أربعة رؤوس في مقدمة الفخذ مسؤولة عن مد الركبة والقفز.",
                ja = "大腿前面の4つの筋からなり、膝の伸展や跳躍を生み出す人体最大の筋群です。",
                zh = "位于大腿前侧的四大强力肌群，驱动伸膝、跳跃与上楼梯。",
                es = "Potente grupo de cuatro músculos anteriores del muslo extensores de la rodilla.",
                fr = "Puissant groupe de quatre muscles extenseurs du genou.",
                de = "Starke vordere Oberschenkelmuskelgruppe zur Kniestreckung."
            ),
            functionNote = LocalizedText(
                en = "Comprises rectus femoris and vastus lateralis, medialis, and intermedius (femoral nerve).",
                ar = "تضم المستقيمة الفخذية والعضلات المتسعة الثلاث بتعصيب من العصب الفخذي.",
                ja = "大腿直筋と3つの広筋からなり、大腿神経に支配されます。",
                zh = "包含股直肌及股外侧、内侧、中间肌，受股神经支配。",
                es = "Incluye recto femoral y los tres vastos (nervio femoral).",
                fr = "Comprend le droit fémoral et les trois vastes (nerf fémoral).",
                de = "Besteht aus Rectus femoris und drei Vasti (Nervus femoralis)."
            ),
            clinicalFact = "Heaviest muscle group in the human body",
            anchorX = -0.24f, anchorY = -0.44f, anchorZ = 0.13f,
            explodeX = -0.18f, explodeZ = 0.20f,
            accentHex = 0xFFE11D48L
        ),
        AnatomyStructure(
            id = "mus_gastroc",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.MUSCULAR,
            category = StructureCategory.MUSCLE,
            name = AnatomicalName(
                english = "Gastrocnemius (Calf)",
                latin = "Musculus gastrocnemius",
                arabic = "عضلة الساق (التوأمية)",
                japanese = "腓腹筋",
                chinese = "腓肠肌",
                spanish = "Gastrocnemio (Gemelos)",
                french = "Gastrocnémien (Mollet)",
                german = "Zwillingswadenmuskel"
            ),
            summary = LocalizedText(
                en = "Two-headed posterior lower-leg muscle merging into the Achilles tendon to plantarflex the foot.",
                ar = "عضلة الساق الخلفية ذات الرأسين التي تتحد في وتر أخيل لرفع الكعب أثناء المشي.",
                ja = "アキレス腱へと続き、足首の底屈（つま先立ち）を担うふくらはぎの筋です。",
                zh = "小腿后侧双头肌，向下汇入跟腱，完成踮脚和蹬地动作。",
                es = "Músculo posterior de la pierna que se une al tendón de Aquiles.",
                fr = "Muscle du mollet formant avec le soléaire le tendon d'Achille.",
                de = "Zweiköpfiger Wadenmuskel, der in die Achillessehne übergeht."
            ),
            functionNote = LocalizedText(
                en = "Provides explosive propulsion in running and jumping via tibial nerve innervation.",
                ar = "تمنح قوة الدفع في الجري والقفز بتعصيب من العصب الظنبوبي.",
                ja = "脛骨神経支配により走行や跳躍時の強い蹴り出しを生みます。",
                zh = "受胫神经支配，在跑步与跳跃时提供强大的推进力。",
                es = "Proporciona propulsión explosiva al correr y saltar.",
                fr = "Fournit la propulsion lors de la course et du saut.",
                de = "Sorgt für kraftvollen Abstoß beim Laufen und Springen."
            ),
            clinicalFact = "Forms Triceps surae with Soleus • Calcaneal tendon",
            anchorX = -0.22f, anchorY = -1.14f, anchorZ = -0.10f,
            explodeX = -0.14f, explodeZ = -0.20f,
            accentHex = 0xFFF43F5EL
        ),
        AnatomyStructure(
            id = "mus_tibialis",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.MUSCULAR,
            category = StructureCategory.MUSCLE,
            name = AnatomicalName(
                english = "Tibialis Anterior",
                latin = "Musculus tibialis anterior",
                arabic = "العضلة الظنبوبية الأمامية",
                japanese = "前脛骨筋",
                chinese = "胫骨前肌",
                spanish = "Tibial anterior",
                french = "Tibial antérieur",
                german = "Vorderer Schienbeinmuskel"
            ),
            summary = LocalizedText(
                en = "Anterior shin muscle responsible for dorsiflexing and inverting the foot to prevent toe-drag.",
                ar = "عضلة أمامية في الساق ترفع مقدمة القدم أثناء المشي لمنع تعثر الأصابع.",
                ja = "歩行時に足首を背屈させ、つま先の引っかかりを防ぐすねの筋肉です。",
                zh = "位于小腿前外侧，负责足背屈和内翻，防止行走时足尖拖地。",
                es = "Músculo anterior de la tibia que realiza la dorsiflexión del pie.",
                fr = "Muscle antérieur de la jambe assurant la flexion dorsale du pied.",
                de = "Vorderer Unterschenkelmuskel zum Heben des Fußes."
            ),
            functionNote = LocalizedText(
                en = "Innervated by the deep fibular (peroneal) nerve.",
                ar = "تُعصّب بالعصب الشظوي العميق.",
                ja = "深腓骨神経によって支配されます。",
                zh = "受腓深神经支配。",
                es = "Inervado por el nervio peroneo profundo.",
                fr = "Innervé par le nerf fibulaire profond.",
                de = "Innerviert durch den Nervus fibularis profundus."
            ),
            clinicalFact = "Supports medial longitudinal arch of the foot",
            anchorX = -0.21f, anchorY = -1.22f, anchorZ = 0.09f,
            explodeX = -0.14f, explodeZ = 0.18f,
            accentHex = 0xFFFB7185L
        ),

        // ================= ORGANS & SYSTEMS =================
        AnatomyStructure(
            id = "org_heart",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.HEART,
            name = AnatomicalName(
                english = "Heart",
                latin = "Cor",
                arabic = "القلب",
                japanese = "心臓",
                chinese = "心脏",
                spanish = "Corazón",
                french = "Cœur",
                german = "Herz"
            ),
            summary = LocalizedText(
                en = "Four-chambered muscular pump in the middle mediastinum driving pulmonary and systemic circulation.",
                ar = "مضخة عضلية رباعية الحجرات تقع في المنصف الأوسط وتدفع الدم إلى الرئتين وكافة أنحاء الجسم.",
                ja = "縦隔に位置する4つの心腔を持つ筋性ポンプで、肺循環と体循環を駆動します。",
                zh = "位于纵隔内的四腔肌性泵器官，驱动肺循环与体循环。",
                es = "Bomba muscular de cuatro cámaras situada en el mediastino medio.",
                fr = "Pompe musculaire à quatre cavités située dans le médiastin.",
                de = "Vierkammerige Muskelpumpe im Mediastinum für Körper- und Lungenkreislauf."
            ),
            functionNote = LocalizedText(
                en = "Beats ~100,000 times per day pumping ~7,200 liters of blood.",
                ar = "ينبض نحو ١٠٠ ألف مرة يومياً ليضخ قرابة ٧٢٠٠ لتر من الدم.",
                ja = "1日約10万回拍動し、約7,200リットルの血液を送り出します。",
                zh = "每天跳动约10万次，泵送约7200升血液。",
                es = "Late ~100,000 veces al día bombeando ~7,200 litros.",
                fr = "Bat ~100 000 fois par jour pour pomper ~7 200 litres.",
                de = "Schlägt ca. 100.000 Mal pro Tag und pumpt rund 7.200 Liter Blut."
            ),
            clinicalFact = "Switch to 'Heart 3D' tab for chamber & valve dissection",
            anchorX = 0.06f, anchorY = 0.74f, anchorZ = 0.12f,
            explodeZ = 0.34f,
            accentHex = 0xFFEF4444L
        ),
        AnatomyStructure(
            id = "org_vessels",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.VESSEL,
            name = AnatomicalName(
                english = "Systemic Aorta & Vena Cava",
                latin = "Aorta descendens et Vena cava",
                arabic = "الأبهر النازل والأوردة الجوفاء",
                japanese = "下行大動脈・大静脈系",
                chinese = "降主动脉与腔静脉",
                spanish = "Aorta descendente y Vena cava",
                french = "Aorte descendante et Veine cave",
                german = "Absteigende Aorta und Hohlvene"
            ),
            summary = LocalizedText(
                en = "Central arterial and venous highway distributing oxygenated blood and returning venous blood.",
                ar = "الشبكة الوعائية المركزية التي توزع الدم المؤكسج وتعيد الدم الوريدي من الجذع والأطراف.",
                ja = "全身へ動脈血を送り、静脈血を心臓へ戻す中枢の大血管幹です。",
                zh = "向全身输送含氧血并收集静脉回流的核心大血管干。",
                es = "Vía vascular central arterial y venosa del tronco.",
                fr = "Axe vasculaire central artériel et veineux du tronc.",
                de = "Zentrale arterielle und venöse Hauptschlagader des Rumpfes."
            ),
            functionNote = LocalizedText(
                en = "Bifurcates into common iliac arteries and veins around the L4 vertebra.",
                ar = "يتفرع إلى الشرايين والأوردة الحرقفية المشتركة عند الفقرة القطنية الرابعة.",
                ja = "第4腰椎付近で総腸骨動静脈に分岐します。",
                zh = "在第4腰椎水平分叉为左右髂总动静脉。",
                es = "Se bifurca en arterias y venas ilíacas comunes a nivel de L4.",
                fr = "Se divise en vaisseaux iliaques communs au niveau de L4.",
                de = "Teilt sich auf Höhe L4 in die Beckenarterien und -venen."
            ),
            clinicalFact = "Carotid, Subclavian, Iliac & Femoral trunks",
            anchorX = -0.04f, anchorY = 0.48f, anchorZ = 0.02f,
            explodeZ = 0.22f,
            accentHex = 0xFF38BDF8L
        ),
        AnatomyStructure(
            id = "org_brain",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.NERVOUS,
            category = StructureCategory.ORGAN,
            name = AnatomicalName(
                english = "Brain (Encephalon)",
                latin = "Encephalon (Cerebrum et Cerebellum)",
                arabic = "الدماغ (المخ والمخيخ)",
                japanese = "脳 (大脳・小脳)",
                chinese = "脑 (大脑与小脑)",
                spanish = "Encéfalo (Cerebro)",
                french = "Encéphale (Cerveau)",
                german = "Gehirn"
            ),
            summary = LocalizedText(
                en = "Central command organ comprising cerebrum, cerebellum, and brainstem with ~86 billion neurons.",
                ar = "المركز القيادي للجهاز العصبي ويضم المخ والمخيخ وجذع الدماغ بنحو ٨٦ مليار خلية عصبية.",
                ja = "大脳・小脳・脳幹からなり、約860億個のニューロンを持つ神経系の中枢です。",
                zh = "由大脑、小脑和脑干构成的神经中枢，包含约860亿个神经元。",
                es = "Órgano rector del sistema nervioso con ~86 mil millones de neuronas.",
                fr = "Organe central du système nerveux comptant ~86 milliards de neurones.",
                de = "Steuerzentrale des Nervensystems mit rund 86 Milliarden Neuronen."
            ),
            functionNote = LocalizedText(
                en = "Consumes ~20% of the body's oxygen and glucose despite being ~2% of body weight.",
                ar = "يستهلك قرابة ٢٠٪ من أكسجين الجسم وجلوكوزه رغم أنه يمثل ٢٪ فقط من الوزن.",
                ja = "体重の約2%でありながら、全身の酸素とブドウ糖の約20%を消費します。",
                zh = "仅占体重约2%，却消耗全身约20%的氧气与葡萄糖。",
                es = "Consume ~20% del oxígeno corporal siendo solo el 2% del peso.",
                fr = "Consomme ~20% de l'oxygène du corps pour 2% de la masse.",
                de = "Verbraucht ca. 20 % des Körpersauerstoffs bei nur 2 % Körpergewicht."
            ),
            clinicalFact = "Circle of Willis arterial supply • 12 Cranial Nerves",
            anchorX = 0f, anchorY = 1.52f, anchorZ = 0.0f,
            explodeY = 0.34f,
            accentHex = 0xFFFBBF24L
        ),
        AnatomyStructure(
            id = "org_spinal_cord",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.NERVOUS,
            category = StructureCategory.ORGAN,
            name = AnatomicalName(
                english = "Spinal Cord & Nerves",
                latin = "Medulla spinalis",
                arabic = "الحبل الشوكي والأعصاب",
                japanese = "脊髄・末梢神経",
                chinese = "脊髓与神经干",
                spanish = "Médula espinal y Nervios",
                french = "Moelle épinière et Nerfs",
                german = "Rückenmark und Nerven"
            ),
            summary = LocalizedText(
                en = "Neural conduit inside the vertebral canal relaying motor commands and sensory signals across 31 pairs.",
                ar = "الحزمة العصبية الممتدة داخل القناة الفقرية لنقل الإشارات الحسية والحركية عبر ٣١ زوجاً عصبياً.",
                ja = "脊柱管内を走り、31対の脊髄神経を通じて脳と全身を連絡します。",
                zh = "位于椎管内的神经传导束，通过31对脊神经连接脑与全身。",
                es = "Cordón nervioso en el canal vertebral con 31 pares de nervios espinales.",
                fr = "Cordon nerveux logé dans le canal vertébral avec 31 paires de nerfs.",
                de = "Nervenstrang im Wirbelkanal mit 31 Spinalnervenpaaren."
            ),
            functionNote = LocalizedText(
                en = "Terminates at conus medullaris (L1–L2) and forms the cauda equina below.",
                ar = "ينتهي عند المخروط النخاعي (L1–L2) مشكلاً ذيل الفرس للأسفل.",
                ja = "第1〜2腰椎付近の脊髄円錐で終わり、馬尾へと続きます。",
                zh = "止于第1至2腰椎水平（脊髓圆锥），下方延续为马尾。",
                es = "Termina en L1–L2 formando la cola de caballo.",
                fr = "Se termine en L1–L2 par la queue de cheval.",
                de = "Endet auf Höhe L1–L2 als Conus medullaris."
            ),
            clinicalFact = "31 Spinal nerve pairs • Brachial & Sciatic plexuses",
            anchorX = 0f, anchorY = 0.45f, anchorZ = -0.14f,
            explodeZ = -0.30f,
            accentHex = 0xFFF59E0BL
        ),
        AnatomyStructure(
            id = "org_trachea",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.RESPIRATORY,
            category = StructureCategory.ORGAN,
            name = AnatomicalName(
                english = "Trachea & Bronchi",
                latin = "Trachea et Bronchi",
                arabic = "القصبة الهوائية والشعب",
                japanese = "気管・気管支",
                chinese = "气管与支气管",
                spanish = "Tráquea y Bronquios",
                french = "Trachée et Bronches",
                german = "Luftröhre und Bronchien"
            ),
            summary = LocalizedText(
                en = "Cartilage-ringed airway conducting inhaled air from the larynx to left and right lungs.",
                ar = "ممر هوائي مدعم بحلقات غضروفية ينقل الهواء من الحنجرة إلى الرئتين.",
                ja = "軟骨輪で補強され、喉頭から左右の肺へ空気を導く気道です。",
                zh = "由C形软骨环支撑的导气管道，将空气从喉部送入左右肺。",
                es = "Conducto aéreo con anillos cartilaginosos hacia ambos pulmones.",
                fr = "Conduit aérien renforcé d'anneaux cartilagineux vers les poumons.",
                de = "Durch Knorpelspangen stabilisierte Atemröhre zu den Lungen."
            ),
            functionNote = LocalizedText(
                en = "16–20 C-shaped hyaline cartilage rings prevent airway collapse during inhalation.",
                ar = "١٦–٢٠ حلقة غضروفية تمنع انطباق القصبة الهوائية أثناء الشهيق.",
                ja = "16〜20個のC字型硝子軟骨が吸気時の虚脱を防ぎます。",
                zh = "16–20个透明软骨环防止吸气时气道塌陷。",
                es = "16–20 anillos cartilaginosos en C mantienen abierta la vía aérea.",
                fr = "16 à 20 anneaux cartilagineux empêchent le collapsus respiratoire.",
                de = "16–20 Knorpelspangen verhindern den Kollaps beim Einatmen."
            ),
            clinicalFact = "Bifurcates at Carina (T4–T5)",
            anchorX = 0f, anchorY = 1.05f, anchorZ = 0.06f,
            explodeZ = 0.16f,
            accentHex = 0xFF2DD4BFL
        ),
        AnatomyStructure(
            id = "org_lung_r",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.RESPIRATORY,
            category = StructureCategory.ORGAN,
            name = AnatomicalName(
                english = "Right Lung",
                latin = "Pulmo dexter",
                arabic = "الرئة اليمنى",
                japanese = "右肺",
                chinese = "右肺",
                spanish = "Pulmón derecho",
                french = "Poumon droit",
                german = "Rechter Lungenflügel"
            ),
            summary = LocalizedText(
                en = "Larger three-lobed respiratory organ (superior, middle, inferior lobes) on the right thorax.",
                ar = "الرئة اليمنى الأكبر حجماً وتتكون من ثلاثة فصوص (علوي وأوسط وسفلي).",
                ja = "上葉・中葉・下葉の3葉からなる右胸郭の呼吸器官です。",
                zh = "位于右胸腔的呼吸器官，分上、中、下三叶，体积略大于左肺。",
                es = "Órgano respiratorio derecho dividido en tres lóbulos.",
                fr = "Poumon droit divisé en trois lobes (supérieur, moyen, inférieur).",
                de = "Größerer, dreilappiger rechter Lungenflügel."
            ),
            functionNote = LocalizedText(
                en = "Contains ~300 million alveoli across both lungs for O₂/CO₂ blood-gas diffusion.",
                ar = "تضم الرئتان معاً نحو ٣٠٠ مليون حويصلة هوائية لتبادل الأكسجين وثاني أكسيد الكربون.",
                ja = "左右合わせて約3億個の肺胞で酸素と二酸化炭素を交換します。",
                zh = "双肺共约3亿个肺泡，完成氧气吸入与二氧化碳排出。",
                es = "Realiza el intercambio gaseoso de O₂ y CO₂ en millones de alvéolos.",
                fr = "Assure les échanges gazeux O₂/CO₂ dans les alvéoles pulmonaires.",
                de = "Ermöglicht den Gasaustausch über Millionen von Lungenbläschen."
            ),
            clinicalFact = "3 Lobes • Oblique & Horizontal fissures",
            anchorX = -0.20f, anchorY = 0.78f, anchorZ = 0.04f,
            explodeX = -0.26f,
            accentHex = 0xFF2DD4BFL
        ),
        AnatomyStructure(
            id = "org_lung_l",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.RESPIRATORY,
            category = StructureCategory.ORGAN,
            name = AnatomicalName(
                english = "Left Lung",
                latin = "Pulmo sinister",
                arabic = "الرئة اليسرى",
                japanese = "左肺",
                chinese = "左肺",
                spanish = "Pulmón izquierdo",
                french = "Poumon gauche",
                german = "Linker Lungenflügel"
            ),
            summary = LocalizedText(
                en = "Two-lobed left respiratory organ featuring the cardiac notch accommodating the heart.",
                ar = "الرئة اليسرى المكونة من فصين وتضم الثلمة القلبية التي تحتضن القلب.",
                ja = "上葉・下葉の2葉からなり、心臓を収める心切痕を持つ左肺です。",
                zh = "分上、下两叶的左肺，内侧有容纳心脏的心切迹。",
                es = "Pulmón izquierdo de dos lóbulos con la incisura cardíaca.",
                fr = "Poumon gauche à deux lobes présentant l'incisure cardiaque.",
                de = "Zweilappiger linker Lungenflügel mit Herzeinbuchtung."
            ),
            functionNote = LocalizedText(
                en = "Slightly narrower than the right lung due to the leftward tilt of the cardiac apex.",
                ar = "أضيق قليلاً من الرئة اليمنى بسبب ميلان قمة القلب نحو اليسار.",
                ja = "心尖部が左に傾いているため右肺よりやや細長いです。",
                zh = "因心尖偏左，左肺宽度略窄于右肺。",
                es = "Ligeramente más estrecho por la inclinación del corazón.",
                fr = "Légèrement plus étroit en raison de la position du cœur.",
                de = "Etwas schmaler durch die linksseitige Herzlage."
            ),
            clinicalFact = "2 Lobes • Cardiac notch & Lingula",
            anchorX = 0.22f, anchorY = 0.78f, anchorZ = 0.04f,
            explodeX = 0.26f,
            accentHex = 0xFF14B8A6L
        ),
        AnatomyStructure(
            id = "org_diaphragm",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.RESPIRATORY,
            category = StructureCategory.MUSCLE,
            name = AnatomicalName(
                english = "Diaphragm",
                latin = "Diaphragma",
                arabic = "الحجاب الحاجز",
                japanese = "横隔膜",
                chinese = "膈肌",
                spanish = "Diafragma",
                french = "Diaphragme",
                german = "Zwerchfell"
            ),
            summary = LocalizedText(
                en = "Dome-shaped musculotendinous partition separating thorax from abdomen and driving ~75% of breathing.",
                ar = "عضلة مقببة تفصل التجويف الصدري عن البطني وتولد نحو ٧٥٪ من قوة التنفس.",
                ja = "胸腔と腹腔を隔てるドーム状の筋板で、安静時呼吸の約75%を担います。",
                zh = "分隔胸腔与腹腔的穹窿形肌性隔膜，贡献平静呼吸约75%的通气量。",
                es = "Tabique musculotendinoso en cúpula que separa tórax y abdomen.",
                fr = "Cloison musculo-tendineuse en dôme, moteur principal de l'inspiration.",
                de = "Kuppelförmiger Atemmuskel zwischen Brust- und Bauchhöhle."
            ),
            functionNote = LocalizedText(
                en = "Innervated by the phrenic nerve (C3, C4, C5: 'C3-4-5 keeps the diaphragm alive').",
                ar = "يعصّب بالعصب الحجابي من الفقرات العنقية C3–C5.",
                ja = "横隔神経（C3〜C5）により支配されます。",
                zh = "受膈神经（C3–C5）支配，收缩时下降以吸入空气。",
                es = "Inervado por el nervio frénico (C3–C5).",
                fr = "Innervé par le nerf phrénique (C3–C5).",
                de = "Innerviert vom Nervus phrenicus (C3–C5)."
            ),
            clinicalFact = "3 Openings: Caval (T8), Esophageal (T10), Aortic (T12)",
            anchorX = 0f, anchorY = 0.56f, anchorZ = 0.06f,
            explodeZ = 0.20f,
            accentHex = 0xFF2DD4BFL
        ),
        AnatomyStructure(
            id = "org_liver",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.DIGESTIVE,
            category = StructureCategory.ORGAN,
            name = AnatomicalName(
                english = "Liver",
                latin = "Hepar",
                arabic = "الكبد",
                japanese = "肝臓",
                chinese = "肝脏",
                spanish = "Hígado",
                french = "Foie",
                german = "Leber"
            ),
            summary = LocalizedText(
                en = "Largest internal gland and metabolic organ tucked under the right hemidiaphragm.",
                ar = "أكبر غدة وعضو استقلابي داخلي يقع أسفل الحجاب الحاجز في الربع العلوي الأيمن.",
                ja = "右横隔膜直下に位置する人体最大の腺であり代謝の中枢臓器です。",
                zh = "人体最大的实质性腺体和代谢器官，位于右季肋区膈肌下方。",
                es = "La glándula interna más grande, ubicada bajo el hemidiafragma derecho.",
                fr = "La plus volumineuse glande interne située sous l'hémicoupole droite.",
                de = "Größte innere Drüse und zentrales Stoffwechselorgan unter dem rechten Zwerchfell."
            ),
            functionNote = LocalizedText(
                en = "Performs >500 functions: bile production, detoxification, glycogen storage, and plasma protein synthesis.",
                ar = "يؤدي أكثر من ٥٠٠ وظيفة منها إنتاج العصارة الصفراوية وإزالة السموم وتخزين الجليكوجين.",
                ja = "胆汁生成・解毒・グリコーゲン貯蔵・血漿タンパク合成など500以上の機能を担います。",
                zh = "承担500余项功能：分泌胆汁、解毒、储存糖原及合成血浆蛋白。",
                es = "Realiza más de 500 funciones metabólicas, detoxificación y síntesis biliar.",
                fr = "Assure plus de 500 fonctions : bile, détoxification et métabolisme.",
                de = "Übernimmt über 500 Aufgaben: Gallebildung, Entgiftung und Proteinsynthese."
            ),
            clinicalFact = "Dual blood supply: Portal Vein (75%) + Hepatic Artery (25%)",
            anchorX = -0.15f, anchorY = 0.44f, anchorZ = 0.11f,
            explodeX = -0.22f, explodeZ = 0.20f,
            accentHex = 0xFF34D399L
        ),
        AnatomyStructure(
            id = "org_stomach",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.DIGESTIVE,
            category = StructureCategory.ORGAN,
            name = AnatomicalName(
                english = "Stomach",
                latin = "Gaster (Ventriculus)",
                arabic = "المعدة",
                japanese = "胃",
                chinese = "胃",
                spanish = "Estómago",
                french = "Estomac",
                german = "Magen"
            ),
            summary = LocalizedText(
                en = "J-shaped muscular digestive sac in the upper-left abdomen secreting acid and enzymes.",
                ar = "كيس عضلي على شكل حرف J في أعلى يسار البطن يفرز الأحماض والإنزيمات الهاضمة.",
                ja = "左上腹部に位置するJ字型の筋性嚢で、胃酸と消化酵素を分泌します。",
                zh = "位于左上腹的J形肌性囊腔，分泌胃酸与消化酶分解食物。",
                es = "Órgano muscular en forma de J que secreta ácido clorhídrico y pepsina.",
                fr = "Poche musculaire en J sécrétant acide gastrique et enzymes.",
                de = "J-förmiger muskulärer Verdauungssack im linken Oberbauch."
            ),
            functionNote = LocalizedText(
                en = "Mixes food with gastric juice (pH 1.5–2.0) into chyme before releasing through pylorus.",
                ar = "يمزج الطعام بالعصارة المعدية الحمضية لتكوين الكيموس قبل تمريره للأمعاء.",
                ja = "食物を胃液と混和して粥状にし、幽門から十二指腸へ送り出します。",
                zh = "将食物与强酸性胃液充分搅拌成食糜，经幽门排入十二指肠。",
                es = "Mezcla el alimento con jugo gástrico formando quimo hacia el duodeno.",
                fr = "Transforme les aliments en chyme avant le passage par le pylore.",
                de = "Durchmischt Nahrung mit Magensaft zu Speisebrei (Chymus)."
            ),
            clinicalFact = "Regions: Cardia, Fundus, Body, Pylorus",
            anchorX = 0.15f, anchorY = 0.40f, anchorZ = 0.10f,
            explodeX = 0.20f, explodeZ = 0.22f,
            accentHex = 0xFF10B981L
        ),
        AnatomyStructure(
            id = "org_intestines",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.DIGESTIVE,
            category = StructureCategory.ORGAN,
            name = AnatomicalName(
                english = "Small & Large Intestines",
                latin = "Intestinum tenue et crassum",
                arabic = "الأمعاء الدقيقة والغليظة",
                japanese = "小腸・大腸",
                chinese = "小肠与大肠",
                spanish = "Intestino delgado y grueso",
                french = "Intestins grêle et côlon",
                german = "Dünn- und Dickdarm"
            ),
            summary = LocalizedText(
                en = "Coiled ~7.5-meter gastrointestinal tract absorbing nutrients, water, and electrolytes.",
                ar = "قناة معوية ملتفة بطول ~٧.٥ أمتار تمتص العناصر الغذائية والماء والأملاح.",
                ja = "栄養素を吸収する小腸と、水分と電解質を吸収する大腸からなる消化管です。",
                zh = "全长约7.5米的盘曲消化管道，分别负责营养吸收与水分电解质重吸收。",
                es = "Tubo digestivo enrollado encargado de absorber nutrientes y agua.",
                fr = "Tractus digestif assurant l'absorption des nutriments et de l'eau.",
                de = "Gewundener Verdauungstrakt zur Aufnahme von Nährstoffen und Wasser."
            ),
            functionNote = LocalizedText(
                en = "Small intestine villi maximize surface area (~30 m²); colon houses gut microbiome.",
                ar = "تضاعف خملات الأمعاء الدقيقة مساحة الامتصاص، بينما يستضيف القولون البكتيريا النافعة.",
                ja = "小腸の絨毛が吸収面積を広げ、大腸には腸内細菌叢が共生しています。",
                zh = "小肠绒毛极大扩展吸收面积，大肠栖息着丰富的肠道菌群。",
                es = "Las vellosidades maximizan la absorción; el colon alberga la microbiota.",
                fr = "Les villosités augmentent l'absorption; le côlon héberge le microbiote.",
                de = "Dünndarmzotten vergrößern die Fläche; Dickdarm beherbergt das Mikrobiom."
            ),
            clinicalFact = "Duodenum, Jejunum, Ileum + Cecum, Colon, Rectum",
            anchorX = 0f, anchorY = 0.18f, anchorZ = 0.12f,
            explodeZ = 0.28f,
            accentHex = 0xFF34D399L
        ),
        AnatomyStructure(
            id = "org_kidneys",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.URINARY,
            category = StructureCategory.ORGAN,
            name = AnatomicalName(
                english = "Kidneys",
                latin = "Renes",
                arabic = "الكليتان",
                japanese = "腎臓",
                chinese = "肾脏",
                spanish = "Riñones",
                french = "Reins",
                german = "Nieren"
            ),
            summary = LocalizedText(
                en = "Paired bean-shaped retroperitoneal organs filtering ~180 liters of blood plasma daily.",
                ar = "عضوان على شكل حبة الفاصولياء خلف الغشاء البريتوني ينقيان نحو ١٨٠ لتراً من البلازما يومياً.",
                ja = "後腹膜に位置する一対のそら豆型臓器で、1日約180リットルの血漿をろ過します。",
                zh = "位于腹膜后的一对蚕豆形器官，每天过滤约180升血浆并调节体液平衡。",
                es = "Órganos pares retroperitoneales que filtran ~180 litros de plasma diarios.",
                fr = "Organes pairs rétropéritonéaux filtrant ~180 litres de plasma par jour.",
                de = "Paarige bohnenförmige Organe, die täglich ~180 Liter Plasma filtern."
            ),
            functionNote = LocalizedText(
                en = "Each kidney contains ~1 million nephrons regulating fluid balance, pH, and blood pressure.",
                ar = "تحتوي كل كلية على نحو مليون نفرون لتنظيم السوائل والضغط وتوازن الأملاح.",
                ja = "各腎臓に約100万個のネフロンがあり、体液・血圧・酸塩基平衡を調節します。",
                zh = "每侧肾脏约含100万个肾单位，精密调控水盐代谢、酸碱与血压。",
                es = "Cada riñón tiene ~1 millón de nefronas regulando fluidos y presión arterial.",
                fr = "Chaque rein contient ~1 million de néphrons régulant eau et tension.",
                de = "Jede Niere enthält ~1 Million Nephrone zur Blutdruck- und Wasserregulation."
            ),
            clinicalFact = "Right kidney sits slightly lower due to liver • T12–L3",
            anchorX = 0.14f, anchorY = 0.34f, anchorZ = -0.08f,
            explodeX = 0.16f, explodeZ = -0.20f,
            accentHex = 0xFFA78BFAL
        )
    )
}
