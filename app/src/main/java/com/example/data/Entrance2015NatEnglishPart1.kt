package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val ENG_2015_CONTEXT =
    "ESSLCE Hamlie 2015 E.C. (July 2023) — English (Natural Science) | Subject Code: 01 | Booklet Code: 304"

/**
 * ESSLCE Hamlie 2015 E.C. (July 2023) — English Part 1 (Q1 – Q60)
 * Subject Code: 01 | Booklet Code: 304
 */
fun createEntrance2015NatEnglishPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_nat_eng_q01",
        prompt = "1. Paragraph Coherence — Arrange the sentences to form a coherent paragraph:\na. However, communal living can be a choice to reduce your rent.\nb. You can do that in two different ways: communally or individually.\nc. If you don't have financial worries, you can opt for the individual one.\nd. That enables you enjoy more freedom with what to do in your own room.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("b  c  d  a", "a  b  c  d", "c  d  a  b", "d  b  c  a"),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = ENG_2015_CONTEXT,
        topicTag = "Writing — Paragraph Coherence",
        explanation = "Sentence (b) introduces the two living options; (c) and (d) explain choosing individual rooms for freedom; (a) contrasts with 'However' to present communal living to save rent.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q02",
        prompt = "2. Paragraph Coherence — Arrange the sentences to form a coherent paragraph:\na. However, they may not detect incorrect or misused words.\nb. They may not also catch other language errors in our writing.\nc. Our computers are made to alert us when we make spelling mistakes.\nd. So, we don't have to hesitate to look up anything that we suspect is wrong.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("b  c  d  a", "a  b  c  d", "c  a  b  d", "d  c  a  b"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Writing — Paragraph Coherence",
        explanation = "Sentence (c) introduces computer spellcheckers; (a) and (b) add limitations ('However... They may not also...'); (d) draws the logical conclusion ('So...').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q03",
        prompt = "3. Paragraph Coherence — Arrange the sentences to form a coherent paragraph:\na. A typical example is what happened in the late 1990s.\nb. Dependence on coffee has thrown a lot of nations into crisis.\nc. This usually happens when the world commodity price falls.\nd. Coffee farmers' unions should be set up to resist the problem.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("d  b  c  a", "b  c  a  d", "c  d  a  b", "a  b  d  c"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Writing — Paragraph Coherence",
        explanation = "Sentence (b) states the main problem; (c) explains its trigger ('This usually happens...'); (a) gives a historical example; (d) proposes a solution.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q04",
        prompt = "4. Paragraph Coherence — Arrange the sentences to form a coherent paragraph:\na. Most of the rise occurred in the 1990s.\nb. There is a lot of evidence that the climate is changing.\nc. In many parts of the world temperatures have risen by 0.7°C.\nd. However, it is happening faster in some countries than in others.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("c  b  d  a", "c  d  b  a", "a  c  b  d", "b  d  c  a"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Writing — Paragraph Coherence",
        explanation = "Sentence (b) states the topic (climate is changing); (d) refers back with 'it' (happening faster in some countries); (c) quantifies the temperature rise; (a) specifies when 'the rise' occurred.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q05",
        prompt = "5. Jumbled Words — Arrange into a correct English sentence:\nis their students like passing who actually failed in killing have a generation exams.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Passing a generation is like killing students who have actually failed in their exams.",
            "Passing students who have actually failed in their exams is like killing a generation.",
            "Killing a generation is like passing students in their exams who have actually failed.",
            "Passing students in their exams is like a generation who have actually failed killing.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Writing — Jumbled Words",
        explanation = "Only option B places the relative clause 'who have actually failed in their exams' right after 'students' to make clear grammatical sense.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q06",
        prompt = "6. Jumbled Words — Arrange into a correct English sentence:\nbe who stories learn there about are to many couldn't how rich people.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "There are many stories about people who couldn't learn how to be rich.",
            "Many rich people are there who couldn't learn about how to be stories.",
            "Stories are there about many rich people who couldn't learn how to be.",
            "Stories about how many people are there who couldn't learn to be rich.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Writing — Jumbled Words",
        explanation = "'There are many stories about people who couldn't learn how to be rich' is the only idiomatic and grammatically well-formed sentence.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q07",
        prompt = "7. Jumbled Words — Arrange into a correct English sentence:\nthe take Bikila first to Abebe gold ever an was Olympic home African medal.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The first African Abebe Bikila was ever to take home an Olympic gold medal.",
            "Abebe Bikila ever take an Olympic gold medal to home was the first African.",
            "Abebe Bikila was ever the first African gold to take home an Olympic medal.",
            "Abebe Bikila was the first African to ever take home an Olympic gold medal.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Writing — Jumbled Words",
        explanation = "Subject 'Abebe Bikila' + linking verb 'was the first African' + infinitive phrase 'to ever take home an Olympic gold medal' yields standard English word order.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q08",
        prompt = "8. What is your opening sentence in a formal letter supposed to do?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Greet the person you are writing the letter to.",
            "State clearly why you are writing the letter.",
            "Make your address known to the person you are writing to.",
            "Introduce yourself to the person you are writing to.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Writing — Formal Letters",
        explanation = "In formal business correspondence, the opening sentence should immediately and concisely state the purpose of writing.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q09",
        prompt = "9. When do we use \"Dear Sir/Madam\" in a formal letter?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "When we want to show respect to the person we are writing to.",
            "When we want to write about something that is very serious.",
            "When the person we are writing to is the head of an organization.",
            "When we do not know the name of the person to whom we write.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Writing — Formal Letters",
        explanation = "'Dear Sir/Madam' is used when the recipient's name (and gender) is unknown; otherwise 'Dear Mr./Ms. [Surname]' is preferred.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q10",
        prompt = "10. Which of the following could be a typical ending to your letter of complaint to a company?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Many thanks,", "Yours truly,", "Yours faithfully,", "Kind regards,"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Writing — Formal Letters",
        explanation = "In formal letters of complaint (especially when addressed 'Dear Sir/Madam'), 'Yours faithfully,' is the standard formal complimentary close.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q11",
        prompt = "11. Punctuation & Capitalization — Choose the correctly punctuated and capitalized statement:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "We used to stay at the Hilton Hotel and dine at Kokeb restaurant.",
            "We used to stay at the Hilton hotel and dine at Kokeb Restaurant.",
            "We used to stay at the Hilton Hotel and dine at Kokeb Restaurant.",
            "We used to stay at the Hilton hotel and dine at Kokeb restaurant.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Mechanics — Capitalization",
        explanation = "Both full proper names of establishments—'Hilton Hotel' and 'Kokeb Restaurant'—must have every main word capitalized.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q12",
        prompt = "12. Punctuation & Capitalization — Choose the correctly punctuated statement:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "We bought them blankets, bed sheets, cloths and some rice.",
            "We bought them blankets, bed sheets, cloths and, some rice.",
            "We bought them, blankets, bed sheets, cloths and some rice.",
            "We bought them blankets, bed sheets, cloths, and some rice.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Mechanics — Punctuation",
        explanation = "In standard British/Ethiopian school usage, list items are separated by commas without a comma after the indirect object 'them', after 'and', or before final 'and' in a simple series.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q13",
        prompt = "13. Punctuation & Capitalization — Choose the correctly punctuated statement:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "At St. Paul Hospital, they train doctors in a variety of fields, eg., cardiology, neurology, etc.",
            "At St Paul Hospital, they train doctors in a variety of fields, e.g., cardiology, neurology, etc.",
            "At St. Paul Hospital, they train doctors in a variety of fields, e.g., cardiology, neurology, etc.",
            "At St. Paul Hospital, they train doctors in a variety of fields, e.g, cardiology, neurology, etc.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Mechanics — Abbreviations & Commas",
        explanation = "Option C consistently uses periods in both abbreviations ('St.' and 'e.g.') and sets off the example series properly with commas.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q14",
        prompt = "14. Punctuation & Capitalization — Choose the correctly punctuated statement:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "They donated money; gave out food; clothing and medication, and pledged a lot more.",
            "They donated money; gave out food; clothing and medication; and pledged a lot more.",
            "They donated money; gave out food, clothing; and medication; and pledged a lot more.",
            "They donated money, gave out food, clothing and medication, and pledged a lot more.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Mechanics — Punctuation",
        explanation = "Commas properly separate the series of coordinated verb phrases and list nouns, whereas options A–C misuse semicolons between simple items.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q15",
        prompt = "15. Word Spelling — Choose the word which is correctly spelt:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("consession", "recession", "compasion", "divission"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Mechanics — Spelling",
        explanation = "'Recession' is correctly spelled (the others should be 'concession', 'compassion', and 'division').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q16",
        prompt = "16. Word Spelling — Choose the word which is correctly spelt:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("thaught", "tought", "wraught", "sought"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Mechanics — Spelling",
        explanation = "'Sought' (past participle of seek) is correctly spelled (the others should be 'thought', 'taught', and 'wrought').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q17",
        prompt = "17. Which one of the following sentences is most likely taken from a descriptive paragraph?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Paul was such a quiet chap who was always silent regardless of the bitter injustice.",
            "Paul says injustice kills your work spirit and demoralizes those who work hard.",
            "Paul understands that injustice is a practice that everybody should fight and eliminate.",
            "Paul finally convinced himself that he should rebel and then went straight to his boss.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Paragraph Development",
        explanation = "Option A paints a descriptive portrait of Paul's quiet temperament and demeanor, whereas B–D express arguments or narrative action.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q18",
        prompt = "18. Which one of the following sentences is most likely taken from a paragraph developed using cause-effect method?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Whenever she gets nervous and depressed, I try to calm her down.",
            "There are lots of things that make life in the area very difficult.",
            "Every morning, we clean the compound and make everything very neat.",
            "Robots are one of the most amazing inventions of the human mind.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Paragraph Development",
        explanation = "'There are lots of things that make life in the area very difficult' clearly introduces causes ('lots of things') leading to an effect ('difficult life').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q19",
        prompt = "19. The more we help him, _______________ sense of dependency he would develop. So, handle things cautiously.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("more", "less", "the most", "the more"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Comparatives",
        explanation = "Parallel double comparatives use 'the + comparative ... the + comparative': 'The more we help him, the more sense of dependency...'",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q20",
        prompt = "20. You don't seem to have ever seen the creature _______________ I told you about. It looked nothing like a kangaroo except in the way it walked.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("one", "who", "whom", "which"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Relative Clauses",
        explanation = "For an animal/non-human creature as object of 'about', the relative pronoun 'which' (or 'that') is appropriate.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q21",
        prompt = "21. If one doesn't sleep for days in a row, one _______________ getting disturbed psychologically and may even die. Sleep is very important for normal functions of life.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("will start", "starts", "is going to start", "may start"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Conditionals & Modals",
        explanation = "With the conditional modal pattern expressing possible consequences ('...and may even die'), 'may start' matches parallel possibility accurately.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q22",
        prompt = "22. Mulugeta always adored the _______________ Toyota car that his father drove at the beginning of the 80's.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "red ugly old small",
            "old small red ugly",
            "ugly old small red",
            "small red ugly old",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar — Adjective Order",
        explanation = "Among the choices, 'ugly old small red' follows standard English pre-modifier positioning with opinion ('ugly') first and color ('red') closest to origin/noun ('Toyota car').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q23",
        prompt = "23. They asked us to _______________ them a favour of disclosing the company's secret but that was unacceptable to us. We cannot compromise our integrity.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("bestow", "give", "make", "do"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Collocations",
        explanation = "The fixed English collocation is 'do someone a favour'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q24",
        prompt = "24. _______________ the pilot and his crew recognized the plane had a problem. However, they didn't say anything lest disturbing the passengers.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Together", "Either", "All", "Both"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Correlative Conjunctions",
        explanation = "'Both ... and ...' pairs two subjects ('the pilot and his crew').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q25",
        prompt = "25. You've been coughing the whole afternoon. _______________?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Is syrup good for that",
            "Why do you do that",
            "Is that problem very common",
            "Why don't you see your doctor",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Functions",
        explanation = "'Why don't you see your doctor?' naturally offers helpful advice in response to persistent coughing.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q26",
        prompt = "26. If you enjoy _______________, you can register with us and trek around the city every Sunday in the afternoon.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("walking", "to walk", "to have a walk", "to be walking"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar — Gerunds & Infinitives",
        explanation = "The verb 'enjoy' takes a gerund (-ing form) object, never an infinitive: 'enjoy walking'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q27",
        prompt = "27. We don't have to _______________ them make off with such an irreplaceable heritage of the nation. They should be accountable for what they did.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("allow", "let", "concede", "permit"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar — Causative Verbs",
        explanation = "'Let' takes an object + bare infinitive ('let them make off'), whereas 'allow' and 'permit' require 'to' ('allow them to make off').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q28",
        prompt = "28. They have been clearing the forest for three days. _______________ intervened to stop them.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Someone need",
            "I want someone",
            "How about you",
            "I wish someone",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Wishes & Subjunctive",
        explanation = "'I wish someone + past tense (intervened)' expresses regret about a present situation that nobody has stopped.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q29",
        prompt = "29. He has been paralyzed for months and was literally bed-ridden. Thanks God, he now is _______________ walk around in the house.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("interested to", "able to", "turning able to", "feeling able to"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar — Ability Modals",
        explanation = "'is able to walk' idiomatically expresses restored physical capability.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q30",
        prompt = "30. There are thousands of displaced people in different parts of the country who have no proper shelter, food or cloth. Don't you think we _______________ help them?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("ought to", "shall", "could", "might"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar — Modals of Obligation",
        explanation = "'ought to' expresses moral duty and obligation toward helping vulnerable displaced people.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q31",
        prompt = "31. _______________ gentleman we saw at the gate as we were coming in is the new school director. I heard he was a teacher at Burame Secondary School.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Which", "Some", "The", "A"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar — Articles",
        explanation = "Because 'we saw at the gate...' identifies a specific known gentleman, the definite article 'The' is required.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q32",
        prompt = "32. _______________ Berhe _______________ Umod tampered with this computer. I haven't seen them around and I think they were out of office the whole day.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Either...or",
            "Neither...nor",
            "Not only...but also",
            "Both...and",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar — Correlative Conjunctions",
        explanation = "Since both employees were out of the office all day, neither Berhe nor Umod could have touched the computer.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q33",
        prompt = "33. When Debela arrived, she _______________ doro wot. But he didn't have the time to wait and enjoy it.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("had been making", "has been making", "was making", "is making"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar — Past Tenses",
        explanation = "Past continuous 'was making' describes an ongoing cooking action in progress at the moment Debela arrived.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q34",
        prompt = "34. Their plane is expected to land slightly after 3:00 pm. _______________ it gets late, give me a call and I'll see what I can do.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("But for", "Probably", "Unless", "In case"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Conjunctions",
        explanation = "'In case' introduces a possible contingency ('if it happens to get late, call me').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q35",
        prompt = "35. When the police arrived, the burglars _______________ away with the money. But there is hope that they would be caught.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "are already making",
            "have been making",
            "have already made",
            "had already made",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Past Perfect",
        explanation = "The escape occurred prior to the past arrival of the police, requiring past perfect: 'had already made away with'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q36",
        prompt = "36. They took off early morning _______________ make it in time. Otherwise, they would be late.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "in order that",
            "so as to",
            "with the intention of",
            "in the interest of to",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar — Clauses of Purpose",
        explanation = "'so as to' precedes a bare infinitive verb ('make it'), whereas 'in order that' requires a full subject-verb clause.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q37",
        prompt = "37. _______________ prices are still on the rise, we hope they will come down in the near future.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Although", "Even if", "Nevertheless", "In contrast to"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar — Concession Clauses",
        explanation = "'Although' introduces a true concessive clause ('prices are currently rising') followed by a contrasting main clause.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q38",
        prompt = "38. She was packing all morning as her flight was scheduled for the evening of that same day. _______________, her husband was arranging stuff in his office.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Contrarily", "Meanwhile", "What is more", "Supposedly"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Discourse Markers",
        explanation = "'Meanwhile' links two parallel events happening during the same period of time.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q39",
        prompt = "39. _______________ it has drastically changed the world in many positive ways, modernization has also spoiled the cultures of many nations and created undisciplined citizens.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("However", "In spite of", "In comparison", "Despite the fact that"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Concession Clauses",
        explanation = "'Despite the fact that' properly introduces a subordinate subject-verb clause, unlike the prepositional phrase 'In spite of'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q40",
        prompt = "40. Never borrow money from this group of loaners. They'll _______________ you pay back double.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("make", "do", "force", "let"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar — Causative Verbs",
        explanation = "'make someone do something' takes a bare infinitive ('make you pay'), whereas 'force' takes 'to' ('force you to pay').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q41",
        prompt = "41. You shouldn't expect us exactly at 6:00 pm. We _______________ make it but if we happen to be a bit late, just take it easy and start the programme.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("shall", "must", "could", "can"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar — Modals of Possibility",
        explanation = "'could' expresses uncertain possibility matching the speaker's warning not to count on exact arrival at 6:00 pm.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q42",
        prompt = "42. She was telling me the story of her ex-boyfriend who died in a car crash ten years ago. Then she _______________ burst into tears and screams and I could never stop her.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("silently", "suddenly", "romantically", "sensibly"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary & Adverbs",
        explanation = "'suddenly burst into tears' naturally describes an abrupt emotional breakdown.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q43",
        prompt = "43. It is a pity she didn't see her brother. Had she arrived a day earlier, she _______________ met him and enjoyed a bit of time with him.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("must have", "will have", "could have", "should have"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar — Third Conditional",
        explanation = "An inverted Type 3 conditional ('Had she arrived...') takes 'would/could/might have + past participle' in the result clause.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q44",
        prompt = "44. Everybody understands that most of you worked very hard _______________ you would pass this test. But you don't have to lose hope if the result happens to be against your expectation.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("despite", "so that", "as a result of which", "which means"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar — Clauses of Purpose",
        explanation = "'so that + subject + would/could' expresses the intended goal or purpose of working hard.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q45",
        prompt = "45. If what you are telling me is true, then I _______________ straight away and register with them. I don't want to miss the opportunity.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("will go", "must go", "am going to go", "am going"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar — First Conditional",
        explanation = "In Type 1 conditionals expressing a spontaneous decision made upon hearing new information, 'will + base verb' is standard.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q46",
        prompt = "46. You _______________ submit your assignment although it has not been edited. I know how serious the instructor is with deadlines and he could give you a zero.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("had better", "ought to", "would", "might"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar — Urgent Advice",
        explanation = "'had better + bare infinitive' warns of a negative consequence ('he could give you a zero') if advice is not followed.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q47",
        prompt = "47. The house _______________ into last night and they have already reported it to the police. I'll try to follow up the progress.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "was being broken",
            "has been broken",
            "has broken",
            "was broken",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Passive Voice",
        explanation = "A definite completed past time ('last night') requires simple past passive: 'was broken into'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q48",
        prompt = "48. If it _______________ for at least a month or so during the last three years, their cattle would have resisted the drought to a certain degree and perhaps survived in a better number.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("has rained", "had rained", "had been raining", "did rain"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar — Third Conditional",
        explanation = "Unfulfilled past condition matching 'would have resisted... survived' requires past perfect in the if-clause: 'had rained'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q49",
        prompt = "49. Her father walks very _______________ but she is like a tortoise. She saunters very slowly.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("urgently", "quick", "fastly", "fast"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Adverbs",
        explanation = "'fast' is an irregular flat adverb modifying 'walks'; 'fastly' is not standard English and 'quick' lacks -ly.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q50",
        prompt = "50. I wish that we _______________ today. It is really freezing and wet.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "didn't need to work",
            "have not worked",
            "will not need to work",
            "are not working",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar — Wish Clauses",
        explanation = "A wish contrary to present reality uses simple past tense after 'wish': 'I wish we didn't need to work today.'",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q51",
        prompt = "51. I was offered _______________ reasonable fund for helping them organize the competition but I did not accept it because I just wanted to make my own contribution.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("much", "the", "an", "a"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Articles",
        explanation = "First mention of a singular countable noun phrase beginning with a consonant sound takes the indefinite article 'a' ('a reasonable fund').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q52",
        prompt = "52. _______________ she came home, I made her coffee. Then we sat together and had hours of talk and talk.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("While", "When", "Suddenly", "Prior"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar — Time Clauses",
        explanation = "'When' introduces a single completed point-in-time action ('she came home') triggering the next action ('I made her coffee').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q53",
        prompt = "53. Can anyone tell me _______________ book this is? It has been lying here for months.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("of who", "which", "what about", "whose"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Interrogative Determiners",
        explanation = "'whose' asks about possession/ownership before the noun 'book'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q54",
        prompt = "54. She likes chatting with children and _______________. We actually have a lot in common but unlike her, I hate playing with dogs.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("so do I", "I too like", "also do I", "also I like"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar — Short Agreement",
        explanation = "'so + auxiliary + subject' ('so do I') is the standard affirmative inversion structure showing shared preference.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q55",
        prompt = "55. The school director sent you a message but apparently, your sister _______________ to tell you. You were supposed to report to his office this morning.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("is forgetting", "has forgot", "forgot", "forgets"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar — Past Simple",
        explanation = "Simple past 'forgot' expresses the completed omission earlier that morning (whereas 'has forgot' uses the non-standard past participle).",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q56",
        prompt = "56. He was doing the washing up _______________ she was cleaning the house. We like that they help one another.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("during", "before", "since", "while"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar — Conjunctions",
        explanation = "'while' connects two simultaneous continuous actions in a clause ('while she was cleaning'), unlike the preposition 'during'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q57",
        prompt = "57. Dialogue — Chuchu: Your friend has got a good job, hasn't she?\nMeklit: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Yes, she's got a job. I heard it is out of town.",
            "Getting a job is not very easy these days.",
            "I feel that the offer is rather too low, birr 2500 a month.",
            "She graduated about five years back, you know.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Affirming the tag question 'hasn't she?' is directly answered by 'Yes, she's got a job...'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q58",
        prompt = "58. Dialogue — Eyob: What is your grandma like?\nSisu: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "She's now been ill for a year.",
            "She likes eating shiro wot.",
            "She had a checkup yesterday. Right move!",
            "She's very old and weak. She is 92.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "'What is X like?' asks for a description of characteristics or physical state, answered by 'She's very old and weak. She is 92.'",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q59",
        prompt = "59. Dialogue — Teacher: Where is the boy sitting over there?\nFola: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "He always fights with people and no one likes him.",
            "He is locked up. What I mean is, ... he is jailed.",
            "His name is Zekarias. I don't know his father's name.",
            "He is very intelligent. You don't know that, do you?",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Only option B answers the 'Where...' question about the boy's present whereabouts.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q60",
        prompt = "60. Dialogue — Telila: Why didn't you come to my party?\nAster: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Was it held at your home or ...?",
            "Did everyone else come?",
            "I apologize for that. I was on-duty.",
            "I could imagine it was so lavish.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Responding politely with an apology and clear reason ('I was on-duty') directly answers 'Why didn't you come?'.",
    ),
)
