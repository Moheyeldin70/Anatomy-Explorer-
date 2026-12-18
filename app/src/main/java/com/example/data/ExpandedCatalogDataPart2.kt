package com.example.data

import com.example.model.AnatomicalName
import com.example.model.AnatomyRegion
import com.example.model.AnatomySceneMode
import com.example.model.AnatomyStructure
import com.example.model.BodySystem
import com.example.model.DissectionLayer
import com.example.model.LocalizedText
import com.example.model.ModelFidelityTier
import com.example.model.StructureCategory

object ExpandedCatalogDataPart2 {
    val structures: List<AnatomyStructure> = listOf(
        // ================= NERVOUS & SPECIAL SENSORY =================
        AnatomyStructure(
            id = "nerv_cerebellum_brainstem",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.NERVOUS,
            category = StructureCategory.NERVE,
            region = AnatomyRegion.HEAD_NECK,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Cerebellum & Brainstem (Pons & Medulla)",
                latin = "Cerebellum et Truncus encephali",
                arabic = "المخيخ وجذع الدماغ (الجسر والنخاع المستطيل)",
                japanese = "小脳と脳幹 (橋・延髄)",
                chinese = "小脑与脑干 (中脑、脑桥、延髓)",
                spanish = "Cerebelo y tronco encefálico",
                french = "Cervelet et tronc cérébral",
                german = "Kleinhirn und Hirnstamm"
            ),
            summary = LocalizedText(
                en = "Posterior cranial fossa centers coordinating balance, motor precision, and vital cardiorespiratory autonomic nuclei.",
                ar = "مراكز الحفرة القحفية الخلفية المسؤولة عن التوازن والتنسيق الحركي ومراكز التنفس والقلب الحيوية.",
                ja = "後頭蓋窩に位置し、運動協調・平衡感覚と呼吸・循環などの生命維持中枢を司ります。",
                zh = "位于颅后窝的中枢结构，调控运动协调、平衡以及呼吸心跳生命中枢。",
                es = "Centros de la fosa posterior que coordinan el equilibrio y funciones vitales autonómicas.",
                fr = "Centres de la fosse postérieure régulant l'équilibre et les fonctions vitales.",
                de = "Zentren der hinteren Schädelgrube für Gleichgewicht und Vitalfunktionen."
            ),
            functionNote = LocalizedText(
                en = "Cerebellum fine-tunes motor timing via Purkinje fibers; midbrain, pons & medulla house CN III–XII nuclei & reticular activating system.",
                ar = "ينسق المخيخ دقة الحركة؛ بينما يضم جذع الدماغ نوى الأعصاب القحفية ٣–١٢ ومراكز التنفس والوعي.",
                ja = "小脳は運動誤差を補正し、中脳・橋・延髄は脳神経III〜XII核と網様体賦活系を含みます。",
                zh = "小脑修正运动精细度；中脑、脑桥与延髓包含第III–XII对颅神经核及呼吸心血管中枢。",
                es = "El cerebelo afina el movimiento; el tronco alberga núcleos de los pares III–XII.",
                fr = "Le cervelet affine la motricité ; le tronc héberge les noyaux des nerfs III à XII.",
                de = "Kleinhirn koordiniert Feinmotorik; Hirnstamm enthält Hirnnervenkerne III–XII."
            ),
            clinicalFact = "Medullary pyramids decussate ~85–90% of corticospinal fibers • Tentorium cerebelli separates cerebrum",
            location = "Posterior cranial fossa beneath tentorium cerebelli",
            bloodSupply = "Vertebrobasilar system (SCA, AICA, PICA)",
            glbNodeHints = listOf("cerebellum", "pons", "medulla", "midbrain", "brainstem"),
            glbPackId = "nervous_male",
            anchorX = 0f, anchorY = 1.44f, anchorZ = -0.06f,
            accentHex = 0xFFF472B6L
        ),
        AnatomyStructure(
            id = "nerv_spinal_peripheral",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.NERVOUS,
            category = StructureCategory.NERVE,
            region = AnatomyRegion.SYSTEMIC,
            dissectionLayer = DissectionLayer.VASCULAR_NERVOUS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Spinal Cord & Peripheral Nerve Plexuses",
                latin = "Medulla spinalis et Plexus nervorum",
                arabic = "الحبل الشوكي والضفائر العصبية المحيطية",
                japanese = "脊髄と末梢神経叢",
                chinese = "脊髓与周围神经丛",
                spanish = "Médula espinal y plexos periféricos",
                french = "Moelle épinière et plexus périphériques",
                german = "Rückenmark und periphere Nervengeflechte"
            ),
            summary = LocalizedText(
                en = "31 pairs of spinal nerves (cervical, brachial, lumbar, sacral plexuses) relaying sensory afferents and somatic/autonomic motor efferents.",
                ar = "٣١ زوجاً من الأعصاب الشوكية والضفائر العصبية لنقل الإحساس والأوامر الحركية.",
                ja = "31対の脊髄神経と頚・腕・腰・仙骨神経叢が体性・自律神経の双方向伝達を担います。",
                zh = "31对脊神经及臂丛、腰骶丛负责躯体与内脏的感觉和运动传导。",
                es = "31 pares de nervios espinales y plexos que conducen vías sensitivas y motoras.",
                fr = "31 paires de nerfs rachidiens formant les plexus cervicaux, brachiaux et lombosacrés.",
                de = "31 Spinalnervenpaare und Plexus für sensible und motorische Bahnen."
            ),
            functionNote = LocalizedText(
                en = "Dorsal columns mediate proprioception/vibration; spinothalamic tracts mediate pain/temp; anterior horns hold lower motor neurons.",
                ar = "الأعمدة الخلفية تنقل الحس العميق والاهتزاز، والمسالك الشوكية المهادية للألم والحرارة.",
                ja = "後索は深部感覚・振動覚を、脊髄視床路は温痛覚を、前角は下位運動ニューロンを伝えます。",
                zh = "后索传导本体觉与震动觉，脊髓丘脑束传导痛温觉，前角含下运动神经元。",
                es = "Cordones posteriores (propiocepción) y haz espinotalámico (dolor/temperatura).",
                fr = "Cordons postérieurs (proprioception) et faisceau spinothalamique (douleur/température).",
                de = "Hinterstrang (Tiefensensibilität), Vorderseitenstrang (Schmerz/Temperatur)."
            ),
            clinicalFact = "Adult spinal cord terminates at conus medullaris (L1–L2); cauda equina continues below",
            location = "Vertebral canal from foramen magnum to L1–L2, branching bilaterally",
            bloodSupply = "Anterior spinal artery + 2 posterior spinal arteries + Artery of Adamkiewicz",
            glbNodeHints = listOf("spinal cord", "brachial plexus", "sciatic", "vagus", "median nerve", "femoral nerve"),
            glbPackId = "nervous_male",
            anchorX = 0.08f, anchorY = 0.45f, anchorZ = -0.10f,
            accentHex = 0xFFE879F9L
        ),
        AnatomyStructure(
            id = "sens_eye",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SENSORY,
            category = StructureCategory.SENSORY,
            region = AnatomyRegion.HEAD_NECK,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Eye Anatomy (Eyeball, Retina & Optic Nerve)",
                latin = "Oculus (Bulbus oculi, Retina et Nervus opticus)",
                arabic = "العين (المقلة والشبكية والعصب البصري)",
                japanese = "眼球・網膜・視神経",
                chinese = "眼球、视网膜与视神经",
                spanish = "Anatomía del ojo (globo ocular y retina)",
                french = "Anatomie de l'œil (globe oculaire et rétine)",
                german = "Auge (Augapfel, Netzhaut und Sehnerv)"
            ),
            summary = LocalizedText(
                en = "Photoreceptive sensory organ focusing light through cornea and lens onto retinal rods and cones.",
                ar = "عضو الإبصار الذي يركز الضوء عبر القرنية والعدسة على العصي والمخاريط في الشبكية.",
                ja = "角膜と水晶体で光を網膜へ結像させ、視神経を通じて視覚野へ伝える感覚器です。",
                zh = "通过角膜与晶状体折射光线，在视网膜感光并经视神经传入大脑。",
                es = "Órgano fotorreceptor que enfoca la luz sobre conos y bastones retinianos.",
                fr = "Organe photorécepteur focalisant la lumière sur les cônes et bâtonnets.",
                de = "Lichtempfindliches Sinnesorgan mit Hornhaut, Linse, Netzhaut und Sehnerv."
            ),
            functionNote = LocalizedText(
                en = "Macula/fovea delivers high-acuity color vision (cones); ciliary muscle adjusts lens curvature for accommodation.",
                ar = "البقعة الصفراء مسؤولة عن حدة البصر والألوان والعضلة الهدبية تضبط تحدب العدسة.",
                ja = "黄斑中心窩の錐体が精密な色覚を担い、毛様体筋が水晶体の厚みを調節します。",
                zh = "黄斑中心凹锥细胞司精细色觉；睫状肌调节晶状体焦距。",
                es = "La fóvea aporta agudeza visual máxima y el músculo ciliar acomoda el cristalino.",
                fr = "La macula assure l'acuité visuelle et le corps ciliaire l'accommodation.",
                de = "Fovea für scharfes Farbsehen; Ziliarmuskel steuert Akkommodation."
            ),
            clinicalFact = "Optic disc lacks photoreceptors ('physiological blind spot') • 6 extraocular muscles (CN III, IV, VI)",
            location = "Bony orbit (7 bones), anterior cranial face",
            internalStructures = "Sclera, cornea, choroid, iris, ciliary body, crystalline lens, vitreous humor, retina, fovea",
            bloodSupply = "Ophthalmic artery (ICA branch) -> central retinal artery",
            nerveSupply = "CN II (vision), CN III/IV/VI (extraocular motor), CN V1 (corneal sensation)",
            glbNodeHints = listOf("eyeball", "eye", "optic nerve", "cornea", "lens", "retina"),
            glbPackId = "nervous_male",
            anchorX = 0.08f, anchorY = 1.52f, anchorZ = 0.14f,
            accentHex = 0xFF38BDF8L
        ),
        AnatomyStructure(
            id = "sens_ear",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SENSORY,
            category = StructureCategory.SENSORY,
            region = AnatomyRegion.HEAD_NECK,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Ear Anatomy (Outer, Middle Ossicles & Inner Cochlea)",
                latin = "Auris (Cochlea, Ossicula auditus et Vestibulum)",
                arabic = "الأذن (الخارجية والعظيمات والقوقعة الدهليزية)",
                japanese = "耳 (鼓膜・耳小骨・蝸牛・半規管)",
                chinese = "耳解剖 (外耳、听小骨、耳蜗与前庭)",
                spanish = "Anatomía del oído (huesecillos y cóclea)",
                french = "Anatomie de l'oreille (osselets et cochlée)",
                german = "Ohr (Gehörknöchelchen, Cochlea und Gleichgewicht)"
            ),
            summary = LocalizedText(
                en = "Dual auditory and vestibular organ housed in the petrous temporal bone converting sound & acceleration into neural signals.",
                ar = "عضو السمع والتوازن داخل العظم الصدغي يحول الموجات الصوتية والتسارع إلى إشارات عصبية.",
                ja = "側頭骨内にあり、鼓膜と耳小骨の振動を蝸牛で聴覚信号へ、半規管・前庭で平衡感覚へ変換します。",
                zh = "位于颞骨岩部内，通过听小骨放大声波并由耳蜗与前庭半规管司听觉与平衡。",
                es = "Órgano auditivo y del equilibrio alojado en la porción petrosa del hueso temporal.",
                fr = "Organe double de l'audition et de l'équilibre logé dans le rocher temporal.",
                de = "Hör- und Gleichgewichtsorgan im Felsenbein des Schläfenbeins."
            ),
            functionNote = LocalizedText(
                en = "Malleus, incus, and stapes amplify vibrations onto the oval window; Organ of Corti transduces frequency tonotopically.",
                ar = "المطرقة والسندان والركاب تضخم الاهتزازات إلى النافذة البيضية، وعضو كورتي يحول الترددات.",
                ja = "ツチ骨・キヌタ骨・アブミ骨が振動を増幅し、コルチ器で周波数別に電気信号化します。",
                zh = "锤骨、砧骨与镫骨放大声波传至卵圆窗；螺旋器进行音调换能。",
                es = "Martillo, yunque y estribo amplifican ondas sonoras hacia el órgano de Corti.",
                fr = "Marteau, enclume et étrier transmettent les vibrations à l'organe de Corti.",
                de = "Hammer, Amboss und Steigbügel übertragen Schall auf das Corti-Organ."
            ),
            clinicalFact = "Auditory (Eustachian) tube equalizes middle ear pressure with nasopharynx",
            location = "External acoustic meatus & petrous part of temporal bone",
            internalStructures = "Pinna, tympanic membrane, malleus/incus/stapes, cochlea, semicircular canals, utricle & saccule",
            nerveSupply = "CN VIII (vestibulocochlear nerve) + CN VII chorda tympani passing through middle ear",
            glbNodeHints = listOf("cochlea", "malleus", "incus", "stapes", "semicircular", "tympanic"),
            glbPackId = "nervous_male",
            anchorX = 0.14f, anchorY = 1.48f, anchorZ = 0.0f,
            accentHex = 0xFFA78BFAL
        ),

        // ================= REPRODUCTIVE SYSTEMS (MALE & FEMALE) =================
        AnatomyStructure(
            id = "repro_male_tract",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.REPRODUCTIVE,
            category = StructureCategory.REPRODUCTIVE,
            region = AnatomyRegion.PELVIS_PERINEUM,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Male Reproductive Anatomy (Testes, Vas Deferens & Prostate)",
                latin = "Organa genitalia masculina (Testis, Ductus deferens et Prostata)",
                arabic = "الجهاز التناسلي الذكري (الخصية والأسهر والبروستاتا)",
                japanese = "男性生殖器 (精巣・精管・前立腺)",
                chinese = "男性生殖系统 (睾丸、输精管与前列腺)",
                spanish = "Sistema reproductor masculino (testículos, conducto deferente y próstata)",
                french = "Appareil reproducteur masculin (testicules, canal déférent, prostate)",
                german = "Männliche Geschlechtsorgane (Hoden, Samenleiter, Prostata)"
            ),
            summary = LocalizedText(
                en = "Educational anatomical overview of spermatogenic gonads, ductal transport pathway, accessory glands, and erectile corpora.",
                ar = "نظرة تشريحية تعليمية للخصيتين والبربخ والأسهر والغدد المساعدة (البروستاتا والحويصلة المنوية).",
                ja = "精子形成とアンドロゲン産生を担う精巣、精巣上体、精管、前立腺・精嚢などの解剖構造です。",
                zh = "包括生精与分泌睾酮的睾丸、附睾、输精管、精囊腺及前列腺的教学解剖。",
                es = "Anatomía educativa de gónadas espermatogénicas, vías espermáticas y próstata.",
                fr = "Anatomie éducative des testicules, voies spermatiques, prostate et corps érectiles.",
                de = "Anatomie von Hoden, Nebenhoden, Samenleiter, Prostata und Schwellkörpern."
            ),
            functionNote = LocalizedText(
                en = "Seminiferous tubules produce spermatozoa while Leydig cells synthesize testosterone; seminal vesicles and prostate add seminal plasma.",
                ar = "الأنابيب المنوية تنتج الحيوانات المنوية وخلايا لايديغ تفرز التستوستيرون وتضيف البروستاتا السائل المغذي.",
                ja = "精細管で精子形成、ライディッヒ細胞でテストステロン産生が行われ、精嚢と前立腺が精漿を分泌します。",
                zh = "生精小管产生精子，间质细胞分泌睾酮，精囊与前列腺分泌精浆。",
                es = "Espermatogénesis tubular, síntesis de testosterona y secreción prostática.",
                fr = "Spermatogenèse tubulaire, synthèse de testostérone et sécrétion prostatique.",
                de = "Spermienreifung, Testosteronsynthese sowie Prostatasekret-Bildung."
            ),
            clinicalFact = "Pampiniform venous plexus cools testicular arterial blood; spermatic cord traverses inguinal canal",
            location = "Scrotum, inguinal canal, pelvic cavity inferior to urinary bladder",
            bloodSupply = "Testicular arteries (from abdominal aorta L2) & internal iliac branches",
            glbNodeHints = listOf("testis", "epididymis", "ductus deferens", "prostate", "seminal", "corpus cavernosum"),
            glbPackId = "reproductive_male",
            anchorX = 0f, anchorY = -0.22f, anchorZ = 0.08f,
            accentHex = 0xFF6366F1L
        ),
        AnatomyStructure(
            id = "repro_female_tract",
            sceneMode = AnatomySceneMode.FEMALE_PELVIS_3D,
            system = BodySystem.REPRODUCTIVE,
            category = StructureCategory.REPRODUCTIVE,
            region = AnatomyRegion.PELVIS_PERINEUM,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Female Reproductive Anatomy (Ovaries, Uterine Tubes & Uterus)",
                latin = "Organa genitalia feminina (Ovarium, Tuba uterina et Uterus)",
                arabic = "الجهاز التناسلي الأنثوي (المبيضان وقناتا فالوب والرحم)",
                japanese = "女性生殖器 (卵巣・卵管・子宮)",
                chinese = "女性生殖系统 (卵巢、输卵管与子宫)",
                spanish = "Sistema reproductor femenino (ovarios, trompas y útero)",
                french = "Appareil reproducteur féminin (ovaires, trompes, utérus)",
                german = "Weibliche Geschlechtsorgane (Eierstöcke, Eileiter, Gebärmutter)"
            ),
            summary = LocalizedText(
                en = "NIH HRA 3D pelvic organs comprising paired ovaries, ciliated fallopian tubes, muscular uterus, cervix, and vaginal canal.",
                ar = "أعضاء الحوض الأنثوية: المبيضان لإنتاج البويضات والهرمونات، وقناتا فالوب والرحم العضلي وعنق الرحم.",
                ja = "卵子成熟とエストロゲン・プロゲステロン分泌を担う卵巣、卵管、子宮、子宮頸部および腟の解剖です。",
                zh = "包含卵巢、输卵管、子宫体与宫颈及阴道的高精度盆腔教学解剖。",
                es = "Órganos pélvicos que comprenden ovarios, trompas uterinas, útero y cérvix.",
                fr = "Organes pelviens comprenant ovaires, trompes utérines, utérus, col et vagin.",
                de = "Beckenorgane mit Ovarien, Eileitern, Uterus, Zervix und Vagina."
            ),
            functionNote = LocalizedText(
                en = "Ovaries regulate cyclical estrogen/progesterone and ovulation; ampulla of uterine tube is the typical fertilization site; myometrium supports gestation.",
                ar = "ينتج المبيضان الإستروجين والبروجستيرون، ويتم الإخصاب غالباً في أمبولة قناة فالوب ويدعم الرحم الحمل.",
                ja = "卵巣が周期的に性ホルモン分泌と排卵を行い、卵管膨大部で受精し、子宮内膜・筋層が着床と妊娠を支えます。",
                zh = "卵巢周期性排卵及分泌雌孕激素，输卵管壶腹部多为受精部位，子宫肌层孕育胚胎。",
                es = "Regulación hormonal ovárica, fecundación tubárica y soporte gestacional uterino.",
                fr = "Ovulation et sécrétion hormonale, fécondation tubaire et nidation utérine.",
                de = "Ovulation und Hormonzyklus, Befruchtung in der Ampulle, Schutz durch Uterus."
            ),
            clinicalFact = "Ureter runs immediately inferior to the uterine artery ('water under the bridge') near cervix",
            location = "True female pelvis between urinary bladder anteriorly and rectum posteriorly",
            internalStructures = "Ovary, fimbriae/infundibulum/ampulla/isthmus of uterine tube, uterine fundus/body/cervix, endometrium/myometrium",
            bloodSupply = "Ovarian arteries (aorta) & uterine arteries (internal iliac)",
            glbNodeHints = listOf("ovary", "uterine_tube", "uterus", "cervix", "vagina", "fallopian"),
            glbPackId = "reproductive_female",
            anchorX = 0f, anchorY = 0.08f, anchorZ = 0f,
            accentHex = 0xFFEC4899L
        ),

        // ================= DISTAL SKELETAL & MUSCULAR / TENDONS =================
        AnatomyStructure(
            id = "skel_hand_foot",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.SKELETAL,
            category = StructureCategory.BONE,
            region = AnatomyRegion.UPPER_LIMB,
            dissectionLayer = DissectionLayer.SKELETAL,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Hands (Carpals/Phalanges) & Feet (Tarsals/Metatarsals)",
                latin = "Ossa manus et Ossa pedis",
                arabic = "عظام اليدين والقدمين (الرسغ والمشط والسلاميات)",
                japanese = "手骨 (手根骨・指骨) と 足骨 (足根骨・中足骨)",
                chinese = "手骨 (腕掌指骨) 与足骨 (跗跖趾骨)",
                spanish = "Huesos de la mano y del pie",
                french = "Os de la main et du pied",
                german = "Hand- und Fußskelett"
            ),
            summary = LocalizedText(
                en = "27 bones per hand for precision grip and 26 bones per foot forming longitudinal and transverse weight-bearing arches.",
                ar = "٢٧ عظمة في كل يد للإمساك الدقيق و٢٦ عظمة في كل قدم تشكل أقواس القدم لتحمل الوزن.",
                ja = "精密把持を担う片手27個の骨と、体重負荷を吸収するアーチを作る片足26個の骨です。",
                zh = "每侧手部27块骨实现精细抓握，足部26块骨构成足弓承重缓冲。",
                es = "27 huesos en cada mano para prensión fina y 26 en cada pie formando arcos plantares.",
                fr = "27 os par main pour la préhension et 26 os par pied formant les voûtes plantaires.",
                de = "27 Handknochen für Feinmotorik und 26 Fußknochen für das Fußgewölbe."
            ),
            functionNote = LocalizedText(
                en = "Scaphoid-lunate wrist articulation permits flexion/circumduction; talus-calcaneus shock-absorbs gait impact.",
                ar = "مفصل الرسغ يتيح الدوران والانحناء الدقيق، وعظام الكاحل والعقب تمتص صدمات المشي.",
                ja = "手根骨が柔軟な手首運動を、距骨と踵骨が歩行時の衝撃吸収と推進力を生み出します。",
                zh = "腕骨间协同屈伸旋转；距骨与跟骨构成高效步行减震与推进结构。",
                es = "Articulación radiocarpiana para destreza manual y complejos talocalcáneos para la marcha.",
                fr = "Articulations carpiennes de précision et complexe talo-calcanéen de marche.",
                de = "Handwurzel für Präzisionsgriff; Sprung- und Fersenbein für den Gang."
            ),
            clinicalFact = "Scaphoid has retrograde blood supply; tarsal tunnel lies posterior to medial malleolus",
            location = "Distal upper & lower extremities",
            glbNodeHints = listOf("carpal", "metacarpal", "phalanx", "scaphoid", "tarsal", "calcaneus", "talus", "metatarsal"),
            glbPackId = "skeletal_male",
            anchorX = 0.42f, anchorY = -0.10f, anchorZ = 0.04f,
            accentHex = 0xFFE2E8F0L
        ),
        AnatomyStructure(
            id = "musc_facial_forearm_tendons",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.MUSCULAR,
            category = StructureCategory.MUSCLE,
            region = AnatomyRegion.HEAD_NECK,
            dissectionLayer = DissectionLayer.SUPERFICIAL_MUSCLES,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Facial Muscles, Deep Back & Achilles Tendon",
                latin = "Musculi faciei, Erector spinae et Tendo calcaneus",
                arabic = "عضلات الوجه والظهر العميقة ووتر أخيل",
                japanese = "顔面表情筋・脊柱起立筋・アキレス腱",
                chinese = "面肌、竖脊肌与跟腱",
                spanish = "Músculos faciales, erector espinal y tendón de Aquiles",
                french = "Muscles faciaux, érecteurs du rachis et tendon d'Achille",
                german = "Mimische Muskulatur, Rückenstrecker & Achillessehne"
            ),
            summary = LocalizedText(
                en = "CN VII muscles of facial expression, deep postural erector spinae, forearm flexors, and dense collagenous tendons.",
                ar = "عضلات التعبير الوجهي وعضلات العمود الفقري العميقة والأوتار الكولاجينية القوية مثل وتر أخيل.",
                ja = "顔面神経支配の表情筋、姿勢保持の脊柱起立筋、強靭なアキレス腱・手屈筋群を網羅します。",
                zh = "含面神经支配的面部表情肌、维持直立的竖脊肌及强韧的跟腱。",
                es = "Músculos de expresión facial, musculatura postural profunda y tendón calcáneo.",
                fr = "Muscles de la mimique, érecteurs spinaux profonds et tendon calcanéen.",
                de = "Mimische Gesichtsmuskeln, tiefe Rückenstrecker und Achillessehne."
            ),
            functionNote = LocalizedText(
                en = "Muscles transmit contractile force to bone via dense regular collagenous tendons (e.g., calcaneal tendon inserts gastrocnemius/soleus into calcaneus).",
                ar = "تنقل العضلات قوة الانقباض إلى العظام عبر الأوتار الكولاجينية الكثيفة لتوليد الحركة.",
                ja = "骨格筋の収縮力は密性結合組織の腱を介して骨へ伝わり、関節運動を生みます。",
                zh = "骨骼肌通过致密规则胶原腱将张力传至骨骼，驱动关节力矩。",
                es = "Los tendones colagenosos transmiten la fuerza muscular hacia inserciones óseas.",
                fr = "Les tendons collagéniques transmettent la traction musculaire aux leviers osseux.",
                de = "Kollagene Sehnen übertragen Muskelkraft auf knöcherne Hebelarme."
            ),
            clinicalFact = "Bell's palsy impairs ipsilateral CN VII facial muscles; Achilles reflex tests S1–S2 nerve roots",
            location = "Craniofacial planes, paravertebral gutters, forearm & posterior ankle",
            nerveSupply = "CN VII (facial expression), dorsal rami (erector spinae), tibial/median/radial nerves",
            glbNodeHints = listOf("orbicularis", "masseter", "erector spinae", "calcaneal tendon", "flexor", "extensor"),
            glbPackId = "muscular_male",
            anchorX = -0.18f, anchorY = -0.68f, anchorZ = -0.06f,
            accentHex = 0xFFDC2626L
        )
    )
}
