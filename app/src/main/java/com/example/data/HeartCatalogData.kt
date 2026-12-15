package com.example.data

import com.example.model.AnatomicalName
import com.example.model.AnatomySceneMode
import com.example.model.AnatomyStructure
import com.example.model.BodySystem
import com.example.model.LocalizedText
import com.example.model.StructureCategory

object HeartCatalogData {
    val structures: List<AnatomyStructure> = listOf(
        AnatomyStructure(
            id = "heart_lv",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.HEART,
            name = AnatomicalName(
                english = "Left Ventricle",
                latin = "Ventriculus sinister",
                arabic = "البطين الأيسر",
                japanese = "左心室",
                chinese = "左心室",
                spanish = "Ventrículo izquierdo",
                french = "Ventricule gauche",
                german = "Linke Herzkammer"
            ),
            summary = LocalizedText(
                en = "Thick-walled muscular chamber forming the cardiac apex that pumps oxygenated blood into the aorta.",
                ar = "حجرة عضلية سميكة الجدار تُكوّن قمة القلب وتضخ الدم المؤكسج إلى الشريان الأورطي.",
                ja = "心臓の心尖部を形成する厚い筋壁の心室で、酸素化された血液を大動脈へ送り出します。",
                zh = "构成心尖的厚壁肌性心腔，将含氧血液泵入主动脉供应全身。",
                es = "Cámara muscular de paredes gruesas que forma el ápex y bombea sangre oxigenada hacia la aorta.",
                fr = "Cavité musculaire à paroi épaisse formant l'apex qui propulse le sang oxygéné dans l'aorte.",
                de = "Dickwandige Muskelkammer, die die Herzspitze bildet und sauerstoffreiches Blut in die Aorta pumpt."
            ),
            functionNote = LocalizedText(
                en = "Generates ~120 mmHg systolic pressure for systemic circulation; myocardium is 3x thicker than right ventricle.",
                ar = "يولّد ضغطاً انقباضياً يقارب ١٢٠ ملم زئبق للدورة الجهازية؛ وجداره العضلي أسمك بثلاث مرات من البطين الأيمن.",
                ja = "体循環のために約120mmHgの収縮期圧を生み出し、心筋は右心室の約3倍の厚さがあります。",
                zh = "产生约120 mmHg收缩压驱动体循环，心肌厚度约为右心室的三倍。",
                es = "Genera ~120 mmHg de presión sistólica para la circulación sistémica.",
                fr = "Génère ~120 mmHg de pression systolique pour la circulation systémique.",
                de = "Erzeugt ~120 mmHg systolischen Druck für den Körperkreislauf."
            ),
            clinicalFact = "Wall thickness: 10–15 mm • Supplied by LAD & LCx",
            anchorX = 0.28f, anchorY = -0.32f, anchorZ = 0.24f,
            explodeX = 0.26f, explodeY = -0.22f, explodeZ = 0.16f,
            accentHex = 0xFFE11D48L
        ),
        AnatomyStructure(
            id = "heart_rv",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.HEART,
            name = AnatomicalName(
                english = "Right Ventricle",
                latin = "Ventriculus dexter",
                arabic = "البطين الأيمن",
                japanese = "右心室",
                chinese = "右心室",
                spanish = "Ventrículo derecho",
                french = "Ventricule droit",
                german = "Rechte Herzkammer"
            ),
            summary = LocalizedText(
                en = "Anterior crescent-shaped chamber pumping deoxygenated venous blood into the pulmonary trunk.",
                ar = "حجرة أمامية هلالية الشكل تضخ الدم غير المؤكسج نحو الجذع الرئوي إلى الرئتين.",
                ja = "心臓の前面に位置し、静脈血を肺動脈幹へ送り出す三日月形の心室です。",
                zh = "位于心脏前方的半月形心腔，将缺氧静脉血泵入肺动脉干。",
                es = "Cámara anterior en forma de media luna que bombea sangre venosa al tronco pulmonar.",
                fr = "Cavité antérieure en croissant propulsant le sang veineux vers le tronc pulmonaire.",
                de = "Vordere sichelförmige Kammer, die sauerstoffarmes Blut in den Truncus pulmonalis pumpt."
            ),
            functionNote = LocalizedText(
                en = "Drives pulmonary circulation at ~25 mmHg systolic pressure through the pulmonary valve.",
                ar = "يدفع الدورة الدموية الرئوية بضغط ~٢٥ ملم زئبق عبر الصمام الرئوي.",
                ja = "約25mmHgの収縮期圧で肺動脈弁を通して肺循環を駆動します。",
                zh = "以约25 mmHg的压力经肺动脉瓣将血液送入肺循环。",
                es = "Impulsa la circulación pulmonar a ~25 mmHg a través de la válvula pulmonar.",
                fr = "Assure la circulation pulmonaire à ~25 mmHg via la valve pulmonaire.",
                de = "Treibt den Lungenkreislauf mit ~25 mmHg über die Pulmonalklappe an."
            ),
            clinicalFact = "Wall thickness: 3–5 mm • Anterior sternocostal surface",
            anchorX = -0.22f, anchorY = -0.26f, anchorZ = 0.42f,
            explodeX = -0.24f, explodeY = -0.18f, explodeZ = 0.24f,
            accentHex = 0xFF0284C7L
        ),
        AnatomyStructure(
            id = "heart_ra",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.HEART,
            name = AnatomicalName(
                english = "Right Atrium",
                latin = "Atrium dextrum",
                arabic = "الأذين الأيمن",
                japanese = "右心房",
                chinese = "右心房",
                spanish = "Aurícula derecha",
                french = "Oreillette droite",
                german = "Rechter Vorhof"
            ),
            summary = LocalizedText(
                en = "Upper right chamber receiving systemic venous return from superior and inferior venae cavae.",
                ar = "الحجرة العلوية اليمنى التي تستقبل الدم الوريدي العائد من الجسم عبر الوريدين الأجوفين.",
                ja = "上大静脈および下大静脈から全身の静脈血を受け取る右上の心房です。",
                zh = "接收上腔静脉和下腔静脉回流全身静脉血的右上心腔。",
                es = "Cámara superior derecha que recibe el retorno venoso de las venas cavas.",
                fr = "Cavité supérieure droite recevant le retour veineux des veines caves.",
                de = "Oberer rechter Vorhof, der venöses Blut aus oberer und unterer Hohlvene empfängt."
            ),
            functionNote = LocalizedText(
                en = "Houses the Sinoatrial (SA) node — the heart's primary natural pacemaker.",
                ar = "يحتوي على العقدة الجيبية الأذينية (SA) التي تعمل كمنظم ضربات القلب الطبيعي.",
                ja = "心臓の自然なペースメーカーである洞房結節（SA結節）を含みます。",
                zh = "包含窦房结（SA Node），即心脏的天然起搏点。",
                es = "Aloja el nodo sinoauricular (SA), marcapasos natural del corazón.",
                fr = "Contient le nœud sinusal (SA), stimulateur naturel du cœur.",
                de = "Enthält den Sinusknoten (SA-Knoten), den natürlichen Schrittmacher."
            ),
            clinicalFact = "Contains SA Node & Crista terminalis",
            anchorX = -0.54f, anchorY = 0.24f, anchorZ = 0.14f,
            explodeX = -0.34f, explodeY = 0.14f, explodeZ = 0.08f,
            accentHex = 0xFF38BDF8L
        ),
        AnatomyStructure(
            id = "heart_la",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.HEART,
            name = AnatomicalName(
                english = "Left Atrium",
                latin = "Atrium sinistrum",
                arabic = "الأذين الأيسر",
                japanese = "左心房",
                chinese = "左心房",
                spanish = "Aurícula izquierda",
                french = "Oreillette gauche",
                german = "Linker Vorhof"
            ),
            summary = LocalizedText(
                en = "Posterior upper chamber receiving oxygen-rich blood from four pulmonary veins.",
                ar = "الحجرة العلوية الخلفية التي تستقبل الدم المؤكسج القادم من الرئتين عبر الأوردة الرئوية الأربعة.",
                ja = "4本の肺静脈から酸素を豊富に含む血液を受け取る後上方の心房です。",
                zh = "位于后上方、接收来自四条肺静脉富氧血液的心腔。",
                es = "Cámara superior posterior que recibe sangre oxigenada de cuatro venas pulmonares.",
                fr = "Cavité postéro-supérieure recevant le sang oxygéné des quatre veines pulmonaires.",
                de = "Hinterer oberer Vorhof, der sauerstoffreiches Blut aus vier Lungenvenen erhält."
            ),
            functionNote = LocalizedText(
                en = "Delivers oxygenated blood through the mitral valve into the left ventricle during diastole.",
                ar = "يمرر الدم المؤكسج عبر الصمام الميترالي إلى البطين الأيسر أثناء الانبساط.",
                ja = "拡張期に僧帽弁を通して酸素化血液を左心室へ送ります。",
                zh = "在舒张期通过二尖瓣将含氧血输送至左心室。",
                es = "Envía sangre oxigenada por la válvula mitral al ventrículo izquierdo en diástole.",
                fr = "Envoie le sang oxygéné via la valve mitrale vers le ventricule gauche en diastole.",
                de = "Leitet Blut in der Diastole durch die Mitralklappe in die linke Kammer."
            ),
            clinicalFact = "Receives 4 Pulmonary Veins • Posterior base",
            anchorX = 0.36f, anchorY = 0.32f, anchorZ = -0.22f,
            explodeX = 0.28f, explodeY = 0.16f, explodeZ = -0.24f,
            accentHex = 0xFFFB7185L
        ),
        AnatomyStructure(
            id = "heart_aorta",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.VESSEL,
            name = AnatomicalName(
                english = "Aorta & Aortic Arch",
                latin = "Aorta et Arcus aortae",
                arabic = "الشريان الأورطي وقوس الأبهر",
                japanese = "大動脈・大動脈弓",
                chinese = "主动脉与主动脉弓",
                spanish = "Aorta y Arco aórtico",
                french = "Aorte et Arc aortique",
                german = "Aorta und Aortenbogen"
            ),
            summary = LocalizedText(
                en = "The body's largest elastic artery arising from the left ventricle with three major head/arm branches.",
                ar = "أكبر شريان مرن في الجسم يخرج من البطين الأيسر ويتفرع منه ثلاثة شرايين رئيسية للرأس والذراعين.",
                ja = "左心室から起始する最大の弾性動脈で、頭部と上肢への3本の主要分枝を出します。",
                zh = "起自左心室的人体最大弹性动脉，向上发出供应头颈和上肢的三大分支。",
                es = "La arteria elástica más grande del cuerpo que nace del ventrículo izquierdo.",
                fr = "La plus grande artère élastique issue du ventricule gauche avec trois troncs supra-aortiques.",
                de = "Größte elastische Schlagader des Körpers aus der linken Kammer mit drei Hauptästen."
            ),
            functionNote = LocalizedText(
                en = "Elastic recoil maintains diastolic blood pressure (Windkessel effect) and feeds coronary arteries.",
                ar = "مرونته تحافظ على ضغط الدم الانبساطي وتغذي الشرايين التاجية عند جذر الأبهر.",
                ja = "弾性反跳により拡張期血圧を維持し、大動脈基部から冠状動脈へ血流を供給します。",
                zh = "弹性回缩维持舒张压（风箱效应），并在主动脉根部分出冠状动脉。",
                es = "Su retroceso elástico mantiene la presión diastólica y nutre las arterias coronarias.",
                fr = "Son élasticité maintient la pression diastolique et alimente les artères coronaires.",
                de = "Elastische Rückstellkraft hält den diastolischen Druck und speist die Koronararterien."
            ),
            clinicalFact = "Branches: Brachiocephalic, L. Common Carotid, L. Subclavian",
            anchorX = 0.06f, anchorY = 0.84f, anchorZ = 0.08f,
            explodeX = 0.05f, explodeY = 0.36f, explodeZ = 0.04f,
            accentHex = 0xFFEF4444L
        ),
        AnatomyStructure(
            id = "heart_pulm_trunk",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.VESSEL,
            name = AnatomicalName(
                english = "Pulmonary Trunk & Arteries",
                latin = "Truncus pulmonalis",
                arabic = "الجذع والشرايين الرئوية",
                japanese = "肺動脈幹・肺動脈",
                chinese = "肺动脉干与肺动脉",
                spanish = "Tronco y Arterias pulmonares",
                french = "Tronc et Artères pulmonaires",
                german = "Lungenarterienstamm"
            ),
            summary = LocalizedText(
                en = "Wide arterial trunk exiting the right ventricle and bifurcating into left and right pulmonary arteries.",
                ar = "جذع شرياني يخرج من البطين الأيمن ويتفرع إلى شريانين رئويين أيسر وأيمن نحو الرئتين.",
                ja = "右心室から出て左右の肺動脈に分岐する太い血管です。",
                zh = "自右心室发出并分叉为左右肺动脉的粗大血管干。",
                es = "Tronco arterial que sale del ventrículo derecho y se bifurca hacia ambos pulmones.",
                fr = "Tronc artériel sortant du ventricule droit et se divisant vers chaque poumon.",
                de = "Arterienstamm aus der rechten Kammer, der sich in linke und rechte Lungenarterie teilt."
            ),
            functionNote = LocalizedText(
                en = "Carries deoxygenated blood to alveolar capillaries for gas exchange.",
                ar = "ينقل الدم غير المؤكسج إلى الحويصلات الرئوية لتبادل الغازات.",
                ja = "ガス交換のために静脈血を肺胞毛細血管へ運びます。",
                zh = "将缺氧血输送至肺泡毛细血管进行气体交换。",
                es = "Transporta sangre desoxigenada a los pulmones para el intercambio gaseoso.",
                fr = "Achemine le sang pauvre en O₂ vers les alvéoles pulmonaires.",
                de = "Leitet sauerstoffarmes Blut zum Gasaustausch in die Lungen."
            ),
            clinicalFact = "Only arteries in postnatal life carrying deoxygenated blood",
            anchorX = -0.08f, anchorY = 0.48f, anchorZ = 0.30f,
            explodeX = -0.10f, explodeY = 0.24f, explodeZ = 0.28f,
            accentHex = 0xFF38BDF8L
        ),
        AnatomyStructure(
            id = "heart_svc",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.VESSEL,
            name = AnatomicalName(
                english = "Superior Vena Cava",
                latin = "Vena cava superior",
                arabic = "الوريد الأجوف العلوي",
                japanese = "上大静脈",
                chinese = "上腔静脉",
                spanish = "Vena cava superior",
                french = "Veine cave supérieure",
                german = "Obere Hohlvene"
            ),
            summary = LocalizedText(
                en = "Large valveless vein draining venous blood from head, neck, arms, and thorax into the right atrium.",
                ar = "وريد رئيسي كبير يصرف الدم من الرأس والعنق والذراعين والصدر إلى الأذين الأيمن.",
                ja = "頭部・頸部・上肢・胸部からの静脈血を右心房へ戻す太い静脈です。",
                zh = "将头颈部、上肢和胸部的静脉血汇入右心房的大静脉。",
                es = "Gran vena que drena sangre de cabeza, cuello y extremidades superiores a la aurícula derecha.",
                fr = "Grosse veine drainant la tête, le cou et les membres supérieurs vers l'oreillette droite.",
                de = "Große Hohlvene, die Blut aus Kopf, Hals und Armen in den rechten Vorhof leitet."
            ),
            functionNote = LocalizedText(
                en = "Formed by union of left and right brachiocephalic veins at the level of first right costal cartilage.",
                ar = "يتكون من اتحاد الوريدين العضديين الرأسيين الأيمن والأيسر.",
                ja = "左右の腕頭静脈が合流して形成されます。",
                zh = "由左右头臂静脉汇合而成。",
                es = "Formada por la unión de las venas braquiocefálicas derecha e izquierda.",
                fr = "Formée par la réunion des veines brachiocéphaliques droite et gauche.",
                de = "Entsteht aus dem Zusammenfluss der linken und rechten Vena brachiocephalica."
            ),
            clinicalFact = "Diameter ~20 mm • Enters superior Right Atrium",
            anchorX = -0.50f, anchorY = 0.78f, anchorZ = 0.04f,
            explodeX = -0.32f, explodeY = 0.30f, explodeZ = 0.0f,
            accentHex = 0xFF0EA5E9L
        ),
        AnatomyStructure(
            id = "heart_ivc",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.VESSEL,
            name = AnatomicalName(
                english = "Inferior Vena Cava",
                latin = "Vena cava inferior",
                arabic = "الوريد الأجوف السفلي",
                japanese = "下大静脈",
                chinese = "下腔静脉",
                spanish = "Vena cava inferior",
                french = "Veine cave inférieure",
                german = "Untere Hohlvene"
            ),
            summary = LocalizedText(
                en = "Largest vein in the human body returning blood from abdomen, pelvis, and legs to the right atrium.",
                ar = "أكبر وريد في الجسم يعيد الدم من البطن والحوض والساقين إلى الأذين الأيمن.",
                ja = "腹部・骨盤・下肢からの静脈血を右心房へ戻す人体最大の静脈です。",
                zh = "人体最大的静脉，将腹部、盆腔和下肢的静脉血送回右心房。",
                es = "Vena más grande del cuerpo que retorna sangre del abdomen y extremidades inferiores.",
                fr = "Plus grande veine du corps ramenant le sang de l'abdomen et des jambes.",
                de = "Größte Vene des Körpers, die Blut aus Bauchraum und Beinen zurückführt."
            ),
            functionNote = LocalizedText(
                en = "Pierces the central tendon of the diaphragm at T8 vertebral level.",
                ar = "يخترق الوتر المركزي للحجاب الحاجز عند مستوى الفقرة الصدرية الثامنة.",
                ja = "第8胸椎レベルで横隔膜の腱中心を貫通します。",
                zh = "在第8胸椎水平穿过膈肌中心腱进入心包。",
                es = "Atraviesa el diafragma a nivel de la vértebra T8.",
                fr = "Traverse le diaphragme au niveau de T8.",
                de = "Durchtritt durch das Zwerchfell auf Höhe Th8."
            ),
            clinicalFact = "Enters inferior-posterior Right Atrium",
            anchorX = -0.48f, anchorY = -0.60f, anchorZ = -0.14f,
            explodeX = -0.28f, explodeY = -0.30f, explodeZ = -0.10f,
            accentHex = 0xFF0284C7L
        ),
        AnatomyStructure(
            id = "heart_pulm_veins",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.VESSEL,
            name = AnatomicalName(
                english = "Pulmonary Veins",
                latin = "Venae pulmonales",
                arabic = "الأوردة الرئوية",
                japanese = "肺静脈",
                chinese = "肺静脉",
                spanish = "Venas pulmonares",
                french = "Veines pulmonaires",
                german = "Lungenvenen"
            ),
            summary = LocalizedText(
                en = "Four vessels (two left, two right) carrying freshly oxygenated blood from the lungs to the left atrium.",
                ar = "أربعة أوعية (اثنان أيسران واثنان أيمنان) تنقل الدم المؤكسج من الرئتين إلى الأذين الأيسر.",
                ja = "肺で酸素化された新鮮な血液を左心房へ運ぶ4本の血管です。",
                zh = "四条将肺部富含氧气的血液送回左心房的血管。",
                es = "Cuatro vasos que llevan sangre recién oxigenada desde los pulmones a la aurícula izquierda.",
                fr = "Quatre vaisseaux ramenant le sang oxygéné des poumons vers l'oreillette gauche.",
                de = "Vier Gefäße, die sauerstoffreiches Blut aus den Lungen in den linken Vorhof bringen."
            ),
            functionNote = LocalizedText(
                en = "Unlike systemic veins, pulmonary veins carry bright red oxygenated arterial-grade blood.",
                ar = "بخلاف الأوردة الجهازية، تحمل الأوردة الرئوية دماً مؤكسجاً غنياً بالأكسجين.",
                ja = "体静脈とは異なり、酸素に富む動脈血レベルの血液を運びます。",
                zh = "与体静脉不同，肺静脉内流淌着富含氧气的动脉血。",
                es = "A diferencia de otras venas, transportan sangre rica en oxígeno.",
                fr = "Contrairement aux veines systémiques, elles transportent du sang oxygéné.",
                de = "Führen im Gegensatz zu Körpervenen sauerstoffreiches Blut."
            ),
            clinicalFact = "4 Ostia entering posterior Left Atrium",
            anchorX = 0.62f, anchorY = 0.30f, anchorZ = -0.18f,
            explodeX = 0.36f, explodeY = 0.14f, explodeZ = -0.20f,
            accentHex = 0xFFF43F5EL
        ),
        AnatomyStructure(
            id = "heart_lca",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.VESSEL,
            name = AnatomicalName(
                english = "Left Coronary Artery (LAD)",
                latin = "Arteria coronaria sinistra",
                arabic = "الشريان التاجي الأيسر",
                japanese = "左冠動脈 (前下行枝)",
                chinese = "左冠状动脉 (前降支)",
                spanish = "Arteria coronaria izquierda",
                french = "Artère coronaire gauche",
                german = "Linke Koronararterie"
            ),
            summary = LocalizedText(
                en = "Major epicardial vessel branching into the LAD and circumflex arteries to perfuse the left heart.",
                ar = "شريان تاجي رئيسي يتفرع إلى الشريان الأمامي النازل والمحيطي لتغذية الجانب الأيسر من القلب.",
                ja = "前下行枝（LAD）と回旋枝に分かれ、左心室と心室中隔に栄養を供給する主要血管です。",
                zh = "分为前降支和回旋支的主要心外膜动脉，供应左心室和室间隔血供。",
                es = "Vaso epicárdico principal que se divide en descendente anterior y circunfleja.",
                fr = "Artère épicardique majeure donnant l'IVA et la circonflexe pour le cœur gauche.",
                de = "Wichtiges Herzkranzgefäß, das die linke Kammer und das Septum versorgt."
            ),
            functionNote = LocalizedText(
                en = "Perfuses ~60% of myocardial mass, primarily during ventricular diastole.",
                ar = "يغذي نحو ٦٠٪ من عضلة القلب، خاصة أثناء مرحلة الانبساط البطيني.",
                ja = "主に心室拡張期に心筋全体の約60%を灌流します。",
                zh = "主要在心室舒张期灌注约60%的心肌质量。",
                es = "Irriga ~60% de la masa miocárdica principalmente durante la diástole.",
                fr = "Perfuse ~60% du myocarde, principalement en diastole.",
                de = "Versorgt etwa 60 % des Herzmuskels überwiegend in der Diastole."
            ),
            clinicalFact = "Anterior interventricular sulcus • Left aortic sinus",
            anchorX = 0.12f, anchorY = -0.08f, anchorZ = 0.48f,
            explodeX = 0.10f, explodeY = -0.05f, explodeZ = 0.34f,
            accentHex = 0xFFFB7185L
        ),
        AnatomyStructure(
            id = "heart_rca",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.VESSEL,
            name = AnatomicalName(
                english = "Right Coronary Artery",
                latin = "Arteria coronaria dextra",
                arabic = "الشريان التاجي الأيمن",
                japanese = "右冠動脈",
                chinese = "右冠状动脉",
                spanish = "Arteria coronaria derecha",
                french = "Artère coronaire droite",
                german = "Rechte Koronararterie"
            ),
            summary = LocalizedText(
                en = "Courses through the right atrioventricular groove to supply the right atrium, right ventricle, and SA node.",
                ar = "يسير في الأخدود الأذيني البطيني الأيمن ليغذي الأذين والبطين الأيمنين والعقدة الجيبية.",
                ja = "右房室溝を走行し、右心房・右心室および洞房結節に血液を供給します。",
                zh = "沿右房室沟走行，营养右心房、右心室及窦房结。",
                es = "Recorre el surco auriculoventricular derecho irrigando el corazón derecho y nodo SA.",
                fr = "Chemine dans le sillon auriculo-ventriculaire droit pour vasculariser le cœur droit.",
                de = "Verläuft in der rechten Kranzfurche und versorgt rechtes Herz und Sinusknoten."
            ),
            functionNote = LocalizedText(
                en = "Gives off the acute marginal branch and posterior descending artery (PDA) in 85% of people.",
                ar = "يعطي الشريان الهامشي الحاد والشريان الخلفي النازل لدى ٨٥٪ من البشر.",
                ja = "約85%の人で後下行枝（PDA）を分岐し右優位型を形成します。",
                zh = "在约85%的人群中发出后降支（右优势型）。",
                es = "Origina la arteria descendente posterior (PDA) en el 85% de la población.",
                fr = "Donne l'artère interventriculaire postérieure dans 85% des cas.",
                de = "Entlässt bei 85 % der Menschen den Ramus interventricularis posterior."
            ),
            clinicalFact = "Right coronary sulcus • Supplies SA & AV nodes",
            anchorX = -0.40f, anchorY = -0.02f, anchorZ = 0.36f,
            explodeX = -0.26f, explodeY = 0.0f, explodeZ = 0.30f,
            accentHex = 0xFFF43F5EL
        ),
        AnatomyStructure(
            id = "heart_mitral",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.HEART,
            name = AnatomicalName(
                english = "Mitral (Bicuspid) Valve",
                latin = "Valva atrioventricularis sinistra",
                arabic = "الصمام الميترالي (ثنائي الشرف)",
                japanese = "僧帽弁",
                chinese = "二尖瓣",
                spanish = "Válvula mitral",
                french = "Valve mitrale",
                german = "Mitralklappe"
            ),
            summary = LocalizedText(
                en = "Dual-leaflet inlet valve between left atrium and left ventricle preventing systolic backflow.",
                ar = "صمام ثنائي الشرفات يقع بين الأذين الأيسر والبطين الأيسر ويمنع ارتجاع الدم أثناء الانقباض.",
                ja = "左心房と左心室の間に位置する2尖の弁で、収縮期の逆流を防ぎます。",
                zh = "位于左心房与左心室之间的双叶瓣膜，防止心室收缩时血液反流。",
                es = "Válvula de dos valvas entre aurícula y ventrículo izquierdos.",
                fr = "Valve à deux feuillets entre l'oreillette et le ventricule gauches.",
                de = "Zweisegelige Einlassklappe zwischen linkem Vorhof und linker Kammer."
            ),
            functionNote = LocalizedText(
                en = "Anchored by chordae tendineae and papillary muscles; closure contributes to S1 heart sound.",
                ar = "يثبته حبال وترية وعضلات حليمية، وإغلاقه يساهم في الصوت القلبي الأول (S1).",
                ja = "腱索と乳頭筋に支えられ、閉鎖時に第1心音（S1）を生じます。",
                zh = "由腱索和乳头肌牵拉固定，其关闭产生第一心音（S1）。",
                es = "Sujeta por cuerdas tendinosas; su cierre produce parte del primer ruido cardíaco (S1).",
                fr = "Maintenue par les cordages tendineux; sa fermeture participe au bruit S1.",
                de = "Durch Sehnenfäden verankert; sein Schluss erzeugt mit den 1. Herzton."
            ),
            clinicalFact = "2 Leaflets (Anterior & Posterior) • Enable Valves/X-Ray view",
            anchorX = 0.24f, anchorY = 0.08f, anchorZ = 0.06f,
            explodeX = 0.14f, explodeY = 0.05f, explodeZ = 0.0f,
            accentHex = 0xFFFBBF24L
        ),
        AnatomyStructure(
            id = "heart_tricuspid",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.HEART,
            name = AnatomicalName(
                english = "Tricuspid Valve",
                latin = "Valva atrioventricularis dextra",
                arabic = "الصمام ثلاثي الشرف",
                japanese = "三尖弁",
                chinese = "三尖瓣",
                spanish = "Válvula tricúspide",
                french = "Valve tricuspide",
                german = "Trikuspidalklappe"
            ),
            summary = LocalizedText(
                en = "Three-leaflet valve guarding the orifice between the right atrium and right ventricle.",
                ar = "صمام ثلاثي الشرفات يفصل بين الأذين الأيمن والبطين الأيمن لضمان تدفق الدم باتجاه واحد.",
                ja = "右心房と右心室の間にある3枚の弁尖を持つ房室弁です。",
                zh = "位于右心房和右心室之间、由三个瓣叶组成的单向瓣膜。",
                es = "Válvula de tres valvas situada entre la aurícula y el ventrículo derechos.",
                fr = "Valve à trois feuillets entre l'oreillette droite et le ventricule droit.",
                de = "Dreisegelige Klappe zwischen rechtem Vorhof und rechter Herzkammer."
            ),
            functionNote = LocalizedText(
                en = "Opens during ventricular diastole to allow passive and active right ventricular filling.",
                ar = "يفتح أثناء انبساط البطين ليسمح بامتلاء البطين الأيمن بالدم الوريدي.",
                ja = "心室拡張期に開き、右心室への血液充満を可能にします。",
                zh = "在心室舒张期开放，使右心室充盈静脉血。",
                es = "Se abre en diástole para permitir el llenado del ventrículo derecho.",
                fr = "S'ouvre en diastole pour le remplissage du ventricule droit.",
                de = "Öffnet sich in der Diastole zur Füllung der rechten Kammer."
            ),
            clinicalFact = "3 Cusps: Anterior, Septal, Posterior",
            anchorX = -0.32f, anchorY = 0.02f, anchorZ = 0.14f,
            explodeX = -0.18f, explodeY = 0.02f, explodeZ = 0.0f,
            accentHex = 0xFF2DD4BFL
        ),
        AnatomyStructure(
            id = "heart_semilunar",
            sceneMode = AnatomySceneMode.HEART_3D,
            system = BodySystem.CARDIOVASCULAR,
            category = StructureCategory.HEART,
            name = AnatomicalName(
                english = "Aortic & Pulmonary Valves",
                latin = "Valva aortae et trunci pulmonalis",
                arabic = "الصمامان الأورطي والرئوي",
                japanese = "大動脈弁・肺動脈弁",
                chinese = "主动脉瓣与肺动脉瓣",
                spanish = "Válvulas aórtica y pulmonar",
                french = "Valves aortique et pulmonaire",
                german = "Aorten- und Pulmonalklappe"
            ),
            summary = LocalizedText(
                en = "Paired semilunar outflow valves preventing backflow from the aorta and pulmonary trunk into ventricles.",
                ar = "صماما المخرج الهلاليان اللذان يمنعان عودة الدم من الأورطي والجذع الرئوي إلى البطينين.",
                ja = "大動脈と肺動脈からの血液逆流を防ぐ一対の半月弁です。",
                zh = "一对半月形流出道瓣膜，防止主动脉和肺动脉血液在舒张期倒流。",
                es = "Válvulas semilunares de salida que evitan el reflujo desde los grandes vasos.",
                fr = "Valves sigmoïdes d'éjection empêchant le reflux depuis les gros troncs artériels.",
                de = "Taschenklappen an den Ausflussbahnen von Aorta und Lungenarterie."
            ),
            functionNote = LocalizedText(
                en = "Snap shut at the onset of diastole, producing the second heart sound (S2 'dub').",
                ar = "ينغلقان في بداية الانبساط منتجين الصوت القلبي الثاني (S2).",
                ja = "拡張期の開始時に閉じ、第2心音（S2）を発生させます。",
                zh = "在舒张期开始时迅速关闭，产生第二心音（S2）。",
                es = "Su cierre al inicio de la diástole genera el segundo ruido cardíaco (S2).",
                fr = "Leur fermeture produit le deuxième bruit cardiaque (S2).",
                de = "Ihr Schluss zu Beginn der Diastole erzeugt den 2. Herzton (S2)."
            ),
            clinicalFact = "3 Semilunar Cusps each • Produces S2 heart sound",
            anchorX = 0.00f, anchorY = 0.28f, anchorZ = 0.20f,
            explodeX = 0.0f, explodeY = 0.14f, explodeZ = 0.12f,
            accentHex = 0xFFA78BFAL
        )
    )
}
