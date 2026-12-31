package com.example.data.seed

import com.example.data.local.QuestionEntity
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId

private fun pq2(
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

object SeedPyqPart2 {
    val science: List<QuestionEntity> = listOf(
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "The SI unit of electric current is:", "Ampere (A)", listOf("Volt", "Ampere", "Ohm", "Joule"), 1, "Electricity", "2026", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "The chemical formula of Plaster of Paris is:", "CaSO₄·½H₂O", listOf("CaSO₄·2H₂O", "CaSO₄·½H₂O", "CaCO₃", "CaO"), 1, "Salts", "2026", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Which lens is used to correct Myopia (near-sightedness)?", "Concave lens", listOf("Convex", "Concave", "Bifocal", "Cylindrical"), 1, "Human Eye", "2026", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "The pH range of an acidic solution is:", "Less than 7 (0 to 6.9)", listOf("Greater than 7", "Equal to 7", "Less than 7", "14"), 2, "Chemistry pH", "2025", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Which metal is liquid at room temperature?", "Mercury (Hg)", listOf("Sodium", "Mercury", "Iron", "Copper"), 1, "Metals", "2025", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "The SI unit of power of a lens is:", "Dioptre (D)", listOf("Meter", "Watt", "Dioptre", "Newton"), 2, "Optics", "2025", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Which gas is released during photosynthesis?", "Oxygen (O₂)", listOf("CO₂", "Oxygen", "Nitrogen", "Hydrogen"), 1, "Biology", "2024", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Number of chambers in a human heart is:", "4 (2 atria + 2 ventricles)", listOf("2", "3", "4", "5"), 2, "Biology", "2024", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Functional unit of the kidney is:", "Nephron", listOf("Neuron", "Nephron", "Alveoli", "Axon"), 1, "Excretion", "2024", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Bleaching powder chemical formula is:", "CaOCl₂", listOf("Na₂CO₃", "CaOCl₂", "NaHCO₃", "NaOH"), 1, "Chemistry", "2023", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Which color of light deviates the least in a glass prism?", "Red (longest wavelength)", listOf("Violet", "Blue", "Green", "Red"), 3, "Optics", "2023"),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "The molecular formula of Methane is:", "CH₄", listOf("CH₄", "C₂H₆", "C₂H₄", "C₂H₂"), 0, "Carbon", "2023", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Device used to measure electric current in a circuit:", "Ammeter (in series)", listOf("Voltmeter", "Ammeter", "Thermometer", "Barometer"), 1, "Electricity", "2022", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Deficiency of insulin hormone causes:", "Diabetes", listOf("Goitre", "Diabetes", "Scurvy", "Rickets"), 1, "Hormones", "2022", true),
        pq2(SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M, "Rusting of iron is an example of:", "Oxidation / Corrosion", listOf("Reduction", "Oxidation", "Neutralization", "Sublimation"), 1, "Reactions", "2022"),
        pq2(SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_2M, "Why is a convex mirror used as a rear-view mirror?", "It always forms a virtual, erect, and diminished image, providing a much wider field of view of traffic behind.", topic = "Optics", year = "2026", model2027 = true),
        pq2(SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_2M, "What is the role of pH in tooth decay?", "Bacteria produce acid in the mouth; when pH drops below 5.5, tooth enamel (calcium phosphate) begins to corrode.", topic = "pH Chart", year = "2025", model2027 = true),
        pq2(SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_2M, "Write the difference between series and parallel resistors.", "In series, current stays the same and R = R₁ + R₂. In parallel, voltage stays the same and 1/R = 1/R₁ + 1/R₂.", topic = "Electricity", year = "2024", model2027 = true),
        pq2(SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_2M, "State two functions of blood in the human body.", "1) Transports oxygen, nutrients, and hormones. 2) Removes carbon dioxide and waste while fighting infections.", topic = "Biology", year = "2023"),
        pq2(SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_5M, "Explain Myopia and Hypermetropia with their ray-diagram remedies.", "Myopia: distant objects look blurry (image forms before retina); corrected with concave lens. Hypermetropia: near objects look blurry (image forms behind retina); corrected with convex lens.", topic = "Human Eye", year = "2026", model2027 = true),
        pq2(SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_5M, "Describe preparation, formula, and two uses of Baking Soda.", "Formula: NaHCO₃. Made via Solvay process (NaCl + H₂O + CO₂ + NH₃). Uses: (1) Baking powder for fluffy cakes (2) Antacid for stomach acidity & fire extinguishers.", topic = "Chemistry", year = "2025", model2027 = true),
        pq2(SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_5M, "Explain the mechanism of photosynthesis with its balanced chemical equation.", "6CO₂ + 6H₂O →(sunlight, chlorophyll) C₆H₁₂O₆ + 6O₂. Light energy is absorbed, water splits into H₂ and O₂, and CO₂ reduces to glucose.", topic = "Biology", year = "2024")
    )

    val socialScience: List<QuestionEntity> = listOf(
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "When did the Jallianwala Bagh Massacre occur?", "13 April 1919", listOf("1917", "1919", "1920", "1930"), 1, "History", "2026", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Who led the Dandi Salt March in 1930?", "Mahatma Gandhi", listOf("Subhas Bose", "Mahatma Gandhi", "Tilak", "Nehru"), 1, "History", "2026", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Where is the headquarters of the Reserve Bank of India?", "Mumbai", listOf("Delhi", "Kolkata", "Mumbai", "Patna"), 2, "Economics", "2026", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Who was the author of 'Hind Swaraj'?", "Mahatma Gandhi", listOf("M.K. Gandhi", "Jawaharlal Nehru", "Ambedkar", "Bhagat Singh"), 0, "Nationalism", "2025", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Which soil is best suited for cotton cultivation?", "Black soil (Regur soil)", listOf("Alluvial", "Black soil", "Laterite", "Desert"), 1, "Geography", "2025", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Chipko Movement started in which state?", "Uttarakhand (led by Sunderlal Bahuguna)", listOf("Bihar", "Uttarakhand", "Punjab", "Assam"), 1, "Geography", "2025", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "When was the Constitution of India enforced?", "26 January 1950", listOf("15 Aug 1947", "26 Jan 1950", "2 Oct 1948", "1 Jan 1952"), 1, "Civics", "2024", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Who is called the 'Iron Man' of German unification?", "Otto von Bismarck", listOf("Mazzini", "Bismarck", "Cavour", "Garibaldi"), 1, "Europe History", "2024", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Minimum age to vote in Indian general elections is:", "18 years", listOf("16", "18", "21", "25"), 1, "Civics", "2024", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Which sector contributes the largest share to India's GDP today?", "Tertiary (Service) sector", listOf("Primary", "Secondary", "Tertiary", "Mining"), 2, "Economics", "2023", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Kaziranga National Park is famous for:", "One-horned rhinoceros", listOf("Lions", "One-horned rhino", "Peacocks", "Camels"), 1, "Geography", "2023"),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "When did the Russian (Bolshevik) Revolution take place?", "1917", listOf("1905", "1917", "1922", "1945"), 1, "World History", "2023", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "How many tiers exist in India's Panchayati Raj system?", "Three tiers (Gram, Block, Zila)", listOf("Two", "Three", "Four", "Five"), 1, "Civics", "2022", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "Which crop is known as the 'Golden Fibre'?", "Jute", listOf("Cotton", "Jute", "Wheat", "Tea"), 1, "Geography", "2022", true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M, "World Consumer Rights Day is celebrated on:", "15 March", listOf("10 Jan", "15 March", "5 June", "24 Dec"), 1, "Economics", "2022"),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_2M, "What was the Tinkathia system in Champaran?", "British planters forced Bihar farmers to grow indigo on 3/20th of their best land, leading to Gandhi's 1917 Satyagraha.", topic = "Bihar History", year = "2026", model2027 = true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_2M, "Define Sustainable Development.", "Development that meets present needs without harming the ability of future generations to meet their own needs.", topic = "Geography", year = "2025", model2027 = true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_2M, "What is a Self-Help Group (SHG)?", "A small village group of 15–20 women who pool regular savings to offer low-interest loans without collateral.", topic = "Economics", year = "2024", model2027 = true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_2M, "Mention two features of Federalism.", "Power is divided between central and state governments, and an independent judiciary resolves disputes.", topic = "Civics", year = "2023"),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_5M, "Explain the causes and results of the 1917 Russian Revolution.", "Causes: Autocratic Tsar rule, peasant poverty, WWI losses, and worker strikes. Results: Overthrow of monarchy, formation of Soviet state, redistribution of land, and global rise of socialism.", topic = "History", year = "2026", model2027 = true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_5M, "Suggest five practical measures for flood control in North Bihar.", "1) Strengthen embankments on Kosi & Gandak. 2) Interlink rivers & build reservoirs. 3) Desilt riverbeds. 4) Early SMS warning systems. 5) Large-scale afforestation in catchment hills.", topic = "Geography", year = "2025", model2027 = true),
        pq2(SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_5M, "Explain the rights of Indian consumers under the Consumer Protection Act.", "Right to Safety, Right to be Informed, Right to Choose, Right to be Heard, Right to Seek Redressal, and Right to Consumer Education.", topic = "Economics", year = "2024")
    )

    val english: List<QuestionEntity> = listOf(
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Who is the author of 'Me and the Ecology Bit'?", "Joan Lexau", listOf("Joan Lexau", "R.C. Hutchinson", "Mahadevi Verma", "Premchand"), 0, "Prose", "2026", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Satyajit Ray was a famous Indian:", "Film Director", listOf("Poet", "Film Director", "Cricketer", "Scientist"), 1, "Prose", "2026", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Who received the Nobel Peace Prize represented in 'Acceptance Speech'?", "Aung San Suu Kyi", listOf("Toni Morrison", "Aung San Suu Kyi", "Mother Teresa", "Malala"), 1, "Prose", "2026", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Choose the correct spelling:", "Receive", listOf("Recieve", "Receive", "Receeve", "Reseive"), 1, "Spelling", "2025", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Pick the antonym of 'Ancient':", "Modern", listOf("Old", "Modern", "Early", "Historic"), 1, "Vocabulary", "2025", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Fill in the blank: 'The sun ____ in the east.'", "rises", listOf("rise", "rises", "rising", "rose"), 1, "Tense", "2025", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Who wrote 'Once Upon a Time'?", "Toni Morrison", listOf("Toni Morrison", "Joan Lexau", "Satyajit Ray", "John Keats"), 0, "Prose", "2024", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Passive voice of 'He killed a snake.' is:", "A snake was killed by him.", listOf("A snake is killed by him.", "A snake was killed by him.", "A snake kills him.", "A snake had killed him."), 1, "Voice", "2024", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Preposition: 'She is good ____ Mathematics.'", "at", listOf("in", "at", "on", "for"), 1, "Prepositions", "2024", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Who wrote the poem 'God Made the Country'?", "William Cowper", listOf("William Cowper", "Alexander Pope", "VidyaPati", "Puran Singh"), 0, "Poetry", "2023", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Indirect speech: He said, 'I am happy.'", "He said that he was happy.", listOf("He said he is happy.", "He said that he was happy.", "He told me happy.", "He says he was happy."), 1, "Narration", "2023"),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "What did Gillu love to eat most?", "Kaju (Cashew nuts)", listOf("Biscuits", "Kaju", "Apples", "Rice"), 1, "Gillu", "2023", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Antonym of 'Expand' is:", "Contract", listOf("Grow", "Contract", "Increase", "Stretch"), 1, "Vocabulary", "2022", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Article: 'He is ____ honest man.'", "an", listOf("a", "an", "the", "no article"), 1, "Articles", "2022", true),
        pq2(SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M, "Who is the poet of 'Ode on Solitude'?", "Alexander Pope", listOf("Pope", "Cowper", "Keats", "Wordsworth"), 0, "Poetry", "2022"),
        pq2(SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_2M, "What is the central message of 'God Made the Country'?", "God created peaceful villages rich in nature and health, whereas humans built crowded, noisy towns.", topic = "Poetry", year = "2026", model2027 = true),
        pq2(SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_2M, "Why is it hard to convince people about ecology in 'Me and the Ecology Bit'?", "People readily preach saving the environment but hesitate to give up conveniences like driving cars or burning leaves.", topic = "Prose", year = "2025", model2027 = true),
        pq2(SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_2M, "Convert into Passive: (a) They play cricket. (b) Open the door.", "(a) Cricket is played by them. (b) Let the door be opened.", topic = "Grammar", year = "2024", model2027 = true),
        pq2(SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_2M, "How did the blind wise woman win respect in 'Once Upon a Time'?", "With quiet wisdom she turned a mocking riddle into a lesson about responsibility for language.", topic = "Prose", year = "2023"),
        pq2(SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_5M, "Write a paragraph on 'Discipline in Student Life'.", "Discipline is the bridge between goals and achievement. A disciplined student wakes up on time, studies regularly, respects teachers, and builds strong character for board exams and future life.", topic = "Paragraph", year = "2026", model2027 = true),
        pq2(SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_5M, "Write an application to your Principal requesting 3 days' sick leave.", "To, The Principal. Subject: Application for three days' sick leave. Respected Sir/Madam, I am suffering from fever and cannot attend school from 12 to 14 Jan 2027. Kindly grant me leave. Yours obediently.", topic = "Application", year = "2025", model2027 = true),
        pq2(SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_5M, "Describe the character of a happy man from 'Ode on Solitude'.", "A happy man lives contentedly on his own small ancestral land, enjoys simple food, sound sleep, good health, and quiet study free from fame and anxiety.", topic = "Poetry", year = "2024")
    )
}
