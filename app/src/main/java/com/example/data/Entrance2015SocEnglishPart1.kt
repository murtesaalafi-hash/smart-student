package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val ENG_2015_SOC_PASSAGE_1_SUMMARY =
    "Reading Passage I Study Context (Creating The Africa We Want, Q1–10):\n" +
        "• Para 1: Africa is frequently labeled as a supplier of mostly unprocessed goods despite vast untapped natural and human resources. The writer argues that the 'Africa we want' can be materialized through intra-continental trade integration ('Such a move').\n" +
        "• Para 2: Unlike northern hemisphere continents ('These continents') that built unified systems for development, Africa followed a tough ('chewy') route, sacrificing opportunities while others prospered. African nations designed AU Agenda 2030 and Agenda 2063 and signed agreements to change course.\n" +
        "• Para 3: Tangible intra-continental trade measures include an action plan and ratified agreement to eliminate 90% of tariffs on goods, gradually liberalize services, and form a single African market of one billion consumers ($3T+ GDP), creating jobs and sustainable industrialization.\n" +
        "• Para 4: ('Moreover') Regional partnerships expanded via the Tripartite Free Trade Area (COMESA, EAC, SADC), launched June 2015 in Sharm el-Sheikh, Egypt, to help member states overcome ('circumvent') challenges of overlapping regional memberships (22 of 29 signed, 11 ratified by July 2022, 3 more needed).\n" +
        "• Para 5: Seeing the 'Africa we want' requires every stakeholder and the people of Africa to work together for unified goals, with technical support from institutions like UNECA."

private const val ENG_2015_SOC_PASSAGE_2_SUMMARY =
    "Reading Passage II Study Context (Tamara Blackmore's Culture Shock, Q11–20):\n" +
        "• Para 1: Calling exchange student Tamara Blackmore's arrival in the USA 'culture shock' is an understatement—it felt like culture trauma. Moving from Melbourne's Monash University to Boston College (BC) with 50 other exchange students, she discovered 'a sea of difference' between reading about America and experiencing it.\n" +
        "• Para 2: Boston felt far more hectic than Melbourne. Driving in Boston felt chaotic partly because American steering wheels are on the left ('wrong') side of the car, unlike the right side in Australia.\n" +
        "• Para 3: Crowding startled her: Massachusetts alone holds over six million people compared to 18 million across all of Australia, creating urban congestion and a different perception of space.\n" +
        "• Para 4: American life felt 'run by a stopwatch,' with Americans appearing scheduled and perpetually busy ('They are always busy'). Australians, by contrast, value leisure time and a slower pace—a different concept of time rather than laziness.\n" +
        "• Para 5: Despite the initial shock, Blackmore expects great memories at year's end because BC goes out of its way to support exchange students."

/**
 * ESSLCE Hamlie 2015 E.C. / July 2023 G.C. — English (Social Science)
 * Subject Code: 01 | Booklet Code: 325 | Questions 1 – 60
 */
fun createEntrance2015SocEnglishPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_soc_eng_q01",
        prompt = "1. The author's main purpose is to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "create awareness on the part of the reader that Africa is a continent with abundant, yet untapped resources.",
            "ignite a feeling of regret in the reader's mind as to how Africa's resources were looted by the west.",
            "argue in favor of the idea that the Africa we all dream to see can be materialized through intra continental integration.",
            "appreciate the efforts exerted by some regional organizations like COMESA, EAC and SADC in fostering economic integration.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Reading • Author's Purpose",
        explanation = "Paragraph 1 explicitly states the writer's core thesis: 'It is the argument of the writer that the Africa we want can be materialized through intra-continental trade integration.'",
        contextPassage = ENG_2015_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q02",
        prompt = "2. Which of the following would be the best replacement for the word 'chewy' in paragraph 2 of this passage?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("tough", "boring", "sickening", "inaccessible"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Reading • Vocabulary in Context",
        explanation = "In 'It was a chewy route for Africa to find its way to success,' 'chewy' metaphorically means hard to get through—i.e., tough.",
        contextPassage = ENG_2015_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q03",
        prompt = "3. In paragraph 1 line 1 the writer says 'Africa could be labeled as the supplier of mostly unprocessed products to the world.' Which word do you think best describes the where about of Africa in the global economy?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("naïve", "destitute", "traditional", "conservative"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Reading • Inference",
        explanation = "Exporting mostly raw/unprocessed primary products rather than industrial goods characterizes a traditional, pre-industrial role in global trade.",
        contextPassage = ENG_2015_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q04",
        prompt = "4. The title 'Creating the Africa We Want' implies:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "we can take Africa to a better position.",
            "Africa is in the way we aspire it to be.",
            "Economic integration endeavors are taken place in Africa.",
            "If every stake holder works for a better Africa, we can make the Africa we want.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Reading • Title & Theme",
        explanation = "Synthesizing the title with the concluding paragraph, creating the 'Africa we want' requires unified effort from every stakeholder and citizen.",
        contextPassage = ENG_2015_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q05",
        prompt = "5. The underlined word 'circumvent' in the fourth paragraph most nearly means:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("beat", "win", "ignore", "abandon"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Reading • Vocabulary in Context",
        explanation = "To 'circumvent the challenges' arising from overlapping REC memberships means to find a way around or beat/overcome those challenges.",
        contextPassage = ENG_2015_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q06",
        prompt = "6. In the last paragraph of the passage the writer says, \"...to achieve what has been planned and see the 'Africa we want', every stake holder, coupled with the people of Africa, must work for the unified goals.\" Which of the following statements would the above quotation most likely support?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Stake holders are working closely with the people of Africa",
            "The writer thinks the Africa he wants will materialize sooner than later.",
            "A concerted effort from all concerned bodies is mandatory if Africa is to develop as desired.",
            "Africa has embarked in integrated development.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Reading • Main Argument",
        explanation = "'Every stake holder, coupled with the people of Africa, must work for the unified goals' stresses that concerted effort from all concerned bodies is mandatory.",
        contextPassage = ENG_2015_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q07",
        prompt = "7. In Paragraph 1, line 6, the phrase 'such a move' refers to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the integration of Africa through multi polar trade with all the continents.",
            "the materializing of the Africa we want through intra-continental trade integration.",
            "the fact that Africa still has untapped natural resources and human resources even after the long and bloody experience of civilization.",
            "the act of labeling Africa as the supplier of mostly unprocessed products to the world.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reading • Reference",
        explanation = "'Such a move' immediately refers back to the preceding sentence about materializing the Africa we want via intra-continental trade integration.",
        contextPassage = ENG_2015_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q08",
        prompt = "8. In paragraph 4, what expression has the writer used to show that he wants to add a point or information to what he has said in paragraph 3?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("besides", "furthermore", "in addition", "moreover"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Reading • Discourse Markers",
        explanation = "Paragraph 4 opens directly with the additive transition 'Moreover, in recent years, regional economic partnerships have been strengthened.'",
        contextPassage = ENG_2015_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q09",
        prompt = "9. In paragraph two, the phrase 'These continents' refers to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "all continents including Africa",
            "the northern continents apart from Africa",
            "all continents excluding Africa",
            "all continents including those in the northern hemisphere",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reading • Reference",
        explanation = "Paragraph 2 says 'continents, apart from Africa, especially those in the northern hemisphere' before referring back to them as 'These continents.'",
        contextPassage = ENG_2015_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q10",
        prompt = "10. The term 'intra-continental trade' implies:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "a trade that should prevail between and among African countries",
            "a trade that should take place between continents of those in northern hemisphere and Africa",
            "a trade tie that should take place between Africa and other continents",
            "a network of trading that should exist between two countries of Africa",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Reading • Vocabulary & Inference",
        explanation = "The prefix 'intra-' means within; intra-continental trade means trade conducted among African countries themselves.",
        contextPassage = ENG_2015_SOC_PASSAGE_1_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q11",
        prompt = "11. Which of the following statements is FALSE of the city of Boston?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Life in Boston is so hectic.",
            "People in Boston value their leisure time.",
            "Drivers in Boston usually sit in the left side while they are driving.",
            "In Boston people are usually well scheduled.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reading • Detail Verification",
        explanation = "Paragraph 4 states that Australians value their leisure time, whereas Americans in Boston are always busy and run by a schedule.",
        contextPassage = ENG_2015_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q12",
        prompt = "12. Which of the following would be the best title for this passage?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The amazing side of the city of Boston",
            "The hectic life of Boston versus the serene nature of Melbourne",
            "Culture shock",
            "Tamara Blackmore",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Reading • Best Title",
        explanation = "Every paragraph revolves around Tamara Blackmore's experience of culture shock—driving, crowds, and schedules—making 'Culture shock' the best umbrella title.",
        contextPassage = ENG_2015_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q13",
        prompt = "13. Which of the following organizational schemes is most prevalent in the passage?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Chronological order",
            "Order by topic",
            "Hierarchical order",
            "Order of contrast",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Reading • Text Organization",
        explanation = "The passage systematically contrasts Australia/Melbourne with the USA/Boston in reading vs. reality, driving side, population density, and attitude toward time.",
        contextPassage = ENG_2015_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q14",
        prompt = "14. Which of the following best expresses the main idea of the passage?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Living in a community other than where one was brought up could be a fascinating experience.",
            "Tamara Blackmore is a lucky girl who happened to enjoy life in two cities.",
            "Culture shock could be traumatizing as is illustrated through a girl called Tamara Blackmore.",
            "Boston College has gone out of its way to create a memorable experience for Blackmore and its other exchange students.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Reading • Main Idea",
        explanation = "The passage uses Tamara Blackmore's transition from Australia to Boston to illustrate how intense and jarring culture shock ('culture trauma') can be.",
        contextPassage = ENG_2015_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q15",
        prompt = "15. In the second paragraph of the passage, which of the following points of differences between the cities of Boston and Melbourne is mainly dealt with?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Perception concerning space",
            "The hectic nature of life",
            "The way time is managed",
            "Reading about the cities and experiencing them",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reading • Paragraph Focus",
        explanation = "Paragraph 2 opens with 'a life style far more hectic than the one she left' and illustrates it through Boston's crazy driving.",
        contextPassage = ENG_2015_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q16",
        prompt = "16. What is the closest meaning of the underlined word 'understatement' in the first paragraph?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Exaggeration", "Underrating", "Distortion", "Hyperbole"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reading • Vocabulary in Context",
        explanation = "Calling her shock an 'understatement' means the phrase underrates how severe ('culture trauma') her experience actually was.",
        contextPassage = ENG_2015_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q17",
        prompt = "17. In the first paragraph, the writer has used the expression 'a sea of difference' to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "show that the discrepancies in life style between Boston and Melbourne cities are so great.",
            "show that the gap in life styles between Boston and Melbourne cities is so narrow.",
            "present to the reader that the America known through reading, and the America known through experience have big differences.",
            "express vividly how vastly life in Boston is different from that in Melbourne.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Reading • Figurative Expression",
        explanation = "The exact sentence states: 'there is a sea of difference between reading about and experiencing America first hand.'",
        contextPassage = ENG_2015_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q18",
        prompt = "18. The underlined word 'congestion' in paragraph three refers to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("freedom", "overcrowding", "relationship", "problems"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reading • Vocabulary in Context",
        explanation = "Comparing Massachusetts's 6 million people in a small area to Australia's 18 million across an entire continent shows 'congestion' means overcrowding.",
        contextPassage = ENG_2015_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q19",
        prompt = "19. In paragraph four the word 'They' in heavy print refers to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the Americans.",
            "the Australians.",
            "the perpetual-motion machines.",
            "the Americans' life styles.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Reading • Reference",
        explanation = "'Americans are very time oriented... They are always busy'—'They' refers directly back to the Americans.",
        contextPassage = ENG_2015_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q20",
        prompt = "20. Blackmore would probably agree that:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Americans are more sophisticated drivers than their Australian counter parts.",
            "Americans are more time oriented and they keep themselves busy.",
            "Americans are more generous than their Australian counterparts.",
            "Americans are more easygoing and socially active than Australians.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reading • Author/Subject Attitude",
        explanation = "In paragraph 4, Blackmore explicitly observes that 'Americans are very time oriented' and 'always busy,' unlike easygoing Australians.",
        contextPassage = ENG_2015_SOC_PASSAGE_2_SUMMARY,
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q21",
        prompt = "21. \"Dr. Getachew gave us a good lecture yesterday, and I wish you had been present.\"",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The fact that Dr. Getachew would give us a good lecture was in my wish and accordingly he gave us lecture which you were able to attend.",
            "Dr. Getachew was able to deliver us a nice lecture yesterday that was indeed as per my dream, and the fact that you attended it was nice of you.",
            "We were given an interesting lecture yesterday by Dr. Getachew, but unfortunately you missed it.",
            "It was in my wish that Dr. Getachew could have given us a good lecture and you could have attended it, but neither of you did so.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Sentence Comprehension",
        explanation = "'I wish you had been present' expresses past regret meaning the listener was absent and missed Dr. Getachew's good lecture.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q22",
        prompt = "22. \"All the students, but Shemsu had already finalized the project by the time the instructor asked them to submit it.\"",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Except Shemsu who did not complete his project assignment, the rest were ready to submit it when asked to do so by their instructor.",
            "By the time the instructor asked his students to submit their project work, with the exception of Shemsu, who completed it on time, all the rest were not ready for submission.",
            "Neither Shemsu nor the rest of his class mates were ready to submit their project by the time their instructor requested them to do so.",
            "Both Shemsu and his class mates had already finished their assignment and submitted the same following an order from their instructor.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Sentence Comprehension",
        explanation = "Here 'but Shemsu' means 'except Shemsu': all students except Shemsu had completed the project before the deadline.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q23",
        prompt = "23. The president __________ her speech of unity to both houses on the joint meeting of the House of Peoples Representatives and the House of Federation last week.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("delivered", "inaugurated", "accentuated", "provisioned"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "The standard collocation for giving a formal address or speech is 'delivered a speech.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q24",
        prompt = "24. As is documented in historic archives, Ethiopia was at the __________ of its development stage during the Axumite Empire. It is the argument of many quarters at present that the major task of this generation is to take Ethiopia back to its place of hegemony.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("verge", "normalcy", "pace", "peak"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "'At the peak of its development stage' denotes the highest point of prosperity and regional leadership ('hegemony').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q25",
        prompt = "25. According to the Ethiopian Metrological Agency's weather __________, Addis Ababa is expected to have a wet and cloudy weather condition in the coming couple of days.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("prediction", "speculation", "forecast", "condition"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "A scientific report predicting upcoming weather from a meteorological agency is called a 'weather forecast.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q26",
        prompt = "26. According to a recent report by the United Nations Development Agency countries are expected to enhance their effort in reducing the gap in gender __________, should they like to witness a fair and inclusive development in all aspects of life.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("roles", "inequalities", "conflicts", "bias"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "'Reducing the gap in gender inequalities' matches the goal of fair and inclusive development.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q27",
        prompt = "27. There happened a terrible accident yesterday after a minibus taxi collided with a 'Sino truck' on the express way from Addis to Adama. In the accident while two of the passengers immediately died, around thirteen travellers were heavily __________.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("damaged", "bruised", "injured", "wounded"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "'Injured' is the standard word for physical harm suffered by people in a road traffic accident ('damaged' is for objects; 'wounded' typically for weapons/battle).",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q28",
        prompt = "28. As is argued by many, one does not have to __________ himself/herself with those individuals who do not have any role in adding value to what he/she does.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("associate", "mix", "live", "bring"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "'Associate oneself with' is the formal reflexive collocation meaning to connect or spend time with certain people.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q29",
        prompt = "29. Ato Kebede, as many friends of him witness, is known for accomplishing any task assigned to him efficiently and timely promise. He is a __________ person whom everybody admires for such quality of him.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("kind", "confident", "reliable", "promising"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "Someone who completes assigned tasks efficiently and on time is described as 'reliable.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q30",
        prompt = "30. Kedir, though his friends are criticizing his plan of opening his own business with 10 branches in the coming six months as __________, looks to be very much optimistic about the realization of his dream.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("fictitious", "suspicious", "frivolous", "ambitious"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary • Completion",
        explanation = "Planning ten new branches within six months is criticized as overly 'ambitious,' yet Kedir remains optimistic.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q31",
        prompt = "31. The world economy, according to projections from the World Bank and IMF, might 'reduce' by 0.02% from where it was last year.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("narrow", "minimize", "belittle", "diminish"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "In economic contexts, 'reduce' (decrease in size or percentage) is best replaced by 'diminish.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q32",
        prompt = "32. Thanks to the tangible measures the Ministry of Health has taken with regard to family health and planning, there has been 'a sharp' decline in maternal and infant mortality.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("a serious", "a steep", "a steady", "an expensive"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "'A sharp decline' means a rapid, dramatic drop—synonymous with 'a steep' decline.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q33",
        prompt = "33. The moment he entered the compound, the stranger was 'attacked' by the dogs.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("cornered", "chased", "set on", "dismantled"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary • Phrasal Substitution",
        explanation = "The phrasal verb 'set on' means to attack someone suddenly and violently.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q34",
        prompt = "34. I found the man's handwriting to be somehow 'difficult to read'. As a result, I had to return the text to him to rewrite it in a readable manner.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("illegible", "unconvincing", "unclear", "tasking"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "'Illegible' specifically means handwriting or print that is impossible or very difficult to read.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q35",
        prompt = "35. As Ethiopians, the fact that we have never been colonized is among the many reasons that would make us feel very much 'pleased' of being Ethiopians.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("initiated", "motivated", "proud", "encouraged"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "Feeling honored and satisfied about national heritage ('...of being Ethiopians') is best expressed by 'proud.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q36",
        prompt = "36. In any nation building endeavor, being 'accommodative' of the interests of a wide range of people, things, ideas etc., is believed to be the most crucial factor to lasting peace and harmony.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("tolerant", "mutual", "mandatory", "inclusive"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "Accommodating the interests of a wide range of people and ideas means being 'inclusive.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q37",
        prompt = "37. The man was found guilty and sentenced to a ten year of rigorous imprisonment and 'denial' of his rights of participating in any election as both a voter and a candidate for 5 years after his release from jail.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("deprivation", "neglection", "confiscation", "approval"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "Legally stripping away or denying civil rights is called 'deprivation' of rights.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q38",
        prompt = "38. It is usually a nonsense gesture by some selfish-individuals to try hard to 'tarnish' the good image of others through false narratives.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("demonstrate", "demonize", "disregard", "criticize"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Vocabulary • Substitution",
        explanation = "Damaging someone's good reputation through false narratives corresponds most closely to 'demonize.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q39",
        prompt = "39. I have prepared myself for this national exam. Thus, it is in my firm belief that I __________.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("will succeed", "will be succeeding", "am succeeding", "have succeeded"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar • Future Prediction",
        explanation = "Firm personal belief or prediction about a future outcome takes the simple future 'will succeed.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q40",
        prompt = "40. __________ countries were ranked 1–10 as the most peaceful?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("In which", "Whose", "What", "Which"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar • Interrogatives",
        explanation = "'Which countries' asks to identify specific items from the known set of countries.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q41",
        prompt = "41. Had I studied very hard, I __________ last year's exam with ease.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "would pass",
            "will have passed",
            "would have passed",
            "would not have passed",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar • Third Conditional",
        explanation = "'Had I studied...' is an inverted Type-3 conditional referring to an unreal past, requiring 'would have passed.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q42",
        prompt = "42. Mekdes mostly finds it __________ to wake up early in the morning which leads her into unnecessary conflict with her school teachers.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("confusing", "demotivating", "tasking", "crying"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar • Adjectives",
        explanation = "'Tasking' means difficult or demanding of effort—waking up early is demanding for her, leading to lateness/conflict.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q43",
        prompt = "43. By this time next year, we __________ to university should we succeed in this exam.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "will have been admitted",
            "will be admitted",
            "will have admitted",
            "we will be admitted",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar • Future Perfect Passive",
        explanation = "'By this time next year' signals a completed future state, and students receive admission—so passive 'will have been admitted' is required.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q44",
        prompt = "44. __________ my car had run out of petrol, I had to park it on the side road and go on foot.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Even though", "In spite of", "Despite", "Because"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar • Reason Clauses",
        explanation = "Running out of petrol caused parking and walking; therefore the reason conjunction 'Because' is required.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q45",
        prompt = "45. Zebiba has lived in Agaro __________ ten years.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("for", "since", "by", "in"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar • Prepositions of Time",
        explanation = "'For' precedes a duration of time ('ten years') with the present perfect ('has lived').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q46",
        prompt = "46. Unless a concerted effort is exerted in the fight against global warming, no need of being a foreteller that the earth __________ the most uncomfortable planet to live on.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("will have been", "will be", "might be", "could have been"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar • First Conditional",
        explanation = "'Unless + present simple' sets up a real first-conditional consequence requiring 'will be.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q47",
        prompt = "47. By the time one of the strikers of the Ethiopian national football team scored the last goal in the penalty shootout, the cheers and applauds from the spectators __________ like a thunder.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("heard", "felt", "sounded", "looked"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar • Linking Verbs",
        explanation = "Cheers and applause are perceived auditorily; the copular verb 'sounded like a thunder' is grammatically and semantically accurate.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q48",
        prompt = "48. No one should abuse his/her power __________ corruption.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("to", "for", "in order to", "so as to"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar • Prepositions of Purpose",
        explanation = "'To,' 'in order to,' and 'so as to' must be followed by a base verb; only the preposition 'for' precedes the noun 'corruption.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q49",
        prompt = "49. One of my favorite sports is __________.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("to swim", "swimming", "swim", "for swimming"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar • Gerunds",
        explanation = "Named activities or sports functioning as a subject complement use the gerund noun form 'swimming.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q50",
        prompt = "50. The number of students taking this year's national exam is __________ that of last year. The figure is constantly increasing every year.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("lesser than", "fewer than", "greater than", "less than"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar • Comparatives",
        explanation = "Since 'the figure is constantly increasing every year,' this year's number is 'greater than' last year's.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q51",
        prompt = "51. __________ you stop your being promiscuous, your chance of being affected by sexually transmitted diseases will be so high.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("If", "Unless", "Should", "Could"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar • Conditionals",
        explanation = "'Unless' means 'if ... not': if you do not stop, the risk remains very high.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q52",
        prompt = "52. The Wall of Harar __________ in the 16th century.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("has been built", "were built", "was being built", "was built"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar • Past Simple Passive",
        explanation = "A singular subject ('The Wall of Harar') with a definite past time ('in the 16th century') requires 'was built.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q53",
        prompt = "53. __________ her being late for the exam, the invigilator did not prevent her from taking it.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("In spite of", "Despite the fact that", "Even though", "Even if"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar • Concession",
        explanation = "'Her being late' is a noun/gerund phrase, so it must follow the prepositional phrase 'In spite of' rather than a clause conjunction.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q54",
        prompt = "54. Which of the following sentences is grammatically correct?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Any animal which lives in a jungle does not have to necessarily be considered as dangerous.",
            "Mekonnen Bar who is found at piazza in Addis Ababa, is famous for its cake.",
            "Nairobi whom is the capital of Kenya is the seat for many international organizations.",
            "AIDS, that is caused by a virus called HIV, has remained to be a fatal disorder for nearly three decades.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar • Relative Clauses",
        explanation = "Option A properly uses 'which' for animals; B misuses 'who' for a place; C misuses 'whom' for a city; D misuses 'that' in a non-defining relative clause after a comma.",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q55",
        prompt = "55. Scientists are expected to __________ researches in the all-out effort of combating fatal diseases in the times to come.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("have made", "make", "do", "have done"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Grammar • Verb Collocation",
        explanation = "The standard verb collocation with 'research(es)' after 'to' is 'do' ('do research').",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q56",
        prompt = "56. Any student __________ misbehaves in class should be penalized.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("whom", "which", "whosoever", "who"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar • Relative Pronouns",
        explanation = "Referring to a person ('Any student') as the subject of 'misbehaves' takes the subject relative pronoun 'who.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q57",
        prompt = "57. If you have taken, in your previous institution, most of the courses that are given here you __________ be exempted from taking them again though I am not quite sure.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("must", "should", "had better", "could"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Grammar • Modals of Possibility",
        explanation = "'Though I am not quite sure' signals uncertainty, which calls for the modal of possibility 'could.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q58",
        prompt = "58. It was __________ marvelous time that we spent with the visiting team last Sunday.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("such a", "so a", "so", "such"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar • Such a vs So",
        explanation = "With a countable occasion noun phrase ('marvelous time' = an enjoyable experience), use 'such a + adjective + singular noun.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q59",
        prompt = "59. In his debut appearance to his club last week, Abdulkerim __________ score two goals.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("might be able", "was able to", "can", "could"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Grammar • Past Specific Ability",
        explanation = "For a specific, single successful achievement in the past ('last week'), English requires 'was able to' rather than 'could.'",
    ),
    ExamQuestion(
        id = "ee2015_soc_eng_q60",
        prompt = "60. I have read __________ books on how to make life peaceful with a partner and have found them very useful.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("some", "any", "no", "much"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Grammar • Quantifiers",
        explanation = "An affirmative sentence with a plural countable noun ('books') uses 'some' ('any' fits negatives/questions; 'much' fits uncountable nouns).",
    ),
)
