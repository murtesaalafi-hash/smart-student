package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

fun createEntrance2014SocHistoryQuestions(): List<ExamQuestion> =
    createEntrance2014SocHistoryPart1() + createEntrance2014SocHistoryPart2()

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — History (Social Science)
 * Subject Code: 08 | Booklet Code: 188 | Questions 51 – 100
 */
fun createEntrance2014SocHistoryPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_soc_hist_q51",
        prompt = "51. Which of the following is correct about the Christian kingdom after 1270?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The mobile royal camps led to the deterioration of security.",
            "The kingdom made extensive territorial gains to the south.",
            "The new rulers deviated significantly from the political traditions of Aksum.",
            "The gult system led to the emergence of powerful regional lords.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Solomonic Dynasty • Feudal Administration",
        explanation = "Although territorial expansion occurred under Amde Seyon, the granting of hereditary-tending gult estates fostered powerful regional lords (balagult), while mobile camps maintained royal supervision over provinces.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q52",
        prompt = "52. How did the European overseas explorations and \"discoveries\" influence the course of events subsequently?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "They facilitated long distance trade which marked the beginning of early capitalism in Europe.",
            "They enabled Spain and Portugal to be dominant up until the 19th century.",
            "They facilitated long distance trade which benefitted both Europe and the \"discovered\" people.",
            "They led to conquest which contributed to the civilization of the conquered people.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Age of Exploration & Early Capitalism",
        explanation = "European overseas voyages sparked the Commercial Revolution, pouring bullion and commodities into Atlantic ports and catalyzing early merchant capitalism in Western Europe.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q53",
        prompt = "53. Which of the following is the major cause for the conflict between the Christian kingdom and the Sultanate of Adal?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The growing economic decline of the Christian kingdom",
            "The refusal of the Muslims to be tributary to the Christians",
            "The destruction of Muslim states led by the sultanate of Ifat",
            "The spread of Christianity in the Muslim lowland areas",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Christian Kingdom vs Sultanate of Adal",
        explanation = "A central cause of conflict was Adal's persistent refusal to remain a tributary vassal paying annual dues to the Solomonic kings while seeking autonomy over the Zeila trade.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q54",
        prompt = "54. Identify the correct statement about the consequence of the war between the Sultanate of Adal and the Christian kingdom.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Sultanate was able to maintain authority for about a century.",
            "The two contesting powers were weakened at the end of the war.",
            "The destructive war prevented foreigners from coming to Ethiopia.",
            "The Christians succeeded to acquire new converts in the lowlands.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Consequences of Christian–Adal Wars",
        explanation = "Sixteen years of exhausting warfare drained both the Christian Kingdom and the Sultanate of Adal, leaving vast borderlands depopulated and open to Oromo expansion and Ottoman encroachment.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q55",
        prompt = "55. Which of the following is correct about the attempt to introduce Catholicism into 17th-century Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The abdication of power by Susenyos hastened the suppression of Catholicism.",
            "The civil war brought about permanent changes in Church practices.",
            "The nobility used Catholicism to undermine the authority of the king.",
            "The missionaries exerted enormous efforts to convert the ordinary people.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "17th-Century Ethiopia • Fasiladas",
        explanation = "After bloody civil war, Emperor Susenyos restored Orthodox Christianity and abdicated in favor of his son Fasiladas (1632), who promptly expelled Jesuit missionaries and suppressed Catholicism.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q56",
        prompt = "56. Which one of the following is correct about Gondar City in the 17th and 18th centuries?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The fact that it was a permanent capital enabled the monarchs to effectively control regional lords.",
            "Most of the palaces and churches were built during the reign of the first three Gondarine kings.",
            "As an urban space, various religious and cultural groups were intermingled in the city.",
            "There were no foreigners due to the prevailing 'closed door' policy.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Gondarine Architecture & Kings",
        explanation = "Gondar's golden age occurred under its first three rulers—Fasiladas, Yohannes I, and Iyasu I—when most of the castles of Fasil Ghebbi and major churches were built. Different religious minorities (e.g., Muslims, Beta Israel) lived in separate quarters.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q57",
        prompt = "57. Which of the following is a characteristic feature of the Zemene Mesafint?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The prevalence of war prompted peasants to work for surplus production.",
            "The Orthodox Church continued to be a source of spiritual and political unity.",
            "Regional lords made continuous wars to control trade and become kings.",
            "The Yejju dynasty ruled northern Ethiopia in the name of puppet kings of Gondar.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Zemene Mesafint (1769–1855)",
        explanation = "During the Era of the Princes (Zemene Mesafint), the Oromo-descended Yejju (Wara Seh) lords held actual power as regents (Ras Bitwoded) while weak Gondarine Solomonic monarchs reigned as figureheads.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q58",
        prompt = "58. Which of the following kingdoms, formed by the Soninke people, attained greatness from the Trans-Saharan Trade?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Mali", "Ghana", "Songhai", "Kongo"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "West African Empires",
        explanation = "The medieval Kingdom of Ghana (c. 4th–11th century) was founded by the Soninke people and prospered by taxing gold-for-salt Trans-Saharan trade.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q59",
        prompt = "59. Which of the following properly expresses the ideas of the Enlightenment thinkers?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In politics they encouraged the rise of radical political revolutions.",
            "In economics they supported the advancement of a few wealthy people.",
            "In education they appreciated the teachings of church schools.",
            "In law and the punishment of crime they criticized the injustice of the feudal autocracy.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "The Enlightenment",
        explanation = "Enlightenment philosophers (such as Voltaire, Montesquieu, Rousseau, and Beccaria) attacked torture, arbitrary royal justice, religious intolerance, and feudal privilege, championing legal equality and reason.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q60",
        prompt = "60. Which of the following is the major effect of the American War of Independence?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It led to the creation of thirteen American states.",
            "It contributed to the eruption of the French Revolution.",
            "It recognized native Americans as equal citizens.",
            "It hastened the abolition of slavery.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "American & French Revolutions",
        explanation = "France's massive debt incurred fighting Britain in support of the American Revolution—combined with inspiring constitutional ideals—directly precipitated the French Revolution of 1789.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q61",
        prompt = "61. Why did the colonial powers surrounding Ethiopia sign the Tripartite Treaty of 1906?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "They suspected the Germans would intervene if they did not do something.",
            "They were told that the death of Ras Mekonnen would create political chaos.",
            "They anticipated conflict over succession because Menelik did not have a male offspring.",
            "They feared that Menelik's illness might lead to the total disintegration of the nation.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "1906 Tripartite Treaty",
        explanation = "Fearing that Emperor Menelik II's deteriorating health and the death of Ras Mekonnen would trigger internal collapse, Britain, France, and Italy signed the 1906 Tripartite Treaty to define spheres of influence in Ethiopia.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q62",
        prompt = "62. Which of the following is correct about the appointment of Lij Iyasu as Menelik's heir?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It was supported by Taitu wholeheartedly.",
            "It was directly challenged by the Shoan nobility.",
            "It was opposed by the Council of Ministers.",
            "It was meant to bring stability.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Succession & Lij Iyasu",
        explanation = "Menelik II designated his grandson Lij Iyasu (son of Ras Mikael of Wollo and Shoarega Menelik) in 1909 to secure dynastic continuity, balance regional powers, and ensure political stability.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q63",
        prompt = "63. Which one of the following properly describes Lij Iyasu's approach to government?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "He wanted to ensure the continuity of the system under Menelik.",
            "He left the matter of education entirely to the Church.",
            "He sought to accord equal status to Ethiopian Muslims.",
            "He wanted to reduce taxes and tax rates for everybody.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Reforms of Lij Iyasu (1913–1916)",
        explanation = "Lij Iyasu pursued an inclusive religious policy aimed at ending historical marginalization by granting Ethiopian Muslims equal civic recognition alongside Christians.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q64",
        prompt = "64. Which of the following signalled the emergence of autocracy following the coronation of Haile Selassie I?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Collection of enormous revenue through provincial customs posts",
            "Maintenance of the autonomous status of Begemdir and Jimma provinces",
            "Recognition of both political and economic privileges of regional rulers",
            "Proclaiming a constitution that accorded divine sanction to emperor's rule",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Haile Selassie I • 1931 Constitution",
        explanation = "The 1931 Constitution proclaimed the Emperor's person sacred, his dignity inviolable, and his authority undisputed by right of Solomonic lineage, laying the legal cornerstone of autocracy.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q65",
        prompt = "65. Which of the following was NOT the fundamental cause of the First World War (WWI)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Military alliance",
            "Economic depression",
            "Arms race",
            "Rivalry for colonies",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "World War I • Fundamental Causes",
        explanation = "The major long-term causes of WWI (1914–1918) were militarism/arms race, alliance systems, imperialism (colonial rivalry), and nationalism. The Great Economic Depression occurred later in 1929.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q66",
        prompt = "66. Which of the following is true about the League of Nations?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It refused to grant admission to Germany as full member.",
            "The USA continued to be an active member during Wilson's presidency.",
            "One of its objectives was to settle international disputes peacefully.",
            "The idea of creating it was raised well before WWI.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Interwar Period • League of Nations",
        explanation = "Founded in 1920 following Wilson's Fourteen Points, the League of Nations aimed to maintain collective security and resolve international disputes peacefully (Germany joined in 1926, and the US Senate never ratified membership).",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q67",
        prompt = "67. Which one of the following is true about the domestic policy of the Soviet Union from 1917 to 1937?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The New Economic Policy was intended to build socialist economy.",
            "The Soviets allowed the people exercise democratic political rights.",
            "The Bolshevik party established alliance with the white Russians.",
            "The government speedily undertook large-scale industrialization.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Soviet Union (1917–1937)",
        explanation = "Starting in 1928 under Joseph Stalin's Five-Year Plans, the USSR launched rapid, state-directed heavy industrialization and agricultural collectivization.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q68",
        prompt = "68. Which one of the following is correct about resistance to colonial rule in Africa from 1900 to 1939?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "During the inter-war period African resistance took the form of demand for political and economic rights.",
            "During the inter-war period Africans fought among themselves more than they fought the colonial system.",
            "Real resistance actually began after the Second World War.",
            "It was guided by the spirit of Ethiopianism which referred to a struggle for total liberation.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Interwar African Nationalism",
        explanation = "Between WWI and WWII, anti-colonial resistance shifted from early armed uprisings toward modern civic associations, labor protests, newspapers, and political organizations demanding civic and economic rights.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q69",
        prompt = "69. Which of the following is correct about the Ethio-Italian War of 1935–1936?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Ethiopians had lost both the first and the second battles of Tembien.",
            "From the outset, Britain and France stood firmly on the side of Ethiopia.",
            "Initially the Ethiopians retreated to elongate the communication line.",
            "Italian aggression was first launched by Graziani from the east.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Ethio-Italian War (1935–1936)",
        explanation = "Ethiopia's northern army initially avoided immediate border clashes, withdrawing south to stretch Italian supply and communication lines across rugged terrain (and won the First Battle of Tembien in Jan 1936).",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q70",
        prompt = "70. Which of the following is true about the Italian Occupation of Ethiopia from 1936 to 1941?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Italian viceroy in Addis Ababa enjoyed considerable autonomy from Rome.",
            "Fascist rule was mostly restricted to towns and cities.",
            "Asmara was chosen as the headquarters of Italian East Africa.",
            "Ethiopia was administered as a separate colonial entity.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Italian Occupation (1936–1941)",
        explanation = "Due to sustained nationwide patriotic guerrilla resistance, effective Italian colonial administration remained largely confined to garrison towns and major roads, with Addis Ababa serving as AOI capital.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q71",
        prompt = "71. Which of the following is true about the importance of history?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It allows us to accurately anticipate future events.",
            "It encourages us to repeat the wrong doings of society in the past.",
            "It enables us to understand events and processes of the past.",
            "It helps us to study of the past, the present, and the future.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Nature & Uses of History",
        explanation = "History investigates evidence-based events and transformations of past human societies, illuminating how the present came to be (though it cannot predict the future with certainty).",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q72",
        prompt = "72. Which of the following is correct about the role of sources in the study of history?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Objectivity means presenting stories that come from official sources.",
            "Oral testimony by participants is as good as information obtained from others.",
            "Secondary sources are fictional materials with some historical facts.",
            "Primary sources have direct relation to the events in time and place.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Historical Sources & Methodology",
        explanation = "Primary sources (eyewitness accounts, inscriptions, artifacts, contemporary documents) originate directly at the time and place of the historical event.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q73",
        prompt = "73. Which of the following is correct about the study of Ethiopian history?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "European travelers have left behind plenty information about the south.",
            "Oral sources are key for the study of the south.",
            "Historical studies dealing with northern Ethiopia are comprehensive.",
            "Information is totally unavailable for the ancient period as a whole.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Historiography of Ethiopia",
        explanation = "Because early written chronicles and manuscripts were heavily concentrated in the Christian north, oral traditions are essential primary sources for reconstructing the history of southern and western Ethiopian peoples.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q74",
        prompt = "74. Which of the following Australopithecine species is discovered in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Australopithecus afarensis",
            "Australopithecus africanus",
            "Australopithecus aethiopicus",
            "Australopithecus robustus",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Prehistory & Paleoanthropology",
        explanation = "Australopithecus afarensis—represented famously by 'Lucy' (Dinkinesh) discovered at Hadar in the Afar region (1974)—is one of Ethiopia's landmark hominid discoveries.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q75",
        prompt = "75. Which of the following is NOT true about the earliest states in human history?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In some states rulers claimed divine rights that made them God's agents on earth.",
            "Cities with literate persons was a prerequisite for state formation.",
            "Agricultural surplus production preceded state formation.",
            "Residents of a city were regarded as equal citizens.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Early State Formation",
        explanation = "Earliest civilizations and cities featured rigid social stratification (rulers, priests, scribes, artisans, farmers, and enslaved laborers), rather than social equality among all residents.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q76",
        prompt = "76. Which of the following is correct about the Romans and the Germans in the Middle Ages?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Romans maintained dominance in the European trade after Germanic invasions.",
            "The Germanic invasion of Rome led to the disappearance of some towns.",
            "The Germans unified the divided Romans into a powerful empire.",
            "The Romans regarded the Germans as highly civilized people.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Early European Middle Ages",
        explanation = "Germanic invasions and the collapse of the Western Roman Empire disrupted Mediterranean commerce and urban infrastructure, causing many Roman towns to decline or disappear.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q77",
        prompt = "77. Which of the following characterizations is true about the Byzantine Empire?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It favoured the Catholic Church over the Orthodox Church.",
            "It Church officials dominated all decision making.",
            "The Continent of Africa was beyond its reach.",
            "The other name for it was the Eastern Roman Empire.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Byzantine Empire",
        explanation = "The Byzantine Empire was the continuation of the Eastern Roman Empire (capital Constantinople), characterized by Eastern Orthodox Christianity and imperial authority.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q78",
        prompt = "78. Which one of the following was a major feature of India in the Medieval Period?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Religion exercised a strong influence on the Indian culture.",
            "The regional lords hired bands of warriors known as Samurai.",
            "The invention of fire arms was accompanied by the discovery high quality gun powder.",
            "Officials for political power were selected on the basis of talent.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Medieval Asian Civilizations",
        explanation = "Hinduism, Buddhism, Jainism, and later Islam deeply shaped medieval Indian art, architecture, social caste organization, and philosophy. (Samurai belonged to Japan; gunpowder and merit civil-service exams originated in China.)",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q79",
        prompt = "79. Which one of the following was a feature of early capitalist economic activities in Europe?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Governments were unwilling to support long distance trade.",
            "The increased use of money strengthened the feudal system economically.",
            "Factories were located in rural areas in order to get raw materials easily.",
            "The bourgeoisie employed peasants from the countryside as labourers.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Rise of Early Capitalism",
        explanation = "Under the early capitalist 'putting-out' (domestic) system and emergent manufactures, merchant capitalists employed rural peasants outside restrictive urban craft guilds.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q80",
        prompt = "80. Which of the following is correct about pre-Aksumite states?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Most of the inscriptions about Damat are found in South Arabia.",
            "Among the most valued imports of Egyptians from Punt was myrrh.",
            "Damat had a very strong contact with the kingdom of Egypt.",
            "The precise location of the land of Punt is in what is today Eritrea.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Pre-Aksumite States • Punt & Damat",
        explanation = "Ancient Egyptian expeditions to the Land of Punt sought luxury commodities, chief among them myrrh, frankincense, gold, ebony, and ivory. Damat's inscriptions appear in northern Ethiopia (Yeha/Mekelle region) showing links with South Arabia.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q81",
        prompt = "81. Which of the following is correct about the Harar Emirate?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It was ruled by the Egyptian governor for about a decade.",
            "It allowed the Europeans conduct trade activities inside the wall.",
            "It built the stone wall in defense of the Christian incursion.",
            "It emerged out of the family of the former Adal Sultanate.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Harar Emirate",
        explanation = "When the Adal dynasty shifted to Aussa in 1577, Harar remained a cultural and commercial hub and later broke away under Emir Ali ibn Dawud (1647), emerging from the heritage/leadership of the former Adal Sultanate.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q82",
        prompt = "82. The correct statement about the Eastern Question is that",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Britain and France hastened the collapse of Ottoman Turkey.",
            "Russia and Austria collaborated against the Ottoman Turkey.",
            "France, Germany and Italy were deeply involved in the question.",
            "Ottoman Turkey's decline gave rise to the use of the term.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "The Eastern Question",
        explanation = "The 'Eastern Question' referred to the diplomatic and strategic rivalry among European Great Powers over what would happen to the Balkans and Near East as the Ottoman Empire declined.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q83",
        prompt = "83. Which one of the following is true about the impact of industrial capitalism on the Europeans concerning the continent of Africa?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It heightened the need for raw materials and market places.",
            "It strengthened African resistance to the European encroachment.",
            "It created unprecedented political harmony among the Europeans.",
            "It encouraged the growth of the Trans-Saharan Slave Trade.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Industrial Capitalism & Imperialism",
        explanation = "Rapid industrialization drove European powers to scramble for African colonies to secure cheap industrial raw materials, tropical commodities, and protected markets.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q84",
        prompt = "84. Among the many reasons for the coming of the European explorers to Africa which of the following is correct?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Alerting native Africans of the imminent danger coming ahead.",
            "Assessment of the available material resources and the population.",
            "Provision of service for European armed forces conquering Africa.",
            "Facilitation of conditions for the conquering armies of Europe.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "19th-Century European Exploration",
        explanation = "Sponsored by geographical societies and commercial interests, European explorers charted interior river systems and assessed natural resources, trade networks, and populations ahead of colonization.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q85",
        prompt = "85. One of the following is true about the rise to power of Emperor Tewodros II. Which one?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "He gained victory over the Egyptians at the battle of Debarki.",
            "He suffered several defeats before he was crowned emperor.",
            "He became a bandit after he was denied governorship of Quara.",
            "He has strong claim of descent for power from the royal house.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Rise of Emperor Tewodros II",
        explanation = "After Kassa Hailu (later Tewodros II) was denied the hereditary governorship of his birthplace Quara by Ras Ali and Empress Menen, he took to the lowlands of Qwara as a shifta/bandit leader, building his following.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q86",
        prompt = "86. Which of the following is true about the reforms of Tewodros?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Gafat became a central place for the manufacturing of cannons.",
            "The Orthodox Church opposed Tewodros for abandoning the faith.",
            "Reunification was denounced by the majority of peasant population.",
            "Recognition of local dynasties suddenly disrupted the old practices.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Reforms of Tewodros II",
        explanation = "At Gafat (near Debre Tabor), Emperor Tewodros II gathered European missionaries and Ethiopian artisans to cast heavy artillery pieces, notably the giant mortar 'Sebastopol'.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q87",
        prompt = "87. The correct statement about the approach of Yohannes IV in his internal administration is that",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "he showed liberal attitude to tolerate the followers of Islamic faith.",
            "he allowed Menelik to make independent dealings with foreigners.",
            "he fought like Tewodros repeated wars against rebellious regions.",
            "he shared power with regional lords as long as they remained loyal.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Internal Policy of Yohannes IV",
        explanation = "Emperor Yohannes IV tolerated regional autonomy in internal governance—delegating kingship to vassals like Menelik and Tekle Haymanot—provided they acknowledged imperial supremacy, paid tribute, and refrained from independent foreign treaties.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q88",
        prompt = "88. The correct statement about the expansion of Menelik II to the south, south-west and south-east is that",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "it occurred long before the beginning of European colonial conquest.",
            "it followed the same approaches followed by his two predecessors.",
            "it aimed at building his military power from the valuable trade.",
            "it sought to liberate the people from oppressive local domination.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Territorial Expansion under Menelik II",
        explanation = "Menelik II's southern campaigns aimed to control rich agricultural regions and long-distance trade (gold, ivory, coffee, civet) to acquire modern firearms and pre-empt surrounding European colonial encroachment.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q89",
        prompt = "89. One of the following shows correctly Menelik's foreign relations during the territorial expansion. Which one?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "European powers refused to accept the legitimacy of Menelik's territorial gains after Adwa.",
            "The expansion before Adwa was partly a preparation for the struggle against colonialism.",
            "After the victory at Adwa Menelik had nothing to fear from outsiders.",
            "The colonial powers encouraged the expansion in all directions.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Menelik II • Foreign Policy & Expansion",
        explanation = "Before 1896, Menelik expanded into resource-rich southern territories (such as Harar in 1887) partly to secure economic wealth for weapons purchases and establish buffer borders against encroaching European powers.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q90",
        prompt = "90. Which of the following was the consequence of Ethiopian victory at Adwa?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It guaranteed economic independence of the country.",
            "It created a permanent state of enmity between Ethiopia and Italy.",
            "It discouraged European travelers from coming to Ethiopia.",
            "It guaranteed political independence of Ethiopia.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Consequences of Adwa (1896)",
        explanation = "The Battle of Adwa compelled Italy to abrogate the Treaty of Wuchale and formally recognize Ethiopia's full political sovereignty and independence in the 1896 Treaty of Addis Ababa.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q91",
        prompt = "91. Which one of the following was a feature of the foreign relations of the Aksumite State?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The vast majority of the Aksumite society was engaged in commerce.",
            "The Aksumite State controlled South Arabia from the 3rd to the 6th centuries.",
            "The Aksumite civilization was derived directly from immigrants from South Arabia.",
            "The major source of rivalry between Aksum and Meroe was ivory trade.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Aksumite Foreign Relations",
        explanation = "From the 3rd to the 6th centuries A.D. (including King GDRT, Ezana, and King Kaleb's 525 A.D. expedition), Aksum repeatedly intervened in and exercised control over parts of South Arabia (Himyar/Yemen).",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q92",
        prompt = "92. What was the major external factor for the fall of Aksum?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Impoverishment and economic collapse due to the incessant drought and famine",
            "The near complete removal of Aksum from the Red Sea trade by the Muslim-Arab Empire",
            "The conversion of the monarch to Christianity which led to fierce resistance of the people to the rulers",
            "The disastrous defeat suffered by the first military expedition of King Kaleb against the Himyarites",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Fall of Aksum",
        explanation = "The rapid rise of the Arab-Islamic Caliphate and its destruction/domination of Red Sea trade networks around Adulis cut off Aksum's primary maritime revenues.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q93",
        prompt = "93. To what major factor is the rise of the Zagwe Dynasty attributed?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The successful resistance of the Agaw to imposition of Christianity by Aksum.",
            "The economic and military might the Agaw had built due to long distance trade through Zeila.",
            "The involvement of the Agaw in Aksumite bureaucracy and military leadership.",
            "The collaboration of the Agaw people with the Beja invaders against the Aksumite state.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "The Zagwe Dynasty (c. 1150–1270)",
        explanation = "As the Aksumite political center shifted southward to Wag and Lasta, the Agaw elite integrated deeply into Aksumite administration, court life, and military command, eventually founding the Zagwe Dynasty through intermarriage and leadership.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q94",
        prompt = "94. Which one of the following is a major achievement of the Zagwe dynasty?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The construction of rock-hewn churches",
            "The emphasis on building strong military power",
            "The participation in the Crusades against Muslims",
            "The translation of the Bible from Greek to Geez",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Achievements of Zagwe Dynasty",
        explanation = "The Zagwe Dynasty is renowned worldwide for the eleven monolithic rock-hewn churches at Lalibela (Roha) and continuity of Aksumite architectural traditions.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q95",
        prompt = "95. What was the most direct cause for the decline and downfall of the Agaw dynasty?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The loss of revenue from external trades that weakened the state.",
            "The problem of succession which always led to violence.",
            "Formidable incursions from the Sudanese jihadists.",
            "The challenge to their legitimacy from Amhara and Tigrai lords.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Fall of the Zagwe Dynasty",
        explanation = "Anti-Zagwe propaganda by Amhara and Tigrai ecclesiastical and noble elites—challenging the Agaw as 'usurpers' outside the Queen of Sheba/Solomonic line—culminated in Yekuno Amlak's rebellion in 1270.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q96",
        prompt = "96. Which of the following pieces of art was the work of Leonardo da Vinci?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Sistine Madonna",
            "The Praise of Folly",
            "The Last Supper",
            "Statue of St. George",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "The Renaissance",
        explanation = "Leonardo da Vinci painted 'The Last Supper' and the 'Mona Lisa'. (Sistine Madonna is by Raphael; In Praise of Folly was written by Erasmus; St. George was sculpted by Donatello.)",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q97",
        prompt = "97. What was the feature shared in common by the Muslim Sultanates of the Ethiopian region in the medieval period?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "They were allocated in the north-western lowlands of Ethiopia.",
            "Their populations predominantly depended on agriculture.",
            "Rulers exercised both political and religious authority.",
            "Muslim and Christian populations were of fairly equal size.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Medieval Muslim Sultanates",
        explanation = "Although elite merchants catalyzed state growth along southeastern trade routes, the majority population in medieval sultanates (Ifat, Dawaro, Bali, Hadiya, Fatagar, etc.) depended chiefly on mixed agriculture.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q98",
        prompt = "98. Which of the following is correct about the respective role of the routes through which Islam was introduced into Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Dahlak was both a staging point and the oldest Muslim state in the Ethiopian region.",
            "The port of Zeila was used by Islamic warriors committed to Jihad.",
            "The Dahlak Islands were the major point of entry to central Ethiopia.",
            "The port of Zeila was the most important for entry into the interior.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Spread of Islam in Ethiopia",
        explanation = "While Dahlak served as an early Red Sea gateway along the northern coast, the port of Zeila (Gulf of Aden) was the principal commercial and cultural corridor through which Islam spread deep into eastern, central, and southern Ethiopia.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q99",
        prompt = "99. Which of the following is correct about the Omotic States of southern Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The kingdom of Damot reached its peak during the reign of King Motalami.",
            "The kingdom of Welayta was first mentioned during the reign of Amde Seyon.",
            "The kingdom of Enerya had successfully resisted the expansion of the Oromo.",
            "The kingdom of Kaffa was incorporated by a section of Mecha Oromo.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Southern & Omotic States",
        explanation = "The medieval Kingdom of Damot achieved its height in the 13th century under King Motalami, maintaining strong influence across regions south of the Blue Nile prior to Amde Seyon's conquest.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q100",
        prompt = "100. Which of the following is true about the relationship between the Christian Kingdom and the Omotic States of the south?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Welayta had absolutely no relationship with the Christian Kingdom up until the time of Menelik.",
            "The name Limmu-Enarya signifies the annexation of Enarya into the Christian Kingdom.",
            "Damot put up a successful resistance against the Christian Kingdom up until the time of Menelik.",
            "The kingdom of Bizamo was incorporated into the Christian Kingdom in the 16th century.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Christian Kingdom & Southern States",
        explanation = "Welayta paid tribute to medieval emperors prior to Menelik, Damot was subdued by Amde Seyon in the 14th century, and Limmu-Enarya reflects Oromo incorporation of Enarya—making D the accurate option regarding medieval/16th-century Bizamo.",
    ),
)
