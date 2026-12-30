package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val SAT_2015_PASSAGE_1_SUMMARY =
    "Passage I Study Summary (Global English):\n" +
        "• Paragraph 1: Global spread of English across the world resulted historically from British adventurism, expansionism, the slave trade, Christian evangelism, and British colonialism, establishing it as an international medium.\n" +
        "• Paragraph 2: As British imperial influence shrinks ('recedes'), former colonies govern their own English usage. Historically, Indian Head Masters spent their ('their' = Indian Head Masters) lives teaching students that mastering the 'Queen's English' was the supreme educational goal. Today, English is becoming more unified/single-standard ('monolithic') internationally to maintain mutual intelligibility among Afro-Asian varieties."

private const val SAT_2015_PASSAGE_2_SUMMARY =
    "Passage II Contextual Cloze Summary:\n" +
        "Word Bank: [anonymous, exposes, homogenous, cosmopolitan, specialization]\n" +
        "Text Excerpt Structure:\n" +
        "• (1): Small colleges offer fewer courses and limited (1.___) opportunities, providing closer student-faculty attention.\n" +
        "• (2)-(3): Because of a large, diverse (2.___) student body exceeding 20,000, a large university (3.___) students to varied cultural and social activities.\n" +
        "• (4)-(5): By contrast, the uniform/close-knit (4.___) student body of a small college encourages direct participation, whereas a big university mirrors the real world's impersonal and sometimes (5.___) existence."

/**
 * ESSLCE Hamlie 2015 E.C. (July 2023) — Scholastic Aptitude Test (SAT) Part 1 (Verbal Q1 – Q35)
 * Subject Code: 03 | Booklet Code: 432
 */
fun createEntrance2015NatSatPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_nat_sat_q01",
        prompt = "1. Antonym — Choose the word nearly opposite in meaning to: Pessimism",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Sorrow", "Optimism", "Arrogance", "Despair"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = "ESSLCE Hamlie 2015 (July 2023) — SAT | Subject Code: 03 | Booklet Code: 432\nSection One: Verbal Reasoning",
        topicTag = "Verbal — Antonyms",
        explanation = "Pessimism (expecting the worst) is the direct antonym of optimism (hopefulness and confidence about future outcomes).",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q02",
        prompt = "2. Antonym — Choose the word nearly opposite in meaning to: Polygamy",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Monogamy", "Interference", "Recovery", "Detour"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Verbal — Antonyms",
        explanation = "Polygamy (marriage to multiple spouses simultaneously) is opposite to monogamy (marriage to one spouse at a time).",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q03",
        prompt = "3. Antonym — Choose the word nearly opposite in meaning to: Prospect",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Retrospect", "Traditional", "Ideal", "Modernist"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Verbal — Antonyms",
        explanation = "Prospect looks ahead toward future possibilities, whereas retrospect looks backward upon past events.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q04",
        prompt = "4. Synonym — The diffusion of the virus had reached an epidemic proportion.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("dissemination", "spread", "diagnosis", "vulnerability"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Verbal — Synonyms",
        explanation = "In epidemiological context, 'diffusion' of a virus directly means its 'spread' across a population.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q05",
        prompt = "5. Synonym — The electric poles were impregnated with chemical solutions for durability.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("saturated", "varnished", "erected", "washed"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Verbal — Synonyms",
        explanation = "Impregnated with preservatives means thoroughly soaked or saturated throughout the material.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q06",
        prompt = "6. Synonym — The sense of animosity between the rival groups was resolved peacefully.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("grievance", "hatred", "exposure", "revenge"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Verbal — Synonyms",
        explanation = "Animosity denotes strong hostility, ill will, or deep-seated hatred.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q07",
        prompt = "7. Synonym — The practice of tax evasion is harmful to the development of a nation.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("avoidance", "endorsement", "conviction", "resilience"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Verbal — Synonyms",
        explanation = "Evasion means escaping or avoiding an obligation (here, escaping tax payment).",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q08",
        prompt = "8. Analogy — GUNPOWDER : EXPLOSION :: Volcano : _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Landslide", "Concentration", "Eruption", "Pasteurization"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Verbal — Analogies",
        explanation = "Gunpowder produces a sudden explosion; analogously, a volcano produces an eruption.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q09",
        prompt = "9. Analogy — CARAVAN : DESERT :: Perch : _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Aquatic", "Terrestrial", "Aerial", "Tropical"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Verbal — Analogies",
        explanation = "A caravan is characteristic of a desert environment, whereas a perch (a freshwater fish) is aquatic.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q10",
        prompt = "10. Analogy — HISTORY : CHRONOLOGICAL :: Topography : _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Temperature", "Spatial", "Climate", "Travel"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Verbal — Analogies",
        explanation = "History examines events in chronological (time) dimension, whereas topography describes features in spatial dimension.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q11",
        prompt = "11. Analogy — DREAM : SHATTERED :: Promises : _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Broken", "Denied", "Cancelled", "Fulfilled"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Verbal — Analogies",
        explanation = "A dream that fails is idiomatically 'shattered'; similarly, unkept promises are 'broken'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q12",
        prompt = "12. Analogy — BROADCAST : VERBAL :: Paralanguage : _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Audio-visual", "Imagery", "Body", "Multimodal"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Verbal — Analogies",
        explanation = "Broadcast relies on verbal language mode, whereas paralanguage operates across multimodal non-lexical communication cues (tone, pitch, tempo, and accompanying expression).",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q13",
        prompt = "13. Based on Reading Passage I, the spread of English across the globe is attributed to _______________.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("WWII", "British colonialism", "the Will of Queen Elizabeth", "WWI"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = SAT_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension",
        explanation = "Paragraph 1 explicitly attributes global expansion of English to British expansionism and colonialism.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q14",
        prompt = "14. Based on Reading Passage I, what was the misconception of Indian Head Masters about the end goal of education?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Linguistic hybridity",
            "Mastering the 'Queen's English'",
            "Reading Shakespeare",
            "A preference for the American English",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = SAT_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension",
        explanation = "Paragraph 2 states generations of Head Masters instilled the notion that speaking the 'Queen's English' was the ultimate educational attainment.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q15",
        prompt = "15. In Reading Passage I, the word 'their' in paragraph 2 refers to _______________.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "native speakers",
            "Indian head Masters",
            "English speakers worldwide",
            "colonial masters",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = SAT_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reference Words",
        explanation = "In 'Several generations of Head Masters have spent their lives...', the possessive pronoun 'their' refers back to the Indian Head Masters.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q16",
        prompt = "16. The word 'recedes' in paragraph 2 of Reading Passage I could interchangeably be used with _______________.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("outshines", "shrinks", "predominates", "outnumbers"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = SAT_2015_PASSAGE_1_SUMMARY,
        topicTag = "Vocabulary in Context",
        explanation = "To recede means to pull back, diminish, or shrink.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q17",
        prompt = "17. The word 'monolithic' in paragraph 2 of Reading Passage I is synonymous with _______________.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("hybrid", "multilingual", "unitary", "pure"),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = SAT_2015_PASSAGE_1_SUMMARY,
        topicTag = "Vocabulary in Context",
        explanation = "In describing a unified international standard common factor, 'monolithic' means unitary or single and uniform.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q18",
        prompt = "18. Reading Passage II (Cloze): The first blank space (1.___) could be completed with which of the following words?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("homogenous", "exposes", "specialization", "cosmopolitan"),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = SAT_2015_PASSAGE_2_SUMMARY,
        topicTag = "Contextual Vocabulary Cloze",
        explanation = "Unlike large universities with numerous departments, a small college offers fewer courses and limited 'specialization' opportunities.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q19",
        prompt = "19. Reading Passage II (Cloze): Which word is more appropriate to complete the second blank space (2.___)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("anonymous", "cosmopolitan", "homogenous", "specialization"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = SAT_2015_PASSAGE_2_SUMMARY,
        topicTag = "Contextual Vocabulary Cloze",
        explanation = "A large university (>20,000 students from diverse backgrounds) has a broad, diverse 'cosmopolitan' student body.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q20",
        prompt = "20. Reading Passage II (Cloze): Which word could be used in the third blank space (3.___)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("homogenous", "exposes", "cosmopolitan", "specialization"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = SAT_2015_PASSAGE_2_SUMMARY,
        topicTag = "Contextual Vocabulary Cloze",
        explanation = "Grammatically a singular transitive verb is required: 'the university exposes its students to various cultural, social, and extracurricular activities.'",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q21",
        prompt = "21. Reading Passage II (Cloze): Which word is more appropriate for completing the fourth blank space (4.___)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("exposes", "homogenous", "cosmopolitan", "anonymous"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = SAT_2015_PASSAGE_2_SUMMARY,
        topicTag = "Contextual Vocabulary Cloze",
        explanation = "Contrasting with the huge cosmopolitan university, the smaller, more uniform 'homogenous' student body of a small college encourages direct involvement.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q22",
        prompt = "22. Reading Passage II (Cloze): Which word could be used in the fifth blank space (5.___)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("specialization", "anonymous", "exposes", "homogenous"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = SAT_2015_PASSAGE_2_SUMMARY,
        topicTag = "Contextual Vocabulary Cloze",
        explanation = "Paired with 'impersonal', an 'anonymous' existence captures the faceless feel of a massive campus.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q23",
        prompt = "23. Statement: The vacancy announcement stipulates that all applicants are required to produce a medical certificate.\nConclusions:\nI. Any candidate who tests positive will be rejected.\nII. Medical certificate is not mandatory for application or employment.\nIII. A candidate who produces a forged medical certificate would be entertained.\nWhich conclusion could be reasonably drawn from the premise?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Only conclusion II",
            "Only conclusion I",
            "Both conclusion I and II",
            "Both conclusion II and III",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Analytical & Logical Reasoning",
        explanation = "Conclusions II and III directly contradict mandatory genuine medical screening; therefore, only Conclusion I reflects the purpose of requiring medical certification.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q24",
        prompt = "24. Statement: In many undemocratic countries, minority groups were marginalized for one reason or another.\nConclusions:\nI. In such countries, individual rights were more important than group rights.\nII. In such countries, group rights were more important than individual rights.\nIII. In such countries, citizens could be marginalized on racial and religious grounds.\nIV. Collective identity was more significant than individual identity.\nWhich one of the conclusions is more logical?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Conclusion I",
            "Conclusion II",
            "Conclusions II and III",
            "Conclusion II, III and IV",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Analytical & Logical Reasoning",
        explanation = "Marginalizing minority groups 'for one reason or another' aligns with prioritizing dominant group status over individual equality (II) and includes possible racial or religious marginalization (III).",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q25",
        prompt = "25. Statement: Many investment projects contribute to environmental pollution unless they are closely monitored by regulatory agencies.\nConclusions:\nI. The development policies of certain countries are exemplary.\nII. Environmental impact should not be undermined in the implementation of projects.\nIII. Regulatory agencies are responsible for monitoring the implementation of modalities.\nWhich one of the conclusions is implied by the head sentence?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Conclusion I",
            "Conclusion II",
            "Conclusions II and III",
            "Conclusion I and II",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Analytical & Logical Reasoning",
        explanation = "The statement implies environmental impacts require attention (II) and regulatory agencies bear responsibility for monitoring projects (III), while making no claim about exemplary national policies (I).",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q26",
        prompt = "26. The migration of birds from one part of the world to another is attributed to impulses of weather. They flock from Polar Regions to the tropical zone or vice-versa following seasonal changes. The choice of their destination depends on whether or not these migratory birds are cold-blooded.\nThe assumption of the above argument revolves around _______________.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the seasonal readjustment of cold-blooded birds",
            "the bipolar migration of all birds",
            "the survival of birds under the strains of climate",
            "the difference between polar and tropical birds",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Logical Assumptions",
        explanation = "Linking bird destination choices between polar and tropical zones to seasonal weather changes and thermoregulation assumes migration serves survival under climatic stress.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q27",
        prompt = "27. The traditional view about the predestination of poverty has been challenged on scientific grounds. With the advent of science and technology, the stratification of the human society into the poor and the rich is based on man-made problems rather than Divine intervention. In order to ensure equality and equitability of natural resources, modern governments should adopt and enforce the pillars of good governance.\nThis writer proposes that",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the fate of the poor is irreversible.",
            "the fortune and the misfortune of humanity is predestined.",
            "poverty is man-made and can be resolved by humans themselves.",
            "the traditional view of pessimism is still persistent.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Argument Analysis",
        explanation = "The passage explicitly states inequality stems from man-made problems rather than divine fate and advocates good governance to resolve it.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q28",
        prompt = "28. Statement: All public and private schools were closed down during the outburst of the Covid-19 pandemic, which also led to socio-economic crisis.\nConclusions:\nI. The spread of Covid-19 was caused by the closure of schools.\nII. The spread of Covid-19 had forced the closure of schools apart from impacting the socio-economic sector.\nIII. The outbreak of this virus had nothing to do with the social service sector.\nThe writer seems to underline the consequences of Covid-19 as stated in",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("conclusion I.", "conclusion II.", "conclusion III.", "Not given"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Deductive Reasoning",
        explanation = "The pandemic caused both nationwide school closures and a broader socio-economic crisis (Conclusion II).",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q29",
        prompt = "29. The Ministry of Inland Revenue and Customs praised the loyal tax payers for discharging their duty.\nWhat can we deduce from this premise?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Tax avoidance has completely been put under control.",
            "Income generation and business are not interrelated.",
            "There are duty-bound tax payers who support the development endeavours.",
            "Deduction of value added taxes on the price of goods is fashionable.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Deductive Reasoning",
        explanation = "Praising loyal taxpayers for discharging their duty directly implies there exist conscientious, duty-bound taxpayers contributing revenues.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q30",
        prompt = "30. Statement: The outbreak of malaria in the tropical zones has posed a threat to public health and the GDP of malarial countries.\nConclusions:\nI. Tropical countries should prioritize the eradication of malaria for humanitarian and economic reasons.\nII. The death of people from malaria does not affect the GDP of a country.\nIII. Malaria should not be the focal point of research.\nWhich one of the above conclusions could be drawn from the premise?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Conclusion II", "Conclusion I", "Conclusion III", "Not given"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Analytical & Logical Reasoning",
        explanation = "Since malaria harms both public health (humanitarian) and GDP (economic), prioritizing eradication logically follows (Conclusion I).",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q31",
        prompt = "31. Classification — Choose the word which cannot be categorized under the same group:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Humidity", "Altitude", "Temperature", "Calendar"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Verbal Classification",
        explanation = "Humidity, altitude, and temperature are meteorological/climatic factors, whereas a calendar organizes time into days, months, and years.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q32",
        prompt = "32. Classification — Choose the word which cannot be categorized under the same group:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Regicide", "Genocide", "Suicide", "Patricide"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Verbal Classification",
        explanation = "Regicide, genocide, and patricide involve killing other individuals or groups, whereas suicide is the act of ending one's own life.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q33",
        prompt = "33. Classification — Choose the word which cannot be categorized under the same group:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Referendum", "Consensus", "Photosynthesis", "Universal suffrage"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Verbal Classification",
        explanation = "Referendum, consensus, and universal suffrage are civic/democratic governance concepts; photosynthesis is a biological process.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q34",
        prompt = "34. Classification — Choose the word which cannot be categorized under the same group:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Sword", "Bracelet", "Machine gun", "Rifle"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Verbal Classification",
        explanation = "Sword, machine gun, and rifle are weapons, whereas a bracelet is an article of jewelry.",
    ),
    ExamQuestion(
        id = "ee2015_nat_sat_q35",
        prompt = "35. Classification — Choose the word which cannot be categorized under the same group:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Chronicle", "Biography", "Diary", "Civil code"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Verbal Classification",
        explanation = "Chronicles, biographies, and diaries record life events and historical accounts; a civil code is a statutory body of private law.",
    ),
)
