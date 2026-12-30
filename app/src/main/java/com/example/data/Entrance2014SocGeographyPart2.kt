package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val GEO_2014_CLIMATE_TABLE =
    "Climatic Data of a Hypothetical Region (Questions 87–90):\n" +
        "• Station G: Temp (°C) [J:15, F:16, M:17, A:17, M:17, J:16, J:15, A:15, S:15, O:14, N:15, D:14] (Mean 15.5°C)\n" +
        "  RF (mm) [J:18, F:28, M:72, A:147, M:178, J:271, J:386, A:419, S:286, O:51, N:11, D:7] (Total 1874 mm)\n" +
        "• Station H: Temp (°C) [J:27, F:27, M:26, A:26, M:26, J:25, J:25, A:25, S:24, O:25, N:25, D:26] (Mean 25.6°C)\n" +
        "  RF (mm) [J:65, F:96, M:157, A:157, M:135, J:103, J:112, A:163, S:200, O:205, N:161, D:89] (Total 1643 mm)\n" +
        "• Station K: Temp (°C) [J:9, F:9, M:12, A:14, M:17, J:21, J:25, A:25, S:22, O:19, N:13, D:11] (Mean 16.4°C)\n" +
        "  RF (mm) [J:103, F:84, M:86, A:84, M:64, J:21, J:7, A:17, S:52, O:65, N:88, D:100] (Total 771 mm)\n" +
        "• Station L: Temp (°C) [J:26, F:27, M:29, A:32, M:34, J:36, J:35, A:33, S:34, O:31, N:28, D:26] (Mean 30.9°C)\n" +
        "  RF (mm) [J:5, F:7, M:19, A:25, M:20, J:3, J:31, A:63, S:29, O:13, N:5, D:4] (Total 224 mm)"

private const val GEO_2014_DEMOGRAPHIC_TABLE =
    "Demographic Data of a Hypothetical Region (Questions 91–94):\n" +
        "• Total Population: 11,818,619  |  Male: 5,862,035  |  Female: 5,956,584\n" +
        "• Rural Population: 3,597,189  |  Age Dependency Ratio: 43%\n" +
        "• Live Births: 196,189  |  Death Rate: 5.5 / 1,000\n" +
        "• Total Area: 163,610 km²  |  Cultivated Land: 97,430 km²"

fun createEntrance2014SocGeographyQuestions(): List<ExamQuestion> =
    createEntrance2014SocGeographyPart1() + createEntrance2014SocGeographyPart2()

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Geography (Social Science)
 * Subject Code: 07 | Booklet Code: 176 | Questions 56 – 100
 */
fun createEntrance2014SocGeographyPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_soc_geo_q56",
        prompt = "56. What makes Africa the hottest continent in the world?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Ocean current", "Distance from the sea", "Altitude", "Latitude"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Climate of Africa • Controls",
        explanation = "Because Africa lies largely between the Tropic of Cancer and Tropic of Capricorn straddling the Equator, low-latitude high solar angles give it high temperatures year-round.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q57",
        prompt = "57. Which branch of geography is mainly concerned with social beliefs and customs?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Political geography",
            "Cultural geography",
            "Population geography",
            "Urban geography",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Branches of Human Geography",
        explanation = "Cultural geography studies spatial patterns of language, religion, norms, social beliefs, customs, and cultural landscapes.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q58",
        prompt = "58. Under what condition are Fold Mountains formed?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "When two forces pull away from each other on the surface",
            "When the crust makes cracks due to compressional forces",
            "When the earth crust is folded by tensional force",
            "When the solid materials of the earth get bent upward",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Internal Forces • Folding",
        explanation = "Folding bends ductile sedimentary rock layers upward (anticlines) and downward (synclines) under compressional force without fracturing them (cracking produces faults/block mountains).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q59",
        prompt = "59. What type of geographic feature is formed when magma cools and solidifies before reaching the surface of the earth?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Caldera", "Volcano", "Batholith", "Crater"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Intrusive Igneous Landforms",
        explanation = "A batholith is a massive intrusive igneous rock body formed when magma cools and solidifies slowly deep beneath the Earth's surface.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q60",
        prompt = "60. Which one of the following is a common agent for both physical and chemical weathering?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Rainfall", "Plants", "Temperature", "Frost"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "External Forces • Weathering",
        explanation = "Plants contribute to both physical weathering (root growth widening rock fractures) and chemical weathering (organic humic acids from roots and decaying litter dissolving rock minerals).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q61",
        prompt = "61. Among the following, which one is a cause for the formation of barchans?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Wind", "Moving ice", "Running water", "Sea wave"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Aeolian Landforms",
        explanation = "Barchans are crescent-shaped sand dunes deposited by wind action in arid desert environments.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q62",
        prompt = "62. Which one of the following explains layers of the earth's atmosphere?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Mesosphere is considered as the home of ozone gas.",
            "Troposphere is a layer where meteorites burn and disintegrate.",
            "Stratosphere is the coldest part of the atmosphere.",
            "Thermosphere is known for having extremely low density.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Structure of the Atmosphere",
        explanation = "In the upper thermosphere, gas molecules are exceedingly sparse (extremely low air density). Ozone resides in the Stratosphere, and meteorites burn mainly in the Mesosphere (the coldest layer).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q63",
        prompt = "63. What type of wind might a visitor to one of the coastal areas in Africa observe?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Sea breezes", "Planetary winds", "Monsoon winds", "Mountain breezes"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Local Winds",
        explanation = "Differential daytime heating of land vs. adjacent ocean produces cool onshore sea breezes along coastal beaches.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q64",
        prompt = "64. What characterizes the coniferous forest region of the earth?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Winter is a period of long days of bright sunshine in the region.",
            "The region receives a high amount of rainfall throughout the year.",
            "Agriculture is the most important economic activity of the region.",
            "The region is dominated by a single type of plant species.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "World Natural Regions • Taiga",
        explanation = "Coniferous (taiga/boreal) forests are characterized by uniform, pure stands dominated by a small number of evergreen needle-leaf species (pine, spruce, fir).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q65",
        prompt = "65. In what way is Tundra differentiated from the Polar Ice Cap region?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is permanently covered by ice and snow.",
            "Its one-third of months have a positive temperature.",
            "It is located both in the north and the south poles.",
            "Its precipitation mainly falls in the form of snow.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "World Climate • Polar Regions",
        explanation = "Unlike Polar Ice Caps (where every month stays below 0°C), Tundra has 2 to 4 summer months (~one-third of the year) with positive mean temperatures above freezing, enabling mosses, lichens, and dwarf shrubs.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q66",
        prompt = "66. How has advancement in transport and communication technology brought changes in the location of economic activities?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "By enabling producers to sell perishable goods fresh anywhere.",
            "By facilitating the location of industries to be close to the source of raw materials.",
            "By increasing the transportation cost of manufactured goods from producers to consumers.",
            "By supporting industrial workers to live close to their work place.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Economic Geography • Transport & ICT",
        explanation = "Fast air/refrigerated freight and instant communications shrink distance constraints, enabling fresh horticultural and perishable products to reach distant global markets rapidly.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q67",
        prompt = "67. What is the major factor that makes the Nile valley of Egypt one of the most densely populated areas of the world?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Good road network",
            "Dense vegetation cover",
            "Fertile alluvial soil",
            "Favorable climate",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Population Distribution in Africa",
        explanation = "Deep, nutrient-rich alluvial silt deposited along the Nile floodplain and delta supports intensive irrigated agriculture across otherwise arid desert, concentrating Egypt's population.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q68",
        prompt = "68. If a mineralogist from Algeria travels to Ethiopia to explore potash deposit in the Afar Region, what is this type of movement called?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Out-migration",
            "Intra-continental migration",
            "Inter-continental migration",
            "In-migration",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Population Migration",
        explanation = "Movement between two countries within the same continent (Algeria to Ethiopia, both in Africa) is intra-continental migration.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q69",
        prompt = "69. What is the implication of the low level of urbanization in Africa?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Low rate of urban to urban migration",
            "Low cost of urban transport facilities",
            "Low living standard of urban population",
            "Low rate of rural to urban migration",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Urbanization in Africa",
        explanation = "Historically Africa's majority rural share (low overall urbanization percentage compared with Europe/Americas) reflected predominantly agrarian employment and limited early rural-to-urban transformation.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q70",
        prompt = "70. Which one of the following describes the concept of economic growth?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It measures the well-being of human society in a country.",
            "It involves the qualitative improvement of life in a country.",
            "It states how fast the production of agricultural crops increases.",
            "It describes the structural growth and technological advancement.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Economic Growth vs Development",
        explanation = "Whereas well-being and broad qualitative improvement define human/economic development, economic growth reflects expansion in real productive output, capacity, and technological capability.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q71",
        prompt = "71. What is the main reason that makes intra-continental trade to be low in Africa?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Lack of political willingness",
            "The diverse nature of the economy",
            "Limited access to sea transport",
            "Absence of common currency",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Intra-African Trade",
        explanation = "Fragmented non-convertible national currencies, customs barriers, poor cross-border land transport, and similar primary-export structures (rather than diverse complementary economies) hamper intra-African trade.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q72",
        prompt = "72. In which of the following countries is the contribution of Gold to its economic development the highest in Africa?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Democratic Republic of Congo",
            "Republic of South Africa",
            "Botswana",
            "Nigeria",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Mineral Resources of Africa",
        explanation = "The Witwatersrand Basin made the Republic of South Africa historically Africa's foremost gold producer, central to its industrial and urban growth.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q73",
        prompt = "73. What kind of mining technique is mainly used to extract coal and metal near the surface of the ground?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Quarrying", "Open pit mining", "Strip mining", "Placer mining"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Mining Methods",
        explanation = "Strip mining removes overburden in sequential strips to extract horizontal near-surface coal seams and shallow mineral beds.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q74",
        prompt = "74. Why is a peaceful conflict management in mineral resource exploitation areas of Africa recommended?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "To foster socioeconomic development",
            "To satisfy the financial needs of the ruling party",
            "To limit mineral export to the western world",
            "To increase mineral resource exploitation",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Resource Governance in Africa",
        explanation = "Peaceful governance prevents 'resource curse' violence and allows mineral revenues to fund schools, clinics, infrastructure, and broad socioeconomic development.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q75",
        prompt = "75. In which one of the following contexts can the quantitative research approach be used?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Examining the property of soils of the Ethiopian highlands",
            "Identifying the basic characteristics of a given region",
            "Investigating the relationship between rainfall and elevation of an area",
            "Describing the differences between the Abay and Awash rivers",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Geographic Research Approaches",
        explanation = "Testing the correlation between two numerical variables—rainfall (mm) and elevation (meters)—uses statistical measurement characteristic of quantitative research.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q76",
        prompt = "76. Why is geographic research different from the other research types? Geographic research focuses on",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the social challenges from a temporal point of view.",
            "the cause-effect relationships of different phenomena.",
            "the geological formation through mathematical modeling.",
            "the factors that affect the spatial distribution of population.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Nature of Geographic Research",
        explanation = "What sets geographic research apart is its spatial lens—analyzing locations, patterns, distributions, and spatial factors across space.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q77",
        prompt = "77. Among the following major types of rock, which one is formed as a result of compaction and cementation?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Igneous", "Volcanic", "Metamorphic", "Sedimentary"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Rock Cycle",
        explanation = "Sedimentary rocks form through lithification—compaction and natural mineral cementation of deposited weathered sediments.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q78",
        prompt = "78. What kind of soil is characterized by very small particles and low porosity?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Sandy soil", "Clay soil", "Silt soil", "Loam soil"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Soil Physical Properties",
        explanation = "Clay soil has the smallest mineral particles (<0.002 mm) with tiny, poorly connected pore spaces yielding very low permeability/aeration.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q79",
        prompt = "79. Why is the Köppen system of climate classification more widely used than the Ancient Greeks' classification?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It considers the averages of temperature and precipitation.",
            "Its climatic region is within latitudinal boundaries.",
            "The Köppen system considers the distribution of water bodies.",
            "It is based on temperature and sunshine distribution.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Climate Classification",
        explanation = "Unlike the Ancient Greeks' broad latitudinal thermal zones, the Köppen climate system uses measurable monthly and annual averages of temperature and precipitation tied to natural vegetation.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q80",
        prompt = "80. How does continental drift cause climate change?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "By transferring high amount of heat across the globe",
            "By altering the composition of carbon dioxide",
            "By changing the aspect and position of the landmass",
            "By emitting large volume of gases and dust particles",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Causes of Climate Change",
        explanation = "Tectonic plate movement shifts continents to different latitudes and orientations relative to oceans and solar radiation, transforming global climate patterns over geologic time.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q81",
        prompt = "81. Which climatic zone of Ethiopia is the transition between the hot arid and the humid climates?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Dega", "Woina-Dega", "Bereha", "Kolla"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Agro-Climatic Zones of Ethiopia",
        explanation = "Kolla (warm-to-hot semi-arid lowlands, 500–1,500 m) bridges the hyper-arid Bereha desert (<500 m) and the cooler, sub-humid Woina-Dega highlands (1,500–2,300 m).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q82",
        prompt = "82. What is the main factor that substantially influences the soil of tropical grasslands?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Prolonged drought",
            "Water logging",
            "Soil leaching",
            "Soil acidity",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Soils & Biomes",
        explanation = "Heavy seasonal wet-season downpours in tropical savanna grasslands percolate downward and wash away soluble mineral nutrients (soil leaching).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q83",
        prompt = "83. In which one of the following continents is the population doubling time very short?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Asia", "Europe", "Latin America", "North America"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "World Population Growth",
        explanation = "Doubling time equals 70 divided by annual percentage growth rate; among the listed regions, Latin America experienced higher natural growth and thus shorter doubling time than Asia, North America, and slowly growing Europe.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q84",
        prompt = "84. What is the major factor that forces people to migrate from their places of origin in search of employment?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Social factor",
            "Ecological factor",
            "Political factor",
            "Economic factor",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Causes of Migration",
        explanation = "Searching for jobs, higher wages, and better livelihoods represents an economic push–pull migration factor.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q85",
        prompt = "85. Which one of the following is the main reason for the high rate of urbanization in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The presence of a large number of immigrants",
            "The presence of a high rate of natural increase",
            "Urban development policy of the country",
            "High rate of urban-to-urban migration",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Urbanization in Ethiopia",
        explanation = "High urban natural population increase (excess of births over deaths) alongside rural-to-urban migration drives Ethiopia's rapid urban growth (note D says 'urban-to-urban', which merely redistributes existing city dwellers).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q86",
        prompt = "86. What could be generalized about the population structure of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In urban areas, the size of male population is greater than that of the female population.",
            "One-fourth of the total population of Ethiopia is the elderly population.",
            "In most rural areas, the number of males is greater than that of females.",
            "Ethiopia has the smallest size of economically active population.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Population Structure of Ethiopia",
        explanation = "Ethiopian demographic surveys show slightly higher male sex ratios in most rural districts, whereas females slightly outnumber males in urban centers due to rural-to-urban service migration.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q87",
        prompt = "87. Based on the climatic data table, what type of rainfall is most likely common in station H?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Orographic", "Convectional", "Cyclonic", "Frontal"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Climatic Data Interpretation",
        explanation = "Station H shows uniformly hot temperatures (24–27°C) and abundant rainfall every single month (1,643 mm total)—classic Equatorial climate dominated by convectional rainfall from intense solar heating.",
        contextPassage = GEO_2014_CLIMATE_TABLE,
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q88",
        prompt = "88. Which of the following stations dominantly experiences the Mediterranean type of climate?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("K", "H", "G", "L"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Climatic Data Interpretation",
        explanation = "Station K receives its highest rainfall in mild winter months (Dec–Mar: 84–103 mm) and turns warm and dry during summer (Jun–Aug: 7–21 mm)—the hallmark Mediterranean wet-winter/dry-summer pattern.",
        contextPassage = GEO_2014_CLIMATE_TABLE,
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q89",
        prompt = "89. Under what type of biome can station 'L' be categorized?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Taiga", "Deciduous forest", "Desert", "Grass land"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Climatic Data Interpretation",
        explanation = "Station L receives only 224 mm of rainfall over the entire year (<250 mm threshold) with extreme heat peaking at 36°C, placing it in a Desert biome.",
        contextPassage = GEO_2014_CLIMATE_TABLE,
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q90",
        prompt = "90. Which meteorological station has the lowest mean annual temperature?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("H", "K", "L", "G"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Climatic Data Interpretation",
        explanation = "Computing monthly sums divided by 12: Station G = 186/12 = 15.5°C; Station K = 197/12 = 16.4°C; Station H = 307/12 = 25.6°C; Station L = 371/12 = 30.9°C. Station G has the lowest mean annual temperature.",
        contextPassage = GEO_2014_CLIMATE_TABLE,
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q91",
        prompt = "91. Using the demographic data table, the agricultural density of the population is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("72.2 P/km²", "36.9 P/km²", "121.3 P/km²", "21.9 P/km²"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Demographic Calculations",
        explanation = "Agricultural Density = Rural Population / Cultivated Land = 3,597,189 / 97,430 km² ≈ 36.9 persons/km². (72.2 is crude density and 121.3 is physiological density.)",
        contextPassage = GEO_2014_DEMOGRAPHIC_TABLE,
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q92",
        prompt = "92. What is the Crude Birth Rate of the region?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("17.5 %", "6.6 %", "1.7 %", "16.6 %"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Demographic Calculations",
        explanation = "Crude Birth Rate = (Live Births / Total Population) = 196,189 / 11,818,619 ≈ 0.0166 = 16.6 per 1,000, which expressed as a percentage (per 100) is 1.66% ≈ 1.7%.",
        contextPassage = GEO_2014_DEMOGRAPHIC_TABLE,
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q93",
        prompt = "93. What does the age dependency ratio of 43% imply?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It refers to 100 persons who are dependent on every 43 economically active persons.",
            "It shows 57% of the total population is dependent on 43% of the labor force.",
            "It implies that 43% of the total population is economically active.",
            "It means 43% of the total population depends on economically active labor force.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Demographic Indicators",
        explanation = "An age dependency ratio of 43% expresses the dependent share relative to the economically active working-age population (approx. 43 dependents supported per 100 working-age people).",
        contextPassage = GEO_2014_DEMOGRAPHIC_TABLE,
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q94",
        prompt = "94. What is the rate of natural increase of the population?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1.5 %", "11.1 %", "1.7 %", "1.1 %"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Demographic Calculations",
        explanation = "CBR = 16.6/1,000 (1.66%) and CDR = 5.5/1,000 (0.55%). Rate of Natural Increase = CBR − CDR = 11.1 per 1,000 = 1.11% ≈ 1.1%.",
        contextPassage = GEO_2014_DEMOGRAPHIC_TABLE,
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q95",
        prompt = "95. On the attached topographic map (scale 1:100,000), what is the gradient of the slope between 'C' and 'P'? (Map distance between C and P = 8 cm)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("20.9 %", "25.6 %", "27.8 %", "30.7 %"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Map Reading • Slope Gradient",
        explanation = "With index contours at 2,000 m, 3,000 m, 4,000 m, 5,000 m and 200 m contour interval: P ≈ 5,000 m and C ≈ 2,800 m, so VD = 2,200 m. At 1:100,000 (1 cm = 1 km), HD = 8,000 m. Ratio = 2,200 : 8,000 ≈ 1 : 3.6 → Gradient = (1 / 3.6) × 100% ≈ 27.8%.",
        diagramId = "e2014_soc_geo_q95_contour",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q96",
        prompt = "96. What kind of statistical diagram is more suitable to show the relationship between temperature and elevation in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Bar graph", "Histogram", "Line graph", "Pie chart"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Statistical Diagrams",
        explanation = "A line graph effectively depicts the continuous relationship and lapse-rate trend showing how temperature varies smoothly with elevation.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q97",
        prompt = "97. On the attached topographic map, what is the direction of 'D' from 'Q'?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Southwest", "Northwest", "Northeast", "Southeast"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Map Reading • Compass Direction",
        explanation = "Relative to the map's North arrow, starting at point Q in the upper-left quadrant and moving down-right to point D travels toward the Southeast.",
        diagramId = "e2014_soc_geo_q95_contour",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q98",
        prompt = "98. On the attached topographic map, what type of landform is shown between 'Y' and 'T'?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Valley", "Depression", "Saddle", "Hill"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Map Reading • Contour Landforms",
        explanation = "Between Y and T, V-shaped contour bends point consistently uphill toward higher elevations (5,000 m), forming an elongated Valley.",
        diagramId = "e2014_soc_geo_q95_contour",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q99",
        prompt = "99. What is the areal scale of the given map (representative fraction 1 : 100,000)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "1 cm² to 1 km²",
            "1 cm² to 4 km²",
            "1 cm² to 2 km²",
            "1 cm² to 8 km²",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Map Reading • Map Scale",
        explanation = "Since 1:100,000 gives a linear scale of 1 cm = 1 km, squaring both sides yields an areal scale of (1 cm)² to (1 km)², or 1 cm² to 1 km².",
        diagramId = "e2014_soc_geo_q95_contour",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q100",
        prompt = "100. If we reduce this map (1 : 100,000) two times, what will be the scale of the new map?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1 : 50,000", "1 : 200,000", "1 : 100,000", "1 : 75,000"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Map Reading • Scale Enlargement & Reduction",
        explanation = "Reducing a map by a factor of 2 halves its RF fraction: (1 / 100,000) ÷ 2 = 1 / 200,000 (1 : 200,000).",
        diagramId = "e2014_soc_geo_q95_contour",
    ),
)
