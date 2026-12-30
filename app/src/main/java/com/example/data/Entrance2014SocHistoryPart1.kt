package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — History (Social Science)
 * Subject Code: 08 | Booklet Code: 188 | Questions 1 – 50
 */
fun createEntrance2014SocHistoryPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_soc_hist_q01",
        prompt = "1. What was the event that served as a major trigger for power struggle and foreign intervention in the Ethiopian politics between 1906 and 1910?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The death of Ras Mekonnen who was expected to succeed Menelik",
            "The removal from the palace of Taytu and her appeal to the legations for support",
            "The death of Ras Tesemma who had served as Iyasu's regent",
            "The announcement of the non-Shoan Iyasu as Menelik's successor",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Modern Ethiopian History • 1906–1910 Crisis",
        explanation = "In 1906, Emperor Menelik II suffered a serious stroke and his expected heir, Ras Mekonnen, died. This triggered both internal palace succession struggles and foreign intervention (the 1906 Tripartite Treaty by Britain, France, and Italy).",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q02",
        prompt = "2. Which one of the following is true about the period of dual rule (or \"diarchy\") in Ethiopian politics of early 20th century?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The traditionalists fought in support of greater foreign involvement in Ethiopian affairs.",
            "It was all about the coronation of Ras Teferi as king.",
            "The council of ministers consisted of old rulers except Fitawrari Habte Giorgis.",
            "Political power was equally divided between Empress Zewditu and Ras Teferi.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Modern Ethiopian History • The Diarchy (1916–1930)",
        explanation = "Following the 1916 overthrow of Lij Iyasu, the Diarchy (dual rule) shared state authority between Empress Zewditu as monarch and Ras Teferi Mekonnen as Crown Prince and Regent.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q03",
        prompt = "3. Which of the following was a key development in the emergence of autocracy under Haile Selassie I?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Imposition of an obligation on regional lords to mobilize their armies in times of external aggression.",
            "The adoption of a Constitution in 1931 aimed at resolving the problems of regional lords and succession.",
            "The appointment by the monarch of relatives to administrative and financial posts.",
            "The loss of autonomous rule by local chiefs of Gojjam, Jimma and Tigrai.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Emergence of Autocracy • 1931 Constitution",
        explanation = "The 1931 Constitution legally centralized power in the Emperor's hands, limited the autonomy of regional nobles, and established strict Solomonic royal succession.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q04",
        prompt = "4. In which of the following anti-colonial movements was forced cotton production the major issue?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Maji-Maji Rebellion",
            "The Mahdist Movement",
            "The Urabi Pasha Rebellion",
            "The Mau Mau Movement",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "African Anti-Colonial Resistance",
        explanation = "The Maji-Maji Uprising (1905–1907) in German East Africa (Tanzania) erupted largely in protest against forced labor on cotton plantations imposed by the colonial administration.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q05",
        prompt = "5. Which of the following was an immediate trigger for the Ethio-Italian War of 1935–1936?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Declaration by Fascist Mussolini to avenge the defeat of Adwa",
            "The concentration of huge Italian troops in Eritrea and Somalia",
            "The Italian decision to build a railway from Eritrea to Somaliland",
            "The WalWal Incident that took place in the Ogaden",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Ethio-Italian War (1935–1936)",
        explanation = "The December 1934 border clash at WalWal in the Ogaden gave Fascist Italy the pretext to escalate hostilities into the full-scale 1935 invasion.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q06",
        prompt = "6. Who was designated as viceroy of the Emperor and nominated as head of the Black Lion Organization in 1936–37?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Dejazmach Balcha Safo",
            "Ras Imiru Haile Selassie",
            "Balambaras Abebe Aregay",
            "Ras Kassa Hailu",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Ethiopian Patriotic Resistance",
        explanation = "Before going into exile, Emperor Haile Selassie I appointed Ras Imiru Haile Selassie as Regent/Viceroy at Gore, and he also served as the titular head of the Black Lion patriotic movement.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q07",
        prompt = "7. Which of the following is correct about the Italian rule in Ethiopia during the Occupation of 1936–1941?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Italians allowed trading activities by other European merchants.",
            "The Italian government introduced the basic elements of democracy.",
            "The Italians kept the former administrative divisions largely intact.",
            "The Italian state appointed three consecutive viceroys as governors.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Italian Occupation (1936–1941)",
        explanation = "Italian East Africa in Ethiopia was successively governed by three viceroys: Pietro Badoglio, Rodolfo Graziani, and Prince Amedeo (Duke of Aosta).",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q08",
        prompt = "8. Which of the following is true about the Black Lions Organization?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It was formed long before Emperor Haile Selassie left the country.",
            "It actively engaged in fighting around the town of Gore, Illubabor.",
            "It was mainly composed of graduates of Holeta Military Academy.",
            "It continued the resistance struggle until the Italians were ousted.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Ethiopian Patriotic Resistance",
        explanation = "Founded in 1936, the Black Lion Organization mainly comprised young Ethiopian intellectuals and cadets trained at the Holeta Genet Military Academy.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q09",
        prompt = "9. Which of the following is correct about the establishment of the United Nations Organization (UNO)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The UN Security Council has five permanent members from the very beginning in 1945.",
            "The idea of replacing the League of Nations by another organization was first expressed in the Atlantic Charter.",
            "The Soviet Union preferred the continuation of the League of Nations to the UNO.",
            "It was established in November 1944 at the Dumbarton Oaks near Washington.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Post-WWII International Organizations",
        explanation = "Since its founding in 1945, the UN Security Council granted permanent veto-holding seats to five powers: USA, USSR, UK, France, and China.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q10",
        prompt = "10. Which one of the following properly describes the differing positions of groups of African states prior to the formation of the OAU in 1963?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Casablanca Group emphasized the immediate creation of the United States of Africa.",
            "The Monrovia Group promoted the formation of four regional organizations.",
            "The Anglophone and Francophone countries were advocates of unity along linguistic lines.",
            "The Brazzaville Group was opposed to the establishment of a continental organization.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Pan-Africanism & OAU Formation",
        explanation = "Led by Kwame Nkrumah (Ghana), Egypt, Guinea, Mali, and Morocco, the radical Casablanca Group advocated immediate political federation as a single 'United States of Africa', whereas the Monrovia Group favored gradual functional cooperation.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q11",
        prompt = "11. Which of the following is correct about the process of European colonial expansion in Africa?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Many African territories were acquired through outright conquest.",
            "Europeans took control by signing genuine treaties with African rulers.",
            "Without exception, European explorers served as government agents.",
            "European evangelical missionaries hastened colonial conquest.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Colonialism & Scramble for Africa",
        explanation = "During the Scramble for Africa, most African states were subdued through outright military conquest alongside deceptive treaties and gunboat diplomacy.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q12",
        prompt = "12. Which one of the following was a major feature of long distance trade in 19th-century Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Women took part in long-distance trade as caravan merchants.",
            "Christian merchants of north-western Ethiopia were called Afkala.",
            "Long distance trade was conducted only in certain regions and fixed market days.",
            "The head of caravan traders had the title of Negadras.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "19th-Century Ethiopian Trade",
        explanation = "Long-distance trade caravans were organized under an experienced leader known as the Negadras (head of merchants), while Afkala referred to Oromo Muslim merchants in the southwest.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q13",
        prompt = "13. Which of the following was NOT true about long-distance trade in the Ethiopian region?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It helped the introduction of Islam into the Gibe region.",
            "It encouraged division of labour and specialization of production.",
            "It was conducted on the basis of laws formally agreed upon by all regional rulers.",
            "It linked people in the northern regions with those in the south-western regions.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "19th-Century Ethiopian Trade",
        explanation = "No uniform interstate legal code governed 19th-century caravans; merchants negotiated passage and paid separate customs dues (kella) to each regional chief along their route.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q14",
        prompt = "14. Which of the following was a major factor for the downfall of Emperor Tewodros II of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The frequent resistance of regional lords to his authority exhausted his army.",
            "The effort to manufacture big guns at Gafat dissipated the money needed to buy other weapons.",
            "The attempt to separate state and religion as a modern state aroused opposition.",
            "The fact that he was not born from a royal family undermined his legitimacy.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Modern Ethiopian History • Tewodros II",
        explanation = "Continuous rebellions by regional nobles and conflict with the Orthodox clergy eroded Tewodros II's military strength and support base before the 1868 British Napier expedition.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q15",
        prompt = "15. Which of the following best explains the administrative policy of Emperor Yohannes IV?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "He persisted like Tewodros with the use of force to impose royal authority.",
            "He removed from power all local chiefs who rebelled against him.",
            "He recognized the title of \"king of kings\" only for Menelik of Shoa.",
            "He shared power with vassals as long as they paid regular tribute.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Modern Ethiopian History • Yohannes IV",
        explanation = "Unlike Tewodros II's rigid centralization, Emperor Yohannes IV exercised flexible, decentralized rule—recognizing loyal regional kings (such as Menelik of Shoa and Tekle Haymanot of Gojjam) as long as they paid tribute and remained loyal.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q16",
        prompt = "16. Which of the following is correct about the relation between Egypt and Ethiopia under Yohannes IV in the 1870s?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Christianity helped Yohannes to gain European support against Muslim Egypt.",
            "Egypt succeeded to enlist considerable local collaboration against Yohannes.",
            "Until 1875 Yohannes sought diplomacy to avert Egyptian incursion.",
            "Egypt posed a major military threat to Ethiopia from its colony of Sudan.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Ethio-Egyptian Conflict (1870s)",
        explanation = "Between 1872 and 1875, Emperor Yohannes IV initially pursued diplomatic protests and appeals to European powers to check Khedive Ismail's encroachment before resorting to war in late 1875.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q17",
        prompt = "17. Which of the following is correct about the Battles of Gundet and Gur'a?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "They were major victories for Ethiopia despite relatively high sacrifices.",
            "They ousted the Egyptian forces once and for all from the Red Sea coast.",
            "They were fought to repulse the Egyptians from the eastern region of Harar.",
            "They were decisive victories of the Afar people.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Ethio-Egyptian War (1875–1876)",
        explanation = "Ethiopian forces achieved decisive military victories over invading Egyptian armies at Gundet (1875) and Gur'a (1876) at significant cost, though Egypt retained Massawa until 1885.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q18",
        prompt = "18. Which one of the following was a result of the Hewett Treaty between Ethiopia and Britain of 1884?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It made the Mahdist Sudan hostile to the Ethiopian state.",
            "It discouraged diplomatic relations between Ethiopia and France.",
            "It prevented the restoration of Egyptian controlled Bogos to Ethiopia.",
            "It allowed Ethiopia free transit of goods through Massawa.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Hewett Treaty (1884) & Mahdist Wars",
        explanation = "By obligating Ethiopia to evacuate trapped Egyptian garrisons from Sudan, the Hewett Treaty turned Mahdist Sudan into an enemy of Ethiopia, while Britain later betrayed its Massawa promise by handing the port to Italy in 1885.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q19",
        prompt = "19. What was the immediate consequence of Ethiopian victory at Adwa?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The reaffirmation of the Treaty of Wuchale by the Treaty of Addis Ababa.",
            "The signing of treaties that fixed the current boundaries of Ethiopia.",
            "Agreement by Italy to return some territories from their Eritrean colony to Ethiopia.",
            "The beginning of fresh preparations in Italy for military revenge against Ethiopia.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Battle of Adwa & Boundary Treaties",
        explanation = "Following the 1896 Treaty of Addis Ababa recognizing Ethiopian independence, European colonial powers (Britain, France, and Italy) negotiated international boundary treaties with Menelik II delimiting Ethiopia's modern borders.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q20",
        prompt = "20. Which of the following projects of modernization is attributed to the reign of Emperor Menelik II?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The introduction of a parliamentary form of government",
            "Establishment of Municipal police force called Trunbulle",
            "Construction of a railway line to facilitate transportation",
            "Manufacturing modern weapons like mortars",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Modernization under Menelik II",
        explanation = "Emperor Menelik II initiated the Addis Ababa–Djibouti railway project (along with modern schools, Bank of Abyssinia, postal/telegraph services, and hospitals).",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q21",
        prompt = "21. Which of the following is correct about units of chronology in history?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "A period of one hundred years is known as millennium.",
            "The year from 2000 to 2099 is similar to the 20th century.",
            "Historical calendars count dates both backward and forward.",
            "Very recent events are mostly referred to as B.P.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Historical Chronology",
        explanation = "Standard historical dating counts backward before a reference point (e.g., B.C./B.C.E. or B.H.) and forward after it (e.g., A.D./C.E.). One hundred years is a century, 2000–2099 belongs mainly to the 21st century, and B.P. refers to ancient archaeological timescales.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q22",
        prompt = "22. Which one of the following is correct statement about the human evolution?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Lucy's fossil is the oldest of Australopithecine fossils.",
            "Homo habilis was an upright walking human being.",
            "Australopithecines had small brains in large faces.",
            "Charles Darwin advocated the creationist theory.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Human Evolution",
        explanation = "Australopithecines possessed relatively small braincases paired with large, projecting jaws and faces (and walked bipedally); Darwin proposed evolution by natural selection, and Ardipithecus/older hominids predate Lucy.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q23",
        prompt = "23. One of the following is believed to be the earliest state in the Horn of Africa region?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Punt", "Meroe", "Damat", "Aksum"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Ancient Horn of Africa",
        explanation = "The Land of Punt, attested in Egyptian records from the 3rd millennium B.C. onward, is recognized as the earliest recorded state in the Horn of Africa.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q24",
        prompt = "24. Which of the following is correct about the languages of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Languages belonging to a given super-family are geographically contiguous.",
            "A large number of Semitic languages are disappearing.",
            "They fall under two super-families and five families.",
            "They are the basic units out of which the nation is constituted.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Ethiopian Linguistic Diversity",
        explanation = "Ethiopian languages belong to two super-families—Afro-Asiatic (Cushitic, Semitic, Omotic) and Nilo-Saharan (Chari-Nile and Koman)—comprising five language families in total.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q25",
        prompt = "25. In which part of Africa was the civilization of the Shona people located?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Western Africa", "Eastern Africa", "Northern Africa", "Southern Africa"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Pre-Colonial African Civilizations",
        explanation = "The Shona people established Great Zimbabwe and the Mutapa Empire in Southern Africa.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q26",
        prompt = "26. Which one of the following is true about the relationships among ancient civilizations?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The territory of Persia was limited to what is today Iran.",
            "The Ancient Chinese invaded their neighbors including India.",
            "The Kush kingdom conquered Egypt in the 8th century B.C.",
            "The city-state of Carthage defeated the Romans in the Punic wars.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Ancient World Civilizations",
        explanation = "In the 8th century B.C., Kushite kings (Piye and Shabaka) conquered Egypt and founded Egypt's 25th Dynasty.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q27",
        prompt = "27. Among the achievements of the ancient civilizations which one of the following legacies has enhanced international peace in Modern World?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Roman Senate with senators elected for life.",
            "The Greek sports event known as the Olympics.",
            "The Persian kingdom's \"pony express\" postal system.",
            "The Egyptian religious belief of life after death.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Legacies of Ancient Civilizations",
        explanation = "The ancient Greek Olympic Games inspired the modern international Olympic Movement, which promotes friendship, fair play, and peaceful cooperation across nations.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q28",
        prompt = "28. Which of the following is correct about the Aksumite kingdom?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It was converted to Christianity by Egypt's design.",
            "It built large stelae with income from agricultural tax.",
            "Its prosperity depended on the Red Sea trade.",
            "It was the first state in Ethiopian history.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Aksumite Civilization",
        explanation = "Aksum grew wealthy as a major international trading empire whose port of Adulis connected inland Africa with the Red Sea, Mediterranean, and Indian Ocean trade.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q29",
        prompt = "29. Why did the Aksumite Kingdom decline and eventually collapse? Because",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the rise of Islam hastened the expulsion of Aksum from South Yemen.",
            "the destruction of Adulis led to the loss of revenue from the Red Sea trade.",
            "the internal rebellion of the Beja weakened Aksumite military power.",
            "the shift of political center from north to south precipitated foreign invasion.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Decline of Aksum",
        explanation = "The destruction of Aksum's chief port, Adulis, around 702 AD crippled Aksum's Red Sea commercial revenues and cut off its maritime trade links.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q30",
        prompt = "30. Which of the following properly explains the rise and early expansion of Islam?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It was successful because its religious leaders were also political leaders.",
            "Islam spread over vast territories in a short period of time through peaceful conversion.",
            "Islam expanded quickly because it taught that all religions are equal.",
            "Attack by the Quraysh speeded up the expansion.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Rise & Expansion of Islam",
        explanation = "Early Islamic governance under the Prophet and the Caliphs unified religious, political, and military leadership, creating cohesive administration during rapid expansion.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q31",
        prompt = "31. Which of the following is true about developments during the Fascist occupation of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Lt. Colonel Belay Haile-ab served as a military leader of The Black Lion Organization.",
            "Dejazmatch Balcha was captured and publicly hanged at Buta Jirra.",
            "The so-called Yewist-Arbegnoch abandoned the resistance.",
            "The Black Lion Organization conducted conventional warfare.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Patriotic Resistance (1936–1941)",
        explanation = "Lt. Colonel Belay Haile-ab (a Holeta instructor/officer) was the military commander of the Black Lion Organization; Yewist-Arbegnoch ('inner patriots') actively aided resistance with intelligence and supplies.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q32",
        prompt = "32. What was the immediate cause of the Second World War (WWII)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The invasion of Poland by Nazi Germany",
            "The unexpected annexation of Czechoslovakia and Lithuania by the German army",
            "The Japanese attack of the US Naval base at Pearl Harbour",
            "The signing of the Non-Aggression Pact between Germany and the Soviet Union",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "World War II",
        explanation = "Germany's invasion of Poland on September 1, 1939 prompted Britain and France to declare war on September 3, 1939, igniting World War II in Europe.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q33",
        prompt = "33. According to the structure of the United Nations Organization, which one of the following bodies falls under the Security Council?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Specialized Agencies",
            "The General Assembly",
            "The Military Staff",
            "The International Court of Justice",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "United Nations Structure",
        explanation = "Under the UN Charter (Article 47), the Military Staff Committee is a subsidiary body operating under the authority of the Security Council.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q34",
        prompt = "34. Which of the following is true about Super Power politics after WWII?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "China was among the leading Super Powers.",
            "The Soviet Union effectively became Super Power in 1949.",
            "The status was accorded only to the USA, the USSR, and the UK.",
            "Five Super Powers had emerged each with a veto power at the Security Council.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Cold War & Superpower Politics",
        explanation = "By detonating its first atomic bomb in 1949 and ending the U.S. nuclear monopoly, the Soviet Union emerged alongside the United States as a military superpower.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q35",
        prompt = "35. What were the two blocs or camps into which the world was divided after WWII?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The backward Third World and the advanced First World",
            "The oppressor colonial masters and the oppressed colonized people",
            "The capitalist West and the socialist East",
            "The largely poor South and the extremely rich North",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "The Cold War",
        explanation = "The Cold War divided international politics into two rival ideological camps: the capitalist Western bloc led by the USA (NATO) and the socialist Eastern bloc led by the USSR (Warsaw Pact).",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q36",
        prompt = "36. Which one of the following is true about the peasants of Ethiopia in the post-Liberation period?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Many became tenants as a result of extensive land alienation.",
            "They began to produce largely for the market.",
            "They continued to pay official dues to landowners and government officials.",
            "They benefitted from free medical service.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Post-Liberation Ethiopia (1941–1974)",
        explanation = "Following 1941, privatization and extensive land grants to officials and patriots accelerated land alienation in central and southern Ethiopia, converting large numbers of peasants into insecure sharecropping tenants.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q37",
        prompt = "37. Which of the following is true about the Ethio-Eritrean federation and subsequent union?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The union enabled Eritreans to enjoy democratic rights.",
            "The federation required Eritrea to adopt the Ethiopian flag.",
            "The federation was demanded by the Unionist Party.",
            "The federation was formed on the basis of a referendum.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Ethio-Eritrean Federation (1952–1962)",
        explanation = "Under UN Resolution 390A (1950/52), Eritrea was federated under the sovereignty of the Ethiopian Crown (later replacing its local flag and status entirely upon union in 1962). The Unionist Party had sought immediate union rather than federation, and no referendum was held.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q38",
        prompt = "38. Which of the following was true about military rule in Ethiopia following the 1974 popular Revolution?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It conducted a successful 'Red Star' campaign against Eritrean separatists.",
            "It established a multiparty parliamentary system of government.",
            "It failed to prevent the secession of Eritrea from Ethiopia.",
            "It replaced the feudal socio-economic system by a new capitalist system.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "The Derg Regime (1974–1991)",
        explanation = "Despite large military offensives such as the 1982 Red Star campaign, the Derg failed to defeat armed fronts in Eritrea and Tigray, culminating in regime collapse in 1991 and Eritrean independence.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q39",
        prompt = "39. Which of the following is true about Pan-Africanism?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It aspired initially to return African slaves to their homeland.",
            "It started in the form of opposition of black peoples against racism.",
            "It came into being with the First Pan-African Conference at Accra.",
            "It appeared as an idea first among the peoples of colonial West Africa.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Pan-Africanism",
        explanation = "Pan-Africanism originated among peoples of African descent in the Americas and Caribbean as a movement against racial discrimination, slavery, and colonial subjugation (its first conference was in London, 1900).",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q40",
        prompt = "40. Among the French colonies of West Africa which of the following became independent in 1958 by voting \"No\" to continued association with France?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Guinea", "Mali", "Cameroon", "Senegal"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "African Decolonization",
        explanation = "In September 1958, Guinea under Ahmed Sékou Touré was the only French West African territory to vote 'No' to De Gaulle's French Community referendum, winning immediate independence.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q41",
        prompt = "41. What was the root cause of the conflict between the Christian Kingdom and the Muslim Sultanates from 1270 to 1520?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The inability of Christian merchants to pass through Muslim territories to the coast",
            "The attempt of the Christian Kingdom to control Muslim territories along the trade route",
            "The imposition of huge taxes on Muslim merchants by the Christian Kingdom",
            "The monopolization of the import-export trade by the Christian Kingdom",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Medieval Ethiopia • Christian–Muslim Relations",
        explanation = "The fundamental conflict centered on political and economic competition over the lucrative Zeila long-distance trade route and the tributary status of Muslim sultanates along it.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q42",
        prompt = "42. Which of the following is correct about the conflict between the Christian Kingdom and the Sultanate of Adal in the early 16th century?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Both the Christian state and Adal were encouraged to fight by outsiders.",
            "Sultan Mohammed started the conflict in the 1460s after refusal to pay the annual tribute.",
            "Imam Ahmed ibn Ibrahim unified the warring Muslim groups by instilling the spirit of Jihad against Christians.",
            "The Christian Kingdom initiated the conflict in the 15th century to crush the growing power of Adal.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Adal & Imam Ahmad ibn Ibrahim",
        explanation = "Imam Ahmad ibn Ibrahim al-Ghazi resolved internal pastoralist-merchant divisions in Adal and unified Afar, Somali, Harari, and Argobba groups under religious mobilization (Jihad) in the 1520s.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q43",
        prompt = "43. What is the most likely factor for the population movement of the Oromo starting from the 1520s?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The need for grazing land for increasing cattle populations",
            "To gain economic benefit by controlling trade routes",
            "To bring more territory under the Gada system of rule",
            "To spread their religion based on the worship of Waqa",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Oromo Population Movement (16th C.)",
        explanation = "Demographic pressure—growing human and livestock populations requiring fresh pastures and water—coupled with power vacuums left by the Christian–Adal wars drove the 16th-century Oromo movement.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q44",
        prompt = "44. Which one of the following is correct about political developments in the Christian Kingdom after the death of Imam Ahmed in 1543?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Sarsa Dengel succeeded to dislodge the Ottoman Turks from the Red Sea coastal areas.",
            "Gelawdewos died while fighting the Oromo who utilized hit-and-ran military tactics.",
            "Encroachment by the Ottoman Turks on the Red Sea coast became a serious threat.",
            "The rapid movement of the Oromo population came to an end abruptly.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Post-1543 Christian Kingdom",
        explanation = "In 1557, Ottoman forces occupied Massawa and coastal northern territories, posing a grave external threat to Emperors Gelawdewos, Minas, and Sarsa Dengel. Gelawdewos fell fighting Adal under Emir Nur (1559), not the Oromo.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q45",
        prompt = "45. What was the most likely reason for Susenyos' conversion to Catholicism?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "To attract support from numerous high level dignitaries who had been converted",
            "To get Portuguese military assistance to create a strong monarchy",
            "To purify the heresies observed in the Orthodox Christianity",
            "To fulfill the promise made by Libne Dingil to the Portuguese",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Catholicism & Emperor Susenyos",
        explanation = "Emperor Susenyos converted to Catholicism seeking Portuguese/Spanish military aid and firearms to consolidate royal absolutism over rebellious regional nobles and frontier threats.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q46",
        prompt = "46. Which of the following is true about the achievements of the Gondarine Period?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The establishment of Gondar led to the integration of Shewa with the Christian Kingdom.",
            "Gondar city constructed new buildings quite different in style from the Aksumite architecture.",
            "The capital city was so busy with trade activity to give attention to paintings and calligraphy.",
            "The establishment of permanent capital made Gondar the main center of education and music.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Gondarine Period (1636–1769)",
        explanation = "Establishing a fixed capital at Gondar fostered an urban cultural renaissance centered on church education, traditional music (Zema/Aquaquam), painting, architecture, and manuscript illumination.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q47",
        prompt = "47. What was the factor that made England to be the place of origin for the Industrial Revolution? England",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "was endowed with vital coal mine and iron ore.",
            "was ruled by an extremely tyrannical monarchy.",
            "had unstable government for almost a century.",
            "possessed small but highly talented people.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Industrial Revolution",
        explanation = "Abundant, easily accessible coal and iron ore deposits—alongside capital from trade, stable constitutional governance, and growing labor supply—enabled Britain to lead industrialization.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q48",
        prompt = "48. Which of the following is correct about the Second Industrial Revolution in comparison to the First? The Second",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "developed sailing ships for transportation on high seas.",
            "saw the transformation of power-operated machinery.",
            "utilized steam power that moved railway locomotives.",
            "used wind and water as a source of power for factories.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Second Industrial Revolution",
        explanation = "The Second Industrial Revolution (late 19th century) transformed industrial machinery using electricity, steel, chemicals, and internal-combustion engines rather than early water or steam power alone.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q49",
        prompt = "49. One of the following is a major feature of the Trans-Atlantic Slave Trade. Which one? It was",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "abolished due to the humanitarian feeling of the Europeans.",
            "friendly to the slaves until they were finally sold in America.",
            "called piratic trade during its first phase in the 16th century.",
            "initiated by the British Empire in the early 19th century.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Trans-Atlantic Slave Trade",
        explanation = "Historians divide the Trans-Atlantic slave trade into three phases: (1) the 16th-century Piratic Slave Trade (Portuguese/Spanish dominance raided by English/Dutch pirates), (2) Monopolistic/Triangular Trade, and (3) Free Trade.",
    ),
    ExamQuestion(
        id = "ee2014_soc_hist_q50",
        prompt = "50. Which of the following is NOT correct about the consequences of the Trans-Atlantic slave trade? The slave trade",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "brought to Africa large number of fire-arms intensifying conflicts.",
            "hastened capitalist economic development to the African continent.",
            "produced cheap industrial products ruining African craftsmen.",
            "resulted in the loss of about 15 million young African people.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Consequences of Trans-Atlantic Slave Trade",
        explanation = "The Trans-Atlantic slave trade enriched European industrial capitalism while severely depopulating Africa, fueling warfare, and undermining local African economies and crafts.",
    ),
)
