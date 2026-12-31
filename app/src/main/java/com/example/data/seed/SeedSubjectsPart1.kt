package com.example.data.seed

import com.example.data.local.QuestionEntity
import com.example.data.model.DiagramType
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId

object SeedSubjectsPart1 {
    val urdu: List<QuestionEntity> = listOf(
        // Objectives
        q(
            SubjectId.URDU, QuestionCategory.OBJECTIVE_1M,
            "حمد (Hamd) میں کس کی تعریف بیان کی جاتی ہے؟",
            "خداوند تعالیٰ (اللہ کی تعریف)",
            listOf("رسول اکرمؐ", "خداوند تعالیٰ", "بادشاہ", "اولیائے کرام"), 1,
            topic = "Darakhshan Ch-1", year = "2026", dailyFive = true, model2027 = true
        ),
        q(
            SubjectId.URDU, QuestionCategory.OBJECTIVE_1M,
            "شبنَم کمالی کا اصل نام کیا تھا؟",
            "مصطفیٰ رضا",
            listOf("احمد رضا", "مصطفیٰ رضا", "علی رضا", "حسن رضا"), 1,
            topic = "Darakhshan Ch-1", year = "2025", model2027 = true
        ),
        q(
            SubjectId.URDU, QuestionCategory.OBJECTIVE_1M,
            "افسانہ 'بھابھی جان' کے مصنف کون ہیں؟",
            "سہیل عظیم آبادی",
            listOf("سہیل عظیم آبادی", "قمر جہاں", "پریم چند", "سید محمد محسن"), 0,
            topic = "Afsana", year = "2024"
        ),
        q(
            SubjectId.URDU, QuestionCategory.OBJECTIVE_1M,
            "مرزا غالب کی پیدائش کس شہر میں ہوئی؟",
            "آگرہ (1797 عیسوی)",
            listOf("دہلی", "آگرہ", "لکھنؤ", "پٹنہ"), 1,
            topic = "Ghazal", year = "2023", model2027 = true
        ),
        q(
            SubjectId.URDU, QuestionCategory.OBJECTIVE_1M,
            "لفظ 'آسمان' کی ضد (متضاد) کیا ہے؟",
            "زمین",
            listOf("سورج", "زمین", "بادل", "چاند"), 1,
            topic = "Zid / Azdad", year = "2022"
        ),
        // Subjective 2M & 5M
        q(
            SubjectId.URDU, QuestionCategory.SUBJECTIVE_2M,
            "حمد اور نعت میں بنیادی فرق بیان کیجیے۔",
            "جس نظم میں اللہ تعالیٰ کی تعریف و توصیف بیان کی جائے اسے حمد کہتے ہیں، جبکہ جس نظم میں حضرت محمد مصطفیٰ ﷺ کی تعریف کی جائے اسے نعت کہتے ہیں۔",
            topic = "Darakhshan", year = "2025", diagram = DiagramType.URDU_SCRIPT_TREE.name
        ),
        q(
            SubjectId.URDU, QuestionCategory.SUBJECTIVE_5M,
            "سرسید احمد خان کی تعلیمی خدمات پر مختصر نوٹ لکھیں۔",
            "سرسید احمد خان نے مسلمانوں کی تعلیمی پسماندگی دور کرنے کے لیے سائنٹفک سوسائٹی قائم کی، 'تہذیب الاخلاق' جاری کیا اور علی گڑھ میں ایم اے او کالج کی بنیاد رکھی جو بعد میں علی گڑھ مسلم یونیورسٹی بنا۔ انہوں نے جدید سائنس، انگریزی اور دینی علوم کو یکجا کیا۔",
            topic = "Mazmoon / Essay", year = "2024", model2027 = true, diagram = DiagramType.URDU_SCRIPT_TREE.name
        ),
        // 10M VVI
        q(
            SubjectId.URDU, QuestionCategory.LONG_10M,
            "مرزا غالب کی شاعرانہ عظمت اور اردو غزل میں ان کے مقام پر مفصل مضمون لکھیں۔",
            "1) تعارف: مرزا اسد اللہ خان غالب 1797 میں آگرہ میں پیدا ہوئے۔\n2) فکر و فلسفہ: غالب کی شاعری محض عشق و محبت تک محدود نہیں بلکہ اس میں انسانی نفسیات، کائنات کے اسرار اور زندگی کی گہرائی پائی جاتی ہے۔\n3) زبان و بیان: فارسی تراکیب، تشبیہات، استعارات اور طنز و ظرافت نے ان کے کلام کو لازوال بنایا۔\n4) خطوط نگاری: غالب نے مراسلے کو مکالمہ بنا دیا اور جدید اردو نثر کی بنیاد رکھی۔\n5) نتیجہ: غالب عالمی ادب کے ایک عظیم شاعر ہیں۔",
            topic = "10M Proof / Essay", year = "2026", model2027 = true, diagram = DiagramType.URDU_SCRIPT_TREE.name
        ),
        // Grammar
        q(
            SubjectId.URDU, QuestionCategory.GRAMMAR_SUTR,
            "ضد / اضداد (Zid / Azdad) — VVI 2027 فہرست",
            "• حق × باطل\n• دن × رات\n• آغاز × انجام\n• نیکی × بدی\n• روشن × تاریک\n• امید × مایوسی\n• علم × جہل\n• قریب × بعید",
            topic = "Zid / Azdad"
        ),
        q(
            SubjectId.URDU, QuestionCategory.GRAMMAR_SUTR,
            "واحد اور جمع (Wahid - Jama) — بورڈ VVI",
            "• کتاب → کتب\n• علم → علوم\n• خبر → اخبار\n• وقت → اوقات\n• شعر → اشعار\n• مدرسہ → مدارس\n• حق → حقوق\n• عالم → علماء",
            topic = "Wahid-Jama"
        ),
        q(
            SubjectId.URDU, QuestionCategory.GRAMMAR_SUTR,
            "مشہور محاورے (Muhaware) اور استعمال",
            "• آنکھ کا تارا: بہت پیارا\n• آب آب ہونا: بہت شرمندہ ہونا\n• باغ باغ ہونا: بہت خوش ہونا\n• ہاتھ بٹانا: مدد کرنا\n• زمین آسمان ایک کرنا: بہت کوشش کرنا",
            topic = "Muhaware"
        ),
        // Formats & 5-Type Lekh
        q(
            SubjectId.URDU, QuestionCategory.FORMAT_LEKH,
            "خط / درخواست کا باکس فارمیٹ (Official Darkhwast)",
            "بخدمت جناب ہیڈ ماسٹر صاحب،\n[اسکول کا نام و شہر]\n\nعنوان: دو دن کی چھٹی کے لیے درخواست\n\nجنابِ عالی!\nگزارش ہے کہ مجھے کل رات سے بخار ہے، اس لیے میں اسکول حاضر ہونے سے قاصر ہوں۔ مہربانی فرما کر دو یوم کی رخصت عنایت فرمائیں۔\n\nآپ کا فرمانبردار شاگرد\nنام: ________  جماعت: دہم  تاریخ: __/__/2027",
            topic = "Khat / Darkhwast Format"
        ),
        q(
            SubjectId.URDU, QuestionCategory.FORMAT_LEKH,
            "5 اہم مضامین (5-Type Mazmoon Topics)",
            "1) تعلیم کی اہمیت اور ہمارا مستقبل\n2) یومِ جمہوریہ (26 جنوری)\n3) ماحولیاتی آلودگی اور درخت لگانا\n4) انٹرنیٹ کے فوائد و نقصانات\n5) میرے پسندیدہ استاد / ڈاکٹر اے پی جے عبدالکلام\n\nفارمولا: تعارف + اہم نکات + فوائد/نقصانات + حاصلِ کلام",
            topic = "5-Type Mazmoon"
        )
    )

    val nonHindi: List<QuestionEntity> = listOf(
        q(
            SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M,
            "‘तू ज़िन्दा है तो...’ कविता के रचयिता कौन हैं?",
            "शंकर शैलेन्द्र",
            listOf("रामधारी सिंह दिनकर", "शंकर शैलेन्द्र", "कबीरदास", "सूर्यकांत त्रिपाठी निराला"), 1,
            topic = "किसलय भाग-3", year = "2026", dailyFive = true, model2027 = true
        ),
        q(
            SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M,
            "‘ईदगाह’ कहानी में हामिद ने मेले से क्या खरीदा?",
            "चिमटा (तीन पैसे में)",
            listOf("मिठाई", "खिलौना", "चिमटा", "बाँसुरी"), 2,
            topic = "प्रेमचंद", year = "2025", model2027 = true
        ),
        q(
            SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M,
            "‘बालगोबिन भगत’ की रचना किस विधा की है?",
            "रेखाचित्र",
            listOf("कहानी", "रेखाचित्र", "निबंध", "उपन्यास"), 1,
            topic = "रामवृक्ष बेनीपुरी", year = "2024"
        ),
        q(
            SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M,
            "‘हुंडरू का जलप्रपात’ की ऊँचाई कितनी है?",
            "243 फीट",
            listOf("150 फीट", "200 फीट", "243 फीट", "300 फीट"), 2,
            topic = "यात्रा वृत्तांत", year = "2023"
        ),
        q(
            SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M,
            "‘रथ’ शब्द में कौन-सा समास ‘रथचालक’ में है?",
            "तत्पुरुष समास",
            listOf("द्वंद्व", "कर्मधारय", "तत्पुरुष", "द्विगु"), 2,
            topic = "व्याकरण", year = "2022"
        ),
        q(
            SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_2M,
            "हामिद ने अपनी दादी के लिए चिमटा क्यों खरीदा?",
            "रोटियाँ सेंकते समय दादी अमीना की उँगलियाँ तवे से जल जाती थीं। यह देखकर बालक हामिद ने मिठाइयों व खिलौनों का लोभ छोड़ दिया और तीन पैसे में चिमटा खरीद लिया।",
            topic = "ईदगाह", year = "2025", diagram = DiagramType.ESSAY_STRUCTURE_3D.name
        ),
        q(
            SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_5M,
            "‘कर्मवीर’ कविता से हमें क्या प्रेरणा मिलती है?",
            "अयोध्या सिंह उपाध्याय ‘हरिऔध’ की कविता ‘कर्मवीर’ बताती है कि सच्चे कर्मवीर बाधाओं से नहीं घबराते। वे आज का काम कल पर नहीं टालते, कठिन से कठिन रास्ता बना देते हैं और अपनी मेहनत से असंभव को संभव कर दिखाते हैं।",
            topic = "कर्मवीर", year = "2026", model2027 = true, diagram = DiagramType.ESSAY_STRUCTURE_3D.name
        ),
        q(
            SubjectId.NON_HINDI, QuestionCategory.LONG_10M,
            "‘ईदगाह’ कहानी की संवेदना और हामिद के चरित्र-चित्रण पर विस्तृत उत्तर लिखें।",
            "1) परिचय: मुंशी प्रेमचंद की अमर कहानी बाल-मनोविज्ञान और त्याग का अद्भुत उदाहरण है।\n2) मातृ-प्रेम व संवेदनशीलता: छोटी उम्र में भी हामिद दादी की पीड़ा समझता है।\n3) विवेक व तर्कशक्ति: दोस्तों के मिट्टी के खिलौनों पर चिमटे को श्रेष्ठ सिद्ध करता है।\n4) संदेश: सच्ची खुशी भौतिक सुखों में नहीं, अपनों की सेवा और त्याग में है।",
            topic = "10M Long Answer", year = "2025", model2027 = true, diagram = DiagramType.ESSAY_STRUCTURE_3D.name
        ),
        q(
            SubjectId.NON_HINDI, QuestionCategory.GRAMMAR_SUTR,
            "संधि और समास के मुख्य सूत्र (VVI Grammar)",
            "• स्वर संधि: अ + अ = आ (विद्या + आलय = विद्यालय)\n• गुण संधि: अ + इ = ए (देव + इन्द्र = देवेन्द्र)\n• द्वंद्व समास: दोनों पद प्रधान (माता-पिता)\n• द्विगु समास: पहला पद संख्यावाचक (चौराहा, पंचवटी)\n• बहुव्रीहि समास: तीसरा अर्थ (लंबोदर = गणेश)",
            topic = "संधि एवं समास"
        ),
        q(
            SubjectId.NON_HINDI, QuestionCategory.GRAMMAR_SUTR,
            "प्रमुख मुहावरे एवं अर्थ",
            "• अक्ल पर पत्थर पड़ना: बुद्धि भ्रष्ट होना\n• ईद का चाँद होना: बहुत दिनों बाद दिखना\n• कमर कसना: दृढ़ निश्चय करना\n• नौ दो ग्यारह होना: भाग जाना\n• श्रीगणेश करना: आरंभ करना",
            topic = "मुहावरे"
        ),
        q(
            SubjectId.NON_HINDI, QuestionCategory.FORMAT_LEKH,
            "आवेदन पत्र का सरकारी प्रारूप (Patra Box Format)",
            "सेवा में,\nश्रीमान प्रधानाध्यापक महोदय,\n[विद्यालय का नाम, जिला]\n\nविषय: शुल्क माफी हेतु आवेदन पत्र।\n\nमहाशय,\nसविनय निवेदन है कि मेरे परिवार की आर्थिक स्थिति साधारण है। मैं नियमित व मेधावी छात्र/छात्रा हूँ। अतः मेरा मासिक शुल्क माफ करने की कृपा करें।\n\nआपका आज्ञाकारी छात्र/छात्रा\nनाम: ______ | कक्षा: 10वीं | दिनांक: __/__/2027",
            topic = "आवेदन पत्र"
        ),
        q(
            SubjectId.NON_HINDI, QuestionCategory.FORMAT_LEKH,
            "5 महत्वपूर्ण निबंध विषय (5-Type Nibandh)",
            "1) समय का सदुपयोग और छात्र जीवन\n2) पर्यावरण संरक्षण व वृक्षारोपण\n3) डिजिटल इंडिया और शिक्षा\n4) स्वच्छ बिहार – स्वस्थ बिहार\n5) मेरा प्रिय त्योहार: ईद / छठ पूजा\n\nसंरचना: प्रस्तावना → मुख्य बिंदु → लाभ/चुनौती → उपसंहार",
            topic = "5-Type निबंध"
        )
    )

    val mathematics: List<QuestionEntity> = listOf(
        q(
            SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M,
            "If tan θ = 1, then the value of θ (0° < θ < 90°) is:",
            "45° (since sin 45° = cos 45° = 1/√2)",
            listOf("30°", "45°", "60°", "90°"), 1,
            topic = "Trigonometry", year = "2026", dailyFive = true, model2027 = true,
            diagram = DiagramType.TRIGONOMETRY_TRIANGLE.name
        ),
        q(
            SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M,
            "What is the discriminant (D) of the quadratic equation 2x² - 4x + 3 = 0?",
            "D = b² - 4ac = (-4)² - 4(2)(3) = 16 - 24 = -8",
            listOf("8", "-8", "4", "0"), 1,
            topic = "Quadratic Eq.", year = "2025", model2027 = true,
            diagram = DiagramType.QUADRATIC_PARABOLA.name
        ),
        q(
            SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M,
            "The distance of point P(3, 4) from the origin O(0, 0) is:",
            "√(3² + 4²) = √25 = 5 units",
            listOf("3 units", "4 units", "5 units", "7 units"), 2,
            topic = "Coordinate Geo.", year = "2024"
        ),
        q(
            SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M,
            "Which of the following is an irrational number?",
            "√2 (cannot be written as p/q with integers p, q)",
            listOf("√4", "√2", "22/7", "0.25"), 1,
            topic = "Real Numbers", year = "2023"
        ),
        q(
            SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M,
            "The sum of first n natural numbers is given by:",
            "n(n + 1) / 2",
            listOf("n²", "n(n+1)/2", "2n + 1", "n(n-1)/2"), 1,
            topic = "AP Series", year = "2022"
        ),
        q(
            SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_2M,
            "Prove that (1 - cos²θ)(1 + cot²θ) = 1.",
            "LHS = (1 - cos²θ)(1 + cot²θ)\nUsing identities: 1 - cos²θ = sin²θ and 1 + cot²θ = cosec²θ.\nSo LHS = sin²θ · cosec²θ = sin²θ · (1/sin²θ) = 1 = RHS. Hence Proved.",
            topic = "Trigonometry", year = "2025", diagram = DiagramType.TRIGONOMETRY_TRIANGLE.name
        ),
        q(
            SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_5M,
            "Find the roots of x² - 7x + 12 = 0 and verify the relationship between roots and coefficients.",
            "Factoring: x² - 3x - 4x + 12 = 0 ⇒ (x - 3)(x - 4) = 0.\nRoots: α = 3, β = 4.\nSum: α + β = 7 = -b/a = -(-7)/1.\nProduct: αβ = 12 = c/a = 12/1. Verified!",
            topic = "Quadratic Eq.", year = "2026", model2027 = true, diagram = DiagramType.QUADRATIC_PARABOLA.name
        ),
        q(
            SubjectId.MATHEMATICS, QuestionCategory.LONG_10M,
            "Prove that √[(1 + sin A) / (1 - sin A)] = sec A + tan A, and find the height of a tower if its shadow is 20m at 60° elevation.",
            "Part A (Trig Proof):\nMultiply numerator & denominator inside root by (1 + sin A):\n√[(1+sin A)² / (1-sin²A)] = √[(1+sin A)² / cos²A] = (1 + sin A)/cos A = 1/cos A + sin A/cos A = sec A + tan A. Proved.\n\nPart B (Height & Distance):\nLet tower height = h, base shadow = 20 m, θ = 60°.\ntan 60° = h / 20 ⇒ √3 = h / 20 ⇒ h = 20√3 ≈ 34.64 m.",
            topic = "10M Trigonometry Proof", year = "2026", model2027 = true, diagram = DiagramType.TRIGONOMETRY_TRIANGLE.name
        ),
        q(
            SubjectId.MATHEMATICS, QuestionCategory.LONG_10M,
            "State and prove Pythagoras Theorem (b² + p² = h²) using similar triangles.",
            "Given: Right triangle ABC with ∠B = 90°.\nTo Prove: AC² = AB² + BC².\nConstruction: Draw BD ⊥ AC.\nProof:\n1) ΔADB ~ ΔABC ⇒ AD/AB = AB/AC ⇒ AB² = AD·AC ...(i)\n2) ΔBDC ~ ΔABC ⇒ CD/BC = BC/AC ⇒ BC² = CD·AC ...(ii)\nAdd (i) & (ii): AB² + BC² = (AD + CD)·AC = AC·AC = AC². Hence Proved.",
            topic = "10M Geometry Proof", year = "2024", diagram = DiagramType.PYRAMID_3D.name
        ),
        q(
            SubjectId.MATHEMATICS, QuestionCategory.GRAMMAR_SUTR,
            "10th + 11th Trigonometry Master Sutr Chart",
            "• sin²θ + cos²θ = 1  |  1 + tan²θ = sec²θ\n• 1 + cot²θ = cosec²θ\n• sin(A±B) = sin A cos B ± cos A sin B (Class 11)\n• cos(A±B) = cos A cos B ∓ sin A sin B (Class 11)\n• sin 2θ = 2 sin θ cos θ  |  cos 2θ = cos²θ - sin²θ\n• Standard values: sin30°=1/2, sin45°=1/√2, sin60°=√3/2",
            topic = "Trigonometry Sutr", diagram = DiagramType.TRIGONOMETRY_TRIANGLE.name
        ),
        q(
            SubjectId.MATHEMATICS, QuestionCategory.GRAMMAR_SUTR,
            "Mensuration, AP & Coordinate Formulas",
            "• Distance = √[(x₂-x₁)² + (y₂-y₁)²]\n• Quadratic Formula: x = [-b ± √(b²-4ac)] / 2a\n• AP n-th term: aₙ = a + (n-1)d\n• AP sum: Sₙ = (n/2)[2a + (n-1)d]\n• Sphere Volume = (4/3)πr³ | Cone Volume = (1/3)πr²h\n• Cylinder TSA = 2πr(r + h)",
            topic = "Algebra & Mensuration"
        ),
        q(
            SubjectId.MATHEMATICS, QuestionCategory.FORMAT_LEKH,
            "10M Theorem Presentation Box Format",
            "Use this exact 5-step Bihar Board Box:\n1. GIVEN (दिया है): State triangle/circle conditions.\n2. TO PROVE (सिद्ध करना है): Target equation.\n3. CONSTRUCTION (रचना): Dotted helper line.\n4. PROOF (प्रमाण): Numbered statements + reasons.\n5. CONCLUSION: Box the result with 'Hence Proved'.",
            topic = "Proof Box Format"
        ),
        q(
            SubjectId.MATHEMATICS, QuestionCategory.FORMAT_LEKH,
            "5-Type Maths Strategy & High-Weight Essays",
            "1) Trigonometry in Architecture & Navigation\n2) Role of Quadratic Graphs in Physics\n3) History of Zero & Aryabhata (Bihar Heritage)\n4) Coordinate Geometry in GPS Maps\n5) Statistics in Daily Budget & Weather Forecasting",
            topic = "5-Type Maths Topics"
        )
    )
}
