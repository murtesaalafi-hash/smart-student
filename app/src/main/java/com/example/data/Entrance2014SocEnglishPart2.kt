package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val ENG_2014_SOC_PASSAGE_2_SUMMARY_PART2 =
    "Reading Passage II Study Context (Vegetarianism, Q55–64):\n" +
        "• Para 1–2: Human teeth evolved for tubers and seeds (foragers' teeth), and humans cannot gorge on meat and fast for days like true carnivores. Yet meat is concentrated, flavorful, and culturally central, making abstaining disheartening to many—though vegetarianism is gaining wider respect.\n" +
        "• Para 3–6: Motivations include personal philosophy, local availability, and religion, alongside 'enforced vegetarianism' from poverty (~18% of world population excluding China) vs. growing 'voluntary vegetarianism' and strict veganism in affluent Western nations."

fun createEntrance2014SocEnglishQuestions(): List<ExamQuestion> =
    createEntrance2014SocEnglishPart1() + createEntrance2014SocEnglishPart2()

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — English (Social Science)
 * Subject Code: 01 | Booklet Code: 023 | Questions 61 – 120
 */
fun createEntrance2014SocEnglishPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_soc_eng_q61",
        prompt = "61. Which one of the following is a reason why vegetarianism eventually gained public acceptance?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "increase in our understanding of the appetizing nature of meat.",
            "decline in the spread of a concentrated form of nutrient.",
            "increase in our awareness of the benefits of vegetarianism.",
            "decline in the flavors and smell of meat.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Reading Comprehension II",
        explanation = "Vegetarianism shifted from being viewed as an eccentricity to gaining public respect as people became increasingly aware of its moral, health, and economic benefits.",
        contextPassage = ENG_2014_SOC_PASSAGE_2_SUMMARY_PART2,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q62",
        prompt = "62. Choose from those given below an example of the evolutionary argument referred to in paragraph 2.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "foragers' teeth",
            "hunters' digestive system",
            "going without eating for days",
            "carnivores' teeth",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 1 argues from human evolution that our teeth evolved to grind plant tubers and seeds—like foragers' teeth—rather than carnivores' flesh-tearing anatomy.",
        contextPassage = ENG_2014_SOC_PASSAGE_2_SUMMARY_PART2,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q63",
        prompt = "63. 'Disheartening' as used in paragraph 2 can be replaced with which one of the following words?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("impressing", "depressing", "engraving", "interesting"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary in Context",
        explanation = "'Disheartening' means discouraging, dispiriting, or depressing.",
        contextPassage = ENG_2014_SOC_PASSAGE_2_SUMMARY_PART2,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q64",
        prompt = "64. Which one of the following is true about carnivores as implied in paragraph 1?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "They cannot eat tubers and seeds because of their teeth.",
            "They can eat much at a time and stay for days on that.",
            "They hunt poultry and fish to get as much meat as they need.",
            "They have meat, poultry and fish as part of their everyday diet.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 1 states humans 'cannot gorge ourselves on meat and then go without eating for days as many carnivores do,' implying carnivores can eat large meals and fast afterward.",
        contextPassage = ENG_2014_SOC_PASSAGE_2_SUMMARY_PART2,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q65",
        prompt = "65. Choose the sentence closest in meaning to:\n\"Both public and private authorities can manage transportation systems, which can involve maintaining and updating infrastructure to ensure the system runs smoothly.\"",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Maintaining and updating infrastructure ensures the transportation systems run smoothly",
            "Maintaining and updating infrastructure can be managed by public and private authorities",
            "Maintaining and updating infrastructure ensures public and private authorities run smoothly",
            "Public and private authorities ensure updating infrastructure runs smoothly",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Sentence Comprehension",
        explanation = "Option A preserves the core causal relationship stated in the original clause ('maintaining and updating infrastructure to ensure the system runs smoothly').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q66",
        prompt = "66. Choose the sentence closest in meaning to:\n\"In the West or in Europe, there is a great variety of food for people to buy if they want to.\"",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "There is no need for a great variety of food in the West or in Europe.",
            "People in the West or in Europe buy a great variety of food.",
            "There is no food shortage in the West or in Europe.",
            "People in the West or in Europe want a great variety of food.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Sentence Comprehension",
        explanation = "Having an abundance and wide variety of food readily available for anyone wishing to buy means there is no food shortage.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q67",
        prompt = "67. Slapping small children on the face is a _____ act.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("generous", "cruel", "compulsory", "gentle"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "'Cruel' means willfully causing pain or distress, fitting physical abuse toward children.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q68",
        prompt = "68. Clean air _____ the well-being of people everywhere.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("sustains", "maintains", "differentiates", "substantiates"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "'Sustains' means supports and keeps alive, which is the standard collocation with health and 'well-being'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q69",
        prompt = "69. Worldwide, a large number of organizations _____ children who have lost their parents in death.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("foster", "respect", "offer", "sponsor"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "Charitable organizations 'sponsor' orphaned children financially and educationally (whereas individual families typically foster them).",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q70",
        prompt = "70. Ethiopia is working hard towards strengthening its _____ relations with many countries.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("diplomatic", "automatic", "dramatic", "aromatic"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "'Diplomatic relations' refers to formal political and bilateral ties between sovereign states.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q71",
        prompt = "71. Many children are often reported missing; you should teach your child not to talk to a _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("smuggler", "saboteur", "stranger", "sniffer"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "Safety guidance warns children against conversing with an unfamiliar person ('stranger').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q72",
        prompt = "72. These days, many of our old traditions have nearly become _____. One such example is paying dowry in marriage.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("excise", "extinct", "extra", "external"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "'Extinct' describes practices or species that have died out or disappeared from use.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q73",
        prompt = "73. School buses should always be driven by a/an _____ driver.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("engaged", "entrusted", "enthused", "licensed"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "A 'licensed' driver holds legal authorization and tested competence to operate a passenger bus.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q74",
        prompt = "74. The bad weather _____ our plan to travel to Dire-Dawa this afternoon.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("disrupted", "dislodged", "disturbed", "disappointed"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "'Disrupted' means interrupted or prevented plans from proceeding normally.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q75",
        prompt = "75. Choose the closest substitute for the underlined word:\nThere was a _cheerful_ receptionist at the hotel; she always enjoyed amusing her guests.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("friendly", "thoughtful", "hopeful", "mournful"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "'Friendly' matches the warm, pleasant demeanor of a 'cheerful' receptionist amusing guests.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q76",
        prompt = "76. Choose the closest substitute for the underlined word:\nSeventy is a _compulsory_ retirement age in some developed countries. Do you mean they are _____ to retire at the age of 70?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("rebuked", "forced", "guided", "advised"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "'Compulsory' means mandatory or obligatory—meaning workers are 'forced' (legally required) to retire at 70.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q77",
        prompt = "77. Choose the closest substitute for the underlined phrase:\nThe police arrested the man who often has his lunch at this afternoon and _makes off_.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("snores", "sleeps", "leaves slowly", "leaves in haste"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "The phrasal verb 'make off' means to leave hurriedly or hurry away (especially to avoid paying or being caught).",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q78",
        prompt = "78. Choose the closest substitute for the underlined word:\nThe use of real life situations made the activity so _interactive_ that everyone in the class loved it.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("distributive", "argumentative", "fascinating", "participatory"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "'Interactive' means involving active two-way communication and engagement—synonymous with 'participatory'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q79",
        prompt = "79. Choose the closest substitute for the underlined word:\nThere is no point in complaining about his _immature_ behavior; he is always nagging his girlfriend over trivial points.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("premature", "young", "grown-up", "childlike"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "'Immature behavior' describes acting childishly/like a child ('childlike') rather than being chronologically young or early.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q80",
        prompt = "80. Choose the closest substitute for the underlined phrase:\nZeineb _took after_ her mother; she was as intolerant of liars as her mother was.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("resumed", "reassembled", "preserved", "resembled"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "To 'take after' a parent means to resemble them in temperament, traits, or appearance.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q81",
        prompt = "81. Choose the closest substitute for the underlined word:\nRegular exercises and balanced diet have many _beneficial_ health effects.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("benign", "operational", "useful", "benevolent"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "'Beneficial' means helpful, advantageous, or 'useful'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q82",
        prompt = "82. Choose the closest substitute for the underlined word:\nOur population size has tremendously _swelled_ over the last few decades. Do you know why?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("increased", "jumped", "leaped", "escaped"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "For population growth over decades, 'swelled' means expanded or 'increased'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q83",
        prompt = "83. Our teacher _____ in any language other than English in class.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "doesn't like us speak",
            "doesn't make us to speak",
            "doesn't allow us speak",
            "doesn't let us speak",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Verb Patterns • Bare Infinitive",
        explanation = "'Let' takes an object followed by a bare infinitive ('let us speak'), whereas 'allow' and 'like' require 'to' ('allow us to speak') and 'make' takes a bare infinitive without 'to'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q84",
        prompt = "84. There are two newspapers on my table. _____ of which has an interesting thing to read.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("No one", "A single", "Neither", "Either"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Determiners & Pronouns",
        explanation = "'Either of which' refers positively to each of the two newspapers taking a singular verb ('has').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q85",
        prompt = "85. \"Just a moment, please!\" \"The room _____,\" said the teacher.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("has been cleaned", "is cleaned", "is cleaning", "is being cleaned"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Passive Voice • Continuous",
        explanation = "'Just a moment' signals an action happening right now, requiring the present continuous passive: 'is being cleaned'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q86",
        prompt = "86. _____ does it take students to do their bachelor's degree in Physics?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("How many", "How long", "How far", "How much"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Interrogatives • Duration",
        explanation = "'How long' asks about duration of time ('How long does it take...?').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q87",
        prompt = "87. We _____ study in small groups when we were in the secondary school.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("have used to", "were used to", "had used", "used to"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Past Habits",
        explanation = "'Used to + base verb (study)' expresses a repeated past habit that no longer occurs.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q88",
        prompt = "88. Dad doesn't care much, but mom gets angry if I don't _____ her text message.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("apply to", "reply to", "reply for", "reply"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Prepositional Verbs",
        explanation = "When followed by the message/person being answered, 'reply' takes the preposition 'to' ('reply to her text message').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q89",
        prompt = "89. I couldn't hear what the teacher was saying during the lesson, but I think I _____ him to be louder.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("could have asked", "could ask", "would have asked", "would ask"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Past Modals",
        explanation = "'Could have + past participle' expresses an unchosen past option or missed possibility ('I could have asked him...').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q90",
        prompt = "90. I _____ hear a knock on the door. Are you expecting a guest at this moment?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("shall", "will", "can", "could"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Modals of Perception",
        explanation = "With verbs of perception ('hear', 'see', 'smell') happening right now ('at this moment'), English uses 'can hear'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q91",
        prompt = "91. You will repeat this course _____ you work harder; your last two test scores were unsatisfactory.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("until", "otherwise", "unless", "if"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Conditionals",
        explanation = "'Unless' means 'if...not'—meaning you will repeat the course if you do not work harder.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q92",
        prompt = "92. Olang: I'm the only child for my family. How about you?\nOncho: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I've tall two, beautiful, sisters",
            "I've two tall, beautiful sisters",
            "I've beautiful, tall two sisters",
            "I've two beautiful, tall sisters",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Adjective Order",
        explanation = "Standard English modifier order places number ('two') before opinion ('beautiful') and size/height ('tall') before the noun ('sisters').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q93",
        prompt = "93. Teacher: _____ do you often prefer to study?\nStudent: from 2–5 pm",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Which time in the day",
            "What time of the day",
            "During what time of the day",
            "Which time of the day",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Interrogatives",
        explanation = "'What time of the day' is the idiomatic open question for asking about a daily time window.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q94",
        prompt = "94. _____ my grade was satisfactory, I feel I studied hard this semester.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Even", "Despite", "Although", "However"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Clauses of Concession",
        explanation = "'Although' is a subordinating conjunction that directly introduces a full subject-verb clause ('my grade was satisfactory').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q95",
        prompt = "95. There is no point in sitting and contemplating; _____ study hard, score a good grade and join the department of my choice.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "if I were you, I",
            "if I were you, I will",
            "if I were you, I can",
            "if I were you, I'd",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Second Conditional",
        explanation = "Advice in the Second Conditional pairs 'If I were you' with 'I would (I'd) + base verb'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q96",
        prompt = "96. _____, this noise will die down soon; surely, it has been a terribly noisy night.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Essentially", "Hopefully", "Sadly", "Truthfully"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Sentence Adverbs",
        explanation = "'Hopefully' expresses the speaker's wish that the loud noise will stop soon.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q97",
        prompt = "97. If you continue practising speaking English like this, you _____ speak it fluently very soon.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("can", "are able to", "shall", "will be able to"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "First Conditional • Future Ability",
        explanation = "In a First Conditional predicting future capability, 'will be able to' fits the future time marker 'very soon'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q98",
        prompt = "98. I was _____ scared to go out in the dark alone. That is why I couldn't join you for dinner.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("absolutely", "surely", "definitely", "certainly"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Intensifiers & Adverbs",
        explanation = "'Absolutely' functions as an adverb of degree modifying 'scared', whereas 'surely', 'definitely', and 'certainly' express epistemic certainty.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q99",
        prompt = "99. She doesn't speak French very well, _____?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("don't she", "won't she", "does she", "will she"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Question Tags",
        explanation = "A negative statement with 'doesn't' takes the positive tag 'does she?'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q100",
        prompt = "100. _____ you see the dictionary on the table when you _____ the office this morning?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Did / entered", "Do / enter", "Have / entered", "Do / entered"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Simple Past Tense",
        explanation = "'This morning' (completed past time) requires past-tense 'Did you see... when you entered...?'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q101",
        prompt = "101. Finally, I _____ marrying my classmate who I never talked to when we were in high school. Isn't this amazing!",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("wound up", "ended up", "summed up", "chose"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Phrasal Verbs",
        explanation = "'Ended up + -ing' expresses an unexpected final outcome ('ended up marrying' — 'wound up' has a very similar informal meaning).",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q102",
        prompt = "102. The witness was _____ biased that whatever he said was unbelievable.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("as much", "as such", "such", "so"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Result Clauses • so...that",
        explanation = "The pattern 'so + adjective (biased) + that-clause' expresses degree and result.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q103",
        prompt = "103. I cannot afford to go out this weekend; I have _____ assignments on my table.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("too few", "too many", "very many", "very little"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Quantifiers",
        explanation = "'Too many' expresses excess explaining why you cannot go out, used with countable plural 'assignments'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q104",
        prompt = "104. I don't have a long standing acquaintance with Lojo, but I already feel that I _____ her for years.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("had known", "knew", "have been knowing", "have known"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Present Perfect • Stative Verbs",
        explanation = "'Know' is a stative verb not normally used in continuous tenses, so 'have known' pairs with 'for years'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q105",
        prompt = "105. I have read _____ I did last year; it has been a terribly busy year for me.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "few books this year as",
            "fewer books this year than",
            "few books this year than",
            "fewer books this year as",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Comparatives & Quantifiers",
        explanation = "'Books' is plural countable, so the comparative form is 'fewer books... than'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q106",
        prompt = "106. Unwise use of drugs can sooner or later _____ a serious ailment, if not death.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("rises from", "arises from", "result in", "results from"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Phrasal Verbs • Cause & Effect",
        explanation = "After modal 'can', base verb 'result in' means 'cause or lead to' (whereas 'result from' introduces a cause).",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q107",
        prompt = "107. She has just had a haircut; she _____ 20 in this new hair style, doesn't she?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("looks at", "looks as if she were", "as if she becomes", "looks like"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Subjunctive • as if",
        explanation = "'Looks as if she were [20]' correctly uses the subjunctive form 'were' for an unreal comparison while keeping present main verb 'looks' matching tag 'doesn't she?'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q108",
        prompt = "108. I _____ the importance of hard work long before I joined university.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("had been realizing", "had realized", "was realizing", "have realized"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Past Perfect",
        explanation = "An event completed earlier in the past before another past action ('joined university') uses the simple past perfect 'had realized'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q109",
        prompt = "109. _____ English is much harder than speaking it.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Getting writing", "To write", "Writing", "Having writing"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Gerunds & Parallelism",
        explanation = "The subject gerund 'Writing' maintains exact parallel form with 'speaking' after 'than'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q110",
        prompt = "110. My grade this semester is _____ than my first semester's.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("so much better", "so good", "best", "much better"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Comparatives",
        explanation = "Standard degree modifier 'much' emphasizes the comparative adjective 'better' before 'than'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q111",
        prompt = "111. I have no time to spare! I will _____ myself a sandwich and get back to work quickly.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("prepare", "cook", "make", "do"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Collocations",
        explanation = "'Make a sandwich' is the natural English collocation (especially with indirect object 'myself').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q112",
        prompt = "112. You can borrow my new book, but you _____ show it to anybody in your class.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("won't", "mustn't", "don't", "needn't"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Modals of Prohibition",
        explanation = "'Mustn't' expresses strict prohibition or obligation not to do something.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q113",
        prompt = "113. Can you guess what _____ in this room now?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("is being doing", "has been doing", "is being done", "is doing"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Passive Voice • Continuous",
        explanation = "'What' is the passive subject of an ongoing action 'now', requiring 'is being done'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q114",
        prompt = "114. Why should some people expect to be given food _____ clothes for free?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("in accordance with", "in spite of", "as well as", "so well as"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Conjunctions & Prepositions",
        explanation = "'As well as' connects parallel noun phrases meaning 'in addition to'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q115",
        prompt = "115. Look, _____ books, newspapers, shoes and socks scattered everywhere on the floor; why don't you keep your room tidy?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("those were", "there are", "those are", "these are"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Existential 'There'",
        explanation = "'Look, there are...' introduces the presence of scattered items in the present moment.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q116",
        prompt = "116. I'm worried about my driving test; I think I _____ hear bad news again.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("have to", "will", "may", "am going to"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Modals of Possibility",
        explanation = "'May' conveys uncertain apprehension or possibility following 'I'm worried... I think I may...'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q117",
        prompt = "117. Hana met Solomon in the corridor and asked him, \"_____ for someone?\" He answered, \"Yes, I wanted to speak to Hilina; she isn't in her office.\"",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("You look", "Have you looked", "Do you look", "Are you looking"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Present Continuous Questions",
        explanation = "Asking about an action currently happening in the corridor requires present continuous question 'Are you looking...?'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q118",
        prompt = "118. I don't have a car. _____, I don't even have a driving license.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Furthermore", "Incidentally", "By the way", "Therefore"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Discourse Markers",
        explanation = "'Furthermore' adds a stronger reinforcing point supporting the preceding statement.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q119",
        prompt = "119. Which of the following questions expects \"Jimma is 350 kilometers away from Addis Ababa\" as the best answer?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Is 350 kilometers the distance of Jimma from Addis Ababa?",
            "How far is Jimma from Addis Ababa?",
            "How long is Jimma from Addis Ababa?",
            "Is Jimma 350 kilometers away from Addis Ababa?",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Interrogatives • Distance",
        explanation = "'How far' specifically asks for geographic distance between two cities.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q120",
        prompt = "120. Which one is _____, a lemon or a blueberry?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("the most bitter", "the better bitter", "more bitter", "the more the better"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Comparatives",
        explanation = "Comparing two nouns ('a lemon or a blueberry') uses the comparative degree 'more bitter'.",
    ),
)
