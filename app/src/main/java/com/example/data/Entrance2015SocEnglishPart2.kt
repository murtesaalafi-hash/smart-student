package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val ENG_2015_SOC_PARA_110_CONTEXT =
    "Paragraph Context (Q110 — Mr. Solomon):\n" +
        "The narrator describes Mr. Solomon as the most dedicated teacher ever known for three major reasons: thorough lesson preparation, humor while teaching, and impartial/equal treatment of all students."

private const val ENG_2015_SOC_PARA_111_CONTEXT =
    "Paragraph Context (Q111 — Sharing Household Chores):\n" +
        "Sharing household chores between husband and wife is presented as a necessity today: parents model cooperation for children, modern women share both workplace and home duties, and sharing the men's burden gives couples time for love and warmth."

/**
 * ESSLCE Hamlie 2015 E.C. / July 2023 G.C. — English (Social Science)
 * Subject Code: 01 | Booklet Code: 325 | Questions 61 – 119
 */
fun createEntrance2015SocEnglishPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_soc_eng_q61",
        prompt = "61. It was his endurance that __________ the famous athlete Haile Gebreselassie break over twenty five records in his middle and long distance running.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("let", "allowed", "makes", "made"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar • Causative Verbs",
        explanation = "'It was his endurance...' requires past tense, and causative 'made + object + bare infinitive (break)' correctly expresses cause ('allowed' needs 'to break').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q62",
        prompt = "62. In which of the following sentences does the order in which the adjectives have to appear look appropriate?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The short, thin person, with a pair of tattered jeans trousers, is Mr. Degu.",
            "The thin person, who is short, wearing a pair of jeans tattered trousers is Mr. Degu.",
            "The person, with a thin tattered jeans pair of trousers, who is short, is Mr. Degu.",
            "Mr. Degu, wearing a tattered pair of jeans trousers, which are thin and short is a person.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar • Adjective Order",
        explanation = "Size precedes shape/build ('short, thin person'), and age/condition precedes material/noun adjunct ('tattered jeans trousers').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q63",
        prompt = "63. By the time the thunder exploded through the heavy rain, every one of us became __________ of it and tumbled out of our bed.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("frightened", "afraid", "shocked", "trembled"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar • Adjective Prepositions",
        explanation = "The standard adjective collocation preceding 'of' to express fear is 'afraid of' ('shocked at/by', 'frightened by').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q64",
        prompt = "64. It was announced yesterday that there would be a staff meeting tomorrow at 9:00 am and we all have been urged that no one miss it. I think, we __________ attend.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("must", "do not have to", "have to", "should"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar • Modals of Advice",
        explanation = "Prefacing with 'I think,' expresses personal recommendation/advisability, naturally taking 'should.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q65",
        prompt = "65. Mr. Gole looks usually presentable with his dressing style. As an instance, the white shirts he casually wears make him __________ gorgeous.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("unlikely", "quiet", "quite", "verily"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar • Adverbs of Degree",
        explanation = "'Quite' is an adverb of degree modifying 'gorgeous' ('quiet' is an adjective meaning silent).",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q66",
        prompt = "66. The refugees from neighboring Somalia __________ temporarily at Dollo-Ado refugee camp for a few months.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "had been sheltering",
            "were sheltering",
            "are sheltering",
            "have been sheltering",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar • Present Perfect Continuous",
        explanation = "An ongoing temporary action stretching over a duration up to now ('for a few months') takes the present perfect continuous 'have been sheltering.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q67",
        prompt = "67. Last year at this time I __________ hard for the exam that I am taking right now.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("studied", "was studying", "had studied", "study"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar • Past Continuous",
        explanation = "'Last year at this time' points to an action in progress at a specific past moment, requiring the past continuous 'was studying.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q68",
        prompt = "68. Oh! The time is now just 3:00 pm and if you go now, you __________ her in her office.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("would meet", "might meet", "could meet", "will meet"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar • First Conditional",
        explanation = "Real present-future conditional ('if you go now') uses 'will + base verb' in the main clause.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q69",
        prompt = "69. I have visited several countries in my twenty years of tenure as a civil servant. Nonetheless, no country have I come across like Ethiopia which has __________ hospitable climate of all.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("the most", "the best", "the better", "the most better"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar • Superlatives",
        explanation = "'Hospitable' is a multi-syllable adjective whose superlative before 'of all' is formed with 'the most hospitable.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q70",
        prompt = "70. Ms. Adanech strictly warned her students that missing classes without having due reason will be costly. She is of the opinion that everybody __________ attend class regularly.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("has to", "should", "must", "needs to"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar • Modals of Obligation",
        explanation = "Ms. Adanech's strict warning reflects her own strong insistence ('She is of the opinion...'), which uses 'must.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q71",
        prompt = "71. It is now just 4:30 pm. Most likely, by now the exam __________ finalized.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("has been", "had been", "is being", "has"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar • Present Perfect Passive",
        explanation = "'By now' paired with the current time ('It is now 4:30 pm') takes present perfect passive 'has been finalized.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q72",
        prompt = "72. People who are promiscuous must know that they are in trouble. __________, what I want to advise them is that it is high time for them to drop such a bad habit.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("As", "So that", "Because", "So"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar • Discourse Transitions",
        explanation = "'So,' introduces the resulting advice following the statement that they are in trouble.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q73",
        prompt = "73. Zeineb had to leave the meeting early, __________ she had an already settled appointment with her physician.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("despite", "as", "in fact", "so long as"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar • Conjunctions of Reason",
        explanation = "'As' introduces the reason/cause explaining why Zeineb had to leave early.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q74",
        prompt = "74. __________ our economy is showing a tremendous progress, the fact that there are millions of citizens whose livelihood is below the doldrums of poverty compels us to accelerate our fight against destitution and wretchedness.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("However", "Despite of", "In spite of", "Despite"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar • Concession",
        explanation = "'Despite' and 'In spite of' require a noun phrase (not a full clause 'our economy is showing...'), and 'Despite of' is ungrammatical—leaving 'However.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q75",
        prompt = "75. I remember quite well what the anti-Apartheid icon Nelson Mandela once said \"__________ Africans are sinking, the rest of the world is letting them sink. When someone lets you sink, you must learn how to swim.\"",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("even though", "on the contrary", "while", "where as"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar • Contrast Clauses",
        explanation = "'While' expresses simultaneous contrast between two parallel clauses ('where as' is misspelled as two words).",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q76",
        prompt = "76. Ms. Letay __________ with the Ministry of Revenue for the last ten years.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("has been", "had been", "is", "was"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar • Present Perfect",
        explanation = "'For the last ten years' connects a past start to the present, requiring the present perfect 'has been.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q77",
        prompt = "77. Patient: Hi Madam, I would like to see the physician. Can you help me please?\nReceptionist: __________\nPatient: Yap. I am Terfasa.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Whom do you want please?",
            "Sorry! Can you tell me what his name is please?",
            "Excuse me, but can I have your name please?",
            "Sure, but would you sit for a moment please?",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative • Reception Dialogue",
        explanation = "Since the patient replies 'Yap. I am Terfasa,' the receptionist politely asked for the patient's name.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q78",
        prompt = "78. Zemzem: Do you have any idea as to why the yesterday's board of director's meeting was cancelled?\nDinato: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I am sorry. I don't know.",
            "I wish it had not been cancelled.",
            "It was not cancelled.",
            "Sorry, it should have been cancelled.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative • Polite Denial",
        explanation = "Responding politely to 'Do you have any idea why...?' when one does not know the reason is 'I am sorry. I don't know.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q79",
        prompt = "79. Ousman: What do you think could the reason be for the environmental degradation that we are witnessing these days?\nSaba: I think __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "such a disaster can be halted only through a concerted effort.",
            "this is due to human being's unnecessary intervention in the environment.",
            "drought and famine are its adverse consequences.",
            "environmental degradation is a serious reason for the prevalence of destitution.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative • Giving Causes",
        explanation = "Ousman asks for the reason/cause, which Saba directly supplies using 'this is due to...'.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q80",
        prompt = "80. School Principal: Dear teachers, what do you think should we do to help our students succeed in the upcoming National Exam?\nTeacher: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Personally, I would suggest that they be encouraged to study hard by their own only.",
            "I believe that it is not that difficult and helping our students is our moral obligation.",
            "Unless students are helped, it is less likely for the majority to succeed only by their own effort.",
            "Personally, I think we can help by providing those trainings on how to become self-regulated and self-directed learners.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative • Making Suggestions",
        explanation = "Only option D offers a concrete, constructive course of action ('by providing those trainings...') answering what teachers should do.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q81",
        prompt = "81. Firtuna: Did you attend the 12th anniversary of The Great Ethiopian Renaissance Dam, celebrated at Guba last April?\nVenus: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Oh, yes I was about to attend it",
            "I wish I had, but unfortunately, I was out of Ethiopia.",
            "I wish I have attended it, but couldn't make it because of personal reasons.",
            "Oh! Yes, I could have attended it.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative • Past Regret",
        explanation = "'I wish I had' correctly uses the past perfect to express regret about missing a past event, explained by being out of Ethiopia.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q82",
        prompt = "82. From the excerpts below A–D, identify the one stated in a FORMAL register:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Hi Samson! Are you okay?",
            "Yeah, I am okay. And you?",
            "Are you gonna to Friendship Park tomorrow?",
            "Good morning, Mr. Tsegaye. How are you today?",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative • Language Register",
        explanation = "'Good morning, Mr. Tsegaye. How are you today?' uses polite greeting, title ('Mr.'), and complete standard syntax appropriate for formal register.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q83",
        prompt = "83. Tadelech: Look over there! Is that part of the plane that got crashed at Bishoftu some years back?\nNejat: No, it can't be part of a plane. It __________.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "looks like part of a helicopter",
            "neither looks part of a plane",
            "looks like part of a helicopter either",
            "looks like part of a plane",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative • Deduction",
        explanation = "After ruling out a plane ('can't be part of a plane'), Nejat positively identifies what it resembles ('looks like part of a helicopter').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q84",
        prompt = "84. Physician: Your Blood Pressure is becoming a bit higher than what is known to be normal.\nPatient: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Dr. If you like me, I hope you will advise me on what to do and what not to do.",
            "I hope you will not ask me to stop sipping some alcoholic drinks.",
            "Some times this happens, and no doubt it will come to its normalcy after a few days.",
            "Had I known that I could have called and asked you for some piece of advice.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative • Seeking Advice",
        explanation = "Asking the doctor for guidance on lifestyle dos and don'ts is the appropriate, cooperative response.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q85",
        prompt = "85. Asmerom: I am now just 17, and ready to sit for this forthcoming National Exam.\nFereja: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "By this time next year, you may have joined grade 12.",
            "By the end of this year, you would have passed the exam and joined freshman.",
            "By the time you are 21 or so, you will graduate from a university.",
            "By the time you join university, you will have been only 18.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative • Future Milestone",
        explanation = "Since Asmerom is 17 taking Grade 12 National Exam, by university entry next year he will have reached only 18 ('will have been' correctly uses future perfect with 'By the time').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q86",
        prompt = "86. Ezra: When are you planning to marry this year or next year?\nSofia: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I am going to marry, whenever I get enough money.",
            "I will have got married next year",
            "I am going to have my marital ceremony whenever I give birth to my first child.",
            "I am going to marry unless I turn twenty five.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative • Future Plans",
        explanation = "Sofia directly addresses timing by explaining her marriage depends on saving enough money.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q87",
        prompt = "87. Andargachew: You are casually dressed. Your neck tie goes with your shirt. Where is it from?\nDilamo: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Thanks dear; it is from Turkey.",
            "Great. It is made from cotton.",
            "Wow, it is quite medium in size.",
            "Yes, It is lovely.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative • Accepting Compliments",
        explanation = "Dilamo politely thanks Andargachew for the compliment and answers the origin question ('from Turkey').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q88",
        prompt = "88. Estifanos: Sarah, what are you planning for the coming year?\nSarah: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Emm... I am starting my own Business.",
            "I am going to marry.",
            "I will be having my own small restaurant.",
            "I will have registered for my second degree.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative • Stating Plans",
        explanation = "Option A responds naturally to an open question about upcoming plans using a colloquial pause ('Emm...') and arranged future ('am starting my own business').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q89",
        prompt = "89. Dina: What you told me about the man, saying that 'he spent his life hitch hiking' is not clear.\nMuanech: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "let me rephrase what I just said. He spent his life asking for drivers give him a lift.",
            "Let me say that again. He spent his life hitch-hiking.",
            "In other words, he has never had even a bicycle. He rather prefers others to give him a ride.",
            "To make it clear, the man is best known for his being helpless.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative • Clarification & Rephrasing",
        explanation = "Because Dina asked for clarification, Muanech accurately rephrases 'hitch-hiking' as asking drivers for free lifts.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q90",
        prompt = "90. Interviewee: If in case I am employed, can you tell me about some of the issues which I should know beforehand about my job?\nInterviewer: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is totally unnecessary to ask about this issue now.",
            "The fact that you are raising such an issue is indeed very nice of you.",
            "Occasionally you would have to stay in office after 5 pm and this would require your commitment.",
            "What about yourself? Is there anything that you want us to know about you?",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative • Job Interview",
        explanation = "The interviewer directly informs the candidate about a practical job expectation (occasional overtime after 5 pm).",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q91",
        prompt = "91. Jemal: Where do you think Ethiopia will be within a decade when its giant water reservoir, The Great Renaissance Dam Project, becomes fully operational?\nGebretsadkan: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Ethiopia will have found itself being the water tower of East Africa.",
            "I wonder if this iconic project is finalized on time, it will make Ethiopia the economic power house of Africa.",
            "I am sure that the dam will be completed within a foreseeable future.",
            "I think Ethiopia will have faster water transport system thanks to this big dam.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative • Future Projection",
        explanation = "Option A properly answers 'Where do you think Ethiopia will be within a decade' using the grammatical future perfect 'will have found itself...'.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q92",
        prompt = "92. Molla: One of the disadvantages of staying unmarried is losing the love and comfort one may have to get from the marital bond. What else?\nMilkesa: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "On the other hand, being married is believed to have several advantages.",
            "In addition to providing with love and comfort, marriage helps someone to have peace.",
            "The other disadvantage of marriage is that it makes the two parties stay in it even after going disenchanted.",
            "The other disadvantage of staying out of marital wedlock is losing the social harmony that one may have to enjoy.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative • Adding Points",
        explanation = "Molla asks for another disadvantage of staying unmarried ('What else?'), which Milkesa directly adds in D.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q93",
        prompt = "93. Hailu: Do you know that in the Gikiyu clan, somewhere in the Southern Part of Africa, the female is the figure head of her family?\nAsia: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Believe it or not, I have never heard the presence of such a clan in Africa.",
            "Funnily enough there should be so many clans of such a type where female domination is rampant.",
            "It may sound strange, but no surprise this time that there appear to be many societies which are matriarchal.",
            "Do you know the Gikiyu? I had once the opportunity of visiting them.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative • Responding to Facts",
        explanation = "Option C responds smoothly and grammatically, acknowledging that matriarchal societies exist across regions.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q94",
        prompt = "94. Tourist: Can you tell me about the Ethiopian traditional costumes?\nLocal Ethiopian-guide: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Well, the traditional clothes are mostly made of cotton.",
            "Men and women usually dress in the same way.",
            "No, modern cloth is worn by the public during holidays.",
            "No traditional Ethiopian cloth is allowed to be worn by foreigners.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative • Giving Information",
        explanation = "Option A gives an accurate, informative answer about the material of traditional Ethiopian attire.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q95",
        prompt = "95. Interviewer: __________\nInterviewee: Given the employment opportunity, I want to be given scholarship opportunity having served for two years.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Would you mind telling me your position in your previous company?",
            "Can you tell me about your interests?",
            "Where would you like to be after ten years?",
            "Have you ever been given scholarship opportunities before?",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative • Interview Questions",
        explanation = "Asking about long-term career aspirations ('Where would you like to be...') prompts the interviewee's reply about wanting a scholarship after two years of service.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q96",
        prompt = "96. Venus: Have you ever been to Gambela, Melat?\nMelat: Not clear. I didn't get you.\nVenus: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Ok, let me say it louder.",
            "Is that clear?",
            "Let me put it another way.",
            "Please repeat that.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative • Managing Mishearing",
        explanation = "Since Melat did not hear/catch the simple question clearly, Venus offers to speak louder ('Ok, let me say it louder').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q97",
        prompt = "97. Kiflom: In terms of size, which one is bigger, the Aswan Dam or the Great Ethiopian Renaissance Dam?\nGach: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Aswan Dam is not as big as the Great Ethiopian Renaissance Dam.",
            "The Great Ethiopian Renaissance Dam is the biggest of all man made dams in Africa.",
            "The Great Ethiopian Renaissance Dam can consist of 74 billion cubic liters of water.",
            "The Great Ethiopian Renaissance Dam is as expensive as that of the Aswan Dam.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative • Comparisons",
        explanation = "Option A directly compares the size of the two dams asked about in Kiflom's question (note: GERD's reservoir is 74 billion cubic meters, not liters).",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q98",
        prompt = "98. Wario: I wish you could tell me as to what I should do to be a successful entrepreneur.\nUba: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Is it hard to be an entrepreneur?",
            "I would say that success cannot be achieved only through dreaming.",
            "To give you an idea, it is better to take part in life skills trainings.",
            "I strongly suggest that you become an employee only.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative • Giving Advice",
        explanation = "Uba offers actionable, constructive advice on attending life-skills trainings to build entrepreneurial capability.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q99",
        prompt = "99. Zuber: __________\nZebenay: Yes, I do, because that is the only way to pull us out from our deep seated poverty.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Do you think modernizing our Agriculture should be our priority in the future?",
            "Do you think it is possible that self-automated cars will litter the road of Addis Ababa?",
            "Would it be healthy to think of everything in terms of personal agenda?",
            "Are you of the opinion that cell phones are improving the lives of Ethiopians?",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative • Asking Opinions",
        explanation = "'Yes, I do' grammatically matches 'Do you think...' and 'pull us out from deep-seated poverty' points to modernizing agriculture.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q100",
        prompt = "100. Semira: Do you think technology-led economy will take the upper hand in Ethiopia?\nHuria: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I wish it had been like that, but the fact was totally different.",
            "There is a good chance for it to prevail, I think.",
            "Really? If so, we must be lucky.",
            "If so, Ethiopia will get the chance to liberalize its economy.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative • Expressing Likelihood",
        explanation = "'There is a good chance for it to prevail, I think' directly answers whether a technology-led economy will succeed.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q101",
        prompt = "101. Journalist: Can you tell me what happened to your country in recent times?\nAmbassador: Emm, there was coup d'état and __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the reason why my country was banned from AU's membership.",
            "the fact that it was banned from its AU membership.",
            "thanks to that it could have been suspended from its AU membership.",
            "for this reason, AU suspended my country from membership.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative • Cause & Effect",
        explanation = "After 'there was coup d'état and', only D forms a grammatically complete second main clause ('for this reason, AU suspended my country...').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q102",
        prompt = "102. Student: I was a bit sick. As a result, I missed the final exam.\nTeacher: __________",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Really? What are you doing now?",
            "These days, many students are not appearing for an exam.",
            "Even if that is so, you are expected to produce an evidence for it.",
            "Whether you like it or not you should have fallen ill.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative • Academic Policy",
        explanation = "Asking for supporting medical evidence ('produce an evidence for it') is the realistic, coherent response from a teacher.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q103",
        prompt = "103. Choose the alternative that is correctly punctuated and capitalized:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Ethiopia, Nigeria South Africa and Kenya are all members of the AU.",
            "Ethiopia Nigeria South Africa, and Kenya are all members of the AU.",
            "Ethiopia Nigeria South Africa, and Kenya, are all members of the AU.",
            "Ethiopia, Nigeria, South Africa and Kenya are all members of the AU.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Writing • Punctuation",
        explanation = "Items in a series of countries must be separated cleanly by commas between consecutive nouns ('Ethiopia, Nigeria, South Africa and Kenya').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q104",
        prompt = "104. Choose the alternative that is correctly punctuated and capitalized:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "My Grandson lives on Derartu Tulu Street.",
            "My Grandson lives on Derartu Tulu street.",
            "My grandson lives on Derartu Tulu Street.",
            "My grandson lives on Derartu Tulu street.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Writing • Capitalization",
        explanation = "Common noun 'grandson' stays lowercase, whereas the full proper street name 'Derartu Tulu Street' is capitalized.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q105",
        prompt = "105. Choose the alternative that is correctly punctuated and capitalized:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Fozan has left for Jimma; his sister has gone to Jigjiga.",
            "Fozan has left; for Jimma his sister has gone to Jigjiga.",
            "Fozan has left for; Jimma his sister has gone to Jigjiga.",
            "Fozan has left for Jimma his sister; has gone to Jigjiga.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Writing • Semicolons",
        explanation = "A semicolon joins two closely related independent clauses without a coordinating conjunction.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q106",
        prompt = "106. Choose the alternative that is correctly punctuated and capitalized:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The bridge on the river was constructed by the CB.R.C.",
            "The bridge on the river was built by the C.B.R.C.",
            "The bridge on the river was constructed by the CB.RC",
            "The bridge on the river was built by the CBRC.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Writing • Abbreviations",
        explanation = "When punctuating initialisms with periods, each initial letter must consistently receive a period ('C.B.R.C.').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q107",
        prompt = "107. Rearrange the jumbled words into a correct sentence:\non have finished assignment your working project you?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Have you finished working on your assignment project?",
            "Have you finished working your assignment on project?",
            "Have you finished your assignment project on working?",
            "Have you finished working on your project assignment?",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Writing • Word Order",
        explanation = "'Project' modifies 'assignment' ('your project assignment'), and 'working' collocates with 'on': 'Have you finished working on your project assignment?'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q108",
        prompt = "108. Rearrange the jumbled words into a correct sentence:\nwas who a theory scientist Big-Bang Stephen Hawkings the world the introduced prominent",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The prominent scientist who introduced a world to Big-Bang theory was Stephen Hawkings.",
            "Stephen Hawkings was a prominent scientist who introduced the world to the Big-Bang theory.",
            "The world scientist who introduced the Big-Bang theory was a prominent Stephen Hawkings.",
            "Stephen Hawkings introduced the world to a Big Bang theory who was a prominent scientist.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Writing • Word Order",
        explanation = "Using every prompt token cleanly produces: 'Stephen Hawkings was a prominent scientist who introduced the world to the Big-Bang theory.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q109",
        prompt = "109. Rearrange the jumbled words into a correct sentence:\nwere the is stage that it high she time on.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "She is on high time that it were the stage.",
            "It is the stage that she were on high time.",
            "She is on high time that were it the stage.",
            "It is high time that she were on the stage.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Writing • Word Order",
        explanation = "The idiomatic subjunctive structure is 'It is high time that + subject + were/past': 'It is high time that she were on the stage.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q110",
        prompt = "110. Choose the alternative that contains the best concluding idea for the paragraph about Mr. Solomon:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Clearly speaking, the fact that he is impartial; every one of us like him very much.",
            "No teacher has the qualities that match Mr. Solomon possesses.",
            "As a result, every one of us in our class wants to emulate him when we become teachers.",
            "To conclude, Mr. Solomon is greatly admired for his being the funniest teacher in class.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Writing • Paragraph Conclusion",
        explanation = "Options A and D reduce all three qualities to just one (and A has grammar flaws), B is ungrammatical, whereas C draws a holistic conclusion from all three traits.",
        contextPassage = ENG_2015_SOC_PARA_110_CONTEXT,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q111",
        prompt = "111. Choose the alternative that contains the best concluding idea for the paragraph about sharing household chores:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In a nutshell, the present unlike the past, requires men's dedication in easing the burden of their wives.",
            "Wrapping it up, a husband and wife are responsible for shaping their children's future.",
            "In conclusion, it can be said that as an apple does not fall far from its tree, so are children.",
            "As a whole, sharing family burden is the source of warmth and comfort for the children.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Writing • Paragraph Conclusion",
        explanation = "The paragraph emphasizes why modern husbands sharing household chores is indispensable, which option A directly summarizes.",
        contextPassage = ENG_2015_SOC_PARA_111_CONTEXT,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q112",
        prompt = "112. Choose the word which is written in CORRECT spelling:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("courageos", "opinionated", "desisive", "resilent"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Writing • Spelling",
        explanation = "'Opinionated' is spelled correctly; the others should be 'courageous,' 'decisive,' and 'resilient.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q113",
        prompt = "113. Choose the word which is written in CORRECT spelling:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Charismatic", "Agressive", "Participatry", "consultetive"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Writing • Spelling",
        explanation = "'Charismatic' (printed 'Charsmatic' in the original booklet) is the intended target word; the others misspell 'aggressive,' 'participatory,' and 'consultative.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q114",
        prompt = "114. In a formal letter which of the following could be optional?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The recipient's address",
            "The salutation line",
            "The date line",
            "The subject heading",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Writing • Formal Letter",
        explanation = "Sender/recipient addresses, date, and salutation are standard mandatory parts of a formal letter, whereas the subject line is optional.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q115",
        prompt = "115. If you happen to read a formal letter having a salutation which reads as \"Dear, Mrs. Fetiya,\" which one of the following could be the most appropriate closing?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Yours Sincerely", "Yours Truly", "Yours Faithfully", "Yours Obediently"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Writing • Formal Letter",
        explanation = "When a formal letter addresses the recipient by name ('Dear Mrs. Fetiya'), the matching complimentary close is 'Yours sincerely.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q116",
        prompt = "116. In a formal letter the recipient's address will be:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "below the sender's address.",
            "in the top right hand corner.",
            "at the bottom of the letter.",
            "below his or her name.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Writing • Formal Letter",
        explanation = "In standard formal letter layout, the inside (recipient's) address sits below the sender's address and the date.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q117",
        prompt = "117. Put sentences a–d in the correct order to make a complete paragraph:\na. Schooling requires fulfilling the basic materials for learning.\nb. There are some reasons for students to drop out of school.\nc. Sickness could be the other reason for students to take a leave of school.\nd. One reason can be economic related cause.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("d b c a", "a d c b", "b d a c", "c b a d"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Writing • Paragraph Coherence",
        explanation = "Topic sentence (b) introduces reasons for dropping out; (d) gives the economic reason, elaborated by (a), and (c) adds sickness as 'the other reason.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q118",
        prompt = "118. Put sentences a–d in the correct order to make a complete paragraph:\na. As a result, the organization has lost sight of it to think strategically.\nb. As most member states do not settle their contribution in time, it has also made it difficult to run its day to day activities.\nc. One of the challenges of the African Union is the different conflicts that are ravaging the continent these days.\nd. Since its establishment in 2001, the African Union has had to grapple with lots of challenges.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("c d b a", "d c b a", "c a d b", "b d c a"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Writing • Paragraph Coherence",
        explanation = "(d) introduces AU's many challenges since 2001 -> (c) specifies conflicts as one challenge -> (b) adds unpaid member contributions ('also') -> (a) states the consequence ('As a result').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q119",
        prompt = "119. Put sentences a–d in the correct order to make a complete paragraph:\na. Once you feel relevant, gather ample information about the company.\nb. Looking carefully at the vacancy and deciding whether you could fit in or not is to be your priority.\nc. This would help you imagine how your expertise can bear fruit to the hiring body.\nd. If you want to succeed in a job interview, observing the points hereafter is so much helpful.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("d b a c", "c d a b", "a d b c", "b d c a"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Writing • Paragraph Coherence",
        explanation = "(d) introduces interview tips ('the points hereafter') -> (b) names the first priority (checking fit) -> (a) links directly via 'Once you feel relevant' -> (c) gives the benefit ('This would help you...').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q120",
        prompt = "120. Neither the regional tourism bureau nor the local museum curators __________ responsible for the delayed heritage exhibition.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("is", "was", "were", "has been"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Grammar • Subject-Verb Agreement",
        explanation = "With 'neither... nor...', the verb agrees with the closer subject ('curators', plural), so 'were' is correct.",
    ),
)

fun createEntrance2015SocEnglishQuestions(): List<ExamQuestion> =
    createEntrance2015SocEnglishPart1() + createEntrance2015SocEnglishPart2()
