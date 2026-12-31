package com.example.data.seed

import com.example.data.local.QuestionEntity
import com.example.data.model.DiagramType
import com.example.data.model.QuestionCategory
import com.example.data.model.SubjectId

object SeedSubjectsPart2 {
    val science: List<QuestionEntity> = listOf(
        q(
            SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M,
            "What is the pH value of pure neutral water at 25°C?",
            "7 (neither acidic nor basic)",
            listOf("0", "5", "7", "14"), 2,
            topic = "Chemistry pH", year = "2026", dailyFive = true, model2027 = true,
            diagram = DiagramType.PH_SCALE_LAB.name
        ),
        q(
            SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M,
            "Which mirror is used as a rear-view mirror in vehicles?",
            "Convex mirror (gives erect, wider field of view)",
            listOf("Concave", "Convex", "Plane", "Parabolic"), 1,
            topic = "Physics Light", year = "2025", model2027 = true,
            diagram = DiagramType.LIGHT_PRISM.name
        ),
        q(
            SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M,
            "The SI unit of electric resistance is:",
            "Ohm (Ω)",
            listOf("Volt (V)", "Ampere (A)", "Ohm (Ω)", "Watt (W)"), 2,
            topic = "Electricity", year = "2024", diagram = DiagramType.OHM_CIRCUIT.name
        ),
        q(
            SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M,
            "Which organelle is called the 'Powerhouse of the Cell'?",
            "Mitochondria (produces ATP)",
            listOf("Ribosome", "Nucleus", "Mitochondria", "Lysosome"), 2,
            topic = "Biology", year = "2023"
        ),
        q(
            SubjectId.SCIENCE, QuestionCategory.OBJECTIVE_1M,
            "The chemical formula of Baking Soda is:",
            "NaHCO₃ (Sodium Hydrogen Carbonate)",
            listOf("Na₂CO₃", "NaHCO₃", "CaOCl₂", "CaSO₄·½H₂O"), 1,
            topic = "Salts", year = "2022"
        ),
        q(
            SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_2M,
            "State Ohm's Law and write its mathematical formula.",
            "At constant temperature, the electric current (I) flowing through a metallic conductor is directly proportional to the potential difference (V) across its ends. Formula: V = I × R, where R is resistance (Ohm).",
            topic = "Physics Electricity", year = "2025", diagram = DiagramType.OHM_CIRCUIT.name
        ),
        q(
            SubjectId.SCIENCE, QuestionCategory.SUBJECTIVE_5M,
            "Explain the dispersion of white light through a glass prism.",
            "When white sunlight passes through a triangular glass prism, it splits into seven constituent colors (VIBGYOR) because different wavelengths refract at different angles. Violet bends the most (shortest wavelength) while red bends the least (longest wavelength).",
            topic = "Physics Optics", year = "2026", model2027 = true, diagram = DiagramType.LIGHT_PRISM.name
        ),
        q(
            SubjectId.SCIENCE, QuestionCategory.LONG_10M,
            "Describe the structure and double circulation of the Human Heart with labeled steps.",
            "1) Four Chambers: Right Atrium (RA), Right Ventricle (RV), Left Atrium (LA), Left Ventricle (LV).\n2) Deoxygenated blood enters RA via Vena Cava → flows to RV → pumped to lungs via Pulmonary Artery.\n3) Oxygenated blood returns from lungs via Pulmonary Vein to LA → enters LV.\n4) Thick-walled LV pumps pure blood through Aorta to the entire body.\n5) Valves prevent backflow; double circulation keeps pure & impure blood separate for high energy efficiency.",
            topic = "10M Biology Diagram", year = "2025", model2027 = true, diagram = DiagramType.HUMAN_HEART_CIRCUIT.name
        ),
        q(
            SubjectId.SCIENCE, QuestionCategory.GRAMMAR_SUTR,
            "Physics & Chemistry Master Formula Sheet",
            "• Ohm's Law: V = IR  |  Power: P = VI = I²R\n• Series: R = R₁ + R₂  |  Parallel: 1/R = 1/R₁ + 1/R₂\n• Mirror Formula: 1/f = 1/v + 1/u\n• Lens Formula: 1/f = 1/v - 1/u  |  P = 1/f(m)\n• POP: CaSO₄·½H₂O  |  Bleaching Powder: CaOCl₂\n• Washing Soda: Na₂CO₃·10H₂O",
            topic = "Science Formulas", diagram = DiagramType.OHM_CIRCUIT.name
        ),
        q(
            SubjectId.SCIENCE, QuestionCategory.FORMAT_LEKH,
            "Science Lab Experiment Report Box Format",
            "AIM: State law/reaction tested.\nAPPARATUS: List beaker/prism/voltmeter.\nFORMULA / EQUATION: Write balanced equation.\nOBSERVATION TABLE: Record readings.\nPRECAUTIONS: 2 crisp safety points.\nRESULT: State verified conclusion.",
            topic = "Lab Box Format"
        ),
        q(
            SubjectId.SCIENCE, QuestionCategory.FORMAT_LEKH,
            "5-Type Science Essay Topics",
            "1) Importance of pH in Everyday Life (Tooth Decay & Soil)\n2) Renewable Solar Energy for Bihar\n3) Human Eye Defects (Myopia & Hypermetropia)\n4) Ozone Layer Depletion & Green Chemistry\n5) Control & Coordination in the Human Brain",
            topic = "5-Type Science Topics"
        )
    )

    val socialScience: List<QuestionEntity> = listOf(
        q(
            SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M,
            "In which year did the Champaran Satyagraha take place in Bihar?",
            "1917 (led by Mahatma Gandhi against indigo farmers' exploitation)",
            listOf("1915", "1917", "1919", "1922"), 1,
            topic = "History Bihar", year = "2026", dailyFive = true, model2027 = true,
            diagram = DiagramType.INDIA_TIMELINE.name
        ),
        q(
            SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M,
            "Who is called the 'Architect of Italian Unification'?",
            "Count Camillo di Cavour (with Mazzini & Garibaldi)",
            listOf("Bismarck", "Count Cavour", "Napoleon", "Lenin"), 1,
            topic = "Europe Nationalism", year = "2025", model2027 = true
        ),
        q(
            SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M,
            "Which river is known as the 'Sorrow of Bihar'?",
            "Kosi River (due to frequent course changes & floods)",
            listOf("Ganga", "Son", "Kosi", "Gandak"), 2,
            topic = "Geography Bihar", year = "2024"
        ),
        q(
            SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M,
            "When was the Right to Information (RTI) Act implemented in India?",
            "2005 (empowering citizen transparency)",
            listOf("2000", "2005", "2008", "2014"), 1,
            topic = "Civics", year = "2023"
        ),
        q(
            SubjectId.SOCIAL_SCIENCE, QuestionCategory.OBJECTIVE_1M,
            "Which bank is known as the Central Bank of India's monetary system?",
            "Reserve Bank of India (RBI), established in 1935",
            listOf("SBI", "RBI", "PNB", "NABARD"), 1,
            topic = "Economics", year = "2022"
        ),
        q(
            SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_2M,
            "What is meant by Globalisation (वैश्वीकरण)?",
            "Globalisation is the process of integrating a country's economy with the world economy through free flow of trade, capital, technology, and human resources.",
            topic = "Economics", year = "2025"
        ),
        q(
            SubjectId.SOCIAL_SCIENCE, QuestionCategory.SUBJECTIVE_5M,
            "Explain the significance of the Non-Cooperation Movement (1920–1922).",
            "Launched by Mahatma Gandhi after the Jallianwala Bagh tragedy and Khilafat issue, it united Indians across regions. People boycotted foreign cloth, schools, and courts while embracing Swadeshi and Khadi. It transformed the freedom struggle into a massive nationwide movement.",
            topic = "Indian Nationalism", year = "2026", model2027 = true, diagram = DiagramType.INDIA_TIMELINE.name
        ),
        q(
            SubjectId.SOCIAL_SCIENCE, QuestionCategory.LONG_10M,
            "Analyze the causes, major events, and impact of the Champaran Satyagraha and Quit India Movement in Bihar.",
            "1) Champaran (1917): Against the oppressive 'Tinkathia' indigo system. First successful Satyagraha in India led by Gandhi at the invitation of Rajkumar Shukla.\n2) Quit India (1942): 'Do or Die' call sparked mass protests in Patna Secretariat, Muzaffarpur, and Saran.\n3) Impact: Established Bihar as a pillar of India's democratic awakening and peasant rights.",
            topic = "10M History Long Answer", year = "2024", model2027 = true, diagram = DiagramType.INDIA_TIMELINE.name
        ),
        q(
            SubjectId.SOCIAL_SCIENCE, QuestionCategory.GRAMMAR_SUTR,
            "Must-Remember History Dates Timeline",
            "• 1789 – French Revolution\n• 1871 – Unification of Germany\n• 1905 – Partition of Bengal\n• 1917 – Russian Revolution & Champaran Satyagraha\n• 1919 – Jallianwala Bagh Massacre\n• 1930 – Dandi March (Salt Satyagraha)\n• 1942 – Quit India Movement\n• 1950 – Constitution of India Enacted",
            topic = "History Dates", diagram = DiagramType.INDIA_TIMELINE.name
        ),
        q(
            SubjectId.SOCIAL_SCIENCE, QuestionCategory.FORMAT_LEKH,
            "Social Science Map & Timeline Box Format",
            "YEAR → EVENT → LEADER → IMPACT\nWrite dates in bold bullets and underline place names (Patna, Champaran, Dandi, Amritsar, Sabarmati) for maximum readability.",
            topic = "Timeline Format"
        ),
        q(
            SubjectId.SOCIAL_SCIENCE, QuestionCategory.FORMAT_LEKH,
            "5-Type Social Science Essay Topics",
            "1) Panchayati Raj System & Grassroots Democracy\n2) Flood Management in North Bihar\n3) Role of Self-Help Groups (SHGs) in Rural Economy\n4) Consumer Rights & Jago Grahak Jago\n5) Contribution of Bihar to India's Freedom Struggle",
            topic = "5-Type SST Topics"
        )
    )

    val english: List<QuestionEntity> = listOf(
        q(
            SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M,
            "Who wrote the essay 'The Pace for Living'?",
            "R.C. Hutchinson",
            listOf("R.C. Hutchinson", "Mahadevi Verma", "Satyajit Ray", "Toni Morrison"), 0,
            topic = "Panorama II Ch-1", year = "2026", dailyFive = true, model2027 = true
        ),
        q(
            SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M,
            "In Mahadevi Verma's story 'Gillu', Gillu was a little:",
            "Squirrel",
            listOf("Sparrow", "Squirrel", "Kitten", "Parrot"), 1,
            topic = "Panorama II", year = "2025", model2027 = true
        ),
        q(
            SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M,
            "Choose the correct passive voice: 'She writes a letter.'",
            "A letter is written by her.",
            listOf(
                "A letter was written by her.",
                "A letter is written by her.",
                "A letter wrote by her.",
                "A letter has written by her."
            ), 1,
            topic = "Active-Passive", year = "2024"
        ),
        q(
            SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M,
            "Fill in the blank: 'He has been living in Patna ____ 2018.'",
            "since (used for exact point of time)",
            listOf("for", "since", "from", "by"), 1,
            topic = "Prepositions", year = "2023"
        ),
        q(
            SubjectId.ENGLISH, QuestionCategory.OBJECTIVE_1M,
            "What is the synonym of 'Courageous'?",
            "Brave",
            listOf("Timid", "Brave", "Weak", "Lazy"), 1,
            topic = "Vocabulary", year = "2022"
        ),
        q(
            SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_2M,
            "How does the author describe the 'fast thinker' vs 'slow thinker' in 'The Pace for Living'?",
            "The author admits he is a slow thinker who feels handicapped in a world obsessed with speed. While fast thinkers respond quickly to immediate challenges, slow thinkers reflect deeply and often miss sharp comebacks.",
            topic = "Prose", year = "2025", diagram = DiagramType.ESSAY_STRUCTURE_3D.name
        ),
        q(
            SubjectId.ENGLISH, QuestionCategory.SUBJECTIVE_5M,
            "Summarize Mahadevi Verma's affection for 'Gillu'.",
            "Mahadevi Verma rescued an injured baby squirrel from crows and tenderly nursed him back to health. Gillu became deeply attached to her, perched on her shoulder while she wrote, and waited near the window during her illness. The story celebrates compassion toward all living beings.",
            topic = "Gillu", year = "2026", model2027 = true
        ),
        q(
            SubjectId.ENGLISH, QuestionCategory.LONG_10M,
            "Write a critical appreciation of 'What is Wrong with Indian Films' by Satyajit Ray.",
            "1) Introduction: Satyajit Ray evaluates Indian cinema objectively as a global art form.\n2) Core Critique: He criticizes blind imitation of Hollywood gloss, forced song-dance formulas, and neglect of simple Indian realism.\n3) Ray's Vision: True cinema needs visual poetry, authentic characters, and disciplined storytelling rather than lavish budgets.\n4) Conclusion: His timeless lessons continue to inspire modern Indian filmmakers.",
            topic = "10M Critical Essay", year = "2025", model2027 = true, diagram = DiagramType.ESSAY_STRUCTURE_3D.name
        ),
        q(
            SubjectId.ENGLISH, QuestionCategory.GRAMMAR_SUTR,
            "Golden Tense & Voice Rules Chart",
            "• Present Simple: S + V1(s/es) → Passive: is/am/are + V3\n• Past Simple: S + V2 → Passive: was/were + V3\n• Present Perfect: has/have + V3 → has/have been + V3\n• 'Since' = point of time (2018, Monday) | 'For' = duration (5 years)\n• Direct → Indirect: 'said to' becomes 'told'; tense shifts one step back.",
            topic = "English Grammar"
        ),
        q(
            SubjectId.ENGLISH, QuestionCategory.FORMAT_LEKH,
            "Formal Application & Letter Box Format",
            "To,\nThe Principal,\n[High School Name, Bihar]\n\nDate: 15th January 2027\n\nSubject: Request for Character Certificate\n\nRespected Sir/Madam,\nWith due respect, I beg to state that I passed Class 10th from your school with first division. I need my character certificate for higher admission.\n\nYours obediently,\nName: ________  Roll No: ______",
            topic = "Application Format"
        ),
        q(
            SubjectId.ENGLISH, QuestionCategory.FORMAT_LEKH,
            "5-Type English Essay Topics (2027)",
            "1) Discipline in Student Life\n2) Pollution: Causes and Remedies\n3) Advantages & Disadvantages of Mobile Phones\n4) My Aim in Life\n5) Importance of Trees & Green Bihar\n\nStructure: Hook Intro → 3 Clear Paragraphs → Memorable Conclusion",
            topic = "5-Type Essays"
        )
    )
}
