package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Civics and Ethical Education (Natural Science)
 * Subject Code: 11 | Booklet Code: 271 | Questions 51 – 100
 */
fun createEntrance2014NatCivicsPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_civ_q51",
        prompt = "51. What does the expression 'For a country to develop, a sound economic system is crucial' imply? A sound economic system",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "simply take into consideration the economic potential",
            "mobilize the existing resource in the country for genuine development.",
            "take into consideration exclusively the global economy",
            "merely take into consideration the manpower resource",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Economic Development",
        explanation = "An effective economic system efficiently mobilizes both human and natural domestic resources to generate sustainable development.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q52",
        prompt = "52. What do we mean by 'Improving one's own skill is imperative to stay competitive'?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "You do not need to adapt to new technologies",
            "If we fail to learn, we may not easily survive the struggle in life.",
            "Operating mobile phones are not as such important",
            "Operating television and radio is adequate",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Continuous Learning",
        explanation = "Rapid technological and workplace changes make lifelong learning and continuous skill upgrading essential to remain employable and competitive.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q53",
        prompt = "53. Which one of the following demonstrates the characteristics of a self-reliant person? He/she is one who",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "has good social skills such as sharing materials, ideas and ask for help.",
            "looks down on menial jobs.",
            "lacks confidence and the spirit of hard work.",
            "envies his/her friends when they score good results.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Self-Reliance",
        explanation = "Self-reliance embraces healthy interdependence—communicating openly, sharing ideas, and asking for help constructively when appropriate.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q54",
        prompt = "54. Which one of the following is a characteristic of a dependent person?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Courage to criticize others.",
            "Inconsistent in action and decisions.",
            "Initiative for general welfare.",
            "Ability to be dependable.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Self-Reliance",
        explanation = "Dependency leaves a person unsure of their judgment, often making their decisions and actions inconsistent.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q55",
        prompt = "55. Kidist is a university student who leads her life by planning. Which of the following activities relates to Kidist?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "She is extravagant",
            "She lacks time for study",
            "She lacks money to save",
            "She sets priorities for her activities",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Planning & Saving",
        explanation = "Living by a plan requires setting clear priorities so limited time and money go toward important goals first.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q56",
        prompt = "56. Abebe is a grade ten student. He has two sisters and two brothers. His family size is seven. His mother is a housewife while his father is a government employee. His father is the only source of livelihood. Which of the following is true about Abebe's family?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Its income and size of family are incompatible",
            "It sets goals and lead its life accordingly",
            "It has a family planning based on its income",
            "It does not need family planning and budget",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Family Planning & Budgeting",
        explanation = "A large household of seven supported by a single modest civil-servant salary illustrates a mismatch between family size and household income.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q57",
        prompt = "57. Which of the following describes the importance of social and political participation?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Being elected as a representative of people and advance your own interest.",
            "Lobbying government officials to solve community problems.",
            "Participating in youth associations to primarily benefit your own self.",
            "Being elected as representative of people and back only your political party.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Civic Participation",
        explanation = "Civic participation allows citizens to engage public officials peacefully and lobby for solutions to shared community problems.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q58",
        prompt = "58. Obang has a good skill of using information. Which of the following is true about Obang?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "He has a talent and skill to get information with no skill of using it.",
            "He has the knowledge of the sources of information but does not know how to use it.",
            "He is not familiar with the sources of information and how to use it.",
            "He has the ability to find, evaluate, analyze and arrange information.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Information Literacy",
        explanation = "Information literacy involves locating, critically evaluating, analyzing, and organizing information for sound decision-making.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q59",
        prompt = "59. An idea or thought that comes from the analysis of facts is known as",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Information", "Knowledge", "Wisdom", "Concept"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Pursuit of Wisdom",
        explanation = "In Civics curriculum definitions, raw data organized meaningfully becomes information, while analyzing and understanding those facts generates knowledge.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q60",
        prompt = "60. Which one of the following is the importance of truthfulness?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is the quality of ruthless individuals",
            "It makes you become mistrusted by others",
            "It helps you to earn reputation from others.",
            "Enables us to hide our wrong doings",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Honesty & Integrity",
        explanation = "Being truthful builds trust, credibility, and a strong personal reputation in society.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q61",
        prompt = "61. Which one of the following actions helps to minimize extravagant practices?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Avoiding buying things",
            "Buying things for no reason",
            "Fixing a budget before shopping",
            "Avoiding any social ceremonies which require money",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Saving & Budgeting",
        explanation = "Preparing and sticking to a shopping budget prevents impulse buying and curbs extravagant spending.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q62",
        prompt = "62. Which one of the following statements best defines planning?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is to systematically use available resources so as to achieve our goal",
            "It is the ability to face something we didn't intend",
            "It is to work out what we need to do in order to achieve unintended goal",
            "It is the ability to do something which is not carefully organized",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Planning",
        explanation = "Planning is the deliberate, systematic organization of available time and resources to reach intended goals.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q63",
        prompt = "63. One of the following statements summarizes the role of civic societies:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "They do not interfere in the affairs of government",
            "They work to mobilize youth for active participation for progress",
            "They are organization which do not manifest the will of citizens",
            "They only represent the voiceless segments of the society",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Civic Societies",
        explanation = "Civic societies encourage public participation—including mobilizing youth—to promote democratic accountability and social progress.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q64",
        prompt = "64. Which one of the following statements describes the necessity of knowledge in society?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Knowledge may not help a given society to creatively solve its problems",
            "Knowledge mainly serves to understand what exists outside a given society",
            "Knowledge benefits only the individual who acquires it",
            "Knowledge requires an inclusive society to serve as a key resource for development",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Pursuit of Wisdom",
        explanation = "Broadly shared in an inclusive society, knowledge becomes a collective driver of innovation and national development.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q65",
        prompt = "65. Abebe is renowned for his strict adherence to truth; as he",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "is honest and not telling any lies",
            "scrutinizes rules which he thinks are untruthful",
            "always fight against liars",
            "is open-minded to listen to lies",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Truthfulness",
        explanation = "Strict adherence to truth means practicing consistent honesty and refusing to tell lies.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q66",
        prompt = "66. Which one of the following explains best the indivisibility of rights?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The right to prosper is respected without respecting the right to property.",
            "Human rights and democratic rights are independent from each other.",
            "The prevalence of democratic rights ensures the respect of human rights.",
            "The different rights stated in the constitution are unrelated to each other",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Human & Democratic Rights",
        explanation = "Human and democratic rights are indivisible and mutually reinforcing: upholding democratic rights helps protect fundamental human rights.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q67",
        prompt = "67. Which one of the following describes best the importance of tolerance for multicultural Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "All Ethiopians need to have identical views",
            "We have to be offended when we see the cultures of others",
            "We are irresponsible for the respect of rights of everyone",
            "It enables peaceful coexistence among ethnic groups",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Unity in Diversity",
        explanation = "Mutual respect and cultural tolerance allow Ethiopia's diverse nations and peoples to live together in peace and cooperation.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q68",
        prompt = "68. Which of the following is true about the democratization process in Ethiopia since the 20th century?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The recurrence of student uprisings exposed Emperor Haile Selassie's repressive regime to the outside world.",
            "Derg was notorious for its repression and bloody rule that enabled it to stay in power.",
            "Emperor Haile Selassie was able to meet people's demand for freedom and democracy.",
            "Emperor Haile Selassie's autocratic rule made the situation in Ethiopia worse.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Democratization in Ethiopia",
        explanation = "The Ethiopian student movement of the 1960s–1970s articulated democratic demands ('Land to the Tiller') and exposed the imperial regime's oppression internationally.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q69",
        prompt = "69. Ethiopia has signed a number of international conventions and agreements. Which of the following explains the importance of signing these conventions and agreements?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Ethiopia's sovereignty is being compromised",
            "It spoils the cultures and values of Ethiopia",
            "It helps Ethiopia to attract foreign investments",
            "It threatens Ethiopian internal peace and security",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "International Agreements",
        explanation = "International legal commitments enhance stability, trade partnerships, and investor confidence, helping attract foreign investment and cooperation.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q70",
        prompt = "70. Ethiopia has diplomats in many countries of the world. What is the importance of boosting foreign relations for Ethiopian development? It enables",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "a foreign country to exploit Ethiopian natural resources.",
            "Ethiopia to assure its national interests in the global arena.",
            "Ethiopia to import a foreign country's dressing styles.",
            "the foreign countries to protect their own interest and benefits.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Diplomacy",
        explanation = "Active diplomacy safeguards Ethiopia's national security, trade, and development interests in international forums.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q71",
        prompt = "71. There are negative consequences of dependency. It paralyzes the self-esteem, self-confidence of individuals and economic progress, sovereignty of nations. Based on these facts, one can conclude that",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "we can avoid dependency if we want to avoid its bad consequences.",
            "minimizing the nature of dependency and cultivating reciprocal contributions can normalize the negative impacts of dependency.",
            "by avoiding dependent people, we can establish a society with good self-esteem and national strength.",
            "since dependency is natural, we change its negative consequences.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Self-Reliance",
        explanation = "Since dependency generates negative personal and national consequences, building self-reliance and avoiding dependency prevents those harms.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q72",
        prompt = "72. To effectively fight contraband, governments need to collaborate with citizens. While citizens understand its consequences and responsibilities, governments can",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "close all the borders where there are susceptible contrabandists.",
            "institutionalize contraband in a way that government can take its shares from the income.",
            "ban contraband by law and take proper measures when it is committed.",
            "promote local products and avoid foreign products in the market.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Rule of Law & Economy",
        explanation = "To combat illicit smuggling (contraband), governments enact clear laws prohibiting it and enforce legal penalties against offenders.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q73",
        prompt = "73. Identify the statement that explains best the relationship between money, capital and world politics in financing development effort in a country.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Funding policies of international monetary organizations must be based on the principles and demands of the developing countries.",
            "The developed countries use international monetary institutions to assume political and cultural leadership of developing countries.",
            "Developed countries use international monetary institutions to meet the national political objectives of the developing countries.",
            "International monetary organizations give loans and grants when developing countries satisfy some specified conditions.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Global Political Economy",
        explanation = "Multilateral financial institutions (such as the IMF and World Bank) commonly attach policy conditionalities to loans and grants.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q74",
        prompt = "74. Studying the behaviors of individual agents alone is not enough; we need to understand the cumulative picture of what goes on in the economy. Doing so is the paradigm of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("microeconomics", "macroeconomics", "mesoeconomics", "both micro and macroeconomics"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Economic Concepts",
        explanation = "Macroeconomics examines the aggregate, economy-wide picture—GDP, inflation, unemployment, and national growth.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q75",
        prompt = "75. Which one of the following is NOT a proper and legitimate role of associations in civic participations?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Mobilize and ignite citizens for political transition.",
            "Serve as forums to analyze the problems of the community.",
            "Help extensively in the participation of citizens in policy making.",
            "Better access to analyze the information about the problems of the people.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Civic Associations",
        explanation = "Voluntary civic associations are non-partisan platforms for community dialogue, advocacy, and policy participation rather than partisan bodies instigating political regime transitions.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q76",
        prompt = "76. Mr. John is a leader who utilizes motivation. This means",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "he uses powerful words to force workers.",
            "he engages in mobilizing workers by innovative mechanisms.",
            "he mobilizes workers to support him in assuming leadership position.",
            "he devises his own laws that guide the organizational activities.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Leadership",
        explanation = "Motivational leaders inspire and mobilize team members constructively through positive, innovative engagement rather than coercion.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q77",
        prompt = "77. Which one of the following statements explains what reasoning and objectivity mean?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Objectivity is a process of thought that helps to make reasonable judgment",
            "Reasoning and objectivity are incompatible components of knowledge and judgments",
            "When knowledge and objective put together, they can give rise to reasonable judgment",
            "Reasoning is a process of thought that helps to make objective judgment",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Pursuit of Wisdom",
        explanation = "Reasoning is the logical thought process applied to facts so that we can reach unbiased, objective judgments.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q78",
        prompt = "78. While we gather information from different sources like media, public discussions, books, and observations, proper use of information as an outcome of interpretation and analysis is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "to shape public visions in the government and its organizations so as to foster the success of parties.",
            "to mobilize the audiences towards prescribed goals of particular groups.",
            "to advance knowledge and enhance our practical capabilities to act in certain manner that enrich common good.",
            "to differentiate supporters and opponents and set one's proper mechanism of dismissing opponents.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Pursuit of Wisdom",
        explanation = "Ethical, informed citizens analyze information to deepen knowledge and act constructively for the common good.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q79",
        prompt = "79. Which one of the following statements is correct about payment of tax and tax payers?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Everyone as a legal citizen is responsible to pay taxes since he/she is benefiting from public services.",
            "Any citizen who has an income that satisfies minimum requirement of responsibilities is to pay tax.",
            "Everyone who has an income for his/her subsistence should pay tax since tax is a portion of one's income.",
            "Business men/women are more responsible to pay tax because the amount of tax is more preferable by the government.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Taxation & Citizenship",
        explanation = "Taxation funds public goods and services (roads, schools, healthcare, security) from which citizens benefit, making honest tax payment a core civic duty.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q80",
        prompt = "80. Which statement shows the advantages and disadvantages of parliamentary and presidential systems of government?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In a presidential system, the president heads the executive branch and the legislative one and this gives the system a power to check and balance.",
            "Since enacting laws is easier in a presidential system of government than in a parliamentary system, adopting presidential system is better.",
            "In a parliamentary system since the Prime Minister is the head of the executive and member of the legislative branch, it weakens the possibility of checks and balances.",
            "In a presidential system of government, the president has the power to make treaties with other nations with his/her freedom of practicing according to the treaty.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Systems of Government",
        explanation = "A classic critique of parliamentary systems is the fusion of executive and legislative powers—the Prime Minister leads the majority party in parliament, which can weaken strict checks and balances.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q81",
        prompt = "81. Among the basic principles of the Ethiopian constitution, the one which vests power on nations, nationalities and peoples of Ethiopia is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the supremacy of the constitution",
            "accountability of the government",
            "separation of state and religion",
            "the sovereignty of the people",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "FDRE Constitutional Principles",
        explanation = "Article 8 of the FDRE Constitution enshrines the sovereignty of the Nations, Nationalities, and Peoples of Ethiopia as the ultimate source of sovereign power.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q82",
        prompt = "82. Helen is a member of an advocacy group giving awareness on constitutional rights and responsibilities. When factory workers threatened to seize property over pay demands, she advised them to demand their rights appropriately without abandoning their duties. This demonstrates that",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "rights and responsibility must be kept in balance.",
            "absence from duty is justified so long as demands are not met.",
            "rights are more important than responsibility.",
            "one must demand his/her rights by all means.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Rights & Responsibilities",
        explanation = "Constitutional rights go hand-in-hand with civic duties; advocating rights legitimately requires respecting laws and fulfilling responsibilities.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q83",
        prompt = "83. Which one of the following statements is correct about accountability of government?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The police are denied to use violence even in dangerous conditions.",
            "Some members of the executive are not obliged to follow the law of the land.",
            "To make office bearer actions open to be inspected.",
            "To hold officials responsible for wrong doings.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Transparency & Accountability",
        explanation = "Accountability specifically means holding public officials answerable and legally/politically responsible for their decisions and wrongdoing (whereas C describes transparency).",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q84",
        prompt = "84. Constitutional provisions state that all powers not given exclusively to the federal government alone, or concurrently to the federal government and the states, are reserved to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("the republic president", "the state", "the prime minister", "the federal"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Federalism",
        explanation = "Under Article 52(1) of the FDRE Constitution, all residual powers not granted exclusively to the Federal Government or concurrently to both levels belong to the States.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q85",
        prompt = "85. When rulers exercise unlimited power in a country, the outcome is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("upholding rule of law", "absolute security", "promotion of shared rule", "deciding on matters as they wish"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Rule of Law",
        explanation = "Unchecked, unlimited power leads to arbitrary governance where rulers decide matters at their own discretion rather than under law.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q86",
        prompt = "86. Which one of the following indicates the outcome of traditional conflict resolution mechanisms?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Respecting the laws of the country",
            "End with a win-win solution",
            "Working jointly on common problems",
            "Sport activities",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Conflict Resolution",
        explanation = "Traditional reconciliation seeks restorative consensus and community harmony rather than zero-sum verdicts, aiming for a win-win resolution.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q87",
        prompt = "87. Constitutionalism is the feature of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("fascist rule", "unlimited government", "totalitarian rule", "limited government"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Constitutionalism",
        explanation = "Constitutionalism exists only under limited government where state authority is bounded by supreme law and citizens' rights.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q88",
        prompt = "88. One of the following methods is appropriate to struggle against an act of injustice in the context of Ethiopian society?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Taking a case to the legal court to ensure one's rights.",
            "Engaging in violent means against the suspected criminal.",
            "Destroying the moral values of the wrongdoer.",
            "Devaluing the informal laws of the society when they are to be used.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Justice & Legal Remedies",
        explanation = "Seeking legal redress through established courts protects rights peacefully under the rule of law.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q89",
        prompt = "89. Among the following statements, one is correct regarding the concept of equality in terms of individual interest and public interest. Which one?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Individual interest is more important than public interest.",
            "Equal protection of individuals is guaranteed so long as it has no adverse effect on public interest.",
            "Equality implies getting whatever one wishes.",
            "Individuals have the right to equality with a limitation.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Individual vs Public Interest",
        explanation = "Individual rights and equality are protected while balancing against harm to public safety, welfare, and the common interest.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q90",
        prompt = "90. Sharing responsibility in carrying out different activities fairly is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("equality of benefit", "services", "welfare", "equality of burdens"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Justice & Equality",
        explanation = "Justice requires fair equality of both benefits (opportunities/rewards) and burdens (duties/responsibilities).",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q91",
        prompt = "91. Which of the following explains best the formulation of the 1995 FDRE's constitution? It was formulated by",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("constitutional commission", "the House of Federation", "the parliament", "Nations and Nationalities"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Constitutional History",
        explanation = "The draft 1995 FDRE Constitution was prepared by an appointed Constitutional Commission (prior to ratification by the elected Constitutional Assembly representing Ethiopia's Nations, Nationalities, and Peoples).",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q92",
        prompt = "92. Your Civics and Ethical Education teacher told you that you need to abide yourself by the rule of law. What does she mean by this? You need to respect",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "your school director more than anyone else",
            "the law and act according to the law",
            "government officials more than anyone else",
            "all your teachers more than anyone else",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Rule of Law",
        explanation = "Abiding by the rule of law means respecting enacted laws and conducting oneself strictly within legal bounds.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q93",
        prompt = "93. Which of the following is true about equality after the transition to democracy in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "All peoples of Ethiopia participate in decision making through their representatives.",
            "There is an absolute equality among all Nations, Nationalities and Peoples.",
            "All Nations, Nationalities and Peoples are receiving identical treatment and reward.",
            "Few military leaders control political power in a highly centralized government.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Democratic Transition",
        explanation = "Democratic federal governance enables all Ethiopian peoples to participate in public decision-making through elected representatives.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q94",
        prompt = "94. Your Civics and Ethical Education teacher told you that you have to respect gender equality at your home. What does she mean by that?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Boys are not supposed to work in the house",
            "The right place for girls is at home, not school",
            "Boys must help their sisters in the house",
            "Women are not capable of doing the job that men can do",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Gender Equality",
        explanation = "Gender equality at home involves dismantling unfair gender stereotypes and sharing household chores equitably among brothers and sisters.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q95",
        prompt = "95. Which one of the following is the importance of a fair distribution of social services?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It results in skirmish among people",
            "It improves the lives of people",
            "It benefits only some sections of the people",
            "It is necessary to prohibit democracy",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Social Justice",
        explanation = "Equitable distribution of healthcare, clean water, and schools uplifts living standards across all regions and communities.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q96",
        prompt = "96. Identify the true statement about the functions of courts under different political systems in Ethiopia.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "During the monarchical period, the Supreme Court was the last appellate court.",
            "During the Derg regime, cases which involve serious crimes were handled by first instance court.",
            "In a unitary system, both federal and regional government have their own judiciary system.",
            "In a federal system, issues of higher value which involve the federal government are seen by higher courts.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Judiciary System",
        explanation = "Under federalism, dual courts allocate serious federal matters to higher federal courts (whereas during the monarchy the Emperor's Chilot held final appeal, and unitary systems lack separate state judiciaries).",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q97",
        prompt = "97. Identify the type of tax that is categorized under an indirect type of tax.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Value Added Tax", "Income Tax", "Business profit tax", "Rental Tax"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Public Finance & Taxation",
        explanation = "Value Added Tax (VAT) is levied on consumption and collected via sellers from consumers, making it an indirect tax unlike direct taxes on income, profits, or rent.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q98",
        prompt = "98. Admasu believes in the equality of all citizens. Which one of the following demonstrates best Admasu's behavior?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "He treats people with disabilities the same as his other friends",
            "He respects some people over the others",
            "He overlooks the views of his friends",
            "He wants only boys, not girls, to come to school",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Equality & Inclusion",
        explanation = "Respecting citizens' equality includes treating persons with disabilities with equal dignity, respect, and inclusion.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q99",
        prompt = "99. What is the difference between the idea of chauvinism and warmonger?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Chauvinism refers to having irrational belief in superiority or dominance of one's own people unlike warmonger.",
            "Warmonger stands for showing aggressive patriotism unlike chauvinism.",
            "Chauvinism refers to promoting aggressions towards other group unlike warmonger.",
            "Warmonger refers to having excessive nationalism intended to dominate others unlike chauvinism.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Patriotism vs Chauvinism",
        explanation = "Chauvinism is blind, irrational belief in the superiority of one's own group or nation over others, whereas warmongering specifically promotes aggression and warfare.",
    ),
    ExamQuestion(
        id = "ee2014_nat_civ_q100",
        prompt = "100. As a student, which one of the following demonstrates best your responsibilities?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Studying hard only not helping your family",
            "Disrespecting the viewpoints of your classmates",
            "Taking part in an activity which contributes to the good of the society",
            "Not participating actively outside of the school",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Student Civic Duties",
        explanation = "Alongside diligent study, a responsible student respects others, helps family, and engages in constructive community service.",
    ),
)

fun createEntrance2014NatCivicsQuestions(): List<ExamQuestion> =
    createEntrance2014NatCivicsPart1() + createEntrance2014NatCivicsPart2()
