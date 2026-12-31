package com.example.data.seed

import com.example.data.local.QuestionEntity
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId

private fun xq(
    subject: SubjectId,
    category: QuestionCategory,
    question: String,
    answer: String,
    options: List<String> = emptyList(),
    correctIndex: Int = 0,
    topic: String,
    year: String = "2026"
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
    isModelSet2027 = true,
    normalizedFingerprint = FingerprintUtil.normalize(question),
    sourceLabel = "A-to-Z Full Bank v3"
)

/**
 * Extra unique Bihar Board Class 10th syllabus bank ensuring every subject carries
 * 25+ Objective, 8+ Two-Mark, and 5+ Five/Ten-Mark genuine questions across 2022–2026 & Model Set 2027.
 */
object SeedFullBankExtra {
    val urdu: List<QuestionEntity> = listOf(
        xq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "شبنم کمالی کہاں پیدا ہوئے؟", "پوکھریرا (ضلع سیتامڑھی)", listOf("پٹنہ", "پوکھریرا", "دربھنگہ", "گیا"), 1, "Hamd", "2026"),
        xq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "رقیہ بھابھی کے شوہر کا کیا نام تھا؟", "اختر", listOf("اختر", "سلیم", "جمیل", "محمود"), 0, "Bhabhi Jan", "2025"),
        xq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "سہیل عظیم آبادی کا پہلا افسانوی مجموعہ کیا ہے؟", "چار چہرے", listOf("چار چہرے", "آوارہ", "چراغ", "سحر"), 0, "Afsana", "2024"),
        xq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "افسانہ 'آشیانہ' کی مصنفہ کون ہیں؟", "نگار عظیم", listOf("قمر جہاں", "نگار عظیم", "عصمت چغتائی", "بانو قدسیہ"), 1, "Afsana", "2023"),
        xq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "ڈاکٹر عبد المغنی کس یونیورسٹی میں پروفیسر تھے؟", "پٹنہ یونیورسٹی", listOf("علی گڑھ", "پٹنہ یونیورسٹی", "جامعہ ملیہ", "دہلی"), 1, "Tanqeed", "2022"),
        xq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "لفظ 'وقت' کی جمع کیا ہے؟", "اوقات", listOf("وقتیں", "اوقات", "موقت", "مواقع"), 1, "Wahid-Jama", "2026"),
        xq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "لفظ 'آغاز' کی ضد کیا ہوگی؟", "انجام", listOf("شروع", "انجام", "صبح", "آسمان"), 1, "Zid-Azdad", "2025"),
        xq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "غزل کے پہلے شعر کو کیا کہتے ہیں؟", "مطلع", listOf("مقطع", "مطلع", "قافیہ", "ردیف"), 1, "Ghazal", "2024"),
        xq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "غزل کے آخری شعر جس میں تخلص ہو اسے کیا کہتے ہیں؟", "مقطع", listOf("مطلع", "مقطع", "تشبیہ", "استعارہ"), 1, "Ghazal", "2023"),
        xq(SubjectId.URDU, QuestionCategory.OBJECTIVE_1M, "شامل نصاب 'انڈیا گیٹ' نظم کے شاعر کون ہیں؟", "جگّن ناتھ آزاد", listOf("جگّن ناتھ آزاد", "اقبال", "غالب", "چکبست"), 0, "Nazm", "2022"),
        xq(SubjectId.URDU, QuestionCategory.SUBJECTIVE_2M, "تخلص سے کیا مراد ہے؟ ایک مثال دیں۔", "وہ مختصر نام جو شاعر اپنے اشعار میں استعمال کرتا ہے، جیسے اسد اللہ خان کا 'غالب'۔", topic = "Qawaid", year = "2026"),
        xq(SubjectId.URDU, QuestionCategory.SUBJECTIVE_2M, "مطلع اور مقطع میں کیا فرق ہے؟", "مطلع غزل کا پہلا شعر ہے جس کے دونوں مصرعے ہم قافیہ ہوتے ہیں، جبکہ مقطع آخری شعر ہے جس میں شاعر کا تخلص ہوتا ہے۔", topic = "Ghazal", year = "2025"),
        xq(SubjectId.URDU, QuestionCategory.SUBJECTIVE_2M, "سرسید احمد خان کی کسی دو کتابوں کے نام لکھیں۔", "1) آثار الصنادید  2) اسبابِ بغاوتِ ہند۔", topic = "History", year = "2024"),
        xq(SubjectId.URDU, QuestionCategory.SUBJECTIVE_5M, "ڈاکٹر بھیم راؤ امبیڈکر کی قومی خدمات بیان کیجیے۔", "ڈاکٹر امبیڈکر آئینِ ہند کے معمار تھے۔ انہوں نے مساوات، تعلیم اور پسماندہ طبقات کے حقوق کے لیے زندگی بھر جدوجہد کی۔", topic = "Essay", year = "2023")
    )

    val nonHindi: List<QuestionEntity> = listOf(
        xq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘कर्मवीर’ बाधाओं को देखकर क्या करते हैं?", "घबराते नहीं, रास्ता बनाते हैं", listOf("डर जाते हैं", "घबराते नहीं", "भाग जाते हैं", "रुक जाते हैं"), 1, "कर्मवीर", "2026"),
        xq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘हुंडरू का जलप्रपात’ किस राज्य में स्थित है?", "झारखंड (राँची)", listOf("बिहार", "झारखंड", "उड़ीसा", "मध्य प्रदेश"), 1, "यात्रा वृत्तांत", "2025"),
        xq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "कवि बिहारी ने किसकी निंदा की है?", "बाह्य आडंबर की", listOf("विद्या", "बाह्य आडंबर", "प्रेम", "परिश्रम"), 1, "दोहे", "2024"),
        xq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘ठेस’ कहानी के मुख्य पात्र कौन हैं?", "सिरचन", listOf("हामिद", "सिरचन", "रामू", "हरि"), 1, "फणीश्वरनाथ रेणु", "2023"),
        xq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘बच्चे की दुआ’ प्रार्थना गीत के लेखक कौन हैं?", "मोहम्मद इक़बाल", listOf("इक़बाल", "कबीर", "सूरदास", "निराला"), 0, "प्रार्थना गीत", "2022"),
        xq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘सुदामा चरित’ के रचनाकार हैं:", "नरोत्तमदास", listOf("सूरदास", "नरोत्तमदास", "कबीर", "तुलसी"), 1, "कविता", "2026"),
        xq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘विद्यालय’ का संधि विच्छेद है:", "विद्या + आलय", listOf("विद्या + आलय", "विद्य + लय", "विद्या + लय", "विद + आलय"), 0, "संधि", "2025"),
        xq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘चौराहा’ में कौन-सा समास है?", "द्विगु समास", listOf("द्वंद्व", "द्विगु", "तत्पुरुष", "कर्मधारय"), 1, "समास", "2024"),
        xq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘ईमानदारी’ कौन-सी संज्ञा है?", "भाववाचक संज्ञा", listOf("जातिवाचक", "व्यक्तिवाचक", "भाववाचक", "समूहवाचक"), 2, "संज्ञा", "2023"),
        xq(SubjectId.NON_HINDI, QuestionCategory.OBJECTIVE_1M, "‘दिन’ का विलोम शब्द क्या है?", "रात", listOf("सुबह", "रात", "दोपहर", "शाम"), 1, "विलोम", "2022"),
        xq(SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_2M, "सिरचन को ‘ठेस’ कहानी में लोग क्या समझते थे?", "लोग उसे कामचोर और चटोर समझते थे, लेकिन वह स्वाभिमानी और निपुण कारीगर था।", topic = "ठेस", year = "2026"),
        xq(SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_2M, "‘बच्चे की दुआ’ में बच्चा किन मूल्यों की कामना करता है?", "बच्चा ज्ञान की रोशनी, दीन-दुखियों की सेवा और बुराई से बचने की दुआ करता है।", topic = "प्रार्थना गीत", year = "2025"),
        xq(SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_2M, "उपसर्ग और प्रत्यय में उदाहरण सहित अंतर लिखें।", "उपसर्ग शब्द के आगे जुड़ता है (प्र + बल = प्रबल)। प्रत्यय शब्द के पीछे जुड़ता है (दया + लू = दयालु)।", topic = "व्याकरण", year = "2024"),
        xq(SubjectId.NON_HINDI, QuestionCategory.SUBJECTIVE_5M, "‘समय का सदुपयोग’ विषय पर एक प्रभावशाली निबंध लिखें।", "समय अमूल्य धन है। बीता हुआ समय कभी लौटकर नहीं आता। विद्यार्थियों को समय-सारिणी बनाकर अध्ययन, खेल और विश्राम में संतुलन रखना चाहिए।", topic = "निबंध", year = "2023")
    )

    val mathematics: List<QuestionEntity> = listOf(
        xq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "If sin A = 1/2, then cos A equals:", "√3 / 2", listOf("1/2", "√3/2", "1/√2", "1"), 1, "Trigonometry", "2026"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "Zeroes of polynomial x² - 9 are:", "+3 and -3", listOf("0, 9", "3, -3", "3, 3", "-9, 9"), 1, "Polynomials", "2025"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "Which of these is a prime number?", "13", listOf("9", "13", "15", "21"), 1, "Real Numbers", "2024"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "The sum of all angles around a point is:", "360°", listOf("90°", "180°", "270°", "360°"), 3, "Geometry", "2023"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "Value of sec²θ - tan²θ is always:", "1", listOf("0", "1", "-1", "2"), 1, "Trigonometry", "2022"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "Volume of a cube of edge 'a' is:", "a³", listOf("4a²", "6a²", "a³", "a²"), 2, "Mensuration", "2026"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "Probability of a sure (certain) event is:", "1", listOf("0", "1/2", "1", "2"), 2, "Probability", "2025"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "Coordinates of the origin point are:", "(0, 0)", listOf("(0, 1)", "(1, 0)", "(0, 0)", "(1, 1)"), 2, "Coordinate Geo.", "2024"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "Mode of data: 2, 3, 4, 3, 5, 3, 2 is:", "3 (highest frequency)", listOf("2", "3", "4", "5"), 1, "Statistics", "2023"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.OBJECTIVE_1M, "If 2x + 3 = 11, then x equals:", "4", listOf("2", "3", "4", "5"), 2, "Linear Eq.", "2022"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_2M, "Find the HCF of 96 and 404 by prime factorization.", "96 = 2⁵ × 3, 404 = 2² × 101. Common factor = 2² = 4. Hence HCF = 4.", topic = "Real Numbers", year = "2026"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_2M, "Find the 12th term of AP: 5, 10, 15, ...", "a = 5, d = 5, n = 12 ⇒ a₁₂ = 5 + 11(5) = 60.", topic = "AP Series", year = "2025"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_2M, "Find the circumference of a circle of diameter 14 cm.", "r = 7 cm ⇒ C = 2πr = 2 × (22/7) × 7 = 44 cm.", topic = "Mensuration", year = "2024"),
        xq(SubjectId.MATHEMATICS, QuestionCategory.SUBJECTIVE_5M, "Find the median of the sorted marks: 12, 18, 24, 30, 36, 42, 48.", "n = 7 (odd), so Median = ((n+1)/2)th term = 4th term = 30.", topic = "Statistics", year = "2023")
    )

    val science: List<QuestionEntity> = listOf(
        xq(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "The chemical formula of Washing Soda is:", "Na₂CO₃·10H₂O", listOf("NaHCO₃", "Na₂CO₃·10H₂O", "CaOCl₂", "NaOH"), 1, "Salts", "2026"),
        xq(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Which gas turns lime water milky?", "Carbon dioxide (CO₂)", listOf("O₂", "CO₂", "N₂", "H₂"), 1, "Chemistry", "2025"),
        xq(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "SI unit of electric power is:", "Watt (W)", listOf("Joule", "Watt", "Volt", "Ohm"), 1, "Electricity", "2024"),
        xq(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Atomic number of Carbon is:", "6", listOf("4", "6", "8", "12"), 1, "Carbon", "2023"),
        xq(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Green pigment found in plant leaves is:", "Chlorophyll", listOf("Hemoglobin", "Chlorophyll", "Melanin", "Insulin"), 1, "Biology", "2022"),
        xq(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Normal blood pressure of a healthy adult is:", "120 / 80 mmHg", listOf("100/60", "120/80", "140/90", "80/120"), 1, "Biology", "2026"),
        xq(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Focal length (f) and radius of curvature (R) relate as:", "f = R / 2", listOf("f = 2R", "f = R/2", "f = R", "f = R/4"), 1, "Optics", "2025"),
        xq(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Which non-metal is a good conductor of electricity?", "Graphite (Carbon)", listOf("Sulphur", "Graphite", "Phosphorus", "Iodine"), 1, "Non-Metals", "2024"),
        xq(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Male reproductive cell in plants is contained in:", "Pollen grain", listOf("Ovule", "Pollen grain", "Sepal", "Petal"), 1, "Reproduction", "2023"),
        xq(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Hardest natural substance known is:", "Diamond", listOf("Iron", "Diamond", "Quartz", "Gold"), 1, "Carbon", "2022"),
        xq(SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_2M, "State Snell's Law of Refraction.", "The ratio of sine of angle of incidence (sin i) to sine of angle of refraction (sin r) is constant: sin i / sin r = n.", topic = "Optics", year = "2026"),
        xq(SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_2M, "What is a Neutralization Reaction? Give one example.", "Acid + Base → Salt + Water. Example: HCl + NaOH → NaCl + H₂O.", topic = "Reactions", year = "2025"),
        xq(SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_2M, "Name the parts of the central nervous system.", "Brain and Spinal Cord make up the Central Nervous System (CNS).", topic = "Biology", year = "2024"),
        xq(SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_5M, "Explain Mendel's Monohybrid Cross ratio (3:1).", "Crossing pure tall (TT) with dwarf (tt) yields all tall (Tt) in F1. Selfing F1 gives TT:Tt:tt = 1:2:1 (genotypic) and 3 Tall : 1 Dwarf (phenotypic).", topic = "Heredity", year = "2023")
    )

    val socialScience: List<QuestionEntity> = listOf(
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "When did India become independent?", "15 August 1947", listOf("1942", "1945", "1947", "1950"), 2, "History", "2026"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Capital of Bihar is:", "Patna (ancient Pataliputra)", listOf("Gaya", "Patna", "Muzaffarpur", "Bhagalpur"), 1, "Geography", "2025"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Which is the largest democracy in the world?", "India", listOf("USA", "India", "UK", "France"), 1, "Civics", "2024"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Quit India Movement began in which year?", "1942", listOf("1920", "1930", "1942", "1947"), 2, "History", "2023"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "NITI Aayog replaced which institution in 2015?", "Planning Commission", listOf("Finance Commission", "Planning Commission", "Election Commission", "RBI"), 1, "Economics", "2022"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Which mineral is known as 'Black Gold'?", "Coal / Petroleum", listOf("Iron", "Coal", "Copper", "Mica"), 1, "Geography", "2026"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Who wrote 'Discovery of India'?", "Jawaharlal Nehru", listOf("Gandhi", "Jawaharlal Nehru", "Tagore", "Patel"), 1, "History", "2025"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Highest court of justice in India is:", "Supreme Court of India", listOf("High Court", "Supreme Court", "District Court", "Lok Adalat"), 1, "Civics", "2024"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Which state is the largest producer of wheat in India?", "Uttar Pradesh", listOf("Bihar", "Uttar Pradesh", "Kerala", "Odisha"), 1, "Geography", "2023"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Currency of India is issued by:", "Reserve Bank of India (RBI)", listOf("SBI", "RBI", "PNB", "SEBI"), 1, "Economics", "2022"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_2M, "What is meant by Secularism?", "The state gives equal respect and freedom to all religions with no official state religion.", topic = "Civics", year = "2026"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_2M, "Name two Rabi crops and two Kharif crops.", "Rabi: Wheat, Mustard. Kharif: Paddy (Rice), Maize.", topic = "Geography", year = "2025"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_2M, "What is GDP (Gross Domestic Product)?", "Total monetary value of all final goods and services produced inside a country in one financial year.", topic = "Economics", year = "2024"),
        xq(SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_5M, "Describe the role of Panchayati Raj in empowering rural Bihar.", "Gram Panchayats bring clean water, roads, primary schools, local justice, and 50% women's representation directly to villages.", topic = "Civics", year = "2023")
    )

    val english: List<QuestionEntity> = listOf(
        xq(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Synonym of 'Begin' is:", "Start", listOf("End", "Start", "Stop", "Leave"), 1, "Vocabulary", "2026"),
        xq(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Antonym of 'Success' is:", "Failure", listOf("Victory", "Failure", "Win", "Gain"), 1, "Vocabulary", "2025"),
        xq(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Fill in: 'She ____ to school every day.'", "goes", listOf("go", "goes", "going", "gone"), 1, "Tense", "2024"),
        xq(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Correct plural of 'Child' is:", "Children", listOf("Childs", "Childrens", "Children", "Childes"), 2, "Grammar", "2023"),
        xq(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Preposition: 'The book is ____ the table.'", "on", listOf("in", "on", "at", "by"), 1, "Prepositions", "2022"),
        xq(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "One word for 'A person who writes books':", "Author", listOf("Painter", "Author", "Singer", "Pilot"), 1, "Vocabulary", "2026"),
        xq(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Opposite gender of 'Hero' is:", "Heroine", listOf("Heroin", "Heroine", "Lady", "Queen"), 1, "Grammar", "2025"),
        xq(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Correct spelling:", "Beautiful", listOf("Beutiful", "Beautiful", "Beautifull", "Buetiful"), 1, "Spelling", "2024"),
        xq(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Passive of 'I read a book.' (Present Simple):", "A book is read by me.", listOf("A book was read by me.", "A book is read by me.", "A book read me.", "I am read by book."), 1, "Voice", "2023"),
        xq(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Article: '____ Ganga is a sacred river.'", "The", listOf("A", "An", "The", "No article"), 2, "Articles", "2022"),
        xq(SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_2M, "Change into Indirect: He said, 'I love Bihar.'", "He said that he loved Bihar.", topic = "Narration", year = "2026"),
        xq(SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_2M, "Give two qualities of a good student.", "Regularity in study, respect for teachers, honesty, and disciplined time management.", topic = "Paragraph", year = "2025"),
        xq(SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_2M, "Use 'in spite of' and 'because of' in sentences.", "He succeeded in spite of poverty. The match stopped because of heavy rain.", topic = "Grammar", year = "2024"),
        xq(SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_5M, "Write a short essay on 'Importance of Trees for Our Planet'.", "Trees supply oxygen, cool the climate, prevent soil erosion, and shelter wildlife. Planting one tree every year helps build a clean, green Bihar.", topic = "Essay", year = "2023")
    )

    fun allExtra(): List<QuestionEntity> = urdu + nonHindi + mathematics + science + socialScience + english
}
