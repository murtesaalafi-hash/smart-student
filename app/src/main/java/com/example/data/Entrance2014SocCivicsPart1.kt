package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Civics and Ethical Education (Social Science)
 * Subject Code: 11 | Booklet Code: 254 | Questions 1 – 50
 */
fun createEntrance2014SocCivicsPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_soc_civ_q01",
        prompt = "1. The nature of limited government could be expressed through:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "limited government is one that functions within the framework of the provision of the constitution.",
            "limited government is one that works to please everyone in the society.",
            "limited government is one that gets power through the consent of the majority and free to do anything under the sky.",
            "limited government is one that cares little to promote the pursuit of happiness for citizens.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Constitutionalism & Limited Government",
        explanation = "Limited government exercises only the powers granted and constrained by the constitution and the rule of law.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q02",
        prompt = "2. Historical struggles against injustice—including the American War of Independence, the French Revolution, anti-colonial wars in Africa, and peasant rebellions in Ethiopia (Gojjam, Bale, Tigray)—teach us that:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "If rebellion and struggles are inevitable mechanisms to fight against injustice, they should aim for the prevalence of justice rather than revenge.",
            "We cannot think of fighting injustice without participating in civil wars and armed struggles.",
            "Since injustice necessarily leads into civil wars, war is the best mechanism to fight against injustice.",
            "Though it is just to fight against injustices, bloody civil wars or wars between nations may result in bad consequences.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Justice & Struggle Against Oppression",
        explanation = "When peaceful avenues are exhausted, struggles against injustice must strive to establish fair justice rather than seeking destructive vengeance.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q03",
        prompt = "3. According to the principle of equity in taxation:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "those who generate more money and income should pay more tax.",
            "sometimes, less income may result in high taxation.",
            "illicit activities like contraband are non-taxable business approved by law.",
            "those who are poor should not pay tax though they earn certain amount of income.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Taxation Equity",
        explanation = "Vertical equity (ability-to-pay principle) requires individuals with higher incomes to contribute a larger tax amount and share.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q04",
        prompt = "4. Two adjacent pastoralist communities had a grazing-land conflict. After indigenous settlement was replaced by police/court intervention, violence escalated with property damage and loss of life. Government officials then held talks with local chiefs and elders to resolve it. Which type of justice is employed in this case?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Primarily procedural justice is employed.",
            "Mainly retributive justice.",
            "The three categories of justice are employed.",
            "Predominantly distributive justice is employed.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Categories of Justice",
        explanation = "The scenario engages all three forms of justice: distributive (fair grazing-land allocation), corrective/retributive (police and court response to harm), and procedural (open dialogue involving elders and community chiefs).",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q05",
        prompt = "5. Which one of the following is NOT among the factors that develop a sense of patriotism?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Protection of rights and broadening opportunities for citizens.",
            "Tolerance and accommodation of diversity.",
            "Equal provision of goods and services.",
            "Overlooking some cultural traits by the government.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Patriotism & Citizenship",
        explanation = "Marginalizing or overlooking specific cultural traits alienates groups and undermines national unity and patriotism, whereas equal rights, tolerance, and fair public services strengthen it.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q06",
        prompt = "6. The expression \"be truthful in dealing with your friends\" implies:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "you have to tell about what the people generally accepts.",
            "you have to tell the actual fact or information about something.",
            "you do not have to base your claim on scientific facts.",
            "you do not have to reveal the true nature of reality.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Pursuit of Truth & Honesty",
        explanation = "Being truthful requires communicating accurate facts honestly rather than distorting reality or repeating mere rumor.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q07",
        prompt = "7. The life line of democracy that a democratic system upholds is known as:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Constitutionalism",
            "Decay of rule of law",
            "Democratic stagnation",
            "Principles of democracy",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Democracy & Constitutionalism",
        explanation = "Constitutionalism ensures all government actions strictly obey supreme constitutional law protecting citizens' rights.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q08",
        prompt = "8. Which one of the following best explains presidential democracy?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In a presidential democracy, the people choose twice.",
            "In a presidential system, the president is head of parliament.",
            "Presidential democracies are led by the president and prime minister respectively.",
            "In a presidential democracy there is a strong checks and balance.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Systems of Government",
        explanation = "Presidential systems strictly separate the executive, legislative, and judicial branches with strong mutual checks and balances.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q09",
        prompt = "9. Which one of the following is true about an effective foreign policy?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Leads to confrontations",
            "Fades the development of a country",
            "Diminishes ties among countries",
            "Promotes investment and investors",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Foreign Policy & International Relations",
        explanation = "Sound foreign policy fosters peace, trade, diplomacy, and foreign direct investment supporting domestic economic growth.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q10",
        prompt = "10. A type of constitution which is drawn from different rules, regulations, laws, and declarations passed by parliament and other bodies in the state is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("compiled", "documented", "unwritten", "written"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Types of Constitutions",
        explanation = "An unwritten (uncodified) constitution consists of scattered parliamentary statutes, judicial precedents, and conventions rather than a single codified charter.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q11",
        prompt = "11. Among the following rights under the FDRE Constitution, which one is classified as a democratic right?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The right to liberty",
            "Right of privacy",
            "The right to life",
            "Right of nationality",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Human vs Democratic Rights",
        explanation = "In Chapter Three of the FDRE Constitution, life, liberty, and privacy are categorized under Human Rights (Arts. 14–28), whereas the Right of Nationality (Art. 33) falls under Democratic Rights (Arts. 29–44).",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q12",
        prompt = "12. Which one of the following is a result of the failure in earlier times to provide protection for women and children constitutionally in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Development of rights",
            "Abuse of rights",
            "Promotion of rights",
            "Fulfillments of rights",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Equality & Constitutional Protection",
        explanation = "Absence of explicit constitutional safeguards in earlier eras left women and children vulnerable to widespread abuse and discrimination.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q13",
        prompt = "13. Which one of the following characterizes Ethiopian society today?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Multiculturalism",
            "Cultural segregation",
            "Monoculturalism",
            "Cultural uniformity",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Diversity & Multiculturalism",
        explanation = "Ethiopia comprises dozens of distinct languages, traditions, and cultural communities coexisting under constitutional recognition of multiculturalism.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q14",
        prompt = "14. During the period of Emperor Haile Selassie, the Emperor claimed to acquire his power from:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "supernatural force",
            "all nationalities of the people",
            "the people",
            "popularly elected assembly",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "History of Constitutionalism in Ethiopia",
        explanation = "The 1931 and 1955 imperial constitutions invoked divine right ('Elect of God'), claiming supreme authority from supernatural/divine sanction rather than popular sovereignty.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q15",
        prompt = "15. Which of the following is correct about Ethiopia's foreign policy?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Ethiopia's foreign policy compromises its national interest and sovereignty.",
            "Ethiopia's foreign policy allows interference of foreign countries in internal affairs.",
            "Ethiopia's foreign policy is based on coexistence and cooperation.",
            "Relationship with other countries considers only Ethiopia's benefits.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "FDRE Foreign Policy Principles",
        explanation = "Article 86 of the FDRE Constitution anchors foreign relations in mutual respect for sovereignty, non-interference, peaceful coexistence, and mutually beneficial cooperation.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q16",
        prompt = "16. Which one of the following statements explains how any work is to be honoured?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Works involving manual labour should not be as honourable as mental labour.",
            "Works to be honourable should always give immediate rewards.",
            "Societal values always look on any work as honourable.",
            "We have to develop our own values to respect all types of work.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Industriousness & Dignity of Work",
        explanation = "All lawful work—both manual and intellectual—deserves equal dignity; individuals must cultivate positive personal values rather than holding traditional prejudices against crafts or manual trades.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q17",
        prompt = "17. Which one of the following statements explains how assertiveness can positively change your life?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Assertiveness increases your own rational confidence in your ability to handle your own affairs.",
            "Assertiveness increases your dependency on others and makes you shy in discussions.",
            "Assertiveness enables you to exercise your rights ignoring the needs of others.",
            "Assertiveness enables you to lead a peaceful life isolating yourself from society.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Self-Reliance & Assertiveness",
        explanation = "Healthy assertiveness builds constructive self-confidence to express views and manage responsibilities respectfully without aggression or passivity.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q18",
        prompt = "18. Dependent nations are subjected to interference from outside because:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "they agree to be exploited by wealthy nations",
            "there are inevitable financial or technological penetrations by wealthy nations",
            "they establish balanced economic relations with wealthy nations",
            "they impose protective tariffs to encourage the growth of their industries",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Dependency & Self-Reliance",
        explanation = "Economic and technological reliance on external aid, loans, and foreign firms gives donor powers leverage over poorer countries' policy decisions.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q19",
        prompt = "19. One of the following ideas is related to the new perspective of saving:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Transforming the way we think about spending",
            "Increasing the work load of the family",
            "Developing the habit of using expensive products",
            "Avoiding consuming cheaper products",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Saving & Financial Discipline",
        explanation = "Modern saving mindset starts with rethinking consumption habits—prioritizing needs over wants and planning expenditure deliberately.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q20",
        prompt = "20. Which one of the following is a legitimate mechanism of influencing government actions by citizens?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Peaceful demonstrations",
            "Using bribes for political purpose",
            "Violent confrontations",
            "Manipulating votes in favor of one's political party",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Active Civic Participation",
        explanation = "Peaceful public demonstrations and petitions are constitutionally protected democratic channels for citizens to voice policy concerns.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q21",
        prompt = "21. Which one of the following statements is correct about the role played by international monetary institutions in development?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "International financial institutions serve all countries of the world equally.",
            "International financial institutions have nothing to do with global politics.",
            "International financial institutions provide financial resources without interest.",
            "International financial institutions may negatively affect the lives and livelihoods of people in developing countries.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Global Monetary Institutions",
        explanation = "Strict structural-adjustment conditions (such as cutting public subsidies or social spending) imposed on loans can harm vulnerable households in developing nations.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q22",
        prompt = "22. \"A medical doctor experiences job satisfaction when the patients they treat are cured.\" Which one of the following best explains the quote? Job satisfaction:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "comes without interest in the work.",
            "does not come from social interactions.",
            "comes from material gain only.",
            "comes from the success of performing the job.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Work Ethics & Job Satisfaction",
        explanation = "Meaningful fulfillment arises intrinsically from achieving positive results and excellence in one's service to others.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q23",
        prompt = "23. How does work contribute towards world civilization?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "By importing cheaper products which makes a country and its citizens dependent",
            "By discouraging foreign direct investments that enable technology import",
            "By wasting time for invention and innovation to achieve a goal",
            "By investing time and energy to come up with a better way of doing things",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Industriousness & Innovation",
        explanation = "Dedicated human labor, problem-solving, and creative effort drive scientific, technological, and cultural progress across civilizations.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q24",
        prompt = "24. Assume you are a doctor and you are morally sensitive in your decisions about your patients. What kind of person do you think you are?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "You give priority to the economic benefits of your decisions.",
            "You make decisions without exploring different moral dimensions.",
            "You care about ethical justifications of your actions and decisions.",
            "You make decisions without considering the pros and cons.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Moral Reasoning & Professional Ethics",
        explanation = "Moral sensitivity means weighing ethical duties, fairness, and human welfare before acting professionally.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q25",
        prompt = "25. What should be the role of government in the fight against contraband?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Cancelling all projects funded by tax levied on contraband",
            "Issuing strong laws and measures to prevent contraband",
            "Revoking tax from contraband goods",
            "Creating conducive conditions for contrabands",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Rule of Law & Anti-Contraband",
        explanation = "Enacting strict customs laws, strengthening border enforcement, and educating citizens protects domestic industries and state tax revenues.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q26",
        prompt = "26. Which one of the following statements is true about the active role Ethiopia played in the formation of global organizations?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Addis Ababa is headquarters of the UN Economic Commission for Africa.",
            "Ethiopia was a founding member of the Non-Aligned Movement.",
            "Ethiopia was a founding member state of the League of Nations.",
            "Ethiopia played a pioneer role in the establishment of the United Nations.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Ethiopia in Global Organizations",
        explanation = "Ethiopia participated actively at the 1961 Belgrade Summit as one of the founding members of the Non-Aligned Movement (whereas the League of Nations was founded in 1920 and Ethiopia joined in 1923).",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q27",
        prompt = "27. Which one of the following statements is correct about the relationship between the federal and regional state constitutions in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The states' Constitutions give way to arbitrary rule of individuals.",
            "The FDRE Constitution works within the territory of Addis Ababa and not beyond.",
            "The States' Constitutions should be enacted according to and in line with the FDRE Constitution.",
            "Only the States' Constitutions state that everyone is subject to the law.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Federalism & Supremacy of Constitution",
        explanation = "Under federal constitutional supremacy (FDRE Art. 9), regional state constitutions must conform to the principles and guarantees of the federal constitution.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q28",
        prompt = "28. Which action contributes to increasing the role of individuals in the fight against corruption?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Imposing restriction on office holders",
            "Frequently changing government officials",
            "Applying divide and rule between those who govern and the governed",
            "Encouraging whistle-blowers",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Anti-Corruption & Accountability",
        explanation = "Protecting and encouraging whistle-blowers empowers ordinary citizens and employees to expose bribery, embezzlement, and abuse of power safely.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q29",
        prompt = "29. How can citizens fight corruption within the limit of their capacity?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "By becoming honest and truthful in their day-to-day activities",
            "Through looting the properties of corrupt citizens",
            "Through conducting demonstrations and breaking rule of law",
            "By violently rebelling against corrupt officials and illegal merchants",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Civic Integrity",
        explanation = "Practicing personal integrity, refusing to offer or accept bribes, and lawful reporting uphold civic accountability every day.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q30",
        prompt = "30. Which one of the following indicates the role of taxation in the national economy?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Securing grants and aids from international agents",
            "Building infrastructures",
            "Making government services to the public inefficient",
            "Maintaining security and enforcing the rule of law",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Role of Taxation",
        explanation = "Tax revenues provide core domestic capital for building public economic infrastructure—roads, schools, clinics, electricity, and water networks.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q31",
        prompt = "31. Which of the following statements is correct about the distribution of equality and burdens among the nations, nationalities and peoples of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Burdens and benefits should be fairly distributed among the nations, nationalities and peoples.",
            "Equality refers to equal distribution of national resources regardless of any difference.",
            "Since there was historical inequality, the nations, nationalities and peoples of Ethiopia should not be treated alike.",
            "Burdens should be imposed on some sections of the society in order to revenge past injustice.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Equality • Benefits & Burdens",
        explanation = "Democratic fairness entails equitable sharing of national development benefits alongside common civic burdens without vengeance or discrimination.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q32",
        prompt = "32. Which one of the following is among the qualities of a patriot?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Being deceitful, erratic, and devious.",
            "Hesitating to say \"no\" when you see something wrong.",
            "Respecting the human and democratic rights of a person.",
            "Mistreating others the way you do not want to be treated.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Qualities of a Patriot",
        explanation = "Constitutional patriotism expresses love for one's nation by upholding human dignity, tolerance, and democratic rights for every fellow citizen.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q33",
        prompt = "33. Thinking as a global citizen, patriots can show their commitment to the international community through:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "taking strong position against terrorism.",
            "losing pride in the national flag.",
            "promoting your own interest over others.",
            "refraining from defending national security.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Global Citizenship",
        explanation = "Combating global threats such as terrorism, poverty, and environmental degradation reflects responsible global citizenship alongside national loyalty.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q34",
        prompt = "34. Girma is a respected person in the society because he fulfills his responsibilities as a member of society. What has the society benefited from Girma's fulfilling his responsibilities?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Benefitting families and friends unfairly",
            "Suffering from bad behaviors",
            "Living in peace and synchronization",
            "Individual self-interests being fulfilled",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Civic Responsibility",
        explanation = "When citizens conscientiously honor social and legal duties, the community enjoys peace, mutual trust, and social harmony.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q35",
        prompt = "35. Which one of the following demonstrates Ethiopia's contribution to maintaining international peace?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "By invading neighboring countries",
            "Supporting civil wars in other countries",
            "By producing and importing nuclear weapons",
            "Offering soldiers to peacekeeping forces",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "International Peacekeeping",
        explanation = "Ethiopia has a long record of contributing troops to UN and African Union peacekeeping missions (Korea, Congo, Rwanda, Darfur, Abyei, Somalia, etc.).",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q36",
        prompt = "36. Among different mechanisms of settling disputes, litigation is different in that it:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "is a non-peaceful way of settling disputes.",
            "makes use of diplomacy as an instrument of settling disputes.",
            "is a system of solving disputes through mediators.",
            "is a means of settling disputes through a court of law.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Dispute Resolution Mechanisms",
        explanation = "Litigation resolves legal disputes formally through judges and formal procedures in a court of law (distinct from negotiation, mediation, or arbitration).",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q37",
        prompt = "37. What characterizes modern-day patriots in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Giving special concern for the well-being of the country.",
            "Praying not to see any war in one's own life time.",
            "Praying for war to come to show his/her patriotism.",
            "Appearing only on Adwa Victory Day and national holidays to celebrate.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Modern Patriotism",
        explanation = "Modern citizenship-based patriotism centers on working actively for national development, social cohesion, environmental care, and public welfare.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q38",
        prompt = "38. Which one of the following associations is NOT under the category of civil societies?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Youth and Women's organizations that work for social justice.",
            "Professional associations that mobilize contributions of experts.",
            "Environmental protection associations that work for environmental wellbeing.",
            "Female-based political parties that fight for gender equality.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Civil Society Organizations",
        explanation = "Civil society organizations are voluntary non-governmental associations operating outside direct competition for state power—whereas political parties seek election and control of government.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q39",
        prompt = "39. Which one of the following statements explains \"promise\" in a societal context? It is a:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "promise what we make to improve our lives",
            "word what one keeps as a secret",
            "responsibility that we make to fulfill",
            "benefit what we expect from society",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Social Responsibility & Trust",
        explanation = "In civic life, keeping one's promise is a binding moral and social responsibility sustaining interpersonal trust.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q40",
        prompt = "40. Which one of the following statements is correct about executing responsibilities?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Responsibility often leads to a person missing out on future opportunities.",
            "If we are responsible, we are likely to be rewarded for our actions.",
            "If we are responsible, we are likely to bear the burden of the society.",
            "Responsibility should always come with rewards.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Executing Responsibilities",
        explanation = "Responsible performance earns community trust, appreciation, and natural rewards over time (though duties must still be fulfilled even when immediate rewards aren't guaranteed).",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q41",
        prompt = "41. Almaz is an active member of the Ethiopian Women Lawyers' Association (EWLA) and she advocates and lobbies for:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "legislation that pays due attention to the lived experiences of women and addresses pressing gender-based problems.",
            "open trials for sensitive cases involving child rape and domestic violence.",
            "ensuring unequal treatment of women and men.",
            "repealing prosecution provisions when subsequent marriage follows abduction.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Women's Rights & Advocacy",
        explanation = "EWLA advocates legal reform protecting women from gender-based violence, securing family-law equality, and criminalizing abduction and forced marriage.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q42",
        prompt = "42. Which one of the following clearly distinguishes wisdom from knowledge?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Knowledge and wisdom are synonymous with no significant difference.",
            "While wisdom is accumulated insight on how to respond to reality and make sound judgments, knowledge is basically descriptive understanding.",
            "While wisdom is technological transformation, knowledge is reflection on existence.",
            "Knowledge and wisdom are two completely unrelated concepts.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Pursuit of Wisdom",
        explanation = "Knowledge refers to factual/descriptive understanding of reality, whereas wisdom is the sound practical judgment applying that knowledge responsibly.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q43",
        prompt = "43. Which one of the following statements explains the difference between myth and truth?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Myth is a traditional cultural belief based on empirical evidence.",
            "Myth is always untrue and has no value to understand society.",
            "Truth is a justified claim based on actual fact or information.",
            "Truth is simply what people think or accept as good and important.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Truth vs Myth",
        explanation = "Truth is grounded in verifiable objective facts and rational evidence, whereas myths are unverified traditional narratives passed down culturally (though they still reveal social values).",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q44",
        prompt = "44. Which one of the following statements explains a feature of a constitutional democratic system?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It creates the conditions for political, economic, and cultural equality.",
            "Under parliamentary democracy checks and balances work more strictly than in presidential systems.",
            "It challenges the existence of constitutionalism as a state ethos.",
            "It cannot exist without a single written constitution.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Constitutional Democracy",
        explanation = "Constitutional democracy guarantees equal political rights, fair economic opportunity, and cultural recognition under accountable governance.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q45",
        prompt = "45. If a country is ruled by a government with raw power (force) but without legitimate authority, then the government:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("is illegitimate", "is parliamentary", "is a superpower", "is communist"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Power, Authority & Legitimacy",
        explanation = "Authority is legitimate power recognized by the governed; rule sustained purely by coercion without consent or constitutional right is illegitimate.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q46",
        prompt = "46. A person born to Ethiopian parents abroad acquires Ethiopian citizenship by:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("jus sanguinis", "jus soli", "adoption", "naturalization"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Citizenship Acquisition",
        explanation = "Jus sanguinis ('right of blood') grants citizenship based on descent from one or both citizen parents regardless of birthplace abroad.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q47",
        prompt = "47. Which one of the following justifies the importance of writing an objective history of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Giving attention mainly to religious matters",
            "Recognizing the contributions of all peoples to their country",
            "Magnifying only the role of rulers",
            "Writing only about one's own ethnic group",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Objective History & Patriotism",
        explanation = "Objective historiography documents the contributions of diverse regions, ordinary citizens, women, and communities fairly rather than glorifying rulers alone.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q48",
        prompt = "48. Woizero Tringo is an entrepreneur living in Bonga. Having raised neighborhood funds, she provided temporary shelter and work for nine homeless people near her enterprise. Her act of patriotism:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "promotes private interest",
            "is chauvinistic",
            "serves the common good",
            "is purely self-esteem",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Common Good & Civic Virtue",
        explanation = "Mobilizing collective solidarity to house and employ vulnerable neighbors exemplifies civic action for the common good.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q49",
        prompt = "49. Ato Doyo chairs the Tigat fishery cooperative of 15 members on Lake Chamo. Beyond hard work, the members pay their taxes properly. The type of responsibility displayed by paying tax is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("traditional", "moral", "legal", "custom-based"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Legal vs Moral Responsibility",
        explanation = "Paying taxes required by statutory law is an explicit legal obligation enforceable by the state.",
    ),
    ExamQuestion(
        id = "ee2014_soc_civ_q50",
        prompt = "50. Which of the following bodies of ordinary law governs private human relationships regarding property and contracts?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Civil law", "Business law", "Criminal law", "Environmental law"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Branches of Law",
        explanation = "Civil law regulates private legal relations between individuals concerning property ownership, contracts, inheritance, family matters, and torts.",
    ),
)
