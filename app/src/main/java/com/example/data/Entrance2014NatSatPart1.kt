package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val SAT_2014_PASSAGE_1 =
    "Reading Passage I (Questions 23–27):\n" +
        "If a person suddenly encounters any terrible danger, the change of nature one undergoes is equally great. Sometimes fear numbs our senses. Like animals, one stands still, powerless to move a step in fright or to lift a hand in defense of our lives, and sometimes one is seized with panic, and again, act more like the inferior animals than rational beings. On the other hand, frequently in cases of sudden extreme peril, which cannot be escaped by flight, and must be instantly faced, even the most timid men at once as if by miracle, become possessed of the necessary courage, sharp quick apprehension, and swift decision. This is a miracle very common in nature. Man and the inferior animals alike, when confronted with almost certain death 'gather resolution from despair' but there can really be no trace of so debilitating a feeling in the person fighting, or prepared to fight for dear life. At such times the mind is clearer than it has ever been; the nerves are steel, there is nothing felt but a wonderful strength and daring. Looking back at certain perilous moments in my own life, I remember them with a kind of joy, not that there was any joyful excitement then, but because they broadened my horizon, lifted me for a time above myself."

private const val SAT_2014_PASSAGE_2 =
    "Reading Passage II (Questions 31–35):\n" +
        "Daylilies are beautiful perennial flowers that can brighten up any yard or landscape. They are tolerant of drought and flooding, immune to heat stress, and grow well in full sun or light shade. They are the perfect choice for just about any soil or climate condition.\n" +
        "Different varieties of daylilies can be in bloom from late spring until autumn. Individual flowers last only one day, but each plant produces many buds, and many varieties have more than one flowering period.\n" +
        "Daylilies grow best in soil that is slightly acidic, and they prefer either direct sunshine or light shade. The best time to plant them is in the early fall or early spring, but they are hardy enough to endure planting or transplanting at almost any time of year. They should be planted 18 to 24 inches apart, and the bulb should be no deeper than one inch below the soil's surface."

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Scholastic Aptitude Test (Natural Science)
 * Subject Code: 03 | Booklet Code: 074 | Section One: Verbal Reasoning (Questions 1 – 35)
 */
fun createEntrance2014NatSatPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_sat_q01",
        prompt = "1. Tamrat's train never bothered him because there were always seats available on it, and he was able to spend his time on the train comfortably reading the newspaper or playing games on his mobile phone. Ever since the train schedule changed, the train has been extremely crowded, and by the time the doors open at his station, there isn't a seat to be found.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Tamrat's train is less comfortable since the train schedule changed.",
            "Tamrat would be better off taking the bus to work instead of the train.",
            "Tamrat will likely look for a new job closer to home.",
            "Any traveller who uses the train will complain about the new schedule.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Logical Reasoning",
        explanation = "Previously Tamrat rode comfortably with seats available; after the schedule change, it is crowded with no seats left, directly supporting that the train is less comfortable now.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q02",
        prompt = "2. It is called Restitution when you compensate someone for damaging his or her property in some way. Which of the following situations is the best example of Restitution?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Tom borrows his friend's camera. Tom fails to zipper the case, and the camera falls on the ground, and the lens shatters. When Tom returns the camera, he tells his friend that he will pay for the damage.",
            "Tom borrows his friend's car and returns the car with an empty petrol tank. He apologizes and tells his friend that he will fill the tank tomorrow.",
            "A pothole in the parking of Peter's company caused his flat tyre. He informs his boss and expects that the company should pay for the repair.",
            "Peter asks Tom to stay in his apartment when he is out of town. One day Tom arrives to stay and finds that pipe has burst and the apartment is filled with water. He calls the plumber to repair the pipe and pays for the repair.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Analytical Reasoning",
        explanation = "Restitution requires compensating someone for property damage that you caused. In A, Tom accidentally breaks his friend's camera lens and agrees to pay for repairing the damage.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q03",
        prompt = "3. A four-person crew is painting Mr. Omod's house. Michael is painting the front of the house. Roza is in the alley behind the house painting the back. Jemal is painting the window frames on the north side, Shawul is on the south. If Michael switches places with Jemal, and Jemal then switches places with Shawul, where is Shawul?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "on the north side of the house",
            "in the alley behind the house",
            "on the south side of the house",
            "in front of the house",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Analytical Reasoning",
        explanation = "Start: Michael=Front, Jemal=North, Shawul=South. After Michael↔Jemal: Michael=North, Jemal=Front. After Jemal↔Shawul: Jemal=South, Shawul=Front.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q04",
        prompt = "4. Four friends in the sixth grade were sharing a pizza. They decided that the oldest friend would get the extra piece. Hawi is two months older than Geremew, who is three months younger than Nardos. Kemal is one month older than Geremew. Who should get the extra piece of pizza?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Nardos", "Hawi", "Kemal", "Geremew"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Analytical Ordering",
        explanation = "Relative to Geremew: Kemal is +1 month, Hawi is +2 months, and Nardos is +3 months. Therefore Nardos is the oldest.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q05",
        prompt = "5. If you are a fitness walker, you don't need to go to a health gym. You also don't need any fitness equipment for workouts. All you need is a pair of comfortable athletic shoes. Which of the following statements does this paragraph support?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Walking outdoors provides more health benefits than walking indoor",
            "Fitness walking is better than weight lifting",
            "Poorly designed shoes can cause foot injuries",
            "Fitness walking is an effective and convenient form of exercise",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Logical Inference",
        explanation = "Requiring neither a gym nor special equipment—only comfortable shoes—directly supports the convenience of fitness walking.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q06",
        prompt = "6. Sara lives in Adama. Her younger cousin Martha lives in a small town in the eastern part of Ethiopia. Martha has visited Sara several times during the past five years. In the same period of time, Sara has visited Martha only once.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Sara thinks small towns are boring.",
            "Martha likes Sara better than Sara likes Martha.",
            "Martha wants to move to another town.",
            "Sara is older than Martha.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Logical Deduction",
        explanation = "The passage explicitly refers to Martha as Sara's 'younger cousin,' which logically guarantees that Sara is older than Martha.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q07",
        prompt = "7. Solomon introduced Sara as the mother of his sister's brother. How is Sara related to Solomon?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Niece", "Aunt", "Sister", "Mother"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Blood Relations",
        explanation = "Solomon's sister's brother is Solomon (or his brother), so the mother of his sister's brother is Solomon's mother.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q08",
        prompt = "8. Mrs. Genet hires a plumber, a carpenter, a painter, an electrician, and an interior decorator from Monday to Friday (one worker per day). The painter can work only after the plumber and carpenter finish. The interior decorator must finish before the electrician. The carpenter cannot work on Monday or Tuesday. If the painter works on Thursday, which among the following is possible?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The electrician works on Tuesday.",
            "The electrician works on Friday.",
            "The interior decorator does his work after the painter.",
            "The plumber and the painter work on consecutive days.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Scheduling Logic",
        explanation = "With Painter on Thursday, Plumber and Carpenter must take two days among Mon–Wed. Since Carpenter cannot work Mon or Tue, Carpenter = Wed and Plumber = Mon or Tue. The remaining two slots for Interior Decorator and Electrician are Friday and the unused Mon/Tue slot. Because Interior Decorator precedes Electrician, Electrician must work on Friday.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q09",
        prompt = "9. EXERCISE is to GYM as EATING is to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Dieting", "Food", "Restaurant", "Drink"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Verbal Analogy",
        explanation = "Activity to characteristic venue: you exercise at a gym, and you eat at a restaurant.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q10",
        prompt = "10. The EVENING is to MORNING as DINNER is to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Breakfast", "Supper", "Brunch", "Lunch"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Verbal Analogy",
        explanation = "Evening corresponds to the end-of-day meal (dinner) just as morning corresponds to the first meal of the day (breakfast).",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q11",
        prompt = "11. GUN is to BULLET as a BOW is to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Wood", "Arrow", "Sky", "Fly"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Verbal Analogy",
        explanation = "Weapon to projectile: a gun shoots a bullet, and a bow shoots an arrow.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q12",
        prompt = "12. PEN is to POET as NEEDLE is to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Button", "Thread", "Tailor", "Sewing"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Verbal Analogy",
        explanation = "Tool to user: a pen is used by a poet, and a needle is used by a tailor.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q13",
        prompt = "13. PLAY is to ACTOR as CONCERT is to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Musician", "Symphony", "Persuasion", "Piano"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Verbal Analogy",
        explanation = "Event to performer: an actor performs in a play, and a musician performs in a concert.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q14",
        prompt = "14. Classification: Choose the word that does NOT belong to the group:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Elephant", "Lion", "Tiger", "Leopard"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Word Classification",
        explanation = "Lion, Tiger, and Leopard are predatory big cats (Felidae), whereas Elephant is an herbivorous proboscidean.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q15",
        prompt = "15. Classification: Choose the word that does NOT belong to the group:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Pencil", "Book", "Eraser", "Pen"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Word Classification",
        explanation = "Pencil, Eraser, and Pen are stationery tools used for writing and correcting, whereas Book is a bound reading text.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q16",
        prompt = "16. Classification: Choose the word that does NOT belong to the group:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Confusion", "Chaos", "Order", "Legal"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Word Classification",
        explanation = "Confusion, Chaos, and Order are nouns describing states of organization/arrangement, whereas Legal is an adjective relating to law.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q17",
        prompt = "17. Classification: Choose the word that does NOT belong to the group:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Heart", "Eye", "Ear", "Tongue"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Word Classification",
        explanation = "Eye, Ear, and Tongue are external sense organs, whereas the Heart is an internal circulatory organ.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q18",
        prompt = "18. Classification: Choose the word that does NOT belong to the group:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Reader", "Writer", "Reporter", "Publisher"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Word Classification",
        explanation = "Writer, Reporter, and Publisher create and produce written media; a Reader is the audience/consumer.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q19",
        prompt = "19. The special TV report DISRUPTED regular programming due to the day's special events. Choose the synonym for DISRUPTED:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Complemented", "Satisfied", "Continued", "Interrupted"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Synonyms",
        explanation = "To disrupt normal flow means to interrupt or break its continuity.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q20",
        prompt = "20. He DISSIPATED his inheritance in less than six months and he is now back to where he was. Choose the synonym for DISSIPATED:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Accumulated", "Wasted", "Hoarded", "Saved"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Synonyms",
        explanation = "To dissipate money or resources means to squander or waste them foolishly.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q21",
        prompt = "21. If enough members of parliament DISSENT, the new law will not be approved. Choose the synonym for DISSENT:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Support", "Agree", "Disagree", "Question"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Synonyms",
        explanation = "Dissent means to hold or express an opposing opinion—i.e., to disagree.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q22",
        prompt = "22. During the riot, some of the demonstrators LOOTED shops and supermarkets and took the goods to their home. Choose the synonym for LOOTED:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("wasted", "robbed", "shot", "burned"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Synonyms",
        explanation = "To loot during civil unrest means to steal or rob goods by force.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q23",
        prompt = "23. The title that best suits Reading Passage I would be:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Miracle of Confronting Danger",
            "The Will to Fight",
            "The Change of Nature",
            "Courage and Panic",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = SAT_2014_PASSAGE_1,
        topicTag = "Reading Comprehension I",
        explanation = "The passage centers on the remarkable transformation ('miracle very common in nature') that gives even timid people clarity and courage when facing extreme peril.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q24",
        prompt = "24. What is the meaning of the word 'debilitating' in Reading Passage I?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Strengthen", "Fatten", "Enfeeble", "Debase"),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = SAT_2014_PASSAGE_1,
        topicTag = "Vocabulary in Context",
        explanation = "Debilitating means weakening or making feeble ('enfeeble').",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q25",
        prompt = "25. The author feels happy in the recollection of dangers faced and overcome because",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "they lifted him above himself for a time.",
            "they brought him a new experience.",
            "he felt elated as he was alive.",
            "these experiences boosted his confidence.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = SAT_2014_PASSAGE_1,
        topicTag = "Reading Comprehension I",
        explanation = "The final sentence states he remembers perilous moments with joy 'because they broadened my horizon, lifted me for a time above myself.'",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q26",
        prompt = "26. A man may react to sudden danger in some different ways. Some of these are:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "He may be paralysed with fear, flee panic, seized with panic or act like an inferior animal.",
            "He may flee panic, or fight back, stand still or act like an inferior animal.",
            "He may be paralysed with fear, run away, or fight.",
            "He may be paralysed with fear, seized with panic, or act like an inferior animal.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = SAT_2014_PASSAGE_1,
        topicTag = "Reading Comprehension I",
        explanation = "The passage explicitly lists standing still powerless in fright (paralyzed with fear), being seized with panic, and acting like inferior animals.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q27",
        prompt = "27. Explain the phrase 'gather resolution from despair' in Reading Passage I.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Find peace in times of difficulty.",
            "Hopelessness makes one determined to face the difficulty.",
            "Determine to be enthusiastic and brave the odds during difficulty.",
            "To remain calm and not to lose hope when there is a difficulty.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = SAT_2014_PASSAGE_1,
        topicTag = "Reading Comprehension I",
        explanation = "'Gather resolution from despair' means drawing firm determination precisely when facing seemingly hopeless danger.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q28",
        prompt = "28. The officer EXAGGERATED the damage caused by the rowdies and thus made it look more serious. Choose the ANTONYM of EXAGGERATED:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Condemned", "Unreported", "Underestimated", "Ignored"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Antonyms",
        explanation = "To exaggerate is to overstate; its antonym is to understate or underestimate.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q29",
        prompt = "29. The speaker was unable to PACIFY the crowd. Choose the ANTONYM of PACIFY:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Threaten", "Excite", "Challenge", "Antagonize"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Antonyms",
        explanation = "Pacify means to calm, soothe, or appease hostility; antagonize means to provoke hostility and opposition.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q30",
        prompt = "30. His negative attitude to poor people is DEPLORABLE. Choose the ANTONYM of DEPLORABLE:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Commendable", "Miserable", "Desirable", "Equitable"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Antonyms",
        explanation = "Deplorable means deserving strong condemnation; commendable (praiseworthy) is its direct antonym.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q31",
        prompt = "31. According to Reading Passage II, what soil is best for daylilies?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Slightly acidic", "Slightly neutral", "Moist soil", "Any soil"),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = SAT_2014_PASSAGE_2,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 3 states: 'Daylilies grow best in soil that is slightly acidic.'",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q32",
        prompt = "32. You could infer from Reading Passage II that these flowers are called daylilies because",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "they look like real lilies, but aren't.",
            "they only bloom in the daytime.",
            "Charles Day developed the hybrid.",
            "the blooms last for one day.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = SAT_2014_PASSAGE_2,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 2 notes that 'Individual flowers last only one day,' explaining the name daylily.",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q33",
        prompt = "33. How deep should daylilies be planted, according to Reading Passage II?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("one inch or less (printed: one inch or more)", "one to 20 inches", "any depth work", "18 to 24 inches"),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = SAT_2014_PASSAGE_2,
        topicTag = "Reading Comprehension II",
        explanation = "The passage specifies 'the bulb should be no deeper than one inch below the soil's surface' (i.e., 1 inch or less; 18–24 inches is spacing apart).",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q34",
        prompt = "34. Daylilies grow best in",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("the mornings", "darkness", "sunshine", "the evenings"),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = SAT_2014_PASSAGE_2,
        topicTag = "Reading Comprehension II",
        explanation = "The passage states they 'prefer either direct sunshine or light shade.'",
    ),
    ExamQuestion(
        id = "ee2014_nat_sat_q35",
        prompt = "35. Which of the following is true according to Reading Passage II?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Daylilies cannot stand drought.",
            "Daylilies can stand drought.",
            "Daylilies cannot grow in sunny weather.",
            "Heat can cause stress to daylilies.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = SAT_2014_PASSAGE_2,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 1 explicitly states daylilies 'are tolerant of drought and flooding, immune to heat stress.'",
    ),
)
