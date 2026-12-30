package com.example.data

import com.example.model.*

object HistoryGrade12Course {

    fun createCourse(): Course = Course(
        id = "course_g12_soc_hist",
        title = "History",
        subject = "History",
        levelBadge = "Grade 12 • Social Sci",
        grade = GradeLevel.GRADE_12,
        description = "Complete 9-unit Grade 12 History curriculum & Official Handout course: Capitalism & Nationalism (1815–1914), Colonial Africa, Ethiopia 1855–1941, World Wars, Cold War & Asia/Middle East, Ethiopia 1941–1991, Africa Since 1960s, Post-1991 Ethiopia, and Indigenous Knowledge & Heritages.",
        instructor = "Ms. Tigist Mekonnen",
        durationText = "16h 40m",
        totalLessonsLabel = "9 Units • 9 Official Handouts",
        rating = 4.9,
        progressPercent = 0,
        isEnrolled = true,
        isFavorite = false,
        isDownloaded = true,
        theme = SubjectTheme.HISTORY,
        stream = AcademicStream.SOCIAL_SCIENCE,
        curriculumOrder = 3,
        coverTag = "9 Units • 1815–Present",
        overviewSummary = "Covers all 9 units of the Grade 12 History textbook and complete Edget Chora Official Handouts plus Extreme Series notes: from Industrial Capitalism, Italian/German Unification, Adwa & Italian Occupation through WWI/WWII, Cold War, 1974 Revolution, OAU/AU, FDRE Federalism, and UNESCO Heritages.",
        lessons = listOf(
            CourseLesson(
                id = "hist12_l1",
                number = 1,
                unitTitle = "Unit 1 • 1815–1914",
                title = "Development of Capitalism & Modern Nationalism",
                subtitle = "1.1–1.7 Industrial Revolution, Italy & Germany Unification, US Civil War & Balkans",
                objectives = listOf(
                    "Compare classical laissez-faire capitalism (Adam Smith) with Karl Marx's surplus-value critique",
                    "Contrast Cavour's 'unification from above' and Garibaldi's 'from below' in Italy with Bismarck's three German wars",
                    "Explain the US Civil War (1861–1865) Amendments and how the 1878 Treaty of Berlin & Balkan Wars led to 1914",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "1815–1914",
                lessonText = TextbookBookRepository.unitFullText("history_g12", 1, HistoryGrade12HandoutPart1.unit1Handout.definition + "\n" + HistoryGrade12HandoutPart1.unit1Handout.explanation.take(1250)),
                formulas = TextbookBookRepository.unitFormulas(
                    "history_g12",
                    1,
                    listOf(
                        "Italy: Plombières (1858) → Kingdom of Italy (Feb 1861) → Venetia (1866) → Rome (1870)",
                        "Germany: Danish War (1864) → Austro-Prussian Königgrätz (1866) → Franco-Prussian Versailles (Jan 1871)",
                        "US Reconstruction: 13th (Abolished Slavery) • 14th (Equal Citizenship) • 15th (Voting Rights)",
                    ),
                ),
                workedExamples = listOf(
                    "Bismarck defeated Austria at Königgrätz in 1866, freeing Italy to annex Venetia, and defeated France in 1870–71, forcing French troops out of Rome.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "hist12_ex1",
                        question = "Which 1878 diplomatic conference revised the pro-Russian Treaty of San Stefano and placed Bosnia-Herzegovina under Austro-Hungarian administration?",
                        options = listOf("Congress of Berlin (July 1878)", "Congress of Vienna (1815)", "Treaty of Versailles (1919)", "Peace of Westphalia"),
                        correctOptionIndex = 0,
                        answerExplanation = "Britain and Austria forced Russia to accept the July 13, 1878 Treaty of Berlin, splitting Greater Bulgaria and placing Bosnia under Austria-Hungary.",
                    ),
                ),
            ),
            CourseLesson(
                id = "hist12_l2",
                number = 2,
                unitTitle = "Unit 2 • 1880s–1960s",
                title = "Africa & the Colonial Experience",
                subtitle = "2.1–2.3 Legitimate Trade, Berlin Conference, Armed Resistance & Colonial Rule",
                objectives = listOf(
                    "Analyze the shift from slave trade to palm-oil/groundnut Legitimate Trade and causes of New Imperialism",
                    "Explain Articles 34–36 (Notification & Effective Occupation) of the 1884–1885 Berlin Conference",
                    "Compare Samori Toure, Ashanti (Golden Stool), Urabi Pasha, Mahdist Sudan, and Maji-Maji with British Indirect vs French Direct Rule",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Berlin 1884–85",
                lessonText = TextbookBookRepository.unitFullText("history_g12", 2, HistoryGrade12HandoutPart1.unit2Handout.definition + "\n" + HistoryGrade12HandoutPart1.unit2Handout.explanation.take(1250)),
                formulas = TextbookBookRepository.unitFormulas(
                    "history_g12",
                    2,
                    listOf(
                        "Berlin Act (1884–85): Art. 34 Notification + Art. 35 Effective Occupation",
                        "Primary Resistance: Samori (Mandinka 1881–98) • Ashanti (1900) • Urabi (1882) • Mahdi (1881–98) • Maji-Maji (1905–07)",
                    ),
                ),
                workedExamples = listOf(
                    "Lugard's Indirect Rule governed through local Emirs in Northern Nigeria, whereas French Assimilation centralized Paris administration and granted voting rights mainly in Senegal's Four Communes.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "hist12_ex2",
                        question = "Who led the 1905–1907 Maji-Maji anti-colonial rebellion in German East Africa against forced cotton cultivation and hut taxes?",
                        options = listOf("Prophet Kinjikitile Ngwale", "Samori Toure", "Ahmed Urabi", "Osei Tutu"),
                        correctOptionIndex = 0,
                        answerExplanation = "Kinjikitile Ngwale distributed sacred water (maji-maji), uniting over 20 southern Tanzanian ethnic groups against German rule.",
                    ),
                ),
            ),
            CourseLesson(
                id = "hist12_l3",
                number = 3,
                unitTitle = "Unit 3 • Ethiopia 1855–1941",
                title = "Modern Ethiopia: Unification, Adwa & Anti-Fascist Resistance",
                subtitle = "3.1–3.6 Tewodros II, Yohannes IV, Menelik II, Adwa (1896), Lij Iyasu & 1936–41 Patriots",
                objectives = listOf(
                    "Trace 19th-century Jabarti/Afkala long-distance trade and reforms of Tewodros II and Yohannes IV",
                    "Explain the Treaty of Wuchale Art. XVII dispute leading to Ethiopia's decisive 1896 Adwa victory",
                    "Examine early 20th-century modernization (1903–1935), 1935–36 Walwal invasion, Yekatit 12, and 1941 Liberation",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Adwa 1896",
                lessonText = TextbookBookRepository.unitFullText("history_g12", 3, HistoryGrade12HandoutPart1.unit3Handout.definition + "\n" + HistoryGrade12HandoutPart1.unit3Handout.explanation.take(1250)),
                formulas = TextbookBookRepository.unitFormulas(
                    "history_g12",
                    3,
                    listOf(
                        "Tewodros II (1855–1868) → Yohannes IV (Gundet 1875, Gura 1876, Dogali 1887, Metemma 1889) → Menelik II (Adwa Mar 1, 1896)",
                        "Patriotic Struggle (1936–1941): Walwal (1934) → Mai Chew (1936) → Yekatit 12 (Feb 1937) → Liberation (May 5, 1941)",
                    ),
                ),
                workedExamples = listOf(
                    "In the 1889 Treaty of Wuchale, the Amharic text of Article 17 stated Menelik MAY use Italian diplomacy optionally, whereas the Italian text falsely claimed Ethiopia MUST conduct all foreign affairs through Italy.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "hist12_ex3",
                        question = "Which Ethiopian emperor defended northern sovereignty against Egyptian forces at Gundet (1875) and Gura (1876) and died fighting the Mahdists at Metemma (1889)?",
                        options = listOf("Emperor Yohannes IV", "Emperor Tewodros II", "Emperor Menelik II", "Lij Iyasu"),
                        correctOptionIndex = 0,
                        answerExplanation = "Emperor Yohannes IV (Kassa Mircha) defeated Khedive Ismail's Egyptian armies at Gundet and Gura before falling at Metemma in March 1889.",
                    ),
                ),
            ),
            CourseLesson(
                id = "hist12_l4",
                number = 4,
                unitTitle = "Unit 4 • 1914–1945",
                title = "World War I, 1917 Russian Revolution, Fascism & WWII",
                subtitle = "4.1–4.4 Triple Alliance/Entente, Versailles, Great Depression & 1939–1945 Global War",
                objectives = listOf(
                    "Trace WWI alliances, 1917 Russian/US turning points, and the Treaty of Versailles terms",
                    "Compare February vs. October 1917 Russian Revolutions and Mussolini/Hitler totalitarianism",
                    "Identify Munich Appeasement failure, Operation Barbarossa, Pearl Harbor, Stalingrad, D-Day & 1945 outcomes",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "1914–1945",
                lessonText = TextbookBookRepository.unitFullText("history_g12", 4, HistoryGrade12HandoutPart1.unit4Handout.definition + "\n" + HistoryGrade12HandoutPart1.unit4Handout.explanation.take(1250)),
                formulas = TextbookBookRepository.unitFormulas(
                    "history_g12",
                    4,
                    listOf(
                        "WWI (1914–18) • Versailles (1919) • Bolshevik Revolution (Oct 1917) • Munich (Sept 1938)",
                        "WWII Turning Points (1942–45): Midway • El Alamein • Stalingrad • D-Day (June 6, 1944) • Hiroshima/Nagasaki (Aug 1945)",
                    ),
                ),
                workedExamples = listOf(
                    "Although Woodrow Wilson proposed the League of Nations in his 14 Points, the US Senate refused to join, crippling League deterrence in Manchuria (1931) and Ethiopia (1935).",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "hist12_ex4",
                        question = "Which June 6, 1944 amphibious Allied invasion opened the Western Front against Nazi Germany in France?",
                        options = listOf("D-Day / Operation Overlord (Normandy)", "Operation Barbarossa", "Battle of Midway", "Treaty of Brest-Litovsk"),
                        correctOptionIndex = 0,
                        answerExplanation = "General Eisenhower led Allied landings on the beaches of Normandy on June 6, 1944 (D-Day).",
                    ),
                ),
            ),
            CourseLesson(
                id = "hist12_l5",
                number = 5,
                unitTitle = "Unit 5 • Post-1945 World",
                title = "United Nations, Cold War, Non-Aligned Movement, Asia & Middle East",
                subtitle = "5.1–5.7 Nuremberg, Marshall Plan, NATO vs. Warsaw, PRC, Korea, Vietnam & USSR Fall",
                objectives = listOf(
                    "Describe the six organs of the United Nations and Nuremberg/Tokyo war-crime precedents",
                    "Analyze NATO vs. Warsaw Pact bipolarity, Bandung (1955) Non-Aligned Movement, and Cold War crises",
                    "Summarize India/Pakistan 1947 partition, PRC 1949, Korea (Kagnew Battalion), Vietnam, Arab-Israeli Wars, and 1991 USSR collapse",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "UN • Cold War",
                lessonText = TextbookBookRepository.unitFullText("history_g12", 5, HistoryGrade12HandoutPart1.unit5Handout.definition + "\n" + HistoryGrade12HandoutPart1.unit5Handout.explanation.take(1250)),
                formulas = TextbookBookRepository.unitFormulas(
                    "history_g12",
                    5,
                    listOf(
                        "UN Founding (1945) • NATO (1949) vs. Warsaw Pact (1955) • Bandung NAM (1955) → Belgrade (1961)",
                        "Cold War Parallels: Korea (38th Parallel, Kagnew Battalion 1950–53) • Vietnam (17th Parallel, 1954–75) • USSR Ends (Dec 1991)",
                    ),
                ),
                workedExamples = listOf(
                    "Gorbachev's 1985 dual reforms—perestroika (economic restructuring) and glasnost (openness)—coincided with the 1989 fall of the Berlin Wall and the 1991 Belavezha dissolution of the USSR.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "hist12_ex5",
                        question = "Which international conference in 1955 united 29 Asian and African nations and laid the roots of the Non-Aligned Movement?",
                        options = listOf("Bandung Conference", "Congress of Berlin", "Treaty of Versailles", "Munich Conference"),
                        correctOptionIndex = 0,
                        answerExplanation = "Hosted in Indonesia in 1955 (Nehru, Nasser, Sukarno, Zhou Enlai), Bandung launched non-aligned Afro-Asian solidarity.",
                    ),
                ),
            ),
            CourseLesson(
                id = "hist12_l6",
                number = 6,
                unitTitle = "Unit 6 • Ethiopia 1941–1991",
                title = "Haile Selassie Post-1941, Eritrea, Opposition, 1974 Revolution & Derg",
                subtitle = "6.1–6.6 1942/44 British Pacts, US Kagnew, Rebellions, 1974 Revolution & 1991 Fall",
                objectives = listOf(
                    "Trace 1942/1944 Anglo-Ethiopian Agreements, UN Res. 390 A (V) Eritrea Federation (1952–62), and 1953 US Pact",
                    "Analyze land tenure (rist vs qelad), the 1960 Neway Coup, Woyane/Bale/Gojjam rebellions & student movements",
                    "Explain the 1974 Revolution, 1975 Land Proclamations, Red Terror, 1977–78 Ogaden War & May 28, 1991 victory",
                ),
                durationMinutes = 60,
                isCompleted = false,
                isLocked = false,
                equationBadge = "1941–1991",
                lessonText = TextbookBookRepository.unitFullText("history_g12", 6, HistoryGrade12HandoutPart2.unit6Handout.definition + "\n" + HistoryGrade12HandoutPart2.unit6Handout.explanation.take(1250)),
                formulas = TextbookBookRepository.unitFormulas(
                    "history_g12",
                    6,
                    listOf(
                        "Anglo-Ethiopian (1942/44) • Eritrea Federation (1952) • US Kagnew Agreement (May 1953) • Coup (Dec 1960)",
                        "1974 Deposition (Sept 12) → Rural/Urban Land Proclamations (1975) → Kara Mara (Mar 5, 1978) → May 28, 1991",
                    ),
                ),
                workedExamples = listOf(
                    "Parliament's rejection of the 1964 Tenancy Reform Bill sparked student protests crying 'Land to the Tiller' (1965), culminating in the Derg's March 1975 Rural Land Nationalization (10-hectare family cap).",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "hist12_ex6",
                        question = "Which 1950 United Nations resolution federated Eritrea with Ethiopia under the Ethiopian crown effective 1952?",
                        options = listOf("UN Resolution 390 A (V)", "Treaty of Wuchale", "Bandung Accord", "Algiers Agreement"),
                        correctOptionIndex = 0,
                        answerExplanation = "Adopted on December 2, 1950, UN Resolution 390 A (V) established the Ethio-Eritrean federal arrangement (1952–1962).",
                    ),
                ),
            ),
            CourseLesson(
                id = "hist12_l7",
                number = 7,
                unitTitle = "Unit 7 • Africa Since 1960s",
                title = "Decolonization, Anti-Apartheid, OAU (1963) & African Union (2002)",
                subtitle = "7.1–7.5 'Africa Year' 1960, Liberation Wars, Casablanca vs. Monrovia & AU",
                objectives = listOf(
                    "Trace waves of independence from Ghana (1957) and 'Africa Year' (1960) to Algeria (1962), Portuguese Africa (1975), Zimbabwe (1980), and South Africa (1994)",
                    "Compare Casablanca Group (immediate union) vs. Monrovia Group (gradual cooperation) leading to OAU (May 25, 1963)",
                    "Analyze post-independence economic/coup challenges and transition from OAU to African Union (July 2002)",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "OAU 1963 → AU 2002",
                lessonText = TextbookBookRepository.unitFullText("history_g12", 7, HistoryGrade12HandoutPart2.unit7Handout.definition + "\n" + HistoryGrade12HandoutPart2.unit7Handout.explanation.take(1250)),
                formulas = TextbookBookRepository.unitFormulas(
                    "history_g12",
                    7,
                    listOf(
                        "Ghana (1957) → 'Africa Year' 1960 (17 States) → Algeria Evian (1962) → Lusophone (1975) → Zimbabwe (1980) → SA (1994)",
                        "OAU Charter (May 25, 1963, Addis Ababa) → Sirte Declaration (1999) → African Union (July 2002, Durban)",
                    ),
                ),
                workedExamples = listOf(
                    "Emperor Haile Selassie bridged Ghana/Guinea/Egypt's radical Casablanca Group and Ethiopia/Nigeria/Liberia's gradualist Monrovia Group to establish the OAU in May 1963.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "hist12_ex7",
                        question = "Which two rival blocs reconciled in Addis Ababa in May 1963 to form the Organization of African Unity (OAU)?",
                        options = listOf("Casablanca Group and Monrovia Group", "NATO and Warsaw Pact", "Triple Alliance and Triple Entente", "ZANU and ZAPU"),
                        correctOptionIndex = 0,
                        answerExplanation = "Ghana's Casablanca Group (immediate continental federation) and Ethiopia/Nigeria's Monrovia Group (gradual cooperation) compromised to sign the 1963 OAU Charter.",
                    ),
                ),
            ),
            CourseLesson(
                id = "hist12_l8",
                number = 8,
                unitTitle = "Unit 8 • Post-1991 Ethiopia",
                title = "Transitional Charter, 1995 Federalism, ADLI, GERD & Peacekeeping",
                subtitle = "8.1–8.4 FDRE Constitution, 1998–2000 War, Nile Hydro-Politics & UN/AU Missions",
                objectives = listOf(
                    "Summarize the 1991 Transitional Charter and the 1995 FDRE Constitution (Article 39)",
                    "Trace causes and resolution of the 1998–2000 Ethio-Eritrean War (Algiers Agreement & EEBC)",
                    "Explain ADLI, 1929/1959 colonial Nile treaties vs. GERD (2011), and Ethiopian UN/AU peacekeeping",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "1995 FDRE • GERD",
                lessonText = TextbookBookRepository.unitFullText("history_g12", 8, HistoryGrade12HandoutPart2.unit8Handout.definition + "\n" + HistoryGrade12HandoutPart2.unit8Handout.explanation.take(1250)),
                formulas = TextbookBookRepository.unitFormulas(
                    "history_g12",
                    8,
                    listOf(
                        "June 1991 Charter → Aug 1995 FDRE Constitution → 1998–2000 War (Algiers Dec 2000, EEBC 2002) → 2018 Peace",
                        "Nile Waters (1959 Treaty): Egypt 55.5 BCM, Sudan 18.5 BCM, Ethiopia 0 BCM (despite ~86% origin) → GERD (2011)",
                    ),
                ),
                workedExamples = listOf(
                    "Because colonial-era 1929 and 1959 Nile treaties allocated 0 BCM to upstream Ethiopia, Ethiopia financed the 6,000+ MW GERD domestically starting in 2011 for shared regional power integration.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "hist12_ex8",
                        question = "Approximately what percentage of total Nile River water originates in the Ethiopian highlands, despite Ethiopia receiving zero allocation under the 1959 Egypt–Sudan treaty?",
                        options = listOf("~86%", "~15%", "~35%", "~5%"),
                        correctOptionIndex = 0,
                        answerExplanation = "Around 86% of Nile flow comes from Ethiopian headwaters (Abbay, Tekeze/Atbara, and Baro-Akobo/Sobat).",
                    ),
                ),
            ),
            CourseLesson(
                id = "hist12_l9",
                number = 9,
                unitTitle = "Unit 9 • Heritages & Knowledge",
                title = "Ethiopian Indigenous Knowledge Systems & UNESCO Heritages",
                subtitle = "9.1–9.2 Gada, Luwa, Dagu, Konso Terracing, Wollo Kignit & Living Festivals",
                objectives = listOf(
                    "Identify core domains and 13 defining features of Ethiopian Indigenous Knowledge Systems",
                    "Compare Gada (Oromo), Luwa (Sidama), Dagu (Afar), and Konso dry-stone hillside terracing",
                    "Locate Ethiopia's UNESCO tangible (Tiya, Harar Jugol, Konso, Simien) and intangible (Meskel, Timket, Fichee-Chambalaalla) heritages",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "UNESCO & Knowledge",
                lessonText = TextbookBookRepository.unitFullText("history_g12", 9, HistoryGrade12HandoutPart2.unit9Handout.definition + "\n" + HistoryGrade12HandoutPart2.unit9Handout.explanation.take(1250)),
                formulas = TextbookBookRepository.unitFormulas(
                    "history_g12",
                    9,
                    listOf(
                        "Governance/Comms: Gada (Oromo) • Luwa (Sidama 5 grades) • Dagu (Afar oral network) • Konso (400+ yr terracing)",
                        "Wollo 4 Musical Scales (Kignit): Bati • Tizeta • Ambassel • Anchihoye",
                        "UNESCO Sites: Simien (1978) • Tiya (1980) • Harar Jugol (2006) • Konso • Meskel • Timket • Fichee-Chambalaalla",
                    ),
                ),
                workedExamples = listOf(
                    "Sidama's Luwa system rotates leadership peacefully across five 8-year age grades (Fulasa, Darara, Mogisa, Wawasa, Hirbora), parallel to the Oromo Gada democratic cycle.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "hist12_ex9",
                        question = "Which UNESCO-inscribed Ethiopian walled city (2006) is celebrated for its 16th-century fortified wall, 5 historic gates, and 82 mosques?",
                        options = listOf("Harar Jugol", "Tiya Stele Field", "Konso Landscape", "Simien Mountains"),
                        correctOptionIndex = 0,
                        answerExplanation = "Harar Jugol's 16th-century fortified enclosure and five historic gates were inscribed by UNESCO in 2006.",
                    ),
                ),
            ),
        ).map { l ->
            FiveCoursesSubLessonsPart2.supplementFor(l.id)?.let { sup ->
                l.copy(subLessons = sup.subLessons, exercises = l.exercises + sup.extraExercises)
            } ?: l
        },
        notes = TextbookBookRepository.buildVerbatimUnitNotes(
            slug = "history_g12",
            coursePrefix = "hist12_book",
            chapterLabelPrefix = "Grade 12 History",
            unitTitles = listOf(
                "Development of Capitalism and Nationalism from 1815 to 1914",
                "Africa and the Colonial Experience (1880s–1960s)",
                "Social, Economic and Political Developments in Ethiopia (Mid-19th Century to 1941)",
                "Society and Politics in the Age of World Wars (1914–1945)",
                "Global and Regional Developments Since 1945",
                "Ethiopia: Internal Developments and External Influences from 1941 to 1991",
                "Africa Since the 1960s",
                "Post-1991 Developments in Ethiopia",
                "Indigenous Knowledge Systems and Heritages of Ethiopia",
            ),
        ) + HistoryGrade12HandoutPart2.allHandoutNotes.map { it.copy(isBookmarked = false, isRead = false) } +
            ExtremeSeriesNotesSocial.historyNotes.map { it.copy(isBookmarked = false, isRead = false) },
        flashcards = listOf(
            FlashcardItem("fc_hist12_1", "Unit 1 • Unification", "Contrast Cavour's vs. Garibaldi's roles in Italian unification (1858–1861).", "Cavour orchestrated diplomacy & Piedmontese wars ('from above'); Garibaldi's 1,000 Red Shirts liberated Sicily and Naples ('from below')."),
            FlashcardItem("fc_hist12_2", "Unit 2 • Colonialism", "What were Articles 34 & 35 of the 1884–1885 Berlin Act?", "Art. 34 required formal notification of territorial claims; Art. 35 required 'Effective Occupation' with administration on the ground."),
            FlashcardItem("fc_hist12_3", "Unit 3 • Ethiopia", "What caused the Treaty of Wuchale Article XVII dispute that led to Adwa (1896)?", "The Amharic version gave Menelik optional diplomatic choice, whereas the Italian version falsely mandated Italian oversight over Ethiopian foreign affairs."),
            FlashcardItem("fc_hist12_4", "Unit 4 • WWII", "Which three 1942 battles halted Axis advances and turned the tide of WWII?", "Midway (Pacific), El Alamein (North Africa), and Stalingrad (Eastern Front)."),
            FlashcardItem("fc_hist12_5", "Unit 5 • Cold War", "Distinguish the 38th parallel from the 17th parallel in Cold War Asia.", "38th parallel divided North and South Korea (1945/1953); 17th parallel divided North and South Vietnam (1954 Geneva Accords)."),
            FlashcardItem("fc_hist12_6", "Unit 6 • Derg & 1974", "When was Emperor Haile Selassie deposed and when did the Derg fall?", "Deposed by the Derg on September 12, 1974; EPRDF ended Derg rule on May 28, 1991."),
            FlashcardItem("fc_hist12_7", "Unit 7 • OAU & AU", "Compare the Casablanca and Monrovia Groups (1961).", "Casablanca (Ghana, Guinea, Egypt) sought immediate continental political federation; Monrovia (Ethiopia, Nigeria, Liberia) favored gradual cooperation."),
            FlashcardItem("fc_hist12_8", "Unit 9 • Heritages", "Name the four signature Wollo Ethiopian musical scales (kignit).", "Bati, Tizeta, Ambassel, and Anchihoye."),
        ),
        videos = listOf(
            VideoLesson("vid_hist12_1", 1, "Units 1–5: Capitalism, Scramble for Africa, Adwa & World Wars", "Complete chronological review connecting 1815–1945 global and Ethiopian turning points.", "18:30", "smart_hist12_1", 0.0f, false),
            VideoLesson("vid_hist12_2", 2, "Units 6–9: 1974 Revolution, OAU/AU, FDRE & Ethiopian Heritages", "Essential ESSLCE chronology from Haile Selassie & Derg to GERD and UNESCO heritages.", "19:20", "smart_hist12_2", 0.0f, false),
        ),
    )
}
