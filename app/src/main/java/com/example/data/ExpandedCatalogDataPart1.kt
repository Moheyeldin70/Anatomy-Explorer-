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

object ExpandedCatalogDataPart1 {
    val structures: List<AnatomyStructure> = listOf(
        // ================= ENDOCRINE SYSTEM =================
        AnatomyStructure(
            id = "endo_pituitary",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.ENDOCRINE,
            category = StructureCategory.GLAND,
            region = AnatomyRegion.HEAD_NECK,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Pituitary Gland (Hypophysis)",
                latin = "Glandula pituitaria (Hypophysis)",
                arabic = "الغدة النخامية",
                japanese = "下垂体",
                chinese = "垂体",
                spanish = "Glándula pituitaria",
                french = "Hypophyse",
                german = "Hypophyse (Hirnanhangsdrüse)"
            ),
            summary = LocalizedText(
                en = "Master neuroendocrine gland nestled inside the sella turcica of the sphenoid bone, linked to the hypothalamus.",
                ar = "الغدة الصماء الرئيسية المستقرة داخل السرج التركي للعظم الوتدي والمتصلة تحت المهاد.",
                ja = "蝶形骨のトルコ鞍に収まり、視床下部と連携してホルモン分泌を統括する内分泌腺です。",
                zh = "位于蝶骨垂体窝内的内分泌总控腺体，与下丘脑相连调控全身多种激素。",
                es = "Glándula endocrina maestra alojada en la silla turca del esfenoides.",
                fr = "Glande endocrine maîtresse logée dans la selle turcique du sphénoïde.",
                de = "Zentrale endokrine Drüse in der Sella turcica des Keilbeins."
            ),
            functionNote = LocalizedText(
                en = "Anterior lobe secretes GH, TSH, ACTH, FSH, LH, Prolactin; posterior lobe releases Oxytocin and ADH (vasopressin).",
                ar = "الفص الأمامي يفرز هرمونات النمو والغدة الدرقية والقشرية والتناسلية؛ والفص الخلفي يفرز الأوكسيتوسين والـ ADH.",
                ja = "前葉は成長ホルモン・TSH・ACTH・性腺刺激ホルモン・プロラクチンを、後葉はバソプレシンとオキシトシンを分泌します。",
                zh = "腺垂体分泌GH、TSH、ACTH、FSH、LH和泌乳素；神经垂体释放抗利尿激素和催产素。",
                es = "Lóbulo anterior secreta GH, TSH, ACTH, FSH, LH; posterior libera oxitocina y ADH.",
                fr = "Lobe antérieur sécrète GH, TSH, ACTH, FSH, LH ; postérieur libère ocytocine et ADH.",
                de = "Vorderlappen bildet GH, TSH, ACTH, FSH, LH; Hinterlappen setzt ADH und Oxytocin frei."
            ),
            clinicalFact = "Optic chiasm lies directly superior; tumors may cause bitemporal hemianopsia",
            location = "Hypophyseal fossa of sella turcica, sphenoid bone, middle cranial fossa",
            relationships = "Superior: optic chiasm & diaphragma sellae; Lateral: cavernous sinuses & CN III, IV, V1, V2, VI",
            internalStructures = "Adenohypophysis (pars distalis, tuberalis, intermedia) & Neurohypophysis (pars nervosa, infundibulum)",
            bloodSupply = "Superior & inferior hypophyseal arteries (from internal carotid artery); hypothalamo-hypophyseal portal system",
            nerveSupply = "Hypothalamo-hypophyseal tract (supraoptic & paraventricular nuclei)",
            variations = "Presence of Rathke's cleft cysts or empty sella variants",
            synonyms = listOf("hypophysis", "adenohypophysis", "neurohypophysis", "master gland"),
            glbNodeHints = listOf("adenohypophysis", "neurohypophysis", "pituitary"),
            glbPackId = "endocrine_male",
            anchorX = 0f, anchorY = 1.46f, anchorZ = 0.04f,
            accentHex = 0xFFF59E0BL
        ),
        AnatomyStructure(
            id = "endo_pineal",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.ENDOCRINE,
            category = StructureCategory.GLAND,
            region = AnatomyRegion.HEAD_NECK,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Pineal Gland",
                latin = "Glandula pinealis (Corpus pineale)",
                arabic = "الغدة الصنوبرية",
                japanese = "松果体",
                chinese = "松果体",
                spanish = "Glándula pineal",
                french = "Glande pinéale",
                german = "Zirbeldrüse (Epiphyse)"
            ),
            summary = LocalizedText(
                en = "Small pinecone-shaped epithalamic gland projecting posteriorly from the third ventricle roof.",
                ar = "غدة صغيرة مخروطية الشكل في المهاد العلوي تنظم الساعة البيولوجية.",
                ja = "第三脳室後壁に位置し、概日リズムを調節するメラトニンを分泌する内分泌器官です。",
                zh = "位于第三脑室后顶部的松果状内分泌腺，调控昼夜节律。",
                es = "Pequeña glándula epitálamica que regula los ritmos circadianos mediante melatonina.",
                fr = "Petite glande épithalamique sécrétant la mélatonine pour le rythme circadien.",
                de = "Kleine Drüse im Epithalamus zur Steuerung des Schlaf-Wach-Rhythmus."
            ),
            functionNote = LocalizedText(
                en = "Synthesizes and secretes melatonin in response to darkness via the retinohypothalamic-SCN pathway.",
                ar = "تصنع وتفرز هرمون الميلاتونين استجابة للظلام لتنظيم النوم واليقظة.",
                ja = "網膜視床下部路からの暗期信号を受け、睡眠と覚醒のサイクルを司るメラトニンを分泌します。",
                zh = "受视网膜-下丘脑视交叉上核通路调控，在黑暗中分泌褪黑素。",
                es = "Sintetiza melatonina en respuesta a la oscuridad.",
                fr = "Synthétise la mélatonine en réponse à l'obscurité.",
                de = "Produziert Melatonin bei Dunkelheit über den Nucleus suprachiasmaticus."
            ),
            clinicalFact = "Frequently calcifies in adults ('brain sand' / corpora arenacea) visible on midline CT",
            location = "Epithalamus, posterior wall of third ventricle above superior colliculi",
            bloodSupply = "Posterior choroidal branches of posterior cerebral artery",
            nerveSupply = "Postganglionic sympathetic fibers from superior cervical ganglion",
            synonyms = listOf("epiphysis cerebri", "pineal body"),
            glbNodeHints = listOf("pineal"),
            glbPackId = "endocrine_male",
            anchorX = 0f, anchorY = 1.48f, anchorZ = -0.05f,
            accentHex = 0xFFD97706L
        ),
        AnatomyStructure(
            id = "endo_thyroid",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.ENDOCRINE,
            category = StructureCategory.GLAND,
            region = AnatomyRegion.HEAD_NECK,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Thyroid Gland",
                latin = "Glandula thyroidea",
                arabic = "الغدة الدرقية",
                japanese = "甲状腺",
                chinese = "甲状腺",
                spanish = "Glándula tiroides",
                french = "Glande thyroïde",
                german = "Schilddrüse"
            ),
            summary = LocalizedText(
                en = "Butterfly-shaped bilobed endocrine gland wrapping anteriorly around the C5–T1 trachea below the larynx.",
                ar = "غدة صماء تشبه الفراشة بفصين يلتفان حول القصبة الهوائية أسفل الحنجرة.",
                ja = "喉頭の下方で気管の前面と側面を包む蝶形の大きな内分泌腺です。",
                zh = "位于喉下方、气管前两侧的蝴蝶形双叶内分泌腺。",
                es = "Glándula endocrina en forma de mariposa situada sobre la tráquea cervical.",
                fr = "Glande endocrine en papillon entourant la trachée sous le larynx.",
                de = "Schmetterlingsförmige Hormondrüse vor der oberen Luftröhre."
            ),
            functionNote = LocalizedText(
                en = "Follicular cells produce T4 and T3 controlling basal metabolic rate; parafollicular C-cells secrete calcitonin.",
                ar = "تنتج هرموني الثيروكسين T4 و T3 لتنظيم الأيض الأساسي والكالسيتونين لخفض كالسيوم الدم.",
                ja = "濾胞細胞が基礎代謝を高めるT3・T4を、傍濾胞細胞がカルシトニンを分泌します。",
                zh = "滤泡上皮分泌T3和T4调节基础代谢率；滤泡旁细胞分泌降钙素。",
                es = "Produce tiroxina (T4), triyodotironina (T3) y calcitonina.",
                fr = "Produit T3, T4 régulant le métabolisme basal et la calcitonine.",
                de = "Bildet T3, T4 zur Stoffwechselregulation sowie Calcitonin."
            ),
            clinicalFact = "Recurrent laryngeal nerve runs in tracheoesophageal groove immediately posterior",
            location = "Anterior neck (C5–T1 vertebral levels), investing pretracheal fascia",
            relationships = "Posterior: trachea, esophagus, parathyroid glands, recurrent laryngeal nerves",
            internalStructures = "Right & left lobes, central isthmus, colloid-filled thyroid follicles",
            bloodSupply = "Superior thyroid artery (ECA) & Inferior thyroid artery (thyrocervical trunk)",
            nerveSupply = "Cervical sympathetic ganglia (vasomotor)",
            variations = "Pyramidal lobe (~40–50% of individuals) or thyroidea ima artery",
            synonyms = listOf("thyroid", "glandula thyroidea"),
            glbNodeHints = listOf("thyroid gland"),
            glbPackId = "endocrine_male",
            anchorX = 0f, anchorY = 1.15f, anchorZ = 0.08f,
            accentHex = 0xFFFB7185L
        ),
        AnatomyStructure(
            id = "endo_parathyroid",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.ENDOCRINE,
            category = StructureCategory.GLAND,
            region = AnatomyRegion.HEAD_NECK,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.EDUCATIONAL_PROCEDURAL,
            name = AnatomicalName(
                english = "Parathyroid Glands",
                latin = "Glandulae parathyroideae",
                arabic = "الغدد جارات الدرقية",
                japanese = "上皮小体 (副甲状腺)",
                chinese = "甲状旁腺",
                spanish = "Glándulas paratiroides",
                french = "Glandes parathyroïdes",
                german = "Nebenschilddrüsen"
            ),
            summary = LocalizedText(
                en = "Four tiny rice-grain-sized glands embedded on the posterior surface of the thyroid lobes.",
                ar = "أربع غدد صغيرة بحجم حبة الأرز تقع على السطح الخلفي لفصي الغدة الدرقية.",
                ja = "甲状腺の後面に通常4個埋在する米粒大の内分泌腺で、血中カルシウムを調節します。",
                zh = "位于甲状腺左右叶背侧的四个微小扁椭圆形腺体，维持血钙稳态。",
                es = "Cuatro pequeñas glándulas situadas en la cara posterior de la tiroides.",
                fr = "Quatre petites glandes situées à la face postérieure de la thyroïde.",
                de = "Vier linsengroße Drüsen an der Rückseite der Schilddrüse."
            ),
            functionNote = LocalizedText(
                en = "Chief cells secrete Parathyroid Hormone (PTH), raising serum calcium via bone, kidney, and vitamin D activation.",
                ar = "تفرز هرمون الباراثورمون (PTH) لرفع مستوى الكالسيوم في الدم وتنشيط فيتامين د.",
                ja = "副甲状腺ホルモン（PTH）を分泌し、骨吸収・腎での再吸収・ビタミンD活性化により血中カルシウムを上げます。",
                zh = "分泌甲状旁腺激素（PTH），升高血钙并促进活性维生素D生成。",
                es = "Secretan parathormona (PTH) para elevar el calcio sérico.",
                fr = "Sécrètent la parathormone (PTH) régulant la calcémie.",
                de = "Bilden Parathormon (PTH) zur Erhöhung des Blutkalziums."
            ),
            clinicalFact = "Typically 4 glands; inferior parathyroids migrate from 3rd pharyngeal pouch",
            location = "Posterior aspect of superior & inferior poles of thyroid lobes",
            bloodSupply = "Inferior thyroid arteries (primary supply to both superior and inferior glands)",
            synonyms = listOf("parathyroids"),
            anchorX = 0.04f, anchorY = 1.14f, anchorZ = 0.03f,
            accentHex = 0xFFFACC15L
        ),
        AnatomyStructure(
            id = "endo_adrenal",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.ENDOCRINE,
            category = StructureCategory.GLAND,
            region = AnatomyRegion.ABDOMEN,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Adrenal (Suprarenal) Glands",
                latin = "Glandulae suprarenales",
                arabic = "الغدتان الكظريتان",
                japanese = "副腎",
                chinese = "肾上腺",
                spanish = "Glándulas suprarrenales",
                french = "Glandes surrénales",
                german = "Nebennieren"
            ),
            summary = LocalizedText(
                en = "Retroperitoneal endocrine glands crowning the superior poles of both kidneys inside Gerota's fascia.",
                ar = "غدتان صماوان تقعان فوق القطب العلوي لكل كلية وتفرزان الكورتيزول والأدرينالين.",
                ja = "左右の腎臓の上極に帽子のように乗る後腹膜器官で、皮質と髄質からなります。",
                zh = "位于双肾上方的腹膜后内分泌腺，分为皮质与髓质。",
                es = "Glándulas retroperitoneales situadas sobre el polo superior de ambos riñones.",
                fr = "Glandes rétropéritonéales coiffant le pôle supérieur de chaque rein.",
                de = "Retroperitoneale Hormondrüsen auf den oberen Nierenpolen."
            ),
            functionNote = LocalizedText(
                en = "Cortex produces aldosterone, cortisol & androgens; medulla secretes epinephrine & norepinephrine.",
                ar = "القشرة تفرز الألدوستيرون والكورتيزول؛ واللب يفرز الإبينفرين والنورإبينفرين للاستجابة للضغط.",
                ja = "皮質はアルドステロン・コルチゾール・アンドロゲンを、髄質はアドレナリン・ノルアドレナリンを分泌します。",
                zh = "皮质分泌醛固酮、皮质醇和性激素；髓质释放肾上腺素和去甲肾上腺素。",
                es = "Corteza produce aldosterona y cortisol; médula secreta adrenalina y noradrenalina.",
                fr = "Cortex produit aldostérone et cortisol ; médulla sécrète adrénaline et noradrénaline.",
                de = "Rinde bildet Aldosteron und Cortisol; Mark schüttet Adrenalin und Noradrenalin aus."
            ),
            clinicalFact = "Right gland is pyramidal; left is semilunar • Venous drainage: R -> IVC, L -> left renal vein",
            location = "Superior poles of kidneys, retroperitoneal T12–L1",
            internalStructures = "Zona glomerulosa, zona fasciculata, zona reticularis, chromaffin medulla",
            bloodSupply = "Superior (inferior phrenic), middle (aorta), inferior (renal artery) suprarenal arteries",
            nerveSupply = "Preganglionic sympathetic fibers via splanchnic nerves directly to chromaffin cells",
            synonyms = listOf("suprarenal gland", "adrenal cortex", "adrenal medulla"),
            glbNodeHints = listOf("suprarenal gland"),
            glbPackId = "endocrine_male",
            anchorX = 0.18f, anchorY = 0.25f, anchorZ = -0.10f,
            accentHex = 0xFFF59E0BL
        ),

        // ================= RESPIRATORY ADDITIONS =================
        AnatomyStructure(
            id = "resp_nasal_pharynx_larynx",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.RESPIRATORY,
            category = StructureCategory.ORGAN,
            region = AnatomyRegion.HEAD_NECK,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Nasal Cavity, Pharynx & Larynx",
                latin = "Cavitas nasi, Pharynx et Larynx",
                arabic = "التجويف الأنفي والبلعوم والحنجرة",
                japanese = "鼻腔・咽頭・喉頭",
                chinese = "鼻腔、咽与喉",
                spanish = "Cavidad nasal, faringe y laringe",
                french = "Cavité nasale, pharynx et larynx",
                german = "Nasenhöhle, Rachen und Kehlkopf"
            ),
            summary = LocalizedText(
                en = "Upper conducting airway that warms, humidifies, and filters inhaled air while guarding vocal cords.",
                ar = "المجرى التنفسي العلوي الذي يدفئ ويرطب الهواء المستنشق ويحمي الأحبال الصوتية.",
                ja = "吸気を加温・加湿・濾過し、気道防御と発声を担う上気道構造です。",
                zh = "上呼吸道，负责加温湿润过滤空气并实现吞咽保护与发声。",
                es = "Vía aérea superior que filtra, calienta y humedece el aire y alberga las cuerdas vocales.",
                fr = "Voies aériennes supérieures filtrant l'air et abritant les cordes vocales.",
                de = "Obere Atemwege zur Erwärmung, Befeuchtung und Stimmbildung."
            ),
            functionNote = LocalizedText(
                en = "Three nasal conchae increase mucosal surface area; epiglottis closes the laryngeal inlet during swallowing.",
                ar = "القرينات الأنفية ترطب الهواء، ولسان المزمار يغلق مدخل الحنجرة أثناء البلع.",
                ja = "鼻甲介が粘膜表面積を広げ、喉頭蓋が嚥下時に気管への誤嚥を防ぎます。",
                zh = "鼻甲增大黏膜面积；吞咽时会厌关闭喉口防止误吸。",
                es = "Los cornetes humidifican el aire; la epiglotis protege la vía aérea.",
                fr = "Les cornets humidifient l'air ; l'épiglotte protège le larynx.",
                de = "Nasenmuscheln befeuchten die Luft; der Kehldeckel schützt beim Schlucken."
            ),
            clinicalFact = "Cricothyroid membrane (between thyroid & cricoid cartilages) is landmark for emergency airway",
            location = "Midface and anterior neck (skull base to C6 cricoid cartilage)",
            internalStructures = "Superior/middle/inferior nasal conchae, naso/oro/laryngopharynx, thyroid/cricoid/arytenoid cartilages, vocal folds",
            nerveSupply = "CN I (olfaction), CN V, CN IX, CN X (superior & recurrent laryngeal nerves)",
            synonyms = listOf("larynx", "pharynx", "nasal cavity", "voice box", "epiglottis"),
            glbNodeHints = listOf("larynx", "thyroid cartilage", "cricoid", "epiglottis", "pharynx", "nasal"),
            glbPackId = "respiratory_male",
            anchorX = 0f, anchorY = 1.24f, anchorZ = 0.08f,
            accentHex = 0xFF38BDF8L
        ),
        AnatomyStructure(
            id = "resp_bronchi_alveoli",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.RESPIRATORY,
            category = StructureCategory.ORGAN,
            region = AnatomyRegion.THORAX,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Bronchial Tree & Alveoli",
                latin = "Arbor bronchialis et Alveoli pulmonis",
                arabic = "الشجرة القصبية والحويصلات الهوائية",
                japanese = "気管支樹と肺胞",
                chinese = "支气管树与肺泡",
                spanish = "Árbol bronquial y alvéolos",
                french = "Arbre bronchique et alvéoles",
                german = "Bronchialbaum und Alveolen"
            ),
            summary = LocalizedText(
                en = "Branching airway generations terminating in ~300–500 million microscopic alveoli for gas exchange.",
                ar = "تفرعات قصبية متدرجة تنتهي بحوالي ٣٠٠–٥٠٠ مليون حويصلة هوائية لتبادل الغازات.",
                ja = "気管から分枝を繰り返して約3〜5億個の肺胞へ至り、ガス交換を行う気道系です。",
                zh = "由主支气管逐级分支至3–5亿个肺泡的结构，完成肺换气。",
                es = "Ramificación bronquial que culmina en millones de alvéolos para el intercambio gaseoso.",
                fr = "Ramifications bronchiques se terminant en millions d'alvéoles pulmonaires.",
                de = "Verzweigter Bronchialbaum bis zu Millionen Alveolen für den Gasaustausch."
            ),
            functionNote = LocalizedText(
                en = "Type I pneumocytes form the thin blood-air barrier (~0.5 μm) for O₂/CO₂ diffusion; Type II cells secrete surfactant.",
                ar = "الخلايا السنخية من النوع الأول تنفذ تبادل O₂ و CO₂، والنوع الثاني تفرز الفاعل بالسطح (Surfactant).",
                ja = "I型肺胞上皮細胞がガス拡散を担い、II型細胞が肺サーファクタントを分泌して虚脱を防ぎます。",
                zh = "I型肺泡细胞构成气血屏障进行O₂/CO₂弥散；II型细胞分泌表面活性物质。",
                es = "Neumocitos tipo I permiten difusión de O₂/CO₂; tipo II producen surfactante.",
                fr = "Pneumocytes I assurent la diffusion ; pneumocytes II produisent le surfactant.",
                de = "Typ-I-Pneumozyten ermöglichen Gasaustausch; Typ-II bilden Surfactant."
            ),
            clinicalFact = "Right main bronchus is wider, shorter, and more vertical than left",
            location = "Thoracic cavity within pulmonary hila and parenchyma",
            bloodSupply = "Bronchial arteries (from thoracic aorta) for conducting walls; pulmonary capillaries for alveoli",
            nerveSupply = "Pulmonary plexus (vagus parasympathetics cause bronchoconstriction; T2–T5 sympathetics dilate)",
            synonyms = listOf("bronchi", "bronchioles", "alveoli", "segmental bronchus"),
            glbNodeHints = listOf("bronchus", "trachea", "carina"),
            glbPackId = "respiratory_male",
            anchorX = 0.14f, anchorY = 0.68f, anchorZ = 0.04f,
            accentHex = 0xFF0EA5E9L
        ),

        // ================= DIGESTIVE ADDITIONS =================
        AnatomyStructure(
            id = "dig_salivary_mouth",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.DIGESTIVE,
            category = StructureCategory.ORGAN,
            region = AnatomyRegion.HEAD_NECK,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Oral Cavity, Tongue & Salivary Glands",
                latin = "Cavitas oris, Lingua et Glandulae salivariae",
                arabic = "تجويف الفم واللسان والغدد اللعابية",
                japanese = "口腔・舌・唾液腺",
                chinese = "口腔、舌与唾液腺",
                spanish = "Cavidad oral, lengua y glándulas salivales",
                french = "Cavité orale, langue et glandes salivaires",
                german = "Mundhöhle, Zunge und Speicheldrüsen"
            ),
            summary = LocalizedText(
                en = "Entry of the digestive tract combining mechanical mastication, taste perception, and salivary amylase digestion.",
                ar = "مدخل الجهاز الهضمي الذي يجمع بين المضغ والتذوق وبداية الهضم الإنزيمي عبر اللعاب.",
                ja = "咀嚼・味覚・唾液アミラーゼによる初期消化を担う消化管の入り口です。",
                zh = "消化道起始部，完成咀嚼、味觉感知和唾液淀粉酶初消化。",
                es = "Entrada del tubo digestivo responsable de masticación, gusto y secreción salival.",
                fr = "Entrée du tube digestif assurant mastication, goût et digestion salivaire.",
                de = "Eingang des Verdauungstrakts für Kauen, Schmecken und Speichelbildung."
            ),
            functionNote = LocalizedText(
                en = "Parotid, submandibular, and sublingual glands secrete 1–1.5 L/day of saliva containing amylase & IgA.",
                ar = "الغدد النكافية وتحت الفك وتحت اللسان تفرز ١–١.٥ لتر يومياً من اللعاب.",
                ja = "耳下腺・顎下腺・舌下腺が1日約1〜1.5Lの唾液を分泌します。",
                zh = "腮腺、下颌下腺和舌下腺每日分泌约1–1.5升含淀粉酶的唾液。",
                es = "Parótida, submandibular y sublingual producen 1–1.5 L de saliva diarios.",
                fr = "Parotide, submandibulaire et sublinguale sécrètent 1 à 1,5 L/jour.",
                de = "Ohr-, Unterkiefer- und Unterzungenspeicheldrüse bilden 1–1,5 L Speichel/Tag."
            ),
            clinicalFact = "Facial nerve (CN VII) courses through the parotid gland without innervating it",
            location = "Oral region, submandibular triangle, and retromandibular bed",
            nerveSupply = "Tongue motor: CN XII; anterior 2/3 taste: CN VII (chorda tympani); posterior 1/3: CN IX",
            synonyms = listOf("parotid", "submandibular", "sublingual", "tongue", "lingua"),
            glbNodeHints = listOf("parotid", "submandibular", "sublingual", "tongue"),
            glbPackId = "digestive_male",
            anchorX = 0.06f, anchorY = 1.38f, anchorZ = 0.08f,
            accentHex = 0xFFEA580CL
        ),
        AnatomyStructure(
            id = "dig_esophagus",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.DIGESTIVE,
            category = StructureCategory.ORGAN,
            region = AnatomyRegion.THORAX,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Esophagus",
                latin = "Oesophagus",
                arabic = "المريء",
                japanese = "食道",
                chinese = "食管",
                spanish = "Esófago",
                french = "Œsophage",
                german = "Speiseröhre (Ösophagus)"
            ),
            summary = LocalizedText(
                en = "25 cm fibromuscular tube descending through the posterior mediastinum to deliver food boluses to the stomach.",
                ar = "أنبوب عضلي طوله ~٢٥ سم يمتد في المنصف الخلفي لنقل الطعام إلى المعدة عبر الحركة الدودية.",
                ja = "咽頭から後縦隔を経て胃へ食物を蠕動運動で運ぶ約25cmの筋性管です。",
                zh = "长约25厘米的肌性管道，沿后纵隔下行将食团送入胃内。",
                es = "Tubo fibromuscular de 25 cm que transporta el bolo alimenticio al estómago.",
                fr = "Conduit musculaire de 25 cm transportant le bol alimentaire vers l'estomac.",
                de = "25 cm langer Muskelschlauch vom Rachen zum Magen."
            ),
            functionNote = LocalizedText(
                en = "Transition from skeletal (upper third) to smooth muscle (lower third) with coordinated peristalsis and LES sphincter.",
                ar = "تنتقل عضلاته من إرادية في الأعلى إلى ملساء في الأسفل مع صمام مريئي سفلي يمنع الارتجاع.",
                ja = "上部は横紋筋、下部は平滑筋で構成され、下部食道括約筋が逆流を防ぎます。",
                zh = "肌层由上段骨骼肌过渡为下段平滑肌，下食管括约肌防止反流。",
                es = "Peristalsis coordinada y esfínter esofágico inferior antirreflujo.",
                fr = "Péristaltisme coordonné et sphincter inférieur anti-reflux.",
                de = "Koordinierte Peristaltik und unterer Ösophagussphinkter."
            ),
            clinicalFact = "Pierces diaphragm at T10 vertebral level • Constrictions: cricopharyngeus, aortic/bronchial, LES",
            location = "C6 to T11 vertebral levels (cervical, thoracic, abdominal segments)",
            bloodSupply = "Inferior thyroid, esophageal branches of aorta, left gastric artery",
            nerveSupply = "Vagus nerve (CN X) esophageal plexus & thoracic sympathetics",
            synonyms = listOf("oesophagus", "gullet"),
            glbNodeHints = listOf("esophagus", "oesophagus"),
            glbPackId = "digestive_male",
            anchorX = 0f, anchorY = 0.78f, anchorZ = -0.06f,
            accentHex = 0xFFD97706L
        ),
        AnatomyStructure(
            id = "dig_gallbladder_pancreas",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.DIGESTIVE,
            category = StructureCategory.ORGAN,
            region = AnatomyRegion.ABDOMEN,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Gallbladder & Pancreas",
                latin = "Vesica biliaris et Pancreas",
                arabic = "المرارة والبنكرياس",
                japanese = "胆嚢と膵臓",
                chinese = "胆囊与胰腺",
                spanish = "Vesícula biliar y páncreas",
                french = "Vésicule biliaire et pancréas",
                german = "Gallenblase und Bauchspeicheldrüse"
            ),
            summary = LocalizedText(
                en = "Accessory hepatobiliary and mixed exocrine/endocrine organs discharging bile and enzymes into the duodenum.",
                ar = "أعضاء ملحقة بالجهاز الهضمي تركز العصارة الصفراوية وتفرز الإنزيمات الهاضمة والأنسولين.",
                ja = "胆汁の濃縮・貯蔵を担う胆嚢と、消化酵素およびインスリン等を分泌する膵臓です。",
                zh = "浓缩储存胆汁的胆囊与兼具外分泌消化酶和内分泌胰岛功能的胰腺。",
                es = "Órganos accesorios que almacenan bilis y secretan enzimas digestivas e insulina.",
                fr = "Organes annexes stockant la bile et sécrétant enzymes et insuline.",
                de = "Gallenblase speichert Galle; Pankreas bildet Verdauungsenzyme und Insulin."
            ),
            functionNote = LocalizedText(
                en = "CCK triggers gallbladder contraction; pancreatic acini release amylase/lipase/proteases while Islets of Langerhans secrete insulin & glucagon.",
                ar = "تفرز المرارة الصفراء لاستحلاب الدهون؛ والبنكرياس يفرز الإنزيمات وجزر لانغرهانس تنظم سكر الدم.",
                ja = "CCK刺激で胆嚢が収縮し胆汁を排出し、膵ランゲルハンス島がインスリン・グルカゴンで血糖調節を行います。",
                zh = "胆囊释放胆汁乳化脂肪；胰腺腺泡分泌消化酶，胰岛调节血糖。",
                es = "Emulsión de grasas por bilis y regulación glucémica por islotes de Langerhans.",
                fr = "Émulsification des lipides et régulation glycémique par les îlots de Langerhans.",
                de = "Fettemulgierung durch Galle und Blutzuckerregulation durch Langerhans-Inseln."
            ),
            clinicalFact = "Common bile duct and main pancreatic duct unite at hepatopancreatic ampulla (of Vater)",
            location = "Right upper quadrant (gallbladder fossa) & retroperitoneal epigastrium L1–L2 (pancreas)",
            bloodSupply = "Cystic artery (from R hepatic); splenic & pancreaticoduodenal arteries",
            synonyms = listOf("pancreas", "gallbladder", "islets of langerhans", "bile duct"),
            glbNodeHints = listOf("gallbladder", "pancreas", "biliary", "cystic duct", "pancreatic"),
            glbPackId = "digestive_male",
            anchorX = 0.04f, anchorY = 0.22f, anchorZ = 0.02f,
            accentHex = 0xFF65A30DL
        ),
        AnatomyStructure(
            id = "dig_appendix_rectum",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.DIGESTIVE,
            category = StructureCategory.ORGAN,
            region = AnatomyRegion.PELVIS_PERINEUM,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Appendix, Rectum & Anal Canal",
                latin = "Appendix vermiformis, Rectum et Canalis analis",
                arabic = "الزائدة الدودية والمستقيم والقناة الشرجية",
                japanese = "虫垂・直腸・肛門管",
                chinese = "阑尾、直肠与肛管",
                spanish = "Apéndice, recto y canal anal",
                french = "Appendice, rectum et canal anal",
                german = "Blinddarmfortsatz, Rektum und Analkanal"
            ),
            summary = LocalizedText(
                en = "Terminal large intestinal lymphoid appendage and pelvic reservoir/outlet controlling defecation continence.",
                ar = "البنية اللمفاوية المتصلة بالأعور (الزائدة) والجزء النهائي من الأمعاء الغليظة للتحكم بالإخراج.",
                ja = "盲腸に付着するリンパ組織豊富な虫垂と、排便調節を担う直腸・肛門管です。",
                zh = "附着于盲端的淋巴性阑尾及控制排便与节制的直肠肛管。",
                es = "Apéndice linfoide cecal y segmento terminal encargado de la continencia fecal.",
                fr = "Appendice lymphoïde cæcal et segment terminal de continence fécale.",
                de = "Lymphatischer Wurmfortsatz sowie Enddarm mit Kontinenzapparat."
            ),
            functionNote = LocalizedText(
                en = "Appendix acts as a gut microbiome & mucosal immune reservoir; internal (involuntary) and external (voluntary) anal sphincters regulate continence.",
                ar = "الزائدة تحفظ نبيت الأمعاء المناعي، والعضلتان العاصرتان للشرح تتحكمان بالإخراج.",
                ja = "虫垂は腸内細菌叢の保護に寄与し、内・外肛門括約筋が排便を精密に制御します。",
                zh = "阑尾参与肠道菌群与黏膜免疫；内外肛门括约肌共同维持排便控制。",
                es = "Reservorio inmunitario microbiano y control esfinteriano de continencia.",
                fr = "Réservoir immunitaire et contrôle sphinctérien de la continence.",
                de = "Mikrobiom-Reservoir und doppelter Schließmuskelapparat."
            ),
            clinicalFact = "Appendiceal base maps to McBurney's point; pectinate line separates visceral from somatic innervation",
            location = "Right iliac fossa (appendix) & true pelvis S3 to perineum (rectum/anal canal)",
            bloodSupply = "Appendicular artery (ileocolic); superior, middle & inferior rectal arteries",
            synonyms = listOf("appendix", "vermiform appendix", "rectum", "anal canal"),
            glbNodeHints = listOf("appendix", "rectum", "anal", "cecum"),
            glbPackId = "digestive_male",
            anchorX = -0.18f, anchorY = -0.08f, anchorZ = 0.04f,
            accentHex = 0xFFB45309L
        ),

        // ================= INTEGUMENTARY & LYMPHATIC SYSTEMS =================
        AnatomyStructure(
            id = "integ_skin_layers",
            sceneMode = AnatomySceneMode.FEMALE_PELVIS_3D,
            system = BodySystem.INTEGUMENTARY,
            category = StructureCategory.INTEGUMENT,
            region = AnatomyRegion.SYSTEMIC,
            dissectionLayer = DissectionLayer.SKIN,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Skin Layers (Epidermis, Dermis & Hypodermis)",
                latin = "Integumentum commune (Cutis et Tela subcutanea)",
                arabic = "طبقات الجلد (البشرة والأدمة والنسيج تحت الجلد)",
                japanese = "皮膚層 (表皮・真皮・皮下組織)",
                chinese = "皮肤层次 (表皮、真皮与皮下组织)",
                spanish = "Capas de la piel (epidermis, dermis e hipodermis)",
                french = "Couches de la peau (épiderme, derme, hypoderme)",
                german = "Hautschichten (Epidermis, Dermis, Subkutis)"
            ),
            summary = LocalizedText(
                en = "The body's largest organ forming a waterproof barrier, thermoregulator, vitamin D synthesizer, and tactile sensor.",
                ar = "أكبر عضو في الجسم يشكل حاجزاً واقياً وينظم الحرارة ويصنع فيتامين د ويستقبل الإحساس.",
                ja = "人体最大の器官としてバリア機能・体温調節・ビタミンD合成・触覚受容を担います。",
                zh = "人体最大器官，承担物理屏障、体温调节、维生素D合成及触温痛觉。",
                es = "Órgano más extenso del cuerpo que protege, termorregula y percibe estímulos.",
                fr = "Plus grand organe du corps assurant protection, thermorégulation et toucher.",
                de = "Größtes Organ des Körpers für Schutz, Thermoregulation und Tastsinn."
            ),
            functionNote = LocalizedText(
                en = "Epidermis (keratinocytes, melanocytes), vascularized Dermis (collagen, sweat glands, Meissner/Pacinian corpuscles), and adipose Hypodermis.",
                ar = "البشرة للوقاية والصبغة، والأدمة للأوعية والغدد العرقية والمستقبلات، وتحت الجلد لتخزين الدهون والعزل.",
                ja = "表皮（角化細胞・メラノサイト）、真皮（膠原線維・汗腺・感覚受容器）、皮下組織（脂肪層）の三層から成ります。",
                zh = "表皮含角质形成细胞，真皮含胶原纤维与汗腺，皮下组织富含脂肪缓冲保温。",
                es = "Tres capas: epidermis protectora, dermis vascularizada e hipodermis adiposa.",
                fr = "Trois couches : épiderme protecteur, derme vascularisé et hypoderme adipeux.",
                de = "Dreischichtiger Aufbau aus Epidermis, kollagenreicher Dermis und Subkutis."
            ),
            clinicalFact = "Surface area ~1.5–2.0 m² • Langer's cleavage lines guide surgical incisions",
            location = "External enveloping surface across entire human body",
            internalStructures = "Stratum corneum to basale, papillary & reticular dermis, subcutaneous adipose & superficial fascia",
            glbNodeHints = listOf("fat", "skin", "mammary", "areola"),
            glbPackId = "integumentary_female",
            anchorX = 0f, anchorY = 0.55f, anchorZ = 0.16f,
            accentHex = 0xFFFDBA74L
        ),
        AnatomyStructure(
            id = "lymph_spleen_thymus",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.LYMPHATIC,
            category = StructureCategory.LYMPH,
            region = AnatomyRegion.SYSTEMIC,
            dissectionLayer = DissectionLayer.VASCULAR_NERVOUS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Lymphatic Vessels, Nodes, Spleen & Thymus",
                latin = "Systema lymphoideum (Nodi, Splen et Thymus)",
                arabic = "الجهاز اللمفاوي والمناعي (العقد والطحال والتوتة)",
                japanese = "リンパ系・脾臓・胸腺",
                chinese = "淋巴管、淋巴结、脾脏与胸腺",
                spanish = "Sistema linfático, bazo y timo",
                french = "Système lymphatique, rate et thymus",
                german = "Lymphsystem, Milz und Thymus"
            ),
            summary = LocalizedText(
                en = "Immune surveillance network returning interstitial fluid via the thoracic duct while filtering pathogens and maturing lymphocytes.",
                ar = "شبكة مناعية تعيد السائل الخلالي للدم وتنقي اللمف وتنضج الخلايا التائية والبائية.",
                ja = "組織液を静脈系へ戻しつつ病原体を濾過し、T細胞・B細胞の成熟と免疫応答を担います。",
                zh = "回收组织液经胸导管入血，并滤过病原体及成熟免疫细胞。",
                es = "Red inmunitaria que drena linfa por el conducto torácico y madura linfocitos.",
                fr = "Réseau immunitaire drainant la lymphe et assurant la maturation des lymphocytes.",
                de = "Immunologisches Drainagesystem mit Milz, Thymus und Lymphknoten."
            ),
            functionNote = LocalizedText(
                en = "Thymus matures T-cells; spleen filters senescent erythrocytes (red pulp) and mounts adaptive responses (white pulp).",
                ar = "التوتة تنضج الخلايا التائية والطحال يرشح خلايا الدم الحمراء القديمة ويطلق الاستجابة المناعية.",
                ja = "胸腺はT細胞を成熟させ、脾臓は赤脾髄で老廃赤血球を処理し白脾髄で免疫応答を起こします。",
                zh = "胸腺培育T淋巴细胞；脾脏红髓清除衰老红细胞，白髓执行免疫应答。",
                es = "El timo madura linfocitos T; el bazo filtra eritrocitos y coordina inmunidad.",
                fr = "Le thymus mature les lymphocytes T ; la rate filtre les hématies.",
                de = "Thymus prägt T-Lymphozyten; Milz filtert Erythrozyten und aktiviert B/T-Zellen."
            ),
            clinicalFact = "Thoracic duct drains into left venous angle; right lymphatic duct drains right upper quadrant",
            location = "Cervical/axillary/inguinal node chains, LUQ (spleen, ribs 9–11), superior mediastinum (thymus)",
            glbNodeHints = listOf("lymph", "node", "thoracic duct", "spleen", "thymus"),
            glbPackId = "lymphatic_male",
            anchorX = -0.26f, anchorY = 0.28f, anchorZ = -0.04f,
            accentHex = 0xFF34D399L
        ),

        // ================= URINARY REFINEMENTS =================
        AnatomyStructure(
            id = "urin_bladder_urethra",
            sceneMode = AnatomySceneMode.BODY_3D,
            system = BodySystem.URINARY,
            category = StructureCategory.ORGAN,
            region = AnatomyRegion.PELVIS_PERINEUM,
            dissectionLayer = DissectionLayer.INTERNAL_ORGANS,
            fidelityTier = ModelFidelityTier.REAL_GLB_ASSET,
            name = AnatomicalName(
                english = "Ureters, Urinary Bladder & Urethra",
                latin = "Ureter, Vesica urinaria et Urethra",
                arabic = "الحالبان والمثانة البولية والإحليل",
                japanese = "尿管・膀胱・尿道",
                chinese = "输尿管、膀胱与尿道",
                spanish = "Uréteres, vejiga urinaria y uretra",
                french = "Uretères, vessie et urètre",
                german = "Harnleiter, Harnblase und Harnröhre"
            ),
            summary = LocalizedText(
                en = "Muscular lower urinary tract transporting urine via peristalsis to an expandable transitional-epithelium reservoir.",
                ar = "المسالك البولية السفلية التي تنقل البول وتخزنه في المثانة ذات النسيج الانتقالي القابل للتمدد.",
                ja = "尿管の蠕動により運ばれた尿を一時貯留し、排尿反射により排出する下部尿路です。",
                zh = "输尿管蠕动输尿至具移行上皮的膀胱储尿，经尿道排出。",
                es = "Tracto urinario inferior que almacena y excreta orina de forma controlada.",
                fr = "Voies urinaires inférieures stockant et évacuant l'urine de manière contrôlée.",
                de = "Untere Harnwege zum Transport und zur kontrollierten Speicherung von Urin."
            ),
            functionNote = LocalizedText(
                en = "Detrusor smooth muscle contracts under parasympathetic pelvic splanchnic control while external sphincter permits voluntary voiding.",
                ar = "تنقبض عضلة المثانة الدافعة بأمر نظير ودي بينما تتحكم العاصرة الخارجية بالإرادة.",
                ja = "副交感神経（骨盤内臓神経）で排尿筋が収縮し、外尿道括約筋が随意制御を行います。",
                zh = "副交感神经驱动逼尿肌收缩，外括约肌实现自主排尿控制。",
                es = "Músculo detrusor bajo control parasimpático y esfínter externo voluntario.",
                fr = "Muscle détrusor sous contrôle parasympathique et sphincter externe volontaire.",
                de = "Detrusor unter parasympathischer Steuerung und willkürlicher Außensphinkter."
            ),
            clinicalFact = "Physiological ureteral constrictions: UPJ, pelvic brim (iliac crossing), UVJ",
            location = "True pelvis posterior to pubic symphysis",
            internalStructures = "Trigone, detrusor muscle, internal & external urethral sphincters",
            bloodSupply = "Superior & inferior vesical arteries (internal iliac branches)",
            nerveSupply = "Pelvic splanchnic nerves (S2–S4), hypogastric plexus (T11–L2), pudendal nerve (S2–S4)",
            glbNodeHints = listOf("ureter", "urinary bladder", "urethra"),
            glbPackId = "renal_male",
            anchorX = 0f, anchorY = -0.14f, anchorZ = 0.08f,
            accentHex = 0xFF06B6D4L
        )
    )
}
