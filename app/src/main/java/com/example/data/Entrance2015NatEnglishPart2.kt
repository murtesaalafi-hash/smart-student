package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val ENG_2015_PASSAGE_1_SUMMARY =
    "Reading Passage I Study Summary — Grown-ups on Campus:\n" +
        "• Para 1: Many professors enjoy teaching older adult learners because they work harder and enter university with a clearer purpose than 18-year-old classmates.\n" +
        "• Para 2: Adult learners write with stronger syntax, grammar, and spelling because past schooling emphasized writing over student leadership. Older students like Phyllis Dunham finish assignments early to prepare for unexpected duties (such as caring for a sick child). Experienced adults can even intimidate young PhD instructors.\n" +
        "• Para 3: Adult students frequently feel insecure: friends and family may dislike or misunderstand their new status (e.g., Jean Byrd's daughter resented her high grades), and youth-centered campuses like the University of Florida struggle because administrators are unaccustomed to dealing with them ('them' = older students).\n" +
        "• Para 4: Feeling alienated in messy undergraduate dorms—exemplified by Juliet Margolin moving out due to dorm mates' behavior, Kate Erickson founding 'Anachronisms Anonymous', and Dixie Miller's peer cottage—older students find living alongside much younger campus peers uncomfortable."

private const val ENG_2015_PASSAGE_2_SUMMARY =
    "Reading Passage II Study Summary — Laziness or Dishonesty is Ruining Reputation:\n" +
        "• Para 1: Surveys show ~80% of college students and 75–98% of high school students admit to cheating (2018 figures show widespread dishonesty driven by fear of failing, grade pressure, poor time management, and ignorance of plagiarism).\n" +
        "• Para 2: Non-academic plagiarism steals others' art, quotes, recipes, or ideas. Academic and non-academic plagiarism share motivations/reasons, methods, and negative effects ('they' = reasons and methods). The chief reason students plagiarize is seeking higher grades with minimal effort due to laziness or weak confidence.\n" +
        "• Para 3: Cheaters steal lab reports, data, and financial-aid signatures. Consequences include transcript disciplinary notes, suspension, five-year record holds, and—worst of all—lasting psychological and mental trauma. University sanctions protect the integrity of the academic community; legal penalties (such as jail) apply to severe fraud, and public figures/politicians likewise risk tarnishing reputations if they use plagiarism to mask laziness."

/**
 * ESSLCE Hamlie 2015 E.C. (July 2023) — English | 119 Scanned Questions (Q1–94, Q96–120)
 * Subject Code: 01 | Booklet Code: 304
 */
fun createEntrance2015NatEnglishQuestions(): List<ExamQuestion> =
    createEntrance2015NatEnglishPart1() + createEntrance2015NatEnglishPart2()

fun createEntrance2015NatEnglishPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_nat_eng_q61",
        prompt = "61. Dialogue — Haji: Why don't we visit Chebera Churchura?\nGorge: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I think the biggest problem is where to stay. There is no hotel there.",
            "Is the administration under the SNNPR or the federal government?",
            "I've seen it on TV and they're now almost finishing it. Great achievement!",
            "We have contributed money, though I don't know exactly how much.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Responding to a travel suggestion ('Why don't we visit...') by pointing out an accommodation obstacle ('no hotel there') is directly relevant.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q62",
        prompt = "62. Dialogue — Mimi: I guess our driver was thrown out. Anyway, it was predictable.\nKuku: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I'm sorry I didn't follow what you said.",
            "I don't understand what he threw out.",
            "It was a serious accident and he lost a hand.",
            "I think he and his boss were great friends.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Politely asking for clarification ('I'm sorry I didn't follow what you said') fits Mimi's ambiguous statement.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q63",
        prompt = "63. Dialogue — Oumer: Shall I pay you when I come back in June?\nMensur: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Never lend anyone your money. They don't pay you back.",
            "No! I will have already left for Spain by the end of May.",
            "Are you flying or taking a bus? How long will you be there?",
            "I know you have hundreds and thousands in the bank. Bravo!",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Mensur directly rejects repayment in June by explaining his earlier departure ('left for Spain by the end of May').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q64",
        prompt = "64. Dialogue — Tesfaye: What advantage do I have in joining the union?\nBereket: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "You're always against such new ideas, aren't you, brother?",
            "Come on! Many of our close friends have joined it already.",
            "Someone from the union was talking about its details yesterday.",
            "Lots! For instance, you can get a loan of at least birr 50,000.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Giving a concrete membership benefit ('get a loan of at least birr 50,000') directly answers 'What advantage...?'",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q65",
        prompt = "65. Dialogue — Colleague: We're going out for dinner tonight, aren't we?\nYou: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I'm not coming, if you don't mind.",
            "That restaurant is always busy.",
            "Are you a member of the Social Committee?",
            "How much money do we have for that?",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Politely declining an expectation ('I'm not coming, if you don't mind') appropriately answers the confirmation tag question.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q66",
        prompt = "66. Dialogue — Amesu: When is your sister going to the university?\nYonas: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Addis Ababa University is her favorite choice.",
            "In my opinion, she is not going to do that. She is not interested.",
            "None of the universities will start within a month. They are not ready.",
            "She wants to go to Dubai and work. They have bought her a ticket.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Option C directly addresses the timeframe asked by 'When...?' ('None of the universities will start within a month').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q67",
        prompt = "67. Dialogue — Journalist: Why is it that you always avoid coming out on mass media such as TV?\nPsychologist: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In fact, mass media plays a big role in raising awareness on the issue.",
            "The reason I don't want to do that is very personal. You know, ....",
            "You know many people who call themselves elites like TVs and radios.",
            "After all, mass media in this country should be doing their proper jobs.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "A personal reason statement ('The reason I don't want to do that is very personal') directly answers the 'Why' question.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q68",
        prompt = "68. Dialogue — Christian: Sir!\nMr. Sharma: That is not in my field of studies, but basically it is ......\nChristian had asked: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Is it true that you are one of the best astronomers in India?",
            "Your presentation was finished just on time. Good job!",
            "Some people say that you have published over fifty one books so far.",
            "Would you like to say something about Artificial Intelligence?",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Only Option D introduces an outside topic (Artificial Intelligence) that prompts Mr. Sharma (an astronomer) to say 'That is not in my field of studies...'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q69",
        prompt = "69. Dialogue — Almaz: This plate fell off the cabinet but it didn't break.\nHusband: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Please, keep the plates in a safe place.",
            "These days, plates are not like that.",
            "You are being rather too careless these days.",
            "How nice! It seems to be made of porcelain.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Expressing pleasant surprise and remarking on the durable material matches Almaz's statement about the unharmed fallen plate.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q70",
        prompt = "70. Dialogue — Tesfaye: The security guard tells me his wife has been hospitalized.\nYou: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Really? Health care is very expensive these days.",
            "You know, I have never met his wife, have you?",
            "Perhaps we could contribute some money and help.",
            "What a pity! Who takes care of the children then?",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Offering sympathetic, constructive support ('Perhaps we could contribute some money and help') is the most appropriate colleague response.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q71",
        prompt = "71. Dialogue — Woltaji: Where is the office of the National Farmers Union?\nMbobo: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I have been to that office only two days ago. It is on a beautiful building.",
            "You don't need any bus or taxi for that. Are you a stranger around?",
            "Office of the National Farmers Union? They're easing food prices in this country.",
            "Up there. When you see a tall building with blue glasses, you should turn left.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities — Directions",
        explanation = "Giving clear landmarks and turning instructions directly answers 'Where is the office...?'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q72",
        prompt = "72. Dialogue — Director: We are going to suspend that student who broke the window.\nUnit leader: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I agree. That would be an essential measure.",
            "Such misconducts are becoming a fashion.",
            "Amazing! Why do some students like to misbehave?",
            "Which section does he belong to? Section 4?",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Expressing direct agreement or feedback on the director's proposed disciplinary measure fits naturally.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q73",
        prompt = "73. Dialogue — Shashe: I wanted to buy a TV but I couldn't decide the brand.\nMelat: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Most TV programs are really boring.",
            "The best these days is Sony TLC.",
            "I know someone who sells electronics stuff.",
            "Good TVs cost over 50,000 birr now.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Recommending a specific brand ('The best these days is Sony TLC') directly addresses Shashe's difficulty choosing a TV brand.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q74",
        prompt = "74. Dialogue — You: He wouldn't give me back my computer. What should I do?\nSister: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Is that the computer they gave you from your office?",
            "Unless you pay him back his money, he won't do it.",
            "It is very difficult to do assignments without a computer.",
            "Doesn't he know that computers make life very easy?",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Identifying the actionable condition ('Unless you pay him back his money...') responds directly to 'What should I do?'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q75",
        prompt = "75. Dialogue — Leul: I hear they have all been trapped in a tunnel.\nBrother: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "When do they come out, you think?",
            "I know tunnels could be dangerous.",
            "In fact, tunnels should have been out of use.",
            "No, no! What can be done to save them?",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Urgent dismay and concern for rescue ('No, no! What can be done to save them?') suits news of people trapped in a tunnel.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q76",
        prompt = "76. Dialogue — Kebede: Do you think their plan is going to work out?\nNigist: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Who knows? Let's wait and see.",
            "Good plans can sometimes fail.",
            "By the way, who has masterminded it?",
            "Plans should be carefully discussed.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "'Who knows? Let's wait and see' is an idiomatic response expressing uncertainty about whether a plan will succeed.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q77",
        prompt = "77. Dialogue — Interviewer: Was that your first time starring in a film?\nBamlak: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "No, I don't remember the films I starred in.",
            "No, I had acted in another film before that.",
            "No, I acted in a film in English — No Good Deal.",
            "Never, I was involved in three films after that.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "'No, I had acted in another film before that' accurately uses past perfect to explain why it was not the first time.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q78",
        prompt = "78. Dialogue — Interviewer: _______________\nJorgie: Actually, my interest is in fashion designing.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Did I hear you like fashion designing?",
            "Do you like fashion designing?",
            "Why are you interested in fashion designing?",
            "Could you tell me about your interest?",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "'Could you tell me about your interest?' naturally prompts Jorgie to specify what field he/she is interested in.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q79",
        prompt = "79. Dialogue — Driver: What do you mean? How can a robot replace me?\nYou: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "To give you an idea, robots can do anything we do.",
            "Robots are products of modern technology.",
            "I have seen robots on TV and they are really very smart.",
            "Haven't you seen robots helping people cross roads?",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "'To give you an idea, robots can do anything we do' directly answers 'What do you mean? How...?'",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q80",
        prompt = "80. Dialogue — Farah: Is that boy Ali, your classmate?\nNisra: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I didn't know you knew Ali.",
            "Ali is very gentle and polite.",
            "No, Ali is not as tall as this one.",
            "No, Ali is from around Babile.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Distinguishing the boy's physical appearance ('No, Ali is not as tall as this one') explains why that boy is not Ali.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q81",
        prompt = "81. Dialogue — Student: Sir, We've won the inter-school competition. Our school stood first.\nDirector: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Wasn't the competition stiff as such?",
            "This is our first time to participate.",
            "What great news! I'm pleased to hear that.",
            "Really? I actually knew two of the judges.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Congratulating and expressing delight ('What great news! I'm pleased to hear that') fits good achievement news.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q82",
        prompt = "82. Dialogue — Teacher: I always see Mimi and Bultum studying. They're working hard.\nColleague: _______________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Bultum is one of the very hardworking students in class.",
            "Maybe, they'll also need to do other things in between.",
            "You know, I teach them two subjects - Biology and Chemistry.",
            "Great! There is a good chance they'll pass the national exam.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Drawing a natural positive expectation about both Mimi and Bultum ('There is a good chance they'll pass...') matches the teacher's observation.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q83",
        prompt = "83. Sentence Comprehension — Choose the sentence with the closest meaning:\nThe rapid spread of HIV and AIDS is a consequence of mass denial and social disgrace of persons living with the virus.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Denying the existence of HIV/AIDS leads to eventual disgrace of victims.",
            "The main cause of HIV/AIDS is denial and social disgrace.",
            "The existence of HIV/AIDS and disgrace of people living with the virus aggravates the spread of the virus.",
            "The spread of HIV/AIDS gets worse when people deny infection and also alienate victims.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Sentence Comprehension",
        explanation = "'denying infection' (mass denial) plus 'alienate victims' (social disgrace) causing the spread to 'get worse' (rapid spread) preserves both causes and effect accurately.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q84",
        prompt = "84. Sentence Comprehension — Choose the sentence with the closest meaning:\nAbusing drugs can only provide a temporary escape from the world of reality.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Drugs are used by people who live in an elusive world.",
            "Drug abuse can effectively solve temporary problems.",
            "Drug abuse is a means of avoiding unpleasant facts of life.",
            "Drug abuse creates a world free of worries and sufferings.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Sentence Comprehension",
        explanation = "'temporary escape from the world of reality' paraphrases 'a means of avoiding unpleasant facts of life'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q85",
        prompt = "85. Reading Passage I — Why do adult learners write better than some of the best younger students?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Because their teachers preferred teaching writing to the other skills.",
            "Because they liked writing more than they did the other skills.",
            "Because during their days, the system had given more emphasis to writing.",
            "Because today's students attach more importance to leadership only.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraph 2 explains they attended high school when learning to write was prioritized over advanced student leadership.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q86",
        prompt = "86. Reading Passage I — Why do university professors prefer teaching adults to teaching young people?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Adult learners have a clear purpose for being on campus.",
            "Eighteen year-olds join universities with foggy notions.",
            "Adults work much harder than their younger counterparts.",
            "Younger students are much more careless about their life.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraph 1 highlights that adults have a much clearer idea of why they are in school (contrasted with 18-year-olds having no notion).",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q87",
        prompt = "87. Reading Passage I — What makes adult students feel insecure?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Friends and family members may dislike them.",
            "Younger students sometimes swear at them.",
            "Socially, it is hard to compete with younger students.",
            "Some of the students may envy their performance.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraph 3 directly states after introducing adult insecurity that friends and family may not like or understand their new student status.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q88",
        prompt = "88. Reading Passage I — Comparatively, why do older students tend to get their work done in time?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Some of them have sick children whom they have to look after.",
            "They do not want to be rushed up when it is too late.",
            "It is to have time for unforeseen situations that may unexpectedly drag them away.",
            "The old school system shaped them in a way that does not procrastinate duties.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "Phyllis Dunham's example (preparing for a potential sick-child day) illustrates finishing early to cover unexpected responsibilities.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q89",
        prompt = "89. Reading Passage I — What, according to Mike Rollo, was the problem at the University of Florida?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Younger girls embarrass older women calling them 'mothers'.",
            "Older students feel so unfit to the context.",
            "Older students account for only about one-fifth of the student community.",
            "The University administration is new to handling older students.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "Assistant dean Mike Rollo admits older students 'put a strain on the place because we're not used to dealing with them.'",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q90",
        prompt = "90. Reading Passage I — \"I thought I left my mother at home\" (Paragraph 3). 'My mother' in this sentence refers to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The speaker's mom",
            "Women classmates",
            "Older women in the group",
            "Elderly women on campus",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I — Reference",
        explanation = "The younger student asks 'what are these women doing here? I thought I left my mother at home', referring figuratively to the older women classmates.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q91",
        prompt = "91. Reading Passage I — What does \"The feeling can be mutual\" mean (Paragraph 4)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Both the grownups and their roommates feel the same way.",
            "Both groups think it is hard to live with the other.",
            "Both the university and the youngsters think those grownups are unfit.",
            "Both the university and the youngsters think the grownups are old.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I — Inference",
        explanation = "Just as younger students/campus feel uncomfortable with older students, older students likewise find living with younger peers difficult.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q92",
        prompt = "92. Reading Passage I — \"... because we're not used to dealing with them\" (Paragraph 3). What does the word 'them' refer to?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Younger students",
            "Older students",
            "The student community",
            "Places like Florida",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I — Reference",
        explanation = "Mike Rollo explains Florida is geared toward youngsters and the staff aren't used to handling the older adult students ('them').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q93",
        prompt = "93. Reading Passage I — What is the central idea of the last paragraph?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Youngsters do not like to see older students on university campus.",
            "It is not very wise for older students to go back to university.",
            "University is a place where distinctions should not be made because of age.",
            "It is very hard to have young and old students together in a university.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I — Main Idea",
        explanation = "Paragraph 4 illustrates through Juliet Margolin, Kate Erickson, and Dixie Miller how uncomfortable it is mixing older and younger students in dorms and campus social spaces.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q94",
        prompt = "94. Reading Passage I — Why did Juliet Margolin eventually decide to evacuate her dorm?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "She wanted to live with someone more matured.",
            "The little dorm mates made her feel very old.",
            "She didn't like the ketchup her dorm mates were using.",
            "She couldn't bear the way her dorm mates behaved.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "Appalled by ketchup in showers and jelly on communal bathroom mirrors, she moved off campus due to roommates' immature behavior.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q96",
        prompt = "96. Reading Passage II — According to paragraph one, which one of the following is true about cheating?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Recently, cheating has become part of every student's life in the US.",
            "Almost 80% of college students in the US cheat in their exams.",
            "Cheating is more severe among university students than high school students.",
            "The statistics of 2018 show that cheating is very common among students.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 1 reports high cheating statistics in 2018 (~80% college, 75–98% high school), confirming cheating is widespread.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q97",
        prompt = "97. Reading Passage II — What do you think is the most important reason behind secondary school leavers' attempt to plagiarize in this exam?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Laziness and making little effort",
            "Lack of self-confidence",
            "The feeling of dependence on others",
            "The interest to score good grades",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 2 and the passage title emphasize wanting grades without sufficient effort due to laziness and spending too little time studying.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q98",
        prompt = "98. Reading Passage II — Which one of the following is NOT among the similarities between academic and non-academic plagiarism (Paragraph 2)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The way the act is committed",
            "The actors of plagiarism",
            "The specific interest behind the act",
            "The anticipated rewards of the act",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 2 explicitly lists similarities in 'motivations or reasons, methods, and effects', not in who commits the act ('actors').",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q99",
        prompt = "99. Reading Passage II — Which one of the following, in your opinion, belongs to non-academic cheating?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Using fake signatures in applications for financial aid",
            "Using others' lab reports for submission in a course",
            "Stealing others' research plans and designs to write a thesis",
            "Taking other students' statistics for report in assignments",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Forging signatures on official financial documents is legal/financial fraud outside academic coursework/assignments.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q100",
        prompt = "100. Reading Passage II — What does the word 'they' in \"... obviously, they will result in negative effects\" refer to (Paragraph 2)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Students behind the act of cheating",
            "Reasons and methods of cheating",
            "Both academic and non-academic cheating",
            "Negative impacts of cheating",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II — Reference",
        explanation = "'students have reasons and methods to cheat and obviously, they will result in negative effects' — 'they' directly refers back to 'reasons and methods'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q101",
        prompt = "101. Reading Passage II — What is the main purpose of taking measures against cheaters in a university environment?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "To safeguard the academic community",
            "To discourage undeserved merits",
            "To protect students' safety and integrity",
            "To teach new behaviors to the cheaters",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 3 concludes that sanctions and policies exist to protect the academic community's standards and integrity.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q102",
        prompt = "102. Reading Passage II — What, according to Paragraph 3, is the most undesirable consequence of academic cheating?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "A disciplinary note recorded on an academic transcript",
            "Suspension from the University for one or more terms",
            "A five-year hold and pending remark on the cheater's records",
            "The psychological and mental trauma inflicted on the cheater",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 3 explicitly describes 'the psychological and mental impact on them which remains for years' as the 'worst result'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q103",
        prompt = "103. Reading Passage II — If you send a plagiarist to jail for one-year service, most likely, what is the consequence of the decision?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("ethical", "legal", "Professional", "Personal"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Imprisonment imposed by courts/law for copyright or document fraud is a legal consequence.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q104",
        prompt = "104. Reading Passage II — Which one of the following sentences is true about politicians in relation to plagiarism?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Confirmed presentations tempt politicians and push them to plagiarize.",
            "Politicians avoid plagiarism due to fear of pressure from the public.",
            "Consequences of plagiarism could be comparatively less harsh on politicians.",
            "Politicians may resort to plagiarism as a means of covering up their laziness.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = ENG_2015_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Consistent with the passage theme ('Laziness or Dishonesty'), public figures/politicians may plagiarize speeches or works to hide lack of original effort.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q105",
        prompt = "105. Vocabulary (Substitution) — The *main* factor that led to the disbanding of the union is unfair distribution of income among members.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("direct", "simple", "principal", "best"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary — Synonyms",
        explanation = "'principal' means primary, chief, or main.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q106",
        prompt = "106. Vocabulary (Substitution) — The *disagreement* between the warring parties should be solved amicably.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("dispute", "hatred", "contempt", "assault"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary — Synonyms",
        explanation = "'dispute' directly means an argument, conflict, or disagreement.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q107",
        prompt = "107. Vocabulary (Substitution) — There is a *huge* increase in the number of newly set up educational institutions during the last thirty years.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("massive", "bulky", "comprehensive", "progressive"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary — Synonyms",
        explanation = "'massive' is the closest synonym for 'huge' in scale or quantity.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q108",
        prompt = "108. Vocabulary (Substitution) — We cannot be talking about *failure* of plans every year. Where and when did you succeed?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("impracticality", "shallowness", "weakness", "miscarriage"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary — Synonyms",
        explanation = "In formal usage, 'miscarriage' of plans means the failure or unsuccessful outcome of a scheme or plan.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q109",
        prompt = "109. Vocabulary (Substitution) — Most of us are not *modest* enough to learn from others. We always think we are the best.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("humble", "inferior", "submissive", "polite"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary — Synonyms",
        explanation = "'humble' matches 'modest' (not boastful or overly proud).",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q110",
        prompt = "110. Vocabulary (Substitution) — When we take an entrance examination like this, the results are almost always *dual*. So, we have to work hard to be in the pass group and avert the fail one.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("binary", "both", "teamed", "paired"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary — Synonyms",
        explanation = "'binary' means consisting of two parts/outcomes (pass vs. fail), matching 'dual'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q111",
        prompt = "111. Vocabulary (Substitution) — The war between Russia and Ukraine cannot be solved through discussion by both countries only. It needs *joint* negotiations among groups with vested interest.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("common", "popular", "multisectoral", "multilateral"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary — Synonyms",
        explanation = "Negotiations involving multiple nations or stakeholder groups beyond two parties are 'multilateral'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q112",
        prompt = "112. Vocabulary (Substitution) — If we cannot *eliminate* malaria, we are going to pay dearly.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("fight", "remove", "eradicate", "dismiss"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary — Synonyms",
        explanation = "'eradicate' means to completely wipe out or eliminate a disease.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q113",
        prompt = "113. Vocabulary (Completion) — Teachers should _______________ the attitude of honesty and integrity in the minds of their learners.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("cultivate", "inflict", "consolidate", "impart"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary — Sentence Completion",
        explanation = "'cultivate' an attitude or habit in learners' minds means carefully fostering and developing it.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q114",
        prompt = "114. Vocabulary (Completion) — It is _______________ that he committed suicide. They said he was a very successful politician.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("apparent", "vivid", "incredible", "unjust"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary — Sentence Completion",
        explanation = "'incredible' (unbelievable / shocking) contrasts with the report that he was highly successful.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q115",
        prompt = "115. Vocabulary (Completion) — We will need to _______________ what they are doing and how they are doing it so as to give our testimonies.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("visualize", "observe", "overhear", "report"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary — Sentence Completion",
        explanation = "Eyewitness testimonies require carefully watching ('observing') both what is done and how it is done.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q116",
        prompt = "116. Vocabulary (Completion) — If we are not able to _______________ ideas accurately, misunderstandings would naturally crop up.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("enunciate", "inform", "propagate", "communicate"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary — Sentence Completion",
        explanation = "'communicate ideas accurately' is the exact collocation addressing mutual understanding.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q117",
        prompt = "117. Vocabulary (Completion) — We all need to work hard to reverse the ongoing moral _______________ in this country and breathe life into it.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("challenge", "decay", "plunge", "state"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary — Sentence Completion",
        explanation = "'moral decay' is the standard collocation describing declining ethical standards.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q118",
        prompt = "118. Vocabulary (Completion) — That twenty of their friends died in a crash came to everybody as a _______________ and they didn't know what to do.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("worry", "shock", "calamity", "chance"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary — Sentence Completion",
        explanation = "'came as a shock' is the natural idiom for sudden devastating news.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q119",
        prompt = "119. Vocabulary (Completion) — What all the police could find were _______________ of glasses from the building but further investigation might reveal the group behind such a heinous move.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("signs", "parts", "fragments", "evidences"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary — Sentence Completion",
        explanation = "Broken shards of glass at a blast or break-in scene are called 'fragments'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q120",
        prompt = "120. Vocabulary (Completion) — As the company is new, we will need to produce some kind of _______________ to be distributed to the community around.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("poster", "notice", "newspaper", "leaflet"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary — Sentence Completion",
        explanation = "A printed informational flyer handed out directly to residents is a 'leaflet'.",
    ),
    ExamQuestion(
        id = "ee2015_nat_eng_q121",
        prompt = "121. Had the meteorology department issued the flood warning earlier, the farmers along the Awash basin __________ their harvest.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("will save", "would save", "would have saved", "had saved"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Grammar • Third Conditional",
        explanation = "Inverted third conditional ('Had + subject + past participle') takes 'would have + past participle' in the main clause.",
    ),
)
