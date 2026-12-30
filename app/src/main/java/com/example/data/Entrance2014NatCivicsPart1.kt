package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Civics and Ethical Education (Natural Science)
 * Subject Code: 11 | Booklet Code: 271 | Questions 1 – 50
 */
fun createEntrance2014NatCivicsPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_civ_q01",
        prompt = "1. Among the agencies of justice, the ones where elders play a vital role are",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("supreme courts", "traditional courts", "conventional courts", "international courts"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Justice & Conflict Resolution",
        explanation = "Traditional/customary courts rely heavily on community elders (shimagelle) to mediate and resolve disputes locally.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q02",
        prompt = "2. Which one of the following is the principal duty of tax payers?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Make sure the imposed tax is based on their ability to pay.",
            "To pay tax based on horizontal and vertical principle.",
            "Fulfill their duty with regard to the action of government.",
            "To pay the same amount of tax for different amount of income.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Taxation Principles",
        explanation = "Fair taxation follows horizontal equity (equal earners pay equal tax) and vertical equity (higher earners pay proportionately more according to ability to pay).",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q03",
        prompt = "3. Which one of the following explains clearly the relationship between a constitution and other laws?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "A constitution is relatively permanent while other laws are often subject to change.",
            "The constitution contains detailed laws and principles while other laws are general.",
            "Both the constitution and other laws are made by parliament.",
            "Other laws are formulated with much more care compared to the constitution.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Constitution & Laws",
        explanation = "A constitution provides the fundamental, enduring framework of government (relatively permanent), while statutory laws address specific changing needs.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q04",
        prompt = "4. Among the following, which one makes voluntary associations distinct from other organizations? They are",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "organized to achieve public well-being.",
            "established as business firms.",
            "dependent on government.",
            "mainly political association.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Civic Participation",
        explanation = "Voluntary/civic associations are non-profit, independent citizen groups formed voluntarily to serve community and public well-being.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q05",
        prompt = "5. Which one of the following obligations of citizens is instrumental in solving conflict?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Paying tax", "Negotiation", "Assimilation", "Avoiding differences"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Conflict Resolution",
        explanation = "Negotiation allows conflicting parties to dialogue peacefully and reach mutually acceptable solutions.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q06",
        prompt = "6. Respecting the constitution of a country and abiding by it is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("a moral obligation", "a legal obligation", "a cultural obligation", "an economic obligation"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Rule of Law",
        explanation = "The constitution is the supreme law of the land; obeying it is a binding legal obligation enforceable by the state.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q07",
        prompt = "7. The people of Konso in South western Ethiopia protected the beautiful Konso landscape from environmental damage for centuries. Preservation of the environment in this way contributes to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("eco-tourism", "carbon emission", "deforestation", "global warming"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Environmental Conservation",
        explanation = "Konso's UNESCO-recognized cultural landscape and terraced conservation attract sustainable eco-tourism and protect biodiversity.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q08",
        prompt = "8. Maintaining labour discipline in a profession is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("unfair", "ethical", "wastage", "unnecessary"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Work Ethics",
        explanation = "Observing punctuality, honesty, and professional labor discipline is a core standard of workplace ethics.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q09",
        prompt = "9. Which one of the following is a strategy devised by the Ethiopian government to enhance the economic development of the country?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Dependency on goods from other countries",
            "Promoting industrialization before agriculture",
            "Creation of consumer society",
            "Agricultural Development Led Industrialization",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Economic Policy",
        explanation = "ADLI (Agricultural Development Led Industrialization) was adopted to raise agricultural productivity as the foundation for industrial growth.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q10",
        prompt = "10. Which one of the following characterizes a person who has a proper perception about his/her self?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Having an attitude of superiority",
            "Self-awareness",
            "Exaggerating one's weakness",
            "Being dominated by others",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Self-Reliance",
        explanation = "Self-awareness means holding an objective, balanced understanding of one's strengths and limitations.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q11",
        prompt = "11. Among the following, which one is true about the impact of dependency on nations? Dependency",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "limits the potential of poor countries for sustainable growth.",
            "creates a balanced relationship between rich and poor countries.",
            "provides opportunities for economic growth for poor countries.",
            "contributes to technology transfer from rich countries to poor ones.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Dependency & Self-Reliance",
        explanation = "Chronic foreign dependency weakens domestic capacity, fosters unequal terms of trade, and limits autonomous, sustainable growth.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q12",
        prompt = "12. In Equib, the member who collects money at the end among the members is considered to have",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("borrowed", "been insured", "received a dividend", "saved"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Saving & Indigenous Institutions",
        explanation = "Earlier recipients in Equib effectively borrow future contributions, whereas the final member accumulates all contributions over the full cycle and has strictly saved.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q13",
        prompt = "13. Among the following, one is an indicator of the enabling condition which saving creates for development:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Raising funds from depositors meant for investment",
            "Collecting money from depositors and spending it",
            "Keeping money in banks indefinitely",
            "Transferring depositors' money abroad",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Saving & Investment",
        explanation = "Financial institutions mobilize household savings from depositors to finance productive capital investment and national development.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q14",
        prompt = "14. Which one of the following makes part of cooperation among different countries?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Cooperation is established only during war times.",
            "Countries cooperate for reasonable use of natural and social resources.",
            "Countries cooperate to mismanage natural and historical heritages.",
            "Cooperation results when there is no common objectives to achieve.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "International Relations",
        explanation = "States engage in peaceful bilateral and multilateral cooperation for mutual benefit and equitable, sustainable use of shared resources.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q15",
        prompt = "15. A thought process which contributes to the attainment of objective judgment is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("objectivity", "ignorance", "reasoning", "subjectivity"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Pursuit of Wisdom",
        explanation = "Reasoning is the systematic mental process of evaluating evidence logically to reach fair, objective judgments.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q16",
        prompt = "16. In due process of conflict resolution and maintaining order and security, the observance of rule of law can be checked by",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "habeas corpus, nonpartisan trial and presumption of innocence.",
            "partial tribunal of courts in dealing with cases.",
            "the burden of the defendant to prove his/her innocence.",
            "the possibility of double jeopardy in exceptional cases.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Due Process & Rule of Law",
        explanation = "Due process requires habeas corpus against unlawful detention, an impartial court, and the presumption of innocence until proven guilty.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q17",
        prompt = "17. Which one of the following is NOT a necessary requirement for the acceptability and universal applicability of laws?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Non-violating other values of cultural groups.",
            "Creating blur of meanings and ambiguity.",
            "Easy to understand and without jargon expressions.",
            "Practicality and possibility to follow within the power of humanity.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Qualities of Just Laws",
        explanation = "Laws must be clear, unambiguous, practicable, and respect human dignity—creating ambiguity undermines justice and compliance.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q18",
        prompt = "18. Which one of the following is true about rule of law, constitution and constitutionalism?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The existence of written constitutions is the requirement for constitutionalism and rule of law.",
            "Constitutionalism is an aspect of government officials to advance their interests in the name of the constitution.",
            "Constitutionalism cannot be developed in the absence of written constitutions since there are no guidelines for constitutionalism.",
            "Constitutionalism and rule of law are almost synonymous that people shall abide by the command of the laws of the land.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Constitutionalism",
        explanation = "Rule of law and constitutionalism both require that both citizens and government officials abide strictly by supreme legal norms (even in states with unwritten constitutions like the UK).",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q19",
        prompt = "19. What can be generalized about the different struggles of the peoples of Ethiopia against autocratic rulers?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Ethiopian students' movement was initiated by the international influences than the internal political, social and economic realities.",
            "They were intended to self-determination and carry secessionist objectives of elites.",
            "Many of them were peasant rebellions against the increment of taxes, corruption, and maladministration by the central government.",
            "The outbreak of the 1974 Revolution was the first incident in the history of Ethiopia that challenged the status quo of the emperor.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Ethiopian Political History",
        explanation = "Major historical uprisings (such as the Woyane, Bale, and Gojjam rebellions) were predominantly peasant movements opposing heavy taxation, land alienation, corruption, and maladministration.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q20",
        prompt = "20. In diverse societies, some individuals or groups believe their own identities are superior and assume others are inferior and enemies. Such tendency is known as",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("national inclusiveness.", "ethnocentrism", "multiculturalism", "accommodative"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Diversity & Tolerance",
        explanation = "Ethnocentrism is judging other cultures as inferior while believing one's own cultural or ethnic group is inherently superior.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q21",
        prompt = "21. Which action demonstrates tolerance of diversity?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Imposing your ideas on others",
            "Exercising empathy for others",
            "Isolating yourself from people who have different viewpoints",
            "Passively listening others' viewpoints",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Tolerance & Equality",
        explanation = "Tolerance involves actively respecting differences and exercising empathy to understand others' perspectives.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q22",
        prompt = "22. Which one of the following statements explains the major characteristic feature of a democratic system?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "A democratic system should have a constitution given by an elected political party",
            "In a democratic system citizens may be partially treated",
            "A democratic system compromises the rights of thought, opinion and expression",
            "A democratic system demands active participation of all citizens",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Democratic System",
        explanation = "Democracy relies on active, informed participation of citizens in political and civic decision-making.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q23",
        prompt = "23. Which one of the following statements is true about the nature and structure of the Ethiopian state?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Ethiopia has now an ethno-linguistic federal state structure",
            "During the Derg regime, power was shared between the central and provincial governments",
            "Under Emperor Haile Selassie, Ethiopia was an absolutist federal state",
            "In its long history, Ethiopia has similar state structure",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Federalism in Ethiopia",
        explanation = "Since the 1995 FDRE Constitution, Ethiopia is organized as a federal democratic republic structured largely along ethno-linguistic lines (unlike the unitary imperial and Derg states).",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q24",
        prompt = "24. Which one of the following statements explains best the principle of Ethiopian foreign policy? Ethiopia's foreign policy",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "aims at getting economic aid from developed capitalist countries",
            "advances interference in the internal affairs of small neighboring countries",
            "promotes mutual economic development",
            "compromises the country's sovereignty and territorial integrity",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Foreign Policy",
        explanation = "Article 86 of the FDRE Constitution bases foreign relations on mutual respect, non-interference, and promoting mutual economic development.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q25",
        prompt = "25. One of the following statements is correct about the history of constitution in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The 1987 Constitution contains provisions about the rights of nations, nationalities and peoples",
            "The 1955 Revised Constitution asserted citizens' freedom of expression",
            "The 1931 Constitution made the king a constitutional monarch",
            "The 1995 Constitution fully addresses the political, economic and social rights of citizens",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Constitutional History",
        explanation = "The 1995 FDRE Constitution guarantees an extensive Bill of Rights covering civil, political, economic, social, and cultural rights in Chapter Three.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q26",
        prompt = "26. Unlike unlimited government, a limited government",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "exercises power without taking into account the interests of citizens",
            "does not take into account public opinion",
            "simply take major policy measures without consulting citizens",
            "institutionalizes and exercises accountability to the people",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Limited Government",
        explanation = "A constitutionally limited government operates under legal checks, separation of powers, and democratic accountability to its citizens.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q27",
        prompt = "27. Which one of the following statements explains the concept of gender equality in contemporary Ethiopia? It refers to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "equality of men and women to enjoy equal opportunity",
            "safeguarding the rights and interest of women only",
            "empowering women to dominate men",
            "limiting the power of men vis-à-vis women",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Gender Equality",
        explanation = "Gender equality ensures equal rights, responsibilities, and opportunities for both women and men.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q28",
        prompt = "28. Equal access in social services is important because",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "it provides all citizens equal living standards",
            "it creates the feeling of belonging and achievement among all citizens",
            "it creates identical distribution of resources among citizens",
            "it eliminates income disparity among citizens",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Equity & Social Services",
        explanation = "Equitable access to education, health, and public infrastructure strengthens national unity and gives every citizen a sense of belonging and opportunity.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q29",
        prompt = "29. Which one of the following statements explains the history of taxation in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The tax systems of monarchs was opposed by the peasants.",
            "Ethiopia had an effective and efficient system of tax collection",
            "In Ethiopia taxation started in the twentieth century",
            "All eligible tax payers are paying their share",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "History of Taxation",
        explanation = "Burdened by arbitrary and heavy feudal levies, Ethiopian peasants frequently protested and rebelled against monarchical tax systems.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q30",
        prompt = "30. Which part of the society should pay tax?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "being self-confident and make good decisions about their own lives.",
            "Corrupt officials who embezzle public money",
            "Big businessmen who gets loans from the banks",
            "assertive and proactive and endorse their own views regardless of others.",
        ),
        correctOptionIndex = 2, // C (original booklet item had mixed distractor text; businesspersons represent income-earning taxpayers)
        marks = 1,
        topicTag = "Taxation",
        explanation = "Entrepreneurs and income-earning businesspersons constitute active taxpaying sectors of society (noting this original 2014 booklet item contained scrambled distractor phrases from a self-reliance item).",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q31",
        prompt = "31. Which one of the following can be a personal quality of a dedicated Ethiopian citizen?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Showing concern and devotion to Ethiopia's sovereignty",
            "Insulting Ethiopia's official flag",
            "Becoming a legal member of the Ethiopian state",
            "Disseminating unverified news from unauthorized sources",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Patriotism & Citizenship",
        explanation = "Patriotic dedication is demonstrated through concern for the nation's welfare, sovereignty, and constitutional values.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q32",
        prompt = "32. Citizens can fight backwardness and poverty within the limits of their capacity through",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "increasing the size of their family",
            "hard working in businesses they engaged",
            "praying for a windfall fortune",
            "accepting poverty as God given",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Industriousness",
        explanation = "Consistent hard work, skill improvement, and productive enterprise are practical ways citizens overcome poverty.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q33",
        prompt = "33. An active young Ethiopian citizen can take part in voluntary activity through",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "assisting persons with illness for payments",
            "establishing a small scale enterprise to benefit oneself",
            "joining profit making organizations which sales commodities to society",
            "giving free service to aging citizens",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Volunteerism",
        explanation = "Voluntarism means freely offering one's time and service for community welfare without financial compensation.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q34",
        prompt = "34. Unlike personal responsibility, group responsibility entails you to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "do for your own good",
            "play some roles in your community",
            "contribute to the wellbeing of your family",
            "enjoy individual rights stated in the constitution",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Civic Responsibility",
        explanation = "Group or social responsibility goes beyond private self-interest or immediate family obligations to active roles serving the broader community.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q35",
        prompt = "35. One of the following actions demonstrates citizen's responsibility in their every walk of life?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Showing disrespect to the privacy of others",
            "Promoting personal interests at the expense of social interests",
            "Behaving in a proper way under any circumstances",
            "Violating the values and norms of the society",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Civic Responsibility",
        explanation = "A responsible citizen upholds ethical conduct, laws, and respect for others in every daily setting.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q36",
        prompt = "36. Citizens can protect natural resources and cultural heritages through",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "keeping the resources out of the reach of mankind",
            "using the resources fully and then replacing them by new similar ones",
            "using the resources in a responsible way",
            "replacing cultural heritages by modern industrial products",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Sustainable Stewardship",
        explanation = "Wise, sustainable utilization preserves natural ecosystems and historical heritage for both present and future generations.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q37",
        prompt = "37. In which economic system can an individual produce and sell the goods and services that earn him/her a good reward?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Planned economic system",
            "Mixed economic system",
            "Command economic system",
            "Free market economic system",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Economic Systems",
        explanation = "A free market economy prioritizes private enterprise, consumer choice, and profit incentives set by supply and demand.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q38",
        prompt = "38. Good work ethics refers to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "integrity at work place",
            "power to influence other fellow workers",
            "lack of reliability at work place",
            "inappropriate use of resources",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Work Ethics",
        explanation = "Work ethics encompass honesty, integrity, accountability, punctuality, and proper stewardship of workplace resources.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q39",
        prompt = "39. Which one of the following can be considered as consequence of dependency?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Dependable", "Feeling of melancholy", "Effectiveness at work", "Self-esteem"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Self-Reliance & Dependency",
        explanation = "Over-reliance on others erodes confidence and often fosters helplessness, low morale, and a feeling of melancholy.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q40",
        prompt = "40. The first step to combat against dependency should be",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "to become self-reliant",
            "negotiating with the influencing bodies",
            "creating a buffer zone around yourself",
            "to be aware of self-weaknesses",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Overcoming Dependency",
        explanation = "Building self-reliance begins with self-awareness—honestly identifying one's weaknesses and areas of dependency so they can be addressed.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q41",
        prompt = "41. Which one of the following characterizes best the practice of tax evasion?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is a fraud where people do not reveal their total income or pay the approximate tax.",
            "It is an unnecessary increment in the amount of tax for the sake of empowering leaders.",
            "It is a government imposition of higher amount of tax to demote dangerous businesses.",
            "It is a government initiated tax deduction to attract people into favored types of businesses.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Tax Compliance",
        explanation = "Tax evasion is an illegal act in which taxpayers deliberately conceal income or falsify returns to escape paying legally owed taxes.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q42",
        prompt = "42. Which one of the following is WRONG about tax avoidance?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is the act of changing one's business to one that pays less tax.",
            "It can be changing one's business into sectors favored by the government which are charged less taxes.",
            "It is done when business men/women are smart enough to decide the type of their business.",
            "It is implicit and illegal practice that people freed themselves from tax.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Tax Avoidance vs Evasion",
        explanation = "Unlike illegal tax evasion, tax avoidance legally reduces tax liability using lawful deductions, exemptions, or business choices.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q43",
        prompt = "43. Which one of the following is WRONG about Ethiopia's global or continental international contributions?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Ethiopia's being an exemplary customer of international development funds and monetary aid of IMF and World Bank.",
            "Ethiopia's being an exemplary defender of colonialism, African independence and establishment of the Organization of African Unity.",
            "Ethiopia's being a member of the League of Nations founded in 1920 to maintain global peace and cooperation.",
            "Ethiopia's participation in regional and international peacekeeping activities in South Korea, Congo, Rwanda, Burundi and others.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "International Relations",
        explanation = "Ethiopia was a resolute opponent (never a defender) of colonialism and championed African liberation and the founding of the OAU in 1963.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q44",
        prompt = "44. Which one of the following statements is true about the similarity between the House of Federation and House of People's Representatives?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Quorum of meetings of the two houses is the attendance of more than half of members of each house.",
            "Members of the two houses is represented by regional state council.",
            "Members of the two houses is accountable for the leading party.",
            "Every nation, nationalities and peoples of Ethiopia at least represented by one member of the two houses.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "FDRE Parliament",
        explanation = "Under Articles 58 and 64 of the FDRE Constitution, a quorum for meetings of both the HPR and HoF requires the presence of more than half of their members.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q45",
        prompt = "45. Which one is WRONG about the benefits of responsible citizens?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "There are prescribed social and personal responsibilities prioritized according to our place in the society and fulfilling them entails benefits for all.",
            "If persons are not willing to participate in wars of protecting their own nation, they are deprived of their rights regardless of their reasons.",
            "By shouldering one's responsibility and properly executing such responsibilities, one can develop self-esteem and self-belief.",
            "For any responsibility executed properly and successfully, there is reciprocal reward, implicit or explicit.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Rights & Responsibilities",
        explanation = "Citizens are not stripped of their fundamental human rights without due process or regardless of valid conscientious or legal exemptions.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q46",
        prompt = "46. Costs of shouldering and executing one's responsibilities include all EXCEPT one:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "slaughtering one's close families for national interest.",
            "sacrificing private interests.",
            "sacrificing their own lives.",
            "paying taxes and financial contributions from one's own incomes.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Civic Responsibility",
        explanation = "Carrying out civic duty may require time, taxes, private sacrifices, or defending the nation, never harming or killing one's family.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q47",
        prompt = "47. Which can be a FALSE statement about HIV/AIDS and related pandemics at the international level?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "HIV/AIDS is a unique phenomenon that highly affects poor countries in comparison with rich countries.",
            "Such pandemics affect all indiscriminately regardless of differences in color, sex, race, religion or occupation.",
            "Diseases like HIV/AIDS may have positive consequences in combating poverty in poor countries by facilitating international aid.",
            "Fighting diseases like HIV/AIDS demands intergovernmental cooperation, engagement of international organizations and humanitarian aid.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Global Health Issues",
        explanation = "Pandemics like HIV/AIDS devastate labor productivity, healthcare systems, and families, worsening poverty rather than combating it.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q48",
        prompt = "48. What is the importance of planning on production and consumption? It enables",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "us to understand what we want and the resources available",
            "mankind to use natural resources as they wish",
            "factories to emit unhealthy gases",
            "us to consume all the resources and money we have",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Planning & Saving",
        explanation = "Sound personal and economic planning aligns priorities and wants with the actual financial and material resources available.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q49",
        prompt = "49. Which one of the following affects the world of work negatively?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In a work environment, where the social interaction is strong people tend to like their work and can be satisfied with it.",
            "The existence of ethical standards which guide the professional responsibilities of workers assist the proper functioning of their jobs.",
            "Following certain ethical standards that prohibit the offence of co-workers, productivity of workers increases.",
            "In a workplace where the worker's relationship with others is not harmonious, the level of job satisfaction declines.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Workplace Relations",
        explanation = "Disharmonious workplace relationships generate stress and conflict, directly lowering morale and job satisfaction.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q50",
        prompt = "50. Self-reliant persons are known by",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "being self-confident and make good decisions about their own lives.",
            "self-awareness of their own strength and weaknesses to effectively win others.",
            "strength and effort to support themselves without the need of help from others.",
            "assertive and proactive and endorse their own views regardless of the views from others.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Self-Reliance",
        explanation = "Self-reliant individuals exhibit sound self-confidence and independent decision-making while still respecting and cooperating with others.",
    ),
)
