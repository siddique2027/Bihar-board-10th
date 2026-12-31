package com.example.data.seed

import com.example.data.local.QuestionEntity
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId

private fun pq(
    subject: SubjectId,
    category: QuestionCategory,
    question: String,
    answer: String,
    options: List<String> = emptyList(),
    correctIndex: Int = 0,
    topic: String,
    year: String,
    model2027: Boolean = false
): QuestionEntity = QuestionEntity(
    subjectId = subject.name,
    category = category.name,
    questionText = question,
    answerText = answer,
    optionA = options.getOrNull(0).orEmpty(),
    optionB = options.getOrNull(1).orEmpty(),
    optionC = options.getOrNull(2).orEmpty(),
    optionD = options.getOrNull(3).orEmpty(),
    correctOptionIndex = correctIndex,
    topicTag = topic,
    yearTag = year,
    isVvi = true,
    isModelSet2027 = model2027,
    normalizedFingerprint = FingerprintUtil.normalize(question),
    sourceLabel = "PYQ Full Bank v2"
)

object SeedPyqPart1 {
    val urdu: List<QuestionEntity> = listOf(
        // 15 Additional Objectives (2022–2026 & Model Set 2027)
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "سہیل عظیم آبادی کی پیدائش کہاں ہوئی؟", "پٹنہ (1911ء)", listOf("دہلی", "پٹنہ", "آگرہ", "لکھنؤ"), 1, "Afsana", "2026", true),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "افسانہ 'فرار' کے مصنف کون ہیں؟", "سید محمد محسن", listOf("سید محمد محسن", "سہیل عظیم آبادی", "پریم چند", "قمر جہاں"), 0, "Darakhshan", "2026", true),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "قمر جہاں کا کون سا افسانہ نصاب میں شامل ہے؟", "کٹی ہوئی شاخ", listOf("بھابھی جان", "کٹی ہوئی شاخ", "فرار", "آشیانہ"), 1, "Afsana", "2025", true),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "نظم 'مناظرِ فطرت' کس کی تخلیق ہے؟", "چکبست", listOf("اقبال", "چکبست", "جوش", "حالی"), 1, "Nazm", "2025", true),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "لفظ 'علم' کی جمع کیا ہوگی؟", "علوم", listOf("معلم", "علوم", "عالم", "تعلیم"), 1, "Wahid-Jama", "2025", true),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "ڈاکٹر بھیم راؤ امبیڈکر کی پیدائش کب ہوئی؟", "14 اپریل 1891ء", listOf("1890ء", "1891ء", "1892ء", "1895ء"), 1, "Biography", "2024", true),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "آریہ بھٹ نے اپنا تجربہ گاہ کہاں قائم کیا تھا؟", "ترگنا (بہار)", listOf("بھاگلپور", "ترگنا", "گیا", "نالندہ"), 1, "Science Essay", "2024", true),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "لفظ 'حق' کی ضد (متضاد) کیا ہے؟", "باطل", listOf("سچ", "باطل", "صادق", "عدل"), 1, "Zid-Azdad", "2024", true),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "ناول 'توبتہ النصوح' کس نے لکھا ہے؟", "ڈپٹی نذیر احمد", listOf("سر سید", "ڈپٹی نذیر احمد", "حالی", "شبلی"), 1, "Novel", "2023", true),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "عبد المغنی کس حیثیت سے مشہور تھے؟", "نقاد (تنقید نگار)", listOf("شاعر", "نقاد", "ڈرامہ نگار", "صحافی"), 1, "Tanqeed", "2023"),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "اردو کا پہلا شاعر کسے کہا جاتا ہے؟", "امیر خسرو / ولی دکنی", listOf("میر", "غالب", "امیر خسرو", "ذوق"), 2, "History", "2023"),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "محاورہ 'آنکھ کا تارا ہونا' کا مطلب کیا ہے؟", "بہت پیارا ہونا", listOf("ناراض ہونا", "بہت پیارا ہونا", "بیمار ہونا", "خوش ہونا"), 1, "Muhaware", "2022", true),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "علامہ اقبال کی پیدائش کس شہر میں ہوئی؟", "سیالکوٹ (1877ء)", listOf("لاہور", "سیالکوٹ", "دہلی", "علی گڑھ"), 1, "Ghazal", "2022", true),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "اسمِ معرفہ کی کتنی قسمیں ہیں؟", "سات (7)", listOf("پانچ", "چھ", "سات", "آٹھ"), 2, "Qawaid", "2022"),
        pq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "لفظ 'خبر' کی جمع کیا ہے؟", "اخبار", listOf("مخبر", "اخبار", "خبریں", "خبردار"), 1, "Wahid-Jama", "2026", true),
        // 2-Mark Subjective
        pq(SubjectId.URDU, QuestionCategory.SUBJECTIVE_2M, "حمد اور منقبت میں کیا فرق ہے؟", "حمد میں اللہ تعالیٰ کی تعریف بیان کی جاتی ہے، جبکہ منقبت میں صحابہ کرامؓ اور اولیائے کرامؒ کی تعریف کی جاتی ہے۔", topic = "Nazm", year = "2026", model2027 = true),
        pq(SubjectId.URDU, QuestionCategory.SUBJECTIVE_2M, "افسانہ 'بھابھی جان' کی مرکزی کردار رقیہ بھابھی کی دو خوبیاں لکھیں۔", "رقیہ بھابھی نہایت صابر، رحم دل اور تعلیم یافتہ خاتون تھیں۔ وہ غریب بچوں کی خاموشی سے مالی مدد کرتی تھیں۔", topic = "Afsana", year = "2025", model2027 = true),
        pq(SubjectId.URDU, QuestionCategory.SUBJECTIVE_2M, "آریہ بھٹ نے دنیا کو ریاضی کا کیا عظیم تحفہ دیا؟", "آریہ بھٹ نے صفر (Zero) اور اعشاری نظام کا تصور دیا اور ثابت کیا کہ زمین اپنے محور پر گھومتی ہے۔", topic = "History", year = "2024"),
        pq(SubjectId.URDU, QuestionCategory.SUBJECTIVE_2M, "اسمِ نکرہ کی تعریف مع مثال لکھیں۔", "وہ اسم ہے جو کسی عام شخص، جگہ یا چیز کے لیے بولا جائے۔ جیسے: لڑکا، شہر، کتاب، دریا۔", topic = "Qawaid", year = "2023", model2027 = true),
        // 5-Mark Subjective
        pq(SubjectId.URDU, QuestionCategory.SUBJECTIVE_5M, "اقبال کی شاعری میں خودی اور عمل کا پیغام واضح کیجیے۔", "علامہ اقبال نے اپنی شاعری میں نوجوانوں کو خودی (خود شناسی) اور مسلسل عمل کا درس دیا۔ ان کا ماننا تھا کہ انسان اپنے ارادے اور محنت سے تقدیر بدل سکتا ہے۔", topic = "Iqbal", year = "2026", model2027 = true),
        pq(SubjectId.URDU, QuestionCategory.SUBJECTIVE_5M, "اپنے ہیڈ ماسٹر صاحب کو فیس معافی کے لیے درخواست لکھیں۔", "بخدمت جناب ہیڈ ماسٹر صاحب، موضوع: فیس معافی کی درخواست۔ جنابِ عالی! میرے والد کی مالی حالت کمزور ہے۔ میں ایک محنتی طالب علم ہوں، براہِ کرم میری ماہانہ فیس معاف فرمائیں۔ آپ کا فرمانبردار شاگرد۔", topic = "Darkhwast", year = "2025", model2027 = true),
        pq(SubjectId.URDU, QuestionCategory.SUBJECTIVE_5M, "ماحولیاتی آلودگی اور درخت لگانے کی اہمیت پر مضمون لکھیں۔", "آلودگی آج کی دنیا کا بڑا مسئلہ ہے۔ دھواں، پلاسٹک اور درختوں کی کٹائی موسم کو بگاڑ رہی ہے۔ زیادہ سے زیادہ درخت لگانا، صفائی رکھنا اور پلاسٹک کا کم استعمال ضروری ہے۔", topic = "Mazmoon", year = "2024")
    )

    val nonHindi: List<QuestionEntity> = listOf(
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘ईदगाह’ कहानी के लेखक कौन हैं?", "मुंशी प्रेमचंद", listOf("प्रेमचंद", "दिनकर", "निराला", "बेनीपुरी"), 0, "कहानी", "2026", true),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘कर्मवीर’ कविता के कवि कौन हैं?", "अयोध्या सिंह उपाध्याय ‘हरिऔध’", listOf("हरिऔध", "कबीर", "बिहारी", "तुलसीदास"), 0, "कविता", "2026", true),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "हामिद की दादी का नाम क्या था?", "अमीना", listOf("सकीना", "अमीना", "फातिमा", "ज़रीना"), 1, "ईदगाह", "2025", true),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "बालगोबिन भगत किसके पद गाते थे?", "कबीर के", listOf("सूरदास", "कबीर", "रहीम", "तुलसी"), 1, "रेखाचित्र", "2025", true),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘अशोक का शस्त्र त्याग’ एकांकी के लेखक कौन हैं?", "वंशीधर श्रीवास्तव", listOf("वंशीधर श्रीवास्तव", "प्रेमचंद", "दिनकर", "बेनीपुरी"), 0, "एकांकी", "2025", true),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "कलिंग के राजा की पुत्री का क्या नाम था?", "पद्मा", listOf("पद्मा", "अहिल्या", "रानी लक्ष्मीबाई", "मीरा"), 0, "एकांकी", "2024", true),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘विक्रमशिला’ विश्वविद्यालय किस जिले में है?", "भागलपुर", listOf("पटना", "भागलपुर", "गया", "मुजफ्फरपुर"), 1, "इतिहास", "2024", true),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘सूर्योदय’ का संधि विच्छेद क्या होगा?", "सूर्य + उदय", listOf("सूर + उदय", "सूर्य + उदय", "सूर्यो + दय", "सूर्य + दय"), 1, "संधि", "2024", true),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘माता-पिता’ में कौन-सा समास है?", "द्वंद्व समास", listOf("द्विगु", "द्वंद्व", "कर्मधारय", "अव्ययीभाव"), 1, "समास", "2023", true),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘चिकित्सा का चक्कर’ किस विधा की रचना है?", "हास्य व्यंग्य", listOf("हास्य व्यंग्य", "जीवनी", "कविता", "निबंध"), 0, "व्यंग्य", "2023"),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "कवि बिहारी किस काल के कवि थे?", "रीतिकाल", listOf("भक्तिकाल", "रीतिकाल", "आदिकाल", "छायावाद"), 1, "दोहे", "2023"),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘पीपल’ कविता के रचनाकार कौन हैं?", "गोपाल सिंह नेपाली", listOf("हरिऔध", "गोपाल सिंह नेपाली", "दिनकर", "निराला"), 1, "कविता", "2022", true),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘उपकार’ शब्द में कौन-सा उपसर्ग है?", "उप", listOf("उ", "उप", "कार", "अप"), 1, "व्याकरण", "2022", true),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘कर्पूरी ठाकुर’ बिहार के मुख्यमंत्री कितनी बार बने?", "दो बार", listOf("एक बार", "दो बार", "तीन बार", "चार बार"), 1, "जीवनी", "2022"),
        pq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘नौ दो ग्यारह होना’ मुहावरे का अर्थ है:", "भाग जाना", listOf("जुड़ जाना", "भाग जाना", "हार मानना", "जीत जाना"), 1, "मुहावरे", "2026", true),
        pq(SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_2M, "‘ईदगाह’ कहानी में मेले के वातावरण का संक्षेप में वर्णन करें।", "ईद की नमाज़ के बाद बच्चे खिलौनों, मिठाइयों और झूलों का आनंद ले रहे थे। चारों ओर उल्लास और चमक थी।", topic = "ईदगाह", year = "2026", model2027 = true),
        pq(SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_2M, "सम्राट अशोक ने शस्त्र क्यों त्याग दिए?", "कलिंग युद्ध के भीषण रक्तपात और राजकुमारी पद्मा की ललकार से अशोक का हृदय परिवर्तित हो गया और उन्होंने अहिंसा का मार्ग अपना लिया।", topic = "एकांकी", year = "2025", model2027 = true),
        pq(SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_2M, "संधि और समास में दो मुख्य अंतर लिखें।", "संधि वर्णों के मेल से होती है (जैसे विद्यालय), जबकि समास शब्दों/पदों के मेल से बनता है (जैसे राजपुत्र)।", topic = "व्याकरण", year = "2024", model2027 = true),
        pq(SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_2M, "विक्रमशिला विश्वविद्यालय की दो विशेषताएँ बताइए।", "यह पाल राजा धर्मपाल द्वारा स्थापित प्राचीन ज्ञान केंद्र था, जहाँ देश-विदेश से छात्र बौद्ध दर्शन और तर्कशास्त्र पढ़ने आते थे।", topic = "बिहार इतिहास", year = "2023"),
        pq(SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_5M, "बालगोबिन भगत के जीवन से हमें कौन-सी शिक्षा मिलती है?", "बालगोबिन भगत ने गृहस्थ रहते हुए भी सादगी, सत्य, कबीर-भक्ति और सामाजिक रूढ़ियों के विरोध का उदाहरण प्रस्तुत किया। वे पुत्र की मृत्यु पर भी शोक की जगह आत्मा की मुक्ति का गीत गाते हैं।", topic = "रेखाचित्र", year = "2026", model2027 = true),
        pq(SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_5M, "‘स्वच्छ बिहार – स्वस्थ बिहार’ विषय पर लगभग 250 शब्दों में निबंध लिखें।", "प्रस्तावना: स्वच्छता ही जीवन है। मुख्य बिंदु: गंदगी से रोग फैलते हैं। समाधान: कचरा डस्टबिन में डालें, प्लास्टिक हटाएँ और हर घर के पास पेड़ लगाएँ। उपसंहार: स्वच्छ बिहार से ही समृद्ध राज्य का निर्माण होगा।", topic = "निबंध", year = "2025", model2027 = true),
        pq(SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_5M, "अपने मित्र को परीक्षा की तैयारी के बारे में पत्र लिखें।", "प्रिय मित्र, मैं यहाँ कुशल हूँ। मेरी बिहार बोर्ड 2027 की तैयारी बहुत अच्छी चल रही है। मैं रोज़ाना ऑब्जेक्टिव और 2M/5M प्रश्नों का अभ्यास कर रहा हूँ। तुम्हारा मित्र।", topic = "पत्र लेखन", year = "2024")
    )

    val mathematics: List<QuestionEntity> = listOf(
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "The value of sin² 60° + cos² 60° is:", "1 (by identity sin²θ + cos²θ = 1)", listOf("0", "1/2", "1", "2"), 2, "Trigonometry", "2026", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "If the roots of ax² + bx + c = 0 are equal, then:", "b² - 4ac = 0", listOf("b² - 4ac > 0", "b² - 4ac = 0", "b² - 4ac < 0", "b = 0"), 1, "Quadratic Eq.", "2026", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "HCF(12, 18) × LCM(12, 18) equals:", "12 × 18 = 216", listOf("72", "108", "216", "36"), 2, "Real Numbers", "2026", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "What is the common difference of AP: 3, 7, 11, 15, ...?", "d = 7 - 3 = 4", listOf("3", "4", "5", "7"), 1, "AP Series", "2025", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "The probability of an impossible event is:", "0", listOf("0", "0.5", "1", "-1"), 0, "Probability", "2025", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "Midpoint of A(2, 4) and B(6, 8) is:", "(4, 6)", listOf("(4, 6)", "(8, 12)", "(2, 2)", "(3, 5)"), 0, "Coordinate Geo.", "2025", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "Sum of interior angles of a triangle is:", "180°", listOf("90°", "180°", "270°", "360°"), 1, "Triangles", "2024", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "How many tangents can be drawn to a circle from an external point?", "2 equal tangents", listOf("1", "2", "3", "Infinite"), 1, "Circles", "2024", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "Area of a circle with radius r = 7 cm is:", "πr² = (22/7)×49 = 154 cm²", listOf("44 cm²", "154 cm²", "49 cm²", "308 cm²"), 1, "Mensuration", "2024", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "Mean of first five odd natural numbers (1, 3, 5, 7, 9) is:", "25 / 5 = 5", listOf("4", "5", "6", "3"), 1, "Statistics", "2023", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "The degree of a linear polynomial ax + b is:", "1", listOf("0", "1", "2", "3"), 1, "Polynomials", "2023"),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "If cos A = 4/5, then sec A equals:", "5/4", listOf("3/5", "5/4", "4/3", "3/4"), 1, "Trigonometry", "2023", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "The curved surface area of a cylinder of radius r and height h is:", "2πrh", listOf("πr²h", "2πrh", "2πr(r+h)", "πrl"), 1, "Mensuration", "2022", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "Which term of AP 2, 7, 12, ... is 47?", "10th term (2 + 9×5 = 47)", listOf("8th", "9th", "10th", "11th"), 2, "AP Series", "2022", true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "If a coin is tossed once, probability of getting a Head is:", "1/2", listOf("1/4", "1/2", "1", "0"), 1, "Probability", "2022"),
        pq(SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_2M, "Find the zeroes of quadratic polynomial x² - 5x + 6.", "x² - 2x - 3x + 6 = 0 ⇒ (x - 2)(x - 3) = 0. Zeroes are 2 and 3.", topic = "Polynomials", year = "2026", model2027 = true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_2M, "Evaluate: 2 tan²45° + cos²30° - sin²60°.", "2(1)² + (√3/2)² - (√3/2)² = 2 + 3/4 - 3/4 = 2.", topic = "Trigonometry", year = "2025", model2027 = true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_2M, "Find the distance between points (2, 3) and (5, 7).", "d = √[(5-2)² + (7-3)²] = √(9 + 16) = √25 = 5 units.", topic = "Coordinate Geo.", year = "2024", model2027 = true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_2M, "Show that √3 is an irrational number (outline).", "Assume √3 = p/q in lowest terms. Squaring gives 3q² = p², so 3 divides p and q — contradiction! Hence irrational.", topic = "Real Numbers", year = "2023"),
        pq(SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_5M, "Find the sum of first 20 terms of AP: 3, 8, 13, ...", "a = 3, d = 5, n = 20. S₂₀ = (20/2)[2(3) + (20-1)(5)] = 10[6 + 95] = 10 × 101 = 1010.", topic = "AP Series", year = "2026", model2027 = true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_5M, "State and prove Thales Theorem (Basic Proportionality Theorem).", "If a line is drawn parallel to one side of a triangle intersecting the other two sides, it divides them in the same ratio: AD/DB = AE/EC.", topic = "Triangles", year = "2025", model2027 = true),
        pq(SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_5M, "A die is thrown once. Find the probability of getting (i) a prime number (ii) an even number.", "Outcomes = {1,2,3,4,5,6}. (i) Prime = {2,3,5} ⇒ P = 3/6 = 1/2. (ii) Even = {2,4,6} ⇒ P = 3/6 = 1/2.", topic = "Probability", year = "2024")
    )
}
