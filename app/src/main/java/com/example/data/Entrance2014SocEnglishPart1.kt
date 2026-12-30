package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val ENG_2014_SOC_PASSAGE_1_SUMMARY =
    "Reading Passage I Study Context (Paper Manufacturing & Recycling, Q45–54):\n" +
        "• Para 1: Paper mills traditionally polluted air and water; new technology lets many plants lower sulfur dioxide emissions (which mix with atmospheric moisture/nitrogen to form acid rain harming forests and lakes) by switching to cleaner-burning fuels and treating chemical effluents before discharge.\n" +
        "• Para 2: Beyond particles and chemicals, huge paper waste is a major problem (over 67 million tons used yearly in the U.S., mostly sent to sanitary landfills). Plain paper, corrugated cardboard, newspapers, and some food boxes are recyclable, whereas wax/cellophane-coated paper packaging, most junk mail, and glossy colored newspaper inserts are non-recyclable.\n" +
        "• Para 3–5: Recycled paper makes newspapers, egg cartons, bags, tissues, boxes, insulation, and roofing. Even recycling by-product 'sludge' can condition soil, line landfills, or burn for energy. Making recycled paper cuts air pollution up to 74% and water pollution up to 35% while using less water and fewer trees."

private const val ENG_2014_SOC_PASSAGE_2_SUMMARY =
    "Reading Passage II Study Context (Vegetarianism, Q55–64):\n" +
        "• Para 1–2: Human teeth evolved for tubers and seeds (foragers' teeth), and humans cannot gorge on meat and fast for days like true carnivores. Yet meat is concentrated, flavorful, and culturally central, making abstaining disheartening to many—though vegetarianism is gaining wider respect.\n" +
        "• Para 3: People choose vegetarianism for personal philosophy, local food availability, or religion (e.g., Ethiopian Orthodox fasting over 200 days/year; vegetarian Trappist monks who abhor taking life; Hindu and Buddhist non-harm principles).\n" +
        "• Para 4–5: Economic 'enforced vegetarianism' affects roughly 18% of people in parts of Africa and Asia (excluding China) where meat is unaffordable. Conversely, rising affluence in Europe and the West raised meat intake, making millions of 'voluntary vegetarians' motivated by ethics, efficiency, or health.\n" +
        "• Para 6: Veganism goes further, excluding all animal exploitation—replacing dairy, eggs, honey, wool, and leather with plant-based alternatives."

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — English (Social Science)
 * Subject Code: 01 | Booklet Code: 023 | Questions 1 – 60
 */
fun createEntrance2014SocEnglishPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_soc_eng_q01",
        prompt = "1. Where is the correct place to write the date in a formal letter?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "just before the recipient's address",
            "immediately after the sender's address",
            "on the same line as the sender's address",
            "immediately before the sender's address",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Writing • Formal Letter",
        explanation = "In standard formal letter layout, the date is placed directly below (immediately after) the sender's address and before the recipient's address.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q02",
        prompt = "2. When you write a formal letter, where would you write your address and contact details?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In the Receiver's Address",
            "In the Salutation",
            "In the Sender's Address",
            "In the Complimentary Closure",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Writing • Formal Letter",
        explanation = "Your own mailing address and contact details belong in the Sender's Address section at the top of the letter.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q03",
        prompt = "3. Where would you write a request for an action in the format of a formal letter?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "in the Body of the letter",
            "in the Subject line",
            "in the Complementary closure",
            "in the Salutation",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Writing • Formal Letter",
        explanation = "Detailed requests for specific action, explanations, and closing calls to action are written inside the Body of the formal letter.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q04",
        prompt = "4. \"Transportation plays a critical role in the livability of a community. Access to transportation increases people's ability to access recreation, entertainment, and other activities that promote community engagement. Efficient and affordable transportation ensure that people can obtain services and participate in public life. Participation in public life increases the economic growth of a community.\" Identify the main idea:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Access to affordable transportation increases a community's participation in public life.",
            "When people obtain services, their economic growth is ensured.",
            "Access to recreation ensures the economic growth of a community.",
            "Participation in public life makes transportation affordable.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Paragraph Comprehension",
        explanation = "The paragraph emphasizes how accessible, efficient, and affordable transportation enables people to engage in community services, recreation, and public life.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q05",
        prompt = "5. \"Education is fundamental to development and growth. The human mind makes possible all development achievements. Advances in health, agricultural and public administration are a few examples of development achievements. There is no better tool than education for countries to achieve these development goals.\" Identify the main idea:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The human mind is a better tool for advanced education.",
            "Advance in agriculture is fundamental to a country's development.",
            "Education is the basis of all aspects of development and growth.",
            "Advances in health is possible due to fair public administration.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Paragraph Comprehension",
        explanation = "The topic sentence and conclusion establish that education underpins every sphere of national growth and development.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q06",
        prompt = "6. Order sentences a–d into a coherent paragraph:\na. You can use it to talk with your friends or family, for example.\nb. A mobile phone is a very useful device to get connected with others.\nc. A mobile phone call can be made in so many ways.\nd. These days, everyone has a mobile phone.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("b   d   a   c", "c   a   b   d", "d   c   a   b", "a   d   b   c"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Paragraph Coherence",
        explanation = "Sentence (b) introduces the mobile phone as a connectivity tool, (d) notes how widespread it is, (a) gives an example of calling friends/family, and (c) elaborates on making calls.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q07",
        prompt = "7. Order sentences a–d into a coherent paragraph:\na. The first thing you need is egg.\nb. Omelet is one of my most favorite food items.\nc. It is one of the easiest things to do in the kitchen.\nd. Today, I will show you how to make an omelet.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("d   c   a   b", "c   a   d   b", "b   c   d   a", "b   d   c   a"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Paragraph Coherence",
        explanation = "(b) introduces the omelet, (c) explains why it is easy, (d) announces the how-to demonstration, and (a) begins step one with eggs.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q08",
        prompt = "8. Order sentences a–d into a coherent paragraph:\na. Schools help us to be consistent, punctual, and obedient.\nb. In short, we learn how to be better people in schools.\nc. For example, we learn how to read and write in schools.\nd. School is the place where we learn new things.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("b   d   c   a", "d   c   a   b", "c   a   d   b", "d   b   a   c"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Paragraph Coherence",
        explanation = "(d) defines school broadly, (c) gives examples of learning, (a) adds character habits, and (b) closes with 'In short...'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q09",
        prompt = "9. Order sentences a–d into a coherent paragraph:\na. They make their home in buildings, gardens, etc.\nb. Ants are found everywhere in the world.\nc. In the summer, ants collect food for the winter season.\nd. They are very hardworking insects.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("b   a   c   d", "d   a   c   b", "c   b   a   d", "b   d   a   c"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Paragraph Coherence",
        explanation = "(b) introduces ants globally, (a) specifies where they build homes, (c) describes their summer food gathering, and (d) summarizes them as hardworking insects.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q10",
        prompt = "10. Choose the sentence with correct punctuation and capitalization:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is difficult for students to make changes in essays written by hand:",
            "It is difficult for students to make changes in essays written by hand.",
            "It is difficult for students to make changes in essays written by hand,",
            "It is difficult for students to make changes in essays written by hand!",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Punctuation & Capitalization",
        explanation = "A simple declarative statement ends with a single period (full stop).",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q11",
        prompt = "11. Choose the sentence with correct punctuation and capitalization:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Both Addis Ababa and Dire-Dawa have become exciting cities for living.",
            "Both Addis Ababa and dire-Dawa have become exciting cities for living.",
            "Both addis Ababa and Dire-Dawa have become exciting cities for living.",
            "Both Addis Ababa and Dire-dawa have become exciting cities for living.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Punctuation & Capitalization",
        explanation = "Proper city names ('Addis Ababa' and 'Dire-Dawa') capitalize all main name components.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q12",
        prompt = "12. Choose the sentence with correct punctuation and capitalization:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "\"I thought she knew the answer,\" he said, \"but she didn't.\"",
            "\"I thought she knew the answer,\" he said, \"but she didn't\".",
            "\"I thought she knew the answer, he said, \"but she didn't.\"",
            "\"I thought she knew the answer \" he said, \"but she didn't.\"",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Punctuation & Capitalization",
        explanation = "In split direct speech, commas and periods belong inside the closing quotation marks.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q13",
        prompt = "13. Choose the sentence with correct punctuation and capitalization:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I passed my driving test last week, but, she failed hers.",
            "I passed my driving test last week but, she failed hers.",
            "I passed my driving test last week but she failed hers.",
            "I passed my driving test last week, but she failed hers.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Punctuation & Capitalization",
        explanation = "A comma precedes the coordinating conjunction 'but' joining two independent clauses.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q14",
        prompt = "14. Arrange into a grammatically correct sentence: with / here / you / return / I / or / until / either / go / wait / can / me",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Wait until I can either go or you return with me here.",
            "You can either go with me or wait here until I return.",
            "Until I return you can either go or wait here with me.",
            "With me here you can either wait or go until I return.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Word Order",
        explanation = "Correlative conjunctions 'either...or' balance the two verb phrases 'go with me' and 'wait here until I return'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q15",
        prompt = "15. Arrange into a grammatically correct sentence: to / want / visit / always / I / have / Casablanca",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I wanted to always have visit Casablanca.",
            "Always I wanted to have visit Casablanca.",
            "I have always wanted to visit Casablanca.",
            "Casablanca I have always wanted to visit.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Word Order",
        explanation = "Standard SVO word order places 'always' between auxiliary 'have' and main participle 'wanted': 'I have always wanted to visit Casablanca.'",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q16",
        prompt = "16. Arrange into a grammatically correct sentence: people / all / idea / to / whose / invite / was / these / it",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Whose idea was it to invite all these people?",
            "It was whose idea to invite all these people?",
            "Whose idea it was to invite all these people?",
            "To invite all these people it was whose idea?",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Word Order",
        explanation = "Direct wh-question order requires subject–verb inversion: 'Whose idea was it to invite all these people?'",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q17",
        prompt = "17. Choose the word with the correct spelling:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("fasination", "subsistence", "maintanance", "exhibtion"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Spelling",
        explanation = "'Subsistence' is spelled correctly (the others should be 'fascination', 'maintenance', and 'exhibition').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q18",
        prompt = "18. Choose the word with the correct spelling:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("audience", "cigarete", "experince", "souvenr"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Spelling",
        explanation = "'Audience' is spelled correctly (the others should be 'cigarette', 'experience', and 'souvenir').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q19",
        prompt = "19. Wheelchair user: Could you tell me where the computer center is on this building?\nYou: Oh sure, the 3rd room from here. _____\nWheelchair user: Thank you indeed.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Don't leave your wheelchair in my office.",
            "Leave your wheelchair in my office.",
            "You cannot keep your wheelchair in my office.",
            "Can I help you push the wheelchair?",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Offering courteous assistance ('Can I help you push the wheelchair?') naturally elicits a grateful 'Thank you indeed.'",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q20",
        prompt = "20. You: There is a job vacancy announced in our office. Do you want to apply?\nA jobless friend: _____?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Is that going to be a good job",
            "For the position of what",
            "How much is the salary",
            "When is the deadline",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Asking 'For the position of what?' logically clarifies the role before deciding whether to apply.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q21",
        prompt = "21. You: I don't want people standing too close to me, _____.\nStranger: No, I don't, Sir.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("when you don't mind", "do you mind", "if you don't mind", "if you mind"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "The reply 'No, I don't, Sir' directly matches the negative-auxiliary answer to 'do you mind?'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q22",
        prompt = "22. Teacher: _____?\nStudent: Yes. Horses, mules and donkeys are the main ones. There are also 'Bajaj' and motor cycles in some areas of the village.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Are Bajaj and motor cycles used for transportation in your village",
            "What are the means of transportation in your village",
            "Are horse and mules used for transportation in your village",
            "Can you tell us the means of transportation in your village",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "The polite request 'Can you tell us...' explains both the affirmative opening 'Yes.' and the full enumeration of pack animals and motorized transport.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q23",
        prompt = "23. Samson: _____\nMisrak: Correct. He has enormous musical talent.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "If I were him, I wouldn't study music.",
            "If I were him, I'd study music further.",
            "What does he study?",
            "Why does he study music?",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Misrak replies 'Correct. He has enormous musical talent', confirming an affirmative opinion encouraging further music study.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q24",
        prompt = "24. Mother: I don't have much to complain about you, but one thing that _____.\nDaughter: I'm sorry Mom; I promise not to watch any program until my final is over.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "annoys me most about you is that you spend little time using the social media",
            "strikes me most about you is that you have very good friends",
            "pleases me most about you is that you always finish your work before bed time",
            "bothers me most about you is that you spend much time watching TV",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "The daughter's apology and promise to stop watching TV programs directly responds to the mother's complaint about excessive TV viewing.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q25",
        prompt = "25. You: What does our new English teacher look like?\nFriend: _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "He's short, but well-built",
            "He speaks English fluently",
            "He has grey hair",
            "He's 30 years old, approximately",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "'What does he look like?' asks for a general physical description such as height and build ('He's short, but well-built').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q26",
        prompt = "26. Instructor: I _____ some of the challenges you face as freshman students.\nStudents: Can we ask questions at the end?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "would like to give a lecture on",
            "will like to describe",
            "would like to describe",
            "should like to describe",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "'Would like to give a lecture on' introduces a formal talk, fitting the students' follow-up asking for a Q&A session at the end.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q27",
        prompt = "27. You: Do you know that there are more girls in schools these days than there in the past?\nColleague: _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "This is due to the fact that parents are more aware of the need for girls' education",
            "This is due to the fact that girls need more education these days",
            "Yes, more boys than girls love schools these days",
            "Sure, schools are much crowded these days than were in the past",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Increased parental awareness of girls' education logically accounts for higher female school enrollment today.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q28",
        prompt = "28. Journalist: Let's talk about marriage culture among this society. To begin with, could you tell me a few things about marriage culture here?\nHost: Sure, in this culture, _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "divorce is strictly prohibited by law in this culture...",
            "a man cannot have two wives. In other words, ...",
            "marriage is primarily arranged by go-betweens. This means ...",
            "a boy and a girl can get married if they wish. What I mean is ...",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Introducing traditional arranged marriage through go-betweens ('This means...') directly addresses cultural marriage customs without abrupt negative claims.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q29",
        prompt = "29. Father: Hana is a careful girl.\nMother: How about Lulit, her younger sister, I mean?\nFather: Hana is a careful girl, _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "whereas, her sister is more intelligent.",
            "does her sister take risks?",
            "when her sister does not take risks?",
            "whereas, her sister takes risks.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "'Whereas, her sister takes risks' directly contrasts careful Hana with risk-taking Lulit.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q30",
        prompt = "30. Teacher: _____, but the way you behaved in class.\nStudent: I'm sorry, teacher.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "What concerns me more about your exam is not what you did",
            "Your behavior, more than your exam, was my concern",
            "What concerns me more was about your behavior",
            "What concerns me more was your score",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "The correlative contrast 'not [what you did], but [the way you behaved in class]' completes the sentence cleanly.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q31",
        prompt = "31. Teacher: Your brother is very honest.\nYou: _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Me either", "So am I", "So do I", "So I am"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "To express parallel positive agreement with a statement using the verb 'to be' ('is'), English uses 'So + am/is/are + subject' ('So am I').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q32",
        prompt = "32. Journalist: How serious was the damage caused by the earthquake?\nCommunity leader: Thousands were left homeless, just _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "to illustrate the details of the disaster",
            "as an example of the scale of the disaster",
            "to summarize the scale of the disaster",
            "to give you an idea of the scale of the disaster",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Giving a striking figure followed by 'just to give you an idea of the scale of the disaster' is the natural idiomatic way to convey magnitude.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q33",
        prompt = "33. Teacher: Do you plan a marriage before college?\nStudent: _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "No, but marriage is inevitable at some point in the future",
            "Sure. I love to have two children when I get married",
            "Congratulations! I'll be 20 ten days from today",
            "Yes, but nothing precedes college at the moment",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "'No, but marriage is inevitable at some point in the future' directly answers the yes/no question logically without self-contradiction.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q34",
        prompt = "34. Sports Journalist: Do you have an athlete to admire?\nYou: Yes. _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Don't you admire Derartu Tulu yourself?",
            "Athletes work in competitive situations. Admire them.",
            "Derartu Tulu is a courageous athlete you should admire.",
            "I admire Derartu Tulu; she is such a well-behaved model athlete of all time.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "After answering 'Yes', naming and praising the admired athlete ('I admire Derartu Tulu...') responds naturally to the journalist's question.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q35",
        prompt = "35. Customer: I'd like to withdraw 5,000 Birr, please.\nCashier: _____?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "What is the interest rate on your account",
            "Could you write your name here, please",
            "How would you like the money",
            "Do you want to make a withdrawal",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "When fulfilling a cash withdrawal, a bank teller normally asks 'How would you like the money?' to clarify preferred note denominations.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q36",
        prompt = "36. Teacher: Could you tell me _____?\nStudent: It's an elephant. Despite their clumsy appearance, elephants are very intelligent.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "why an elephant, an intelligent animal, is your favorite animal",
            "what intelligent animal is your favorite animal",
            "why you chose an elephant as your favorite animal",
            "what your favorite animal is and why you chose it",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Because the student names the animal ('It's an elephant') AND gives the reason ('elephants are very intelligent'), the question must ask both 'what' and 'why'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q37",
        prompt = "37. You: I'm going to sell my car. What's your advice?\nFriend: I _____. The price of used cars has tremendously declined.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("don't care", "agree", "argue", "disagree"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Pointing out falling used-car prices advises against selling now, so 'I disagree' expresses opposition to the plan.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q38",
        prompt = "38. Supervisor: _____? There are errors of all kind in your essay.\nStudent: Sorry, I'll proofread it before I hand it in.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Could you tell me about your writing",
            "Are there errors of any kind in your essay",
            "Do you care about your writing",
            "Am I going to hate your writing",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Asking 'Do you care about your writing?' gently challenges carelessness, prompting the student's apology and promise to proofread.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q39",
        prompt = "39. You: Did you enjoy your flight to Mogadishu?\nFriend: _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The landing was as safe as the take off",
            "Altogether, there were 250 passengers",
            "All in all, it was a pleasant flight",
            "On the whole, it took us 5 hours",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "'All in all, it was a pleasant flight' directly evaluates whether the flight was enjoyable.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q40",
        prompt = "40. Friend: Can you guess where this huge soup mug was made?\nYou: Not exactly, but I think, it _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "could have been made in Spain",
            "was probably made in Spain",
            "must have been made in Spain",
            "was made in Spain",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "'Not exactly' indicates an uncertain past guess, expressed accurately by the modal of possibility 'could have been made in Spain'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q41",
        prompt = "41. Friend: We haven't met Blen over the last six weeks, have we?\nYou: No. _____\nFriend: Good idea! That's exactly what I have in mind.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Perhaps we could ask her for dinner this evening.",
            "Does she have a very tight work schedule?",
            "I met her last Saturday at the cinema.",
            "Blen is your best friend, isn't she?",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Only option A makes a concrete proposal ('ask her for dinner'), matching the enthusiastic reply 'Good idea!'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q42",
        prompt = "42. Bezawit: When do you wash your clothes? I think you haven't time in the afternoon.\nSamrawit: _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "I think it is too cold to wash clothes",
            "I have washed it when the sun rises",
            "I will have washed it by the evening",
            "It is not time to wash clothes",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Option C ('I will have washed it by the evening') uses correct future-perfect time framing (while B misuses 'have washed' with specific 'when...').",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q43",
        prompt = "43. Neighbor: Help! The building is on fire.\nYou: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Can you smell burning?",
            "Do you need a doctor?",
            "Call a fire brigade!",
            "Call an ambulance.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Calling the fire brigade is the urgent appropriate action when a building is burning.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q44",
        prompt = "44. Kedir: Do you like jogging?\nYou: _____",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Yes, I go jogging three days a week",
            "I quite like playing chess",
            "I like watching football",
            "Yes, I'm a member of a gym",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Communicative Activities",
        explanation = "Confirming 'Yes' and stating weekly jogging frequency directly answers Kedir's question.",
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q45",
        prompt = "45. Which of the statements below is true about cleaner-burning fuels?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "They make many paper packaging unrecyclable",
            "They affect the growth of trees and plants",
            "They reduce the amount of sulfur dioxide produced.",
            "They pollute the landfills.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraph 1 states that switching to cleaner-burning fuels reduces the amount of sulfur dioxide emitted during production.",
        contextPassage = ENG_2014_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q46",
        prompt = "46. Why is the process of manufacturing recycled paper better for the environment than the process of new paper manufacturing is?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The waste of the recycled paper manufacturing can be added to construction materials.",
            "The process does not require as much water as is required in new paper manufacturing.",
            "The by-product of the recycled paper manufacturing process is sludge.",
            "The former releases treated wastes.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraph 5 notes that producing recycled paper uses less water, fewer trees, and produces less air and water pollution than virgin pulp manufacturing.",
        contextPassage = ENG_2014_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q47",
        prompt = "47. Which of the following is similar in meaning to glossy as used in paragraph 2?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("rough", "harsh", "soft", "smooth"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary in Context",
        explanation = "'Glossy' paper is shiny and smooth on its coated surface.",
        contextPassage = ENG_2014_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q48",
        prompt = "48. Which of the following is true according to paragraph 2?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The paper produced, particles and chemicals are the environmental concerns of the paper industry.",
            "Chemicals, corrugated cardboard and the paper produced are the environmental concerns of the paper industry.",
            "Particles, wax-coated cellophane and chemicals are the environmental concerns of the paper industry.",
            "Cleaner burning fuels, chemicals and the paper produced are the environmental concerns of the paper industry.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraph 2 opens by stating that particles and chemicals are not the only environmental concerns—the massive volume of paper produced and landfilled is also a growing problem.",
        contextPassage = ENG_2014_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q49",
        prompt = "49. Which of the following can be the best title for the passage?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Recyclable and Unrecyclable Things",
            "Paper Manufacturing",
            "Paper Pollution",
            "Recycling Paper",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraphs 2–5 focus primarily on paper recycling—what can be recycled, recycled products, sludge reuse, and recycling's environmental advantages.",
        contextPassage = ENG_2014_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q50",
        prompt = "50. Which of the following is an example of non-recyclable material?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("newspapers", "egg cartons", "junk mail inserts", "paper bags"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraph 2 identifies most junk mail and glossy colored inserts as non-recyclable, whereas newspapers, egg cartons, and paper bags are recyclable.",
        contextPassage = ENG_2014_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q51",
        prompt = "51. Recycled paper can be used to make one of the following products. Which one is it?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "cleaner-burning fuels",
            "food packaging box/carton",
            "chemicals",
            "wax",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraph 3 lists newspapers, egg cartons, paper bags, tissues, food and clothing boxes, and corrugated boxes as products made from recycled paper.",
        contextPassage = ENG_2014_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q52",
        prompt = "52. Why is paper considered as an environmental problem by paper manufacturers themselves?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Much of the paper produced, if not recycled, is dumped into landfill.",
            "Many paper companies release untreated wastes.",
            "Much of the paper produced cannot be recycled.",
            "Much of the paper produced is dumped into landfills.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraph 2 explains that the vast majority of the over 67 million tons of paper used annually ends up dumped in landfills.",
        contextPassage = ENG_2014_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q53",
        prompt = "53. Which word used in paragraph 2 refers to a site for sanitary waste disposal?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("plain", "particles", "landfill", "cellophane"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary in Context",
        explanation = "A 'landfill' is a designated disposal site where solid waste is buried.",
        contextPassage = ENG_2014_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q54",
        prompt = "54. What does 'them' as used in \"This makes them non-recyclable...\" (Paragraph 2) refer to?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "newspapers",
            "corrugated boxes",
            "kinds of paper packaging",
            "food packaging",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Pronoun Reference",
        explanation = "In Paragraph 2, 'them' refers directly back to the plural noun phrase 'Many kinds of paper packaging' that contain wax or wax-coated cellophane.",
        contextPassage = ENG_2014_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q55",
        prompt = "55. As used in paragraph 1, which word from those given below is similar in meaning to gorge?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("hunt", "cheat", "gather", "stuff"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary in Context",
        explanation = "To 'gorge oneself' means to overeat greedily or stuff oneself full.",
        contextPassage = ENG_2014_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q56",
        prompt = "56. Why are 'voluntary vegetarians' mentioned in paragraph 5 in the passage?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "to supplement the author's argument against the consequence of an increase in affluence.",
            "to indicate that economic necessity is no longer significant in choosing what to eat.",
            "to disprove the belief that there is an increase in the amount of animal protein eaten in the average diet.",
            "to support the author's argument against animal protein in one's diet.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reading Comprehension II",
        explanation = "Contrasting Paragraph 4's 'enforced vegetarianism' due to poverty, Paragraph 5 discusses Western 'voluntary vegetarians' to show that vegetarianism there stems from ethical, economic, or health choice rather than poverty.",
        contextPassage = ENG_2014_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q57",
        prompt = "57. Which of the following can be the best title for the passage?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Enforced Vegetarianism",
            "Becoming a Vegetarian",
            "Voluntary Vegetarianism",
            "Vegetarianism",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Reading Comprehension II",
        explanation = "'Vegetarianism' best encompasses the whole passage—biological background, cultural/religious reasons, enforced vs. voluntary forms, and veganism.",
        contextPassage = ENG_2014_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q58",
        prompt = "58. Which statement is true according to paragraph 4?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Followers of the Ethiopian Coptic church abhor the taking of life on more than 200 days.",
            "Enforced vegetarianism is common among eighteen percent of the world's population.",
            "In Africa and Asia, the cost of meat is seldom beyond what the poor can afford to buy.",
            "Vegetarianism has become a matter of individual choice in Africa and Asia.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 4 states that about 18% of the world's population (excluding China) experiences enforced vegetarianism—consuming under 10 g of animal protein daily because meat is unaffordable.",
        contextPassage = ENG_2014_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q59",
        prompt = "59. Which of the following is the consequence of the spread of wealth in Europe and the West?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "an increase in the amount of animal protein eaten",
            "a decrease in the amount of animal protein produced",
            "an increase in the amount of vegetable eaten",
            "an increase in enforced vegetarianism",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 5 states directly that 'with the spread of affluence, the amount of animal protein eaten in the average diet is increasing.'",
        contextPassage = ENG_2014_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2014_soc_eng_q60",
        prompt = "60. Of the words given below, which one from paragraph 3 can be replaced by dislike?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("abhor", "prohibit", "exploit", "impose"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary in Context",
        explanation = "'Abhor' means to detest, loathe, or strongly dislike.",
        contextPassage = ENG_2014_SOC_PASSAGE_2_SUMMARY,
    ),
)
