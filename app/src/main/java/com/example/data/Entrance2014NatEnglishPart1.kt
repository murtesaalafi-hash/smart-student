package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val ENG_2014_NAT_PASSAGE_1_SUMMARY =
    "Reading Passage I Study Context (Air Pollution, Q41–50):\n" +
        "• Para 1–2: Air pollution affects everyone because people have little choice over the air they inhale. An air pollutant is a gaseous or particulate substance present where it normally does not belong or exceeding normal concentrations; outdoor pollutants include CO, CO₂, O₃, SOₓ, and NOₓ, while dusts form particulates.\n" +
        "• Para 3: Global air composition (~79% nitrogen, ~21% oxygen) is remarkably uniform worldwide. Feeling suffocated indoors may stem from CO₂ buildup in crowded airtight rooms or fatal CO accumulation from indoor coal burning.\n" +
        "• Para 4–5: 'Sick building syndrome' (malaise, headache, dizziness, nausea) frequently occurs in poorly ventilated, over-furnished urban homes where indoor CO, NOₓ, formaldehydes, hydrocarbons, spores, adhesives, and cosmetics exceed outdoor levels. Individuals can practically reduce indoor pollution starting at home."

private const val ENG_2014_NAT_PASSAGE_2_SUMMARY =
    "Reading Passage II Study Context (Happiness, Q51–59):\n" +
        "• Para 1: Happiness depends partly on unchosen factors (genes, life circumstances) and partly on personal choices—often undermined when people chase wealth, fame, appearance, or material possessions.\n" +
        "• Para 2: Close, high-quality relationships built on mutual respect, acceptance, trust, empathy, and helping others outweigh mere number of friends.\n" +
        "• Para 3–4: Spirituality helps people appreciate the wonder of existence (via worship, prayer, yoga, meditation, or nature walks). Positive thinking—gratitude, mindfulness in the present moment, and optimism about the future—further increases happiness."

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — English (Natural Science)
 * Subject Code: 01 | Booklet Code: 028 | Questions 1 – 59
 */
fun createEntrance2014NatEnglishPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_eng_q01",
        prompt = "1. I like _____ sugar in my tea. Do you have some, please?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("a little", "any", "many", "a few"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Quantifiers",
        explanation = "'Sugar' is an uncountable noun in an affirmative sentence, so 'a little' is correct ('many' and 'a few' take countable plurals).",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q02",
        prompt = "2. Take your umbrella with you. It _____ rain in the afternoon.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("must", "might", "has to", "should"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Modal Verbs",
        explanation = "'Might' expresses uncertain future possibility matching the precaution to carry an umbrella.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q03",
        prompt = "3. I think I saw you coming out of the Director's office. _____ did you go there?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Who", "What", "For how", "Why"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Interrogatives",
        explanation = "'Why' asks for the reason or purpose of going to the Director's office.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q04",
        prompt = "4. I eat nearly all kinds of food. _____ drinks, I only like soft drinks and fruit juices.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("For", "As far as", "With respect to", "In spite of"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Prepositional Phrases",
        explanation = "'As far as drinks (are concerned)' introduces the contrasting topic of beverage preferences.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q05",
        prompt = "5. Bekalu: How _____ do you watch television?  Dinku: Every evening.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("often", "much", "happy", "relaxed"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Questions & Frequency",
        explanation = "'Every evening' states frequency, which answers the question 'How often...?'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q06",
        prompt = "6. He _____ something at the roadside and started running as fast as he could.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("sees", "saw", "was seen", "has seen"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Past Tense",
        explanation = "Sequential completed past actions joined by 'and started' require simple past tense 'saw'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q07",
        prompt = "7. You say your friend has not been around for some time. _____ did you last see him?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Who", "Why", "Wherever", "When"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Interrogatives",
        explanation = "'When' asks about the point in time of the last meeting.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q08",
        prompt = "8. We didn't like the talk show, _____ we switched to the movie channel.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("as", "because", "so as", "so"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Conjunctions",
        explanation = "Coordinating conjunction 'so' introduces the result clause following a comma.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q09",
        prompt = "9. My friend is sometimes hard to convince, but I like him _____.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("even", "although", "likewise", "nonetheless"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Adverbial Connectors",
        explanation = "'Nonetheless' means 'in spite of that / still', naturally completing the contrast at clause end.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q10",
        prompt = "10. Tomorrow, Sofanit _____ her assignments the whole day.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("have been doing", "does", "would have done", "will be doing"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Future Continuous Tense",
        explanation = "'Tomorrow ... the whole day' indicates an action in progress across a future duration, requiring future continuous 'will be doing'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q11",
        prompt = "11. Members of the team sat down under a tree and rested because they were _____ tired after the long journey on foot.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("extremely", "hardly", "quickly", "fast"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Adverbs of Degree",
        explanation = "Intensifier 'extremely' modifies the adjective 'tired' appropriately given the need to rest.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q12",
        prompt = "12. The country was able to register a significant economic growth _____ the negative impacts of both internal and external factors.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("in spite", "although", "despite", "even though"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Prepositions of Concession",
        explanation = "Followed by a noun phrase ('the negative impacts'), use 'despite' (note 'in spite' lacks 'of', while 'although/even though' require full clauses).",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q13",
        prompt = "13. I hate going out for a walk _____ the rainy season.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("at", "during", "at the same time as", "while"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Time Prepositions",
        explanation = "Use 'during' before a named seasonal period ('the rainy season').",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q14",
        prompt = "14. Our housemaid is really a nice woman. She _____ a mother.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("is as", "is like", "acts", "looks"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Similes & Prepositions",
        explanation = "To compare with a noun ('a mother'), use 'is like' ('acts' and 'looks' would require 'like').",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q15",
        prompt = "15. Many more books _____ for the school library next year.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("buy", "will buy", "are bought", "will be bought"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Passive Voice",
        explanation = "Subject 'Many more books' receives the action in the future ('next year'), requiring future passive 'will be bought'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q16",
        prompt = "16. All the participants of the meeting _____ to express their opinions freely.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("allowed", "were allowed", "were allow", "allow"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Passive Voice",
        explanation = "Participants received permission, needing past passive 'were allowed'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q17",
        prompt = "17. I think they _____ the issue at the next meeting.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("are going to discuss", "will be going to discuss", "discussing", "going to discuss"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Future Tense",
        explanation = "Planned future action takes the full form 'are going to discuss'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q18",
        prompt = "18. Although the doctor has warned him several times, he hasn't stopped _____ yet.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("to drink", "drinks", "to get drunk", "drinking"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Gerunds vs Infinitives",
        explanation = "'Stop + -ing' means ceasing an ongoing habit ('hasn't stopped drinking').",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q19",
        prompt = "19. If he _____ more carefully, he wouldn't have had the accident.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("had driven", "drove", "would drive", "has driven"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Third Conditional",
        explanation = "Third conditional ('wouldn't have had') requires past perfect in the if-clause: 'had driven'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q20",
        prompt = "20. The place is a long way from here. I think we _____ take a taxi.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("should", "should have", "ought", "had"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Modal Verbs",
        explanation = "'Should' + bare infinitive ('take') expresses sound advice in the present ('ought' requires 'to'; 'had' requires 'better').",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q21",
        prompt = "21. The new park is really _____. You should go and see it.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("fascinated", "fascinates", "fascinating", "fascination"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Participial Adjectives",
        explanation = "An -ing participle adjective ('fascinating') describes the park causing interest.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q22",
        prompt = "22. We remained idle yesterday; we _____ played football _____ watched television.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("neither ... nor", "both ... and", "either ... or", "haven't ... or"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Correlative Conjunctions",
        explanation = "'Remained idle' means neither activity took place: 'neither ... nor'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q23",
        prompt = "23. Many people do not _____ it is easy to find jobs these days.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("count", "think", "mean", "dare"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Verb Collocation",
        explanation = "'Think' naturally takes a finite that-clause expressing an opinion.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q24",
        prompt = "24. My mobile phone is missing. I _____ dropped it somewhere.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("would have", "might have", "couldn't have", "haven't dropped"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Past Modals of Deduction",
        explanation = "'Might have dropped' expresses a plausible past possibility explaining the missing phone.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q25",
        prompt = "25. If you practice regularly, there is no doubt that your English _____ much better in the coming years.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("has been", "is", "will be", "was"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Conditionals & Future Tense",
        explanation = "Present condition ('If you practice') plus future time phrase ('in the coming years') takes 'will be'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q26",
        prompt = "26. Next time you come to class don't forget _____ your textbook.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("to bring", "bringing", "having brought", "bring"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Verb Patterns",
        explanation = "'Don't forget + to-infinitive' warns someone to remember a future action ('to bring').",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q27",
        prompt = "27. There is a lot of dissatisfaction at present, but _____ that things will improve in the coming years.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("I'm looking", "I'm not sure", "I'm certain", "I'm worried"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Sentence Completion",
        explanation = "Introduced by 'but', an optimistic clause ('I'm certain that things will improve') properly contrasts current dissatisfaction.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q28",
        prompt = "28. Girum: Let's go to the theatre this afternoon.  Mihret: I wish I _____ the time. I have a lot of work to today.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("had", "have", "have had", "will have"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Subjunctive / Wish Clauses",
        explanation = "'I wish' about an unreal present situation requires the simple past subjunctive 'had'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q29",
        prompt = "29. You have _____ to do at home this afternoon, so you can't go out.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("nothing", "anything", "not", "something"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Indefinite Pronouns",
        explanation = "Affirmative clause giving a reason to stay inside requires 'something'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q30",
        prompt = "30. Have all the committee members arrived? _____ the meeting.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "They have started",
            "It is not possible to conduct",
            "It is about time we started",
            "It is the chairman who called",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Idiomatic Expressions",
        explanation = "'It is about time we started' pairs naturally with asking if members have arrived and takes 'the meeting' as its object.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q31",
        prompt = "31. My younger brother is very much interested _____ studying robotics.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("on", "in", "for", "at"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Prepositions with Adjectives",
        explanation = "The standard preposition collocation is 'interested in'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q32",
        prompt = "32. Muktar went to Jimma _____ see his old friends.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("for", "because", "as to", "in order to"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Clauses of Purpose",
        explanation = "'In order to + base verb' expresses the purpose of traveling to Jimma.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q33",
        prompt = "33. I wish I _____ a pilot so that I can travel to different parts of the world.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("have been", "am", "were", "can be"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Subjunctive Mood",
        explanation = "An unreal wish in the present takes subjunctive 'were'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q34",
        prompt = "34. If you don't want to be broke, you _____ your money wisely.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("ought to do", "has used", "ought to use", "ought have used"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Modals of Advice",
        explanation = "'Ought to + verb' ('ought to use') gives present financial advice.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q35",
        prompt = "35. Students who came late this morning _____ to report to the Unit Leader's office.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("have told", "told", "would tell", "were told"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Passive Voice",
        explanation = "Students were instructed by staff, requiring past passive 'were told'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q36",
        prompt = "36. The girl is _____ to take care of herself.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("young", "enough old", "old enough", "old"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Adjective + Enough",
        explanation = "'Enough' follows the adjective it modifies: 'old enough to...'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q37",
        prompt = "37. They are working very hard on the project, and _____ they will complete it in time.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("convinced", "I am sure that", "hesitate", "I have no point"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Sentence Completion",
        explanation = "Only 'I am sure that' forms a grammatically complete main clause expressing confidence in timely completion.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q38",
        prompt = "38. My friend says that she _____ all her assignments already.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("has done", "will be doing", "will be done", "will do"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Present Perfect Tense",
        explanation = "Adverb 'already' with present reporting verb ('says') matches active present perfect 'has done'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q39",
        prompt = "39. Sentence closest in meaning: 'Rapid population growth is likely to lead to high cost of living.'",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is important to control population growth.",
            "Rapid population growth is a threat to our survival.",
            "It is important to control cost of living.",
            "High cost of living may result from rapid population growth.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Sentence Equivalence",
        explanation = "'A is likely to lead to B' is equivalent in cause-effect meaning to 'B may result from A'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q40",
        prompt = "40. Sentence closest in meaning: 'I wish I had talked to him when I saw him yesterday.'",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "When I saw him yesterday I should have talked to him.",
            "I talked to him when I saw him yesterday.",
            "I saw him yesterday and I avoided speaking to him.",
            "I saw him yesterday and was not interested to talk to him.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Sentence Equivalence",
        explanation = "Expressing past regret ('I wish I had talked') closely matches 'I should have talked to him'.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q41",
        prompt = "41. The fact that the composition of air is constant all over the world is an indicator of how",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("nature is uniform.", "nature works.", "we should change the nature.", "nature is stagnant."),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "Air having nearly constant global percentages (~79% N₂, ~21% O₂) demonstrates nature's uniformity across regions.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q42",
        prompt = "42. Air pollutant is said to be present when",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "We release carbon dioxide",
            "There is excess nitrogen",
            "There is excess oxygen",
            "We feel suffocated during breathing",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "The passage defines a pollutant as any substance present in amounts exceeding normal concentrations (nitrogen oxides/excess beyond normal atmospheric share).",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q43",
        prompt = "43. The writer of the passage thinks that",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "we can fully control air pollution.",
            "the scale of pollution is too wide to handle in our present capacity.",
            "our understanding of air pollution is low.",
            "individuals can contribute to handling indoor air pollution.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "The concluding paragraph notes that indoor pollution can be managed relatively easily starting with individual action at home.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q44",
        prompt = "44. A feeling of suffocation",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "has nothing to do with pollution.",
            "is a human nature.",
            "is indication of pollution.",
            "is a rare occurrence.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "Experiencing suffocation in poorly ventilated or closed spaces indicates air pollution or accumulated toxic gases.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q45",
        prompt = "45. Which statement is NOT stated in Reading Passage I?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "choosing what we eat or drink can give us life comfort.",
            "we have no role in the air we breathe.",
            "air pollution affects us all in different ways.",
            "we can choose or reject a food, a drink or a life comfort when we have the chance.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraph 1 lists food, drink, and a life comfort as three separate items people can choose or reject, rather than claiming food/drink produces life comfort.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q46",
        prompt = "46. The accumulation of carbon dioxide exhaled from lungs",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "is the same in all places.",
            "could result in serious illness and death.",
            "increases in an airtight room and could cause suffocation.",
            "is smaller and temporary in airtight rooms.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraph 3 warns that CO₂ buildup is only brief 'unless the room is really airtight,' where accumulation increases and causes suffocation.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q47",
        prompt = "47. An appropriate title for Reading Passage I could be",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Human contribution to air pollution",
            "How to tackle air pollution",
            "Causes and effects of air pollution",
            "Types of pollution",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "The passage defines pollutants, surveys both outdoor and indoor sources (causes), and details health consequences such as sick building syndrome and suffocation (effects).",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q48",
        prompt = "48. Which one of the following is NOT true according to Reading Passage I?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Our indoor activities contribute to air pollution.",
            "Industrial and vehicular exhausts are the main sources of indoor air pollution.",
            "Indoor pollution is relatively severe (sometimes exceeding outdoor pollution).",
            "Human beings cannot completely manage global outdoor air pollution.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "Industrial and vehicular exhausts cause outdoor air pollution; indoor pollution stems from poor ventilation, furnishings, adhesives, cosmetics, coal stoves, and fumes.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q49",
        prompt = "49. Which one of the following is mentioned as a source of indoor pollutants?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Industrial exhausts", "Particulate matters", "Car exhausts", "Cosmetics"),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "Paragraph 4 explicitly lists construction materials, furnishings, adhesives, cosmetics, and house dusts as sources of indoor pollutants.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q50",
        prompt = "50. Which one of the following is NOT characteristic of the sick building syndrome?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is the result of the combined effect of various diseases.",
            "It commonly occurs in homes with little or no ventilation.",
            "It is an indistinct collection of symptoms.",
            "It is becoming more common in big cities with small but over-furnished houses.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_1_SUMMARY,
        topicTag = "Reading Comprehension I",
        explanation = "The passage describes sick building syndrome as a vague constellation of symptoms from indoor chemical pollutants in poorly ventilated homes—not a mix of separate diseases.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q51",
        prompt = "51. As discussed in Reading Passage II, spirituality is about",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "how devotion to religion is the sole source of happiness.",
            "how we can lead our life properly.",
            "getting happiness solely by understanding the beauty of nature.",
            "recognizing and knowing more about the environment and existence in which we live.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 3 defines practicing spirituality as recognizing and seeking to understand the wonder and beauty of existence (through worship, meditation, or nature).",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q52",
        prompt = "52. The writer of Reading Passage II believes that",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "people always look for happiness in the wrong places.",
            "wealth, fame, and power are some of the factors that make us happy.",
            "wealth, fame, and power are not necessarily the right sources of happiness.",
            "the sources of happiness do not vary according to individuals.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 1 warns that chasing wealth, fame, looks, and power may lead one to search for happiness in the wrong places.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q53",
        prompt = "53. Which of the following is NOT an aspect of thinking positively?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Being concerned about your position",
            "Being thankful",
            "Enjoying the present experience",
            "Expecting good in the future",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 4 identifies positive thinking with being grateful (thankful), mindful (present), and optimistic (hopeful about the future)—not status anxiety.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q54",
        prompt = "54. According to Reading Passage II:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The choices we make are partly responsible for our level of happiness.",
            "Our genes do not influence our level of happiness.",
            "We have no control over the things that make us happy.",
            "We have total control over the things that make us happy.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "While genes and circumstances play a role, happiness is partly shaped by the choices we make.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q55",
        prompt = "55. Which of the following is NOT the writer's purpose in Reading Passage II?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "advise people that they need to form close relationships in order to be happy.",
            "suggest practical choices people can use to grow happier.",
            "tell people that they have full control over their happiness.",
            "inform people about the choices they have to make themselves happy.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 1 explicitly states happiness depends partly on factors we cannot control (genes, life circumstances), never claiming we have full control.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q56",
        prompt = "56. The writer of Reading Passage II believes that in order to be happy one",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "should have as many friends as possible.",
            "should have deeper understanding of friends' feelings.",
            "should be able to make others accept his/her thoughts.",
            "should give priority only to material benefits.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 2 stresses quality of close relationships—sharing feelings, empathy, mutual respect, and trust—over quantity of friends.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q57",
        prompt = "57. Which one of the following is NOT mentioned as a source of happiness?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Mutual respect", "Material things", "Helping others", "Sharing of feelings"),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Material possessions are described in Paragraph 1 as chasing happiness in the wrong places, unlike mutual respect, empathy, and helping others.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q58",
        prompt = "58. Based on Reading Passage II, which one of the following is NOT a way of practicing spirituality?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Engaging in meditation",
            "Devotion / prayer at worship",
            "Political leadership",
            "Appreciating nature",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 3 cites prayer/worship, yoga/meditation, and walking in nature as expressions of spirituality; political leadership is not mentioned.",
    ),
    ExamQuestion(
        id = "ee2014_nat_eng_q59",
        prompt = "59. People who do NOT have close relationships are",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "not concerned about happiness in life.",
            "happier than those who have.",
            "not as happy as those who have.",
            "care more about happiness in life.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        contextPassage = ENG_2014_NAT_PASSAGE_2_SUMMARY,
        topicTag = "Reading Comprehension II",
        explanation = "Paragraph 2 states that people who form close relationships tend to be happier than those who do not.",
    ),
)
