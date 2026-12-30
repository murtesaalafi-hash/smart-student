package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val CIVICS_2014_CASE_STORY =
    "Case Summary (Questions 68–69):\n" +
        "A private limited company led by an experienced professor/manager instructs the HR officer to hire staff who easily follow his orders. Consequently, most employees recruited are the manager's friends, former classmates, or relatives of the owner, with very few selected strictly on merit—though the company remains profitable."

fun createEntrance2014SocCivicsQuestions(): List<ExamQuestion> =
    createEntrance2014SocCivicsPart1() + createEntrance2014SocCivicsPart2()

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Civics and Ethical Education (Social Science)
 * Subject Code: 11 | Booklet Code: 254 | Questions 51 – 100
 */
fun createEntrance2014SocCivicsPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_soc_civ_q51",
        prompt = "51. Work is the primary driver of national development, yet many nations including Ethiopia remain less developed. What can be a problem in relation to work culture?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Cumulative individual progress from hard work supports social development.",
            "Material benefit is one—but not the only—reward expected from hard work.",
            "The majority of Ethiopians do not work hard and only consume what others produce.",
            "Even though people work hard, some pursue personal enrichment without regard for broader social development.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Industriousness & National Development",
        explanation = "When diligent work effort is disconnected from social ethics, public accountability, and collective national development goals, broader societal progress lags.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q52",
        prompt = "52. Which one of the following best characterizes the contemporary Ethiopian economic system?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Since it is predominantly government-oriented, it is unique.",
            "It is an import-led growth model.",
            "It is aligned to free-market economy principles.",
            "It is strictly a command economic system.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Ethiopian Economic System",
        explanation = "Following post-1991 economic reforms, Ethiopia transitioned away from a centralized command system toward market-oriented economic principles with state strategic guidance.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q53",
        prompt = "53. Which one of the following best explains the quality of an effective leader to promote public participation? An effective leader is one who:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "is purely theoretical and sets unrealistic goals",
            "positively touches others morally and socially",
            "only performs narrow routine functions",
            "gives an arbitrary reason to do something",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Leadership & Public Participation",
        explanation = "Ethical, inspiring leaders connect with citizens morally and socially, motivating voluntary civic engagement.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q54",
        prompt = "54. Which one of the following is true according to the scientific theory of truth?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Truth is completely relative to space and time.",
            "Truth is measured solely by personal usefulness.",
            "Truth depends purely on objective facts.",
            "Truth is rigid and never revised.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Theories of Truth",
        explanation = "The scientific (correspondence) conception grounds truth in empirical observation and objective, testable facts rather than subjective desire.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q55",
        prompt = "55. Identify the statement that best explains the scientific method of collecting and analyzing data:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Data collection methods depend arbitrarily on researcher bias.",
            "Qualitative data are gathered only as internet statistics.",
            "Hypotheses are accepted as facts without undergoing testing.",
            "Data collected and analyzed for specific purposes help generalize and make sound recommendations.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Scientific Data Analysis",
        explanation = "Systematic data gathering and analysis test hypotheses empirically so researchers can draw reliable conclusions and policy recommendations.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q56",
        prompt = "56. Which one of the following contributes to living within the limits of one's income?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Spending beyond the limits of one's resources",
            "Using public property appropriately",
            "Extravagance",
            "Planning",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Budgeting & Saving",
        explanation = "Careful personal budgeting and financial planning keep household spending aligned with actual income.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q57",
        prompt = "57. Under the FDRE Constitution, the mandate given to the House of Federation excludes:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "representing Nations, Nationalities, and Peoples of Ethiopia.",
            "representing the regional states of Ethiopia.",
            "appointing members of the Council of Ministers.",
            "deciding on federal–regional budget distribution formulas.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "FDRE Organs of Government",
        explanation = "Nomination of Council of Ministers members belongs to the Prime Minister and approval to the House of Peoples' Representatives, not the House of Federation.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q58",
        prompt = "58. Lemi and Rahawa, two 18-year-old grade twelve students, organized a school forum creating awareness about citizens' rights, including voting for class representatives. Their advocacy exemplifies:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "cultural participation",
            "social participation",
            "political participation",
            "economic participation",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Types of Civic Participation",
        explanation = "Educating peers about constitutional rights, governance, and voting exemplifies active political participation.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q59",
        prompt = "59. The relationship and difference between rules and laws is that:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "laws are derived from rules",
            "rules and laws are always identical",
            "rules give rise to laws",
            "rules are derived from laws",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Rule of Law • Rules vs Laws",
        explanation = "Statutes and constitutions establish primary legal frameworks (laws), from which institutional regulations and specific operational rules derive their authority.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q60",
        prompt = "60. Which one of the following characterizes truth?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Verification through unreliable sources",
            "Unmerited judgments in a court of law",
            "Being in accord with fact or reality",
            "Being purely a symbolic narrative",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Pursuit of Wisdom & Truth",
        explanation = "Truth is defined by correspondence with verified fact and objective reality.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q61",
        prompt = "61. All of the following promote the common good EXCEPT:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "equality across genders and diversified groups.",
            "sustaining the status quo regarding gender inequality issues.",
            "national sovereignty and security.",
            "prevalence of justice and social harmony.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Common Good & Gender Equality",
        explanation = "Maintaining oppressive gender inequality harms societal development and violates the inclusive common good.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q62",
        prompt = "62. One can effectively practice his/her national responsibility as a citizen by:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "taking public property by means like looting.",
            "focusing only on personal gain while leaving social duty to others.",
            "engaging in violent acts for selfish interests.",
            "resolving misunderstandings and conflicts through peaceful ways.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "National Responsibility",
        explanation = "Resolving differences through peaceful dialogue and respect strengthens national stability and responsible citizenship.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q63",
        prompt = "63. Veteran taxi driver Mr. Guluma was hit by an intoxicated driver through no fault of his own, yet he took the injured man to the hospital and reported the incident to police. What can be said about Guluma's action?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "He was a criminal and should not be freed by the court.",
            "There is nothing noteworthy about his actions.",
            "He acted irresponsibly toward the drunk driver.",
            "He was responsible for his actions.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Moral & Legal Responsibility",
        explanation = "Rendering emergency humanitarian aid and cooperating transparently with law enforcement demonstrates exemplary civic responsibility.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q64",
        prompt = "64. When some youths pursue effortless shortcuts to quick cash in digital hype rather than productive labor, evaluating this trend reveals that:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "government should ignore other sectors to focus solely on quick online speculation.",
            "traditional agriculture and manufacturing should be completely abandoned.",
            "every shortcut automatically develops national industry.",
            "relying on effortless shortcuts may erode strong work habits as well as personal and national self-reliance.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Work Ethics & Self-Reliance",
        explanation = "While legitimate technology is beneficial, valuing get-rich-quick shortcuts over disciplined productive effort undermines long-term industriousness and self-reliance.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q65",
        prompt = "65. Which one of the following states both pros and cons of economic globalization?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "While carrying risks and negative effects, economic globalization enriches economic ideas and technology exchange among nations.",
            "Because globalization uses technology, it never affects national economies.",
            "Global economic ties are harmful so countries should avoid all trade.",
            "Economic globalization has zero relevance to agricultural nations.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Globalization",
        explanation = "Economic globalization creates opportunities for capital, technology, and knowledge exchange alongside competitive pressures and uneven risks.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q66",
        prompt = "66. Social media exposes us to conflicting claims about the same topic. To resolve confusion about conflicting claims, one needs:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "blind guesses without sources.",
            "ridiculing every source of information.",
            "careful observation to cross-check the facts.",
            "accepting the first post encountered.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Information Literacy",
        explanation = "Cross-checking claims against verified, observable facts and credible independent sources guards against misinformation.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q67",
        prompt = "67. Rights and civic obligations are reciprocal; if citizens fail to perform lawful duties:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "universal rights mean laws can never sanction anyone.",
            "the government randomly swaps unrelated duties.",
            "there may be lawful situations where exercising certain rights becomes restricted.",
            "individuals may ignore legal obligations at will.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Rights & Obligations",
        explanation = "Lawful failure to fulfill duties (such as violating criminal law or court orders) can lawfully lead to restriction of certain rights like freedom of movement.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q68",
        prompt = "68. According to the recruitment case summary, the organization's hiring procedure is best evaluated as:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "a process showing exemplary corporate fairness.",
            "one which lacks transparency and accountability in recruitment procedures.",
            "fully transparent and purely merit-based.",
            "setting an ideal standard of equal opportunity.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Accountability & Meritocracy",
        explanation = "Hiring friends, classmates, and relatives for personal compliance violates merit-based transparency and fair recruitment accountability.",
        contextPassage = CIVICS_2014_CASE_STORY,
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q69",
        prompt = "69. Inspecting the staff composition in the case summary, one can conclude that:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the organizational culture relies on favoritism and failed to entertain diversity.",
            "the company champions equal inclusion across all backgrounds.",
            "merit criteria strictly govern every promotion.",
            "private profitability automatically excuses nepotism as equitable.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Fairness & Diversity in Organizations",
        explanation = "Favoring insiders and relatives narrows workplace diversity and relies on cronyism rather than equal opportunity.",
        contextPassage = CIVICS_2014_CASE_STORY,
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q70",
        prompt = "70. Ethiopia's victory over colonizers at Adwa, inspiration of anti-colonial Ethiopianism, and founding participation in continental/international organizations like the OAU and UN demonstrate:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Ethiopia participated in world affairs only under coercion.",
            "Ethiopia was invisible in modern global political history.",
            "Ethiopia gained no diplomatic standing from founding memberships.",
            "sustained national sovereignty and active statecraft throughout Ethiopia's modern history.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "National Sovereignty & Diplomacy",
        explanation = "Defending independence at Adwa and co-founding major international bodies reflect Ethiopia's sovereign standing in global diplomacy.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q71",
        prompt = "71. Which one of the following is an adverse effect of corruption?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Protecting public resources from depletion.",
            "Reduction in the capacity for public investment.",
            "Greater job opportunities for the most qualified citizens.",
            "Reduction in income disparities among citizens.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Effects of Corruption",
        explanation = "Corruption diverts scarce public funds into private pockets, shrinking resources available for public infrastructure, health, and education investment.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q72",
        prompt = "72. Two young students from Somali and Gambela visited Unity Park's regional cultural pavilions in Addis Ababa, learning about diverse traditional homes, dress, and instruments. What lesson did they take away?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Forcing everyone into one uniform culture",
            "Respect for all cultures across the country",
            "Superiority of one culture over others",
            "Benefits of erasing local heritage",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Cultural Equality & Mutual Respect",
        explanation = "Appreciating regional traditions fosters mutual respect, cultural tolerance, and unity in diversity.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q73",
        prompt = "73. Which one of the following is a constructive contribution of responsible citizens in the operation of justice?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Abiding by the laws of one's nation",
            "Opposing injustice only when it harms oneself personally",
            "Letting corruption go unchecked",
            "Remaining passive toward human rights abuses",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Justice & Citizen Responsibility",
        explanation = "Voluntary law-abiding conduct and respect for legal institutions allow the justice system to operate effectively.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q74",
        prompt = "74. Young students organized an awareness club opposing prejudice and mistreatment against local potters and craft artisans. They are combating:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "racial discrimination",
            "occupation-based discrimination",
            "religious segregation",
            "gender-based discrimination",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Equality & Anti-Discrimination",
        explanation = "Prejudice against potters, weavers, tanners, or blacksmiths constitutes harmful occupation-based discrimination contradicting the dignity of all labor.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q75",
        prompt = "75. Which one of the following reflects a positive attitude toward work?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Arriving at the workplace on time shows respect for one's work.",
            "Manual laborers deserve contempt compared with office staff.",
            "White-collar work is inherently superior to blue-collar work.",
            "Work exists solely to hoard money regardless of ethics.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Work Ethics & Punctuality",
        explanation = "Punctuality demonstrates discipline, respect for colleagues and clients, and pride in one's craft.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q76",
        prompt = "76. What justifies rare, lawful limitations on certain human or democratic rights?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Private greed of powerful groups.",
            "Arbitrary commands from foreign powers.",
            "A government's desire for unchecked authoritarian control.",
            "Extraordinary crises beyond normal control (such as war or severe public emergencies) where narrow limits protect collective survival and order.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Constitutional Rights & Emergencies",
        explanation = "Under constitutional law, strictly defined states of emergency (natural disaster, epidemic, external invasion) justify temporary, proportionate restrictions on derogable rights to protect public safety.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q77",
        prompt = "77. What do the major modern Ethiopian emperors prior to 1974 share in common?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "All rejected every form of modern technology.",
            "All avoided state centralization entirely.",
            "They worked to unify, centralize, and consolidate modern Ethiopia's territory and sovereignty.",
            "They deliberately divided the country into sovereign micro-states.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Modern Ethiopian State Formation",
        explanation = "From Tewodros II through Yohannes IV, Menelik II, and Haile Selassie I, successive rulers pursued administrative unification, border definition, and preservation of sovereignty.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q78",
        prompt = "78. Which one of the following statements about types of laws is INCORRECT?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "International law includes customary rules, treaties, and conventions.",
            "Divine law is believed to stem from divine authority.",
            "Common law arises directly from popular votes in national referenda rather than judicial decisions.",
            "Statute law is formal written law enacted by a legislative body.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Sources & Types of Law",
        explanation = "Common law develops primarily from binding judicial precedents and court rulings (whereas statute law comes from legislation and customary law from traditional practices).",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q79",
        prompt = "79. Corruption is a breach of the rule of law that commonly takes the form of:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "using public government offices for illicit personal gain.",
            "equitable distribution of public resources.",
            "transparent financial auditing.",
            "ensuring general public access to information.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Rule of Law & Corruption",
        explanation = "Corruption is defined as the abuse of entrusted public power or office for private enrichment.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q80",
        prompt = "80. Which one is NOT a proper remedy for historic inequalities between men and women?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Equal social, economic, and political opportunities for women and men.",
            "Enforcing laws against harmful traditional practices harming women.",
            "Replacing men completely by excluding them from public life.",
            "Targeted affirmative-action measures helping women overcome historic barriers.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Gender Equality & Affirmative Action",
        explanation = "Gender equality aims for shared partnership and equal participation of women and men—not excluding or replacing men.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q81",
        prompt = "81. Which statement accurately describes the status of women in Ethiopia's distant past?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Women held full statutory equality with men across all regions.",
            "Women were broadly marginalized and placed in subordinate legal and social roles.",
            "Every feudal estate ensured equal inheritance regardless of gender.",
            "Women held uniform political leadership everywhere.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "History of Gender Equality in Ethiopia",
        explanation = "Despite notable exceptional queens, patriarchal norms and historic legal systems widely limited women's land ownership, education, and political rights.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q82",
        prompt = "82. Which one is a likely consequence of failing to respect unity in diversity?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Deep social stability",
            "Permanent harmony without grievances",
            "Unnecessary social tensions and conflict among groups",
            "Stronger mutual trust among communities",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Unity in Diversity",
        explanation = "Ignoring cultural, linguistic, or religious diversity breeds alienation, mistrust, and avoidable social conflict.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q83",
        prompt = "83. Historically, how were social services and public resources distributed under earlier pre-federal Ethiopian regimes?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "There was stark imbalance across social classes and regions regarding access to schools, clinics, and infrastructure.",
            "Modern infrastructure was shared equally in every rural district.",
            "Nomadic lowlands received the highest density of universities.",
            "Nobility and tenants had identical access to public services.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Equitable Resource Distribution",
        explanation = "Earlier eras suffered sharp class and urban–rural disparities in educational, health, and transport investments.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q84",
        prompt = "84. Identify the correct statement about the core judicial function of courts:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Courts must abandon impartiality for past grievances.",
            "Courts independently examine evidence under law to determine whether an accused person is guilty or innocent.",
            "Courts must obey directives from executive politicians.",
            "Courts should routinely ignore individual due process.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Judicial Independence & Courts",
        explanation = "Impartial courts adjudicate facts against the law without executive interference to establish guilt or innocence fairly.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q85",
        prompt = "85. Which statement reflects fairness in tax assessment in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Two people earning identical taxable income under the same category pay totally arbitrary taxes.",
            "Indigent persons below exempt income thresholds pay identical taxes as billionaires.",
            "People earning the same taxable income within the same tax bracket pay the same tax (horizontal equity).",
            "High-income earners should pay zero tax.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Principles of Taxation",
        explanation = "Horizontal equity mandates equal tax liability for taxpayers with equal taxable earnings and circumstances.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q86",
        prompt = "86. Which one best manifests individual self-reliance?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Forcing one's views onto others aggressively",
            "Caring solely for personal survival without ethics",
            "Rational self-confidence when weighing, supporting, or questioning others' ideas",
            "Blindly accepting any claim without critical thought",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Manifestations of Self-Reliance",
        explanation = "Self-reliant thinkers exercise independent judgment and constructive self-confidence rather than blind conformity or bullying.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q87",
        prompt = "87. An essential element supporting sound decision-making in self-reliant individuals is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "treating self-esteem as the sole requirement while ignoring evidence.",
            "openness to constructive criticism and honest self-criticism for improvement.",
            "constantly reversing decisions blindly whenever someone objects.",
            "rejecting expert advice outright.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Decision-Making & Self-Criticism",
        explanation = "Reflective self-criticism and openness to constructive feedback enable continuous personal growth and balanced decisions.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q88",
        prompt = "88. Civil servant Woizero Bontu brings her young child to the government office and spends paid office hours tending to her instead of public work. Regarding public time management, she:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "is not economical in using official office hours.",
            "demonstrates ideal civil-service ethics.",
            "separates family tasks cleanly from official duty hours.",
            "maximizes public institutional productivity.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Ethical Use of Time & Public Duty",
        explanation = "Using paid government office hours for private childcare duties mixes private tasks with public work obligations, reducing service efficiency.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q89",
        prompt = "89. All of the following are civic responsibilities of citizens towards society EXCEPT:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "avoiding involvement in the political and public life of society",
            "always respecting the law",
            "practicing tolerance",
            "staying informed about public issues",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Duties of Citizens",
        explanation = "Active participation in democratic and civic affairs—not disengagement—is a core duty of responsible citizenship.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q90",
        prompt = "90. Which term refers to a broad principle or conclusion drawn from multiple specific facts that expresses more than a single isolated observation?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Abstraction", "Analysis", "Conceptualization", "Generalization"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Scientific Reasoning • Knowledge",
        explanation = "A generalization synthesizes patterns across multiple particular facts into a broader principle or statement.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q91",
        prompt = "91. Grade 9 HIV/AIDS Club members Tenagne and Kia held meetings and organized social events together with people living with HIV/AIDS. Their action conveys that:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "avoiding people living with HIV/AIDS prevents transmission.",
            "persons living with HIV/AIDS must conceal their status forever.",
            "social discrimination against patients is helpful.",
            "discussing HIV/AIDS openly and fighting stigma benefits both affected individuals and the wider community.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Community Health & Non-Discrimination",
        explanation = "Inclusive open dialogue replaces harmful stigma with accurate prevention knowledge, empathy, and community solidarity.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q92",
        prompt = "92. The major role of the judiciary (courts) in administering justice is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "interpreting and applying the law",
            "enacting new parliamentary statutes",
            "shielding powerful rulers from legal scrutiny",
            "running executive cabinet ministries",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Separation of Powers • Judiciary",
        explanation = "The legislature makes laws, the executive implements policies, and the judiciary interprets the constitution and statutes to adjudicate cases.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q93",
        prompt = "93. School mini-media club students used spare time between classes and diverse print/video resources to create high-quality broadcasts for peers. Their work ethic best exemplifies:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("reluctance", "mere punctuality", "complacency", "maximizing productivity"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Industriousness • Productivity",
        explanation = "Efficiently utilizing spare time and varied tools to generate high-quality output demonstrates maximizing productivity.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q94",
        prompt = "94. All of the following are healthy manifestations of self-reliance EXCEPT:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Self-respect",
            "Independent decision-making",
            "Complete isolation / absolute independence rejecting all cooperation",
            "Taking personal responsibility for oneself",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Self-Reliance vs Isolation",
        explanation = "Self-reliance encourages responsible autonomy alongside mutual interdependence—not absolute isolation rejecting community cooperation.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q95",
        prompt = "95. Sociology graduate Zeru wanted to launch a community NGO supporting homeless people, but followed his friend's push to take an unrelated government job for a monthly salary and soon regretted losing his passion. This illustrates:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the benefit of letting others dictate every choice.",
            "why advice should never be listened to at all.",
            "the value and worth of making major life decisions independently after careful reflection.",
            "that monthly salaries never require personal interest.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Independent Decision-Making",
        explanation = "While listening to counsel is wise, individuals must ultimately own their major career and life decisions based on genuine purpose and self-knowledge.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q96",
        prompt = "96. Which one of the following is a positive indicator of national human development?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "A high rate of illiteracy",
            "A high rate of unemployment",
            "A high rate of mortality",
            "A high life expectancy",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Indicators of Development",
        explanation = "Rising life expectancy reflects better nutrition, clean water, sanitation, and healthcare access (whereas high illiteracy, unemployment, and mortality indicate underdevelopment).",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q97",
        prompt = "97. Which of the following is an essential element of due process of law?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Equal access to impartial courts and tribunals guaranteed without discrimination.",
            "Requiring the accused defendant to prove their innocence first.",
            "Permitting arbitrary detention without judicial review.",
            "Presuming accused persons guilty until proven innocent.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Due Process of Law",
        explanation = "Due process guarantees presumption of innocence, burden of proof on the prosecution, habeas corpus protection, and non-discriminatory access to independent courts.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q98",
        prompt = "98. Which one accurately characterizes group rights in relation to individual human rights?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Individual rights promote discrimination against groups.",
            "Group rights exist solely to create inequality.",
            "Group rights are collective entitlements exercised by persons by virtue of belonging to a specific community (such as linguistic or cultural groups).",
            "Group rights and universal human rights are completely identical concepts with zero distinction.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Individual vs Group Rights",
        explanation = "While individual human rights belong inherently to every human person, group rights protect collective cultural, linguistic, or minority identities exercised as members of a community.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q99",
        prompt = "99. Which one of the following explains the constitutional role of affirmative action toward women in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It reduces female enrollment in schools.",
            "It helps women overcome historic disadvantages to achieve equal participation with men.",
            "It defines women as second-class citizens.",
            "It restricts women from technical professions.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Affirmative Action • FDRE Art. 35",
        explanation = "Article 35(3) of the FDRE Constitution provides affirmative measures to remedy historical inequality so women compete and participate equally in education, employment, and leadership.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q100",
        prompt = "100. The crime involving deliberate acts endangering human lives, property, or denying people's freedom to coerce societies or governments is known as:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("drug trafficking", "corruption", "treason", "terrorism"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Global Crimes • Terrorism",
        explanation = "Terrorism uses calculated violence against civilians or infrastructure to instill fear and force political or ideological concessions.",
    ),
)
