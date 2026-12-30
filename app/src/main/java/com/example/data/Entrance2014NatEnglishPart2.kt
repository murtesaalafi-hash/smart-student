package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — English (Natural Science)
 * Subject Code: 01 | Booklet Code: 028 | Questions 61 – 120
 * (Item 60 was omitted from the scanned booklet; official item numbers are preserved.)
 */
fun createEntrance2014NatEnglishPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_eng_q61",
        prompt = "61. We need additional fuel to keep the machine in MOTION, or it will stop suddenly. Choose the best substitute for MOTION:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("effect", "control", "movement", "travel"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary Substitution",
        explanation = "'In motion' means actively moving—best replaced by 'movement'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q62",
        prompt = "62. The police are still looking for the MURDERER who fatally shot three people and disappeared. Choose the best substitute for MURDERER:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("contender", "killer", "burglar", "loser"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary Substitution",
        explanation = "A murderer who commits fatal shooting is a killer.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q63",
        prompt = "63. His JOB is to guide invited guests to their seats in the hall. Choose the best substitute for JOB:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("attention", "responsibility", "focus", "position"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary Substitution",
        explanation = "Here 'job' means assigned duty or responsibility.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q64",
        prompt = "64. The patient who was in an accident remained IMMOBILE on the stretcher for about two hours. Choose the best substitute for IMMOBILE:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("helpless", "restless", "motionless", "hopeless"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary Substitution",
        explanation = "Immobile means unable to move or completely motionless.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q65",
        prompt = "65. A father, a mother and children who live together MAKE UP a family. Choose the best substitute for MAKE UP:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("form", "start", "conserve", "join"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Phrasal Verbs",
        explanation = "To 'make up' a group means to constitute or form it.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q66",
        prompt = "66. They wasted some time at the beginning and now they are under PRESSURE to complete the work in the time given. Choose the best substitute for PRESSURE:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("tension", "struggle", "fever", "strength"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary Substitution",
        explanation = "Being under deadline pressure corresponds to stress or tension.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q67",
        prompt = "67. The man says that he can beat anybody in a fight, but actually he is a COWARDLY bully. Choose the best substitute for COWARDLY:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("brave", "confident", "dishonest", "timid"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary Substitution",
        explanation = "Cowardly means lacking courage or timid.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q68",
        prompt = "68. The police should HEIGHTEN the awareness of the community in order to put the rising criminal acts under control. Choose the best substitute for HEIGHTEN:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("legalize", "realize", "materialize", "raise"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary Substitution",
        explanation = "To heighten public awareness means to raise or increase it.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q69",
        prompt = "69. At the meeting, the Chairman allowed _____ of opinions for participation.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("description", "perception", "instability", "diversity"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary Completion",
        explanation = "'Diversity of opinions' welcomes varied viewpoints to encourage broad participation.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q70",
        prompt = "70. The government _____ a new program which will help to solve the problem of over flooding during the rainy season.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("reflected", "advanced", "launched", "admitted"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary Completion",
        explanation = "New initiatives and programs are officially 'launched'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q71",
        prompt = "71. My friend took out a _____ from a bank to buy a house, but he could not pay it back in time.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("profit", "saving", "payment", "loan"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary Completion",
        explanation = "Money borrowed from a bank to be repaid over time is a 'loan'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q72",
        prompt = "72. The newly married couple has just gone to Hawassa for their _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("honeymoon", "tour", "visit", "lifestyle"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary Completion",
        explanation = "A trip taken by a newly married couple is called a 'honeymoon'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q73",
        prompt = "73. Although we are facing many problems at present, we should not be _____ because I am sure that things will become better in the future.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("pessimistic", "hopeful", "optimistic", "ridiculous"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary Completion",
        explanation = "Belief that the future will improve urges us not to be 'pessimistic' (expecting the worst).",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q74",
        prompt = "74. The leader of the party will soon _____ that his party has won the recent national election.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("boast", "lead", "declare", "advance"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary Completion",
        explanation = "'Declare' takes a that-clause to announce an official election outcome.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q75",
        prompt = "75. The scene of the plane crash where all the passengers on board the plane lost their lives was really _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("gigantic", "terrifying", "boring", "exhausting"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary Completion",
        explanation = "A fatal crash scene evokes horror and fear—'terrifying'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q76",
        prompt = "76. I do not need to _____ the mobile numbers of my contacts because I have them all on my mobile phone.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("embrace", "memorise", "illicit", "familiarise"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary Completion",
        explanation = "Storing phone numbers electronically removes the need to memorize them by heart.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q77",
        prompt = "77. Put the words in the right order: read / notes / you / to / the / must / your / test / do",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "You must read your notes to do the test.",
            "You must do read the test notes to your.",
            "The test notes to read you must your do.",
            "Read notes must to your do the test you.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Word Order",
        explanation = "Subject ('You') + modal + verb ('must read') + object ('your notes') + purpose infinitive ('to do the test').",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q78",
        prompt = "78. Put the words in the right order: they / home / are / today / early / coming",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Coming are they early today home?",
            "Are coming early home today they?",
            "Are they coming home early today?",
            "They are coming early home today?",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Word Order",
        explanation = "Interrogative auxiliary inversion: 'Are they coming home early today?'",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q79",
        prompt = "79. Put the words in the right order: if / they / have / us / phoned / we / joined / them / had / would",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "We have if would them us had they joined phoned.",
            "They would joined them have phoned if had we us.",
            "If phoned them would they joined us have we had.",
            "They would have joined us if we had phoned them.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Word Order",
        explanation = "Well-formed Third Conditional: 'They would have joined us if we had phoned them.'",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q80",
        prompt = "80. Choose the word with the CORRECT spelling:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("playright", "courageous", "approch", "imature"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Spelling",
        explanation = "'Courageous' is spelled correctly (others should be playwright, approach, immature).",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q81",
        prompt = "81. Choose the word with the CORRECT spelling:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("lisence", "accomodate", "simultaneously", "forcast"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Spelling",
        explanation = "'Simultaneously' is spelled correctly (others: licence/license, accommodate, forecast).",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q82",
        prompt = "82. Choose the sentence written with correct punctuation and capitalization:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "We are going to guba to see the great renaissance Dam In September.",
            "We are going to guba to see the Great Renaissance Dam in september.",
            "We are going to Guba to see the Great Renaissance Dam in September.",
            "We are going to Guba to see the great renaissance dam in september.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Capitalization & Punctuation",
        explanation = "Proper nouns ('Guba', 'Great Renaissance Dam', 'September') are capitalized while preposition 'in' stays lowercase.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q83",
        prompt = "83. Choose the sentence written with correct punctuation and capitalization:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The teacher said, \"Answer the questions in complete sentences.\"",
            "The teacher said, Answer the questions in complete sentences.",
            "The teacher said answer the questions in complete sentences.",
            "The teacher said, \"answer the questions in complete sentences.\"",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Punctuation & Direct Speech",
        explanation = "Direct speech takes a comma after the reporting verb, quotation marks, and a capital first letter ('Answer...').",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q84",
        prompt = "84. Choose the sentence written with correct punctuation:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "He wanted to find out how the accident occurred?",
            "He wanted to find out how the accident occurred.",
            "He wanted to find out how the accident occurred!",
            "He wanted to find out how the accident occurred",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Punctuation",
        explanation = "An indirect embedded question ('He wanted to find out how...') is a declarative statement ending with a period.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q85",
        prompt = "85. Choose the sentence written with correct punctuation:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "She went to the shop and bought, a kilo of sugar, a litre of milk, a kilo of bananas and some vegetables.",
            "She went to the shop and bought, a kilo of sugar a litre of milk a kilo of bananas and some vegetables.",
            "She went to the shop and bought a kilo of sugar a litre of milk a kilo of bananas and some vegetables.",
            "She went to the shop and bought a kilo of sugar, a litre of milk, a kilo of bananas and some vegetables.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Comma Usage",
        explanation = "Do not place a comma directly after a transitive verb ('bought'); use commas only to separate the list items.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q86",
        prompt = "86. Choose the topic sentence of the paragraph describing why the writer's father is in excellent health:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In short, my father is in a better shape than some of his children.",
            "First, he is very healthy because he has stopped smoking cigarettes.",
            "There are several reasons why my father is in excellent health condition.",
            "He quit smoking because whenever he climbed stairs, he would stop several times on his way and cough loudly.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = "Paragraph (Q86): Mentions first reason (stopped smoking), second (stopped unhealthy food), third (swims three times a week), concluding that the father is in better shape than his children.",
        topicTag = "Paragraph Writing",
        explanation = "'There are several reasons why my father is in excellent health condition' introduces the controlling idea supported by all three reasons.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q87",
        prompt = "87. Choose the topic sentence of the paragraph arguing that climate policy and battery advances will replace gas cars:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Electric cars are the future in the automobile industry.",
            "As climate change gets worse, governments are going to start limiting the number of gasoline cars being produced.",
            "Eventually most gas powered cars will be replaced by electric cars.",
            "The cost of gas will continue to rise, which will make it harder for people to afford to run gas powered cars.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = "Paragraph (Q87): Opens with a general claim about electric cars shaping automotive history, then lists climate policies, rising gas prices, and better batteries.",
        topicTag = "Paragraph Writing",
        explanation = "'Electric cars are the future in the automobile industry' is the overarching opening topic sentence unified by the supporting details.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q88",
        prompt = "88. Which of the following is an appropriate opening salutation in an informal letter?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Dear Dr. Jemal", "Dear Mr. Samuel", "Dear Mrs. Tsehay", "Dear Sarah,"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Letter Writing",
        explanation = "Informal letters to friends or family address the recipient casually by first name ('Dear Sarah,') rather than formal titles.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q89",
        prompt = "89. The sentence, 'I'm extremely delighted to hear that you are going to join the University next year' is possibly taken from",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the body of a formal letter",
            "the end of a formal letter",
            "the beginning of an informal letter",
            "the closing remarks of an informal letter",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Letter Writing",
        explanation = "A contraction ('I'm') reacting warmly to personal news typically opens the greeting/first paragraph of an informal letter.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q90",
        prompt = "90. The sender's address in an informal letter appears",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("near the right margin", "near the left margin", "below the closing salutation", "below the date"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Letter Writing",
        explanation = "In conventional informal letter formatting taught in Ethiopian secondary schools, the sender's address sits in the top-right corner near the right margin.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q91",
        prompt = "91. Arrange sentences a–d into a coherent paragraph:\na. One problem in relation to city buses is that a bus that should arrive at 7:30 in the morning may not arrive until 8:00 or later.\nb. Unfortunately, many people are often late for work or miss important appointments.\nc. Poor public transportation system is a big problem in our city.\nd. Moreover, bus drivers often pass up groups of people waiting for the bus at the bus stops.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("a b c d", "c a d b", "b c d a", "a c d b"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Paragraph Coherence",
        explanation = "c introduces the topic, a gives problem 1 ('One problem...'), d adds problem 2 ('Moreover...'), and b concludes with the result ('Unfortunately...').",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q92",
        prompt = "92. Arrange sentences a–d into a coherent paragraph:\na. At the beginning, my elder sister used to go to gymnastics lessons and showed me how to do some gymnastics when she practiced at home.\nb. Now, I take part in gymnastics practice every Saturday.\nc. Thus, gymnastics is very special to me, especially because it is something I share with my sister.\nd. I started gymnastics when I was six years old and it has been my favourite hobby since then.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("d b a c", "b c d a", "a d c b", "d a b c"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Paragraph Coherence",
        explanation = "Chronological sequence: d (started at age 6) → a (at the beginning) → b (now) → c (thus/conclusion).",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q93",
        prompt = "93. Arrange sentences a–d into a coherent paragraph:\na. Similarly, smoking is linked to other lung diseases such as bronchitis.\nb. The link between smoking and cancer is well known.\nc. Furthermore, there is substantial research evidence that even passive smoking can have long term effects on health.\nd. In addition to lung diseases, smokers have a greater risk of heart disease later in life.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("a c d b", "b d c a", "b a d c", "c a b d"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Paragraph Coherence",
        explanation = "b introduces cancer → a adds similar lung diseases ('Similarly...') → d expands from lung diseases to heart disease ('In addition to lung diseases...') → c concludes with passive smoking ('Furthermore...').",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q94",
        prompt = "94. Arrange sentences a–d into a coherent paragraph:\na. Some people move to find better jobs.\nb. Others want to move to a place with a lower cost of living.\nc. There are many reasons why people go to other places to live.\nd. Still others want to move to a place with less crime.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("c a b d", "a d b c", "d a b c", "a b d c"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Paragraph Coherence",
        explanation = "c states the topic sentence ('many reasons'), followed cleanly by 'Some...' (a), 'Others...' (b), and 'Still others...' (d).",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q95",
        prompt = "95. Miriam: What sort of films do you like to watch during your free time?\nSara: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I sometimes watch science fiction but I love romantic films.",
            "Films are a good pass-time entertainment.",
            "My favourite actress is Mulualem.",
            "I haven't watched any films for a couple of weeks.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Answering 'What sort of films do you like' directly names film genres ('science fiction' and 'romantic films').",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q96",
        prompt = "96. Teacher: _____\nStudent: Earthquake is one type of natural disaster.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Where do natural disasters occur?",
            "What do you mean by natural disaster?",
            "Give an example of a natural disaster.",
            "When do natural disasters occur in Ethiopia?",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Stating 'Earthquake is one type...' directly satisfies the request 'Give an example of a natural disaster.'",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q97",
        prompt = "97. Tariku: _____\nBarnabas: I think that is what we need in order to get rid of poverty.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "There are a lot of challenges that our country is facing.",
            "We must prevent conflicts and live together peacefully.",
            "I do not understand why some people like to cause trouble to others.",
            "Many young people are in need of jobs.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "'That is what we need' refers to a positive proposed action—preventing conflicts and living peacefully.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q98",
        prompt = "98. Seifu: Surely, the internet is not a perfect invention.\nBiruk: What do you mean?\nSeifu: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "To put it another way, it has many shortcomings.",
            "Using the internet speeds up our work.",
            "If you want, I can show you how to use it.",
            "The internet is the art of technology.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "'To put it another way, it has many shortcomings' directly clarifies 'not a perfect invention'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q99",
        prompt = "99. Father: Please let me know that you have arrived there safely.\nDaughter: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I will call you as soon as I reach there.",
            "I'm sure I will enjoy my flight.",
            "I am sure we will be there by this time tomorrow.",
            "It is going to be a long journey.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Promising to call upon arrival directly responds to the father's request to let him know.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q100",
        prompt = "100. Daughter: Are you ready, Mum?\nMother: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Yes, we will ready to buy a lot of things.",
            "No, there is no one else coming.",
            "Yes, I am coming.",
            "What are you doing there?",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "'Yes, I am coming' is the natural grammatical response to 'Are you ready, Mum?'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q101",
        prompt = "101. Gadissa: I'm very much in need of money but I don't know who I can ask.\nGemechu: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I asked my elder brother to give me some money but he refused.",
            "Why do you need the money?",
            "Our father might give you some if you ask him.",
            "I think we need to save some of the money that we earn every month.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Suggesting 'Our father might give you some' directly answers 'I don't know who I can ask.'",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q102",
        prompt = "102. Journalist: Do you think there is enough fish for you to catch every day in this lake?\nFisherman: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The lake is home to different kinds of fish and other aquatic animals.",
            "My livelihood depends on fishing, and I love fishing more than anything else.",
            "Most of us who live around here do fishing both for food and sport.",
            "There are more fishermen nowadays and there aren't enough for everyone.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Only option D directly addresses whether there is enough fish in the lake ('there aren't enough for everyone').",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q103",
        prompt = "103. Aman: Talking on the mobile phone is not free from problems.\nAbdul: How?\nAman: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "There may be sudden connection problem.",
            "Smart phones are expensive for many people.",
            "Everybody has a mobile phone these days.",
            "I don't pick up the phone if I don't want to.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Sudden connection drops explain a problem encountered while talking on a phone.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q104",
        prompt = "104. Dinku: Traffic accidents continue to be real problems in this city.\nFikru: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The new roads that are being built in different parts of the city are very wide.",
            "Many people use buses because they are cheaper.",
            "The population of the city is growing fast and the city is expanding in all directions.",
            "Both drivers and pedestrians must be much more careful on the road.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Urging greater caution from both drivers and pedestrians directly responds to concern over rising traffic accidents.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q105",
        prompt = "105. Farmer 1: Why are we not able to get enough crops from the land recently?\nFarmer 2: It is because we have been farming the land for many years without making any changes on it.\nFarmer 3: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "We should continue to work as hard as we used to.",
            "We always work very hard but we do not produce enough.",
            "We may not even feed our families.",
            "Plus the fact that we have never used fertilizers is another cause.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Farmer 3 adds another reason ('another cause') building naturally on Farmer 2's explanation.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q106",
        prompt = "106. Mubarak: _____\nSemir: In my case, there were more primary school teachers than in the secondary school.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The teachers in my primary school were more helpful than those in my secondary school.",
            "The number of teachers in my secondary school was greater than those in my primary school.",
            "There are many differences between primary and secondary school teachers.",
            "There were many more female teachers than male teachers in my primary school.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Semir replies 'In my case, there were more primary...', directly contrasting Mubarak's statement that secondary teachers outnumbered primary teachers.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q107",
        prompt = "107. Father: _____\nSon: But Dad, I have agreed to study with my friends on Saturday.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The weekend is approaching, and you must be looking forward to it.",
            "What are you going to do next Saturday?",
            "You know that your grandmother loves you very much and talks about you always.",
            "I have decided that you will go and visit your grandmother on Saturday.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "The son's objection ('But Dad, I have agreed... on Saturday') responds to the father announcing a Saturday plan for him.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q108",
        prompt = "108. Fikirte: _____\nHilina: I am your friend and I am always ready to do anything that makes you happy.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "If you like me, you will go to my parents' house with me tomorrow.",
            "Is there anything I can do for you?",
            "I have some good news to share with you, but don't be in a hurry.",
            "Can you guess what I want to do for you?",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Fikirte appeals to their friendship ('If you like me, you will go...'), prompting Hilina's reassuring pledge of friendship.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q109",
        prompt = "109. Garoma: _____\nAlambo: I am against all kinds of discrimination.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "People with disability could be moderate.",
            "Disability should not be a reason for discrimination.",
            "There are people with disability all over the world.",
            "When did you first hear about discrimination?",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Garoma's principle opposing discrimination against disability aligns seamlessly with Alambo broadening it to 'all kinds of discrimination'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q110",
        prompt = "110. Chairperson: Let us discuss how inflation in our country is affecting our work.\nParticipant: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "There is inflation all over the world and there is a need for global solution to control it.",
            "I think inflation is difficult to control.",
            "Excuse me for interrupting but we should first discuss the problems in our organization.",
            "There is no doubt that inflation affects the lives of our citizens in many ways.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Acknowledging inflation's broad domestic impact stays constructively focused on the Chairperson's agenda item.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q111",
        prompt = "111. Fekadu: Which radio station do you listen to?\nAlemu: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I didn't listen to any radio programmes these last two days.",
            "These days there are many radio programmes to listen to.",
            "Radio Fana programmes are my favourite.",
            "I am not sure how many radio programmes there are at present.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Naming a specific station ('Radio Fana') directly answers 'Which radio station...?'",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q112",
        prompt = "112. Tesfu: I think we are going to face serious social problems in our city.\nBereket: How?\nTesfu: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "All of us have a responsibility to tackle our social problems.",
            "To give you an idea, there are too many unemployed young people in the city.",
            "The solution to our problems is for us to sit together and work towards a common goal.",
            "The administration is doing its best to create jobs to reduce the number of unemployed people.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Providing a concrete illustration ('To give you an idea, there are too many unemployed young people...') directly answers 'How?'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q113",
        prompt = "113. Ahmed: I was very hungry and actually ate a lot at lunch time.\nMuhaba: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "They say hunger is the best sauce.",
            "Food has become expensive recently.",
            "I and my best friend eat lunch together frequently.",
            "I usually can't find a good place to eat.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "The proverb 'Hunger is the best sauce' directly comments on eating heartily when very hungry.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q114",
        prompt = "114. Foreigner: _____\nWolde: Oh, sorry, I don't know. I don't live in this part of the city.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Can you tell me where the Capital Hotel is?",
            "Excuse me. Do you live near here, if I may ask?",
            "Can I talk to you for a minute, please?",
            "How long have you been living here?",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Wolde apologizes ('Oh, sorry, I don't know') before explaining he isn't from the neighborhood—the direct response to asking directions to a hotel.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q115",
        prompt = "115. The Chairman: People who live in this Wereda face a lot of problems.\nParticipant: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The awful thing is nobody seems to be concerned about solving any of their problems.",
            "The population of this Wereda are hardworking.",
            "I feel that it is not the best way of problem solving like this in the future, Mr. Chairman.",
            "The people of this Wereda have respect for one another.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Following up on the residents' many problems by lamenting lack of concern continues the topic naturally.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q116",
        prompt = "116. Student: I am sorry but I haven't understood your last point.\nTeacher: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I don't think you understand.",
            "You will have some point about it.",
            "Do you have any other questions?",
            "Ok. Let me rephrase what I just said.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Offering to rephrase clarifies the point when a student asks for clarification.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q117",
        prompt = "117. Temesgen: Modern health treatment has become far too expensive these days.\nDilamo: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "There are more medical doctors nowadays.",
            "I have no option but go to a traditional healer because the treatment is less expensive.",
            "If you cannot afford to pay you better stay at home.",
            "We need to get treatments when we become ill.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Choosing a less expensive traditional alternative directly responds to the high cost of modern medical care.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q118",
        prompt = "118. Duressa: Are you the eldest in your family?\nDemitu: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "My sister is older than me.",
            "My brothers are all older than me.",
            "I am the youngest of the children of my family.",
            "We are a large family with four children.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "'I am the youngest' clearly answers 'Are you the eldest?' by stating Demitu's exact birth-order position.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q119",
        prompt = "119. Bikila: Could you tell me where the Federal Ministry of Education building is?\nOlani: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Ministry of Education has many offices.",
            "It is at Arat Kilo, close to the Miazia 27 Monument.",
            "Why do you want to know the location?",
            "You mean the education bureau of Addis Ababa?",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "Giving the specific landmark location ('Arat Kilo, close to the Miazia 27 Monument') directly answers the direction question.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q120",
        prompt = "120. Sihan: How often do you read in the library?\nShewit: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The library is far from my dormitory.",
            "I don't like reading in the library.",
            "I spend most of my evenings reading in the library.",
            "I like reading at home.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Dialogue Completion",
        explanation = "'I spend most of my evenings reading in the library' directly answers 'How often...?'",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q121",
        prompt = "121. Hardly had the chemistry professor begun demonstrating the titration __________ the laboratory bell rang.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("than", "when", "since", "while"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Grammar • Correlative Inversion",
        explanation = "The negative inversion 'Hardly had + subject + past participle' pairs with 'when' ('No sooner... than').",
    ),
)

fun createEntrance2014NatEnglishQuestions(): List<ExamQuestion> =
    createEntrance2014NatEnglishPart1() + createEntrance2014NatEnglishPart2()
