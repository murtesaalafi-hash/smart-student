package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Geography (Social Science)
 * Subject Code: 07 | Booklet Code: 176 | Questions 1 – 55
 */
fun createEntrance2014SocGeographyPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_soc_geo_q01",
        prompt = "1. What kind of measures do you recommend for water resource management and conservation in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Building dams to generate hydroelectric power",
            "Planting exotic plants near the streams and rivers",
            "Planting trees on the upper parts of the streams",
            "Rain water harvesting in the wettest parts of the country",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Ethiopian Water Conservation",
        explanation = "Afforestation and reforestation in upper river catchments reduce soil erosion, slow runoff, enhance groundwater recharge, and protect downstream stream flow.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q02",
        prompt = "2. If you travel from Addis Ababa to the northeastern lowlands of Ethiopia in summer, you can recognize a high variation in the rainfall. This variation is mainly caused by",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "mountain barriers.",
            "revolution of the earth.",
            "distance from the sea.",
            "latitude.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Climate of Ethiopia • Rainfall Controls",
        explanation = "Ethiopia's central and northwestern highlands act as a barrier blocking moisture-bearing summer monsoon winds from the Atlantic/Indian oceans, casting a strong rainshadow over the northeastern (Afar) lowlands.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q03",
        prompt = "3. Which meteorological station of Ethiopia is expected to receive rainfall throughout the year?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Moyalle", "Bonga", "Debremarkos", "Gode"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Rainfall Regions of Ethiopia",
        explanation = "Bonga, located in the wet southwestern highlands of Ethiopia, falls in the year-round rainfall regime (receiving moisture from Atlantic equatorial westerlies and Indian Ocean winds across nearly all months).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q04",
        prompt = "4. Which wild animal is unique to the Bale Mountains?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Wild Ass", "Gelada baboon", "Mountain Nyala", "Walia Ibex"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Endemic Wildlife of Ethiopia",
        explanation = "The Mountain Nyala (Tragelaphus buxtoni) is endemic to the Bale and Arsi highlands (notably Bale Mountains National Park), whereas Walia Ibex is restricted to the Simien Mountains.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q05",
        prompt = "5. Which of the following actions should be taken first to conserve natural vegetation in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Creating the community's awareness",
            "Establishing national parks",
            "Practicing agro-forestry",
            "Controlling overgrazing of rangelands",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Natural Vegetation Conservation",
        explanation = "Raising public and community awareness about the ecological and economic value of forests is the foundational first step for sustainable community-backed conservation.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q06",
        prompt = "6. Which type of soil is found in the desert and semi-desert areas of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Acrisols", "Cambisols", "Yermosols", "Regosols"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Soils of Ethiopia",
        explanation = "Yermosols (along with Xerosols) are characteristic arid desert and semi-desert soils in low-rainfall Ethiopian lowlands such as Afar and southeastern Somali plains.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q07",
        prompt = "7. What is the soil conservation measure that involves resting of arable land for a limited period of time called?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Fallowing", "Limiting grazing", "Check dams", "Intercropping"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Soil Conservation",
        explanation = "Fallowing leaves cultivated farmland unplanted for one or more seasons so natural vegetation regrowth and microbial processes restore soil fertility.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q08",
        prompt = "8. Which of the population theories below considers the loss of human life through drought as a positive check to control fast population growth?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Boserupian", "Neo-Malthusian", "Marxian", "Anti-Malthusian"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Population Theories",
        explanation = "Malthusian and Neo-Malthusian frameworks treat famine, drought, disease, and war as 'positive checks' that raise death rates when population outstrips resources.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q09",
        prompt = "9. Which one of the following explains the trend of population growth rate of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Currently, the rate of population growth shows a slight decline.",
            "Between 1984 and 2007, there was a fast population growth rate.",
            "At present, Ethiopia is the third most populous country in Africa.",
            "Before the 1930, the rate of population growth was very high.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Population of Ethiopia",
        explanation = "After peaking near ~3.0% annually in the late 1980s, Ethiopia's population growth rate has shown a gradual declining trend (~2.6% in 1994–2007 and lower today) as fertility begins falling, though total population size remains large.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q10",
        prompt = "10. In which parts of Ethiopia do you mostly observe permanent rural settlements?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In the rift valley sections",
            "In the pastoralist areas",
            "In the crop farming areas",
            "Along the major river valleys",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Rural Settlements in Ethiopia",
        explanation = "Sedentary crop cultivation ties farming households to fixed agricultural plots, generating permanent rural villages across highland farming zones.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q11",
        prompt = "11. If you travel from Ethiopia to Botswana in January, what type of climatic condition would you experience?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Spring rainfall", "Summer rainfall", "Autumn rainfall", "Dry winter season"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Climate of Africa • Seasons",
        explanation = "Botswana lies in the Southern Hemisphere, where December–February is summer; its tropical savanna climate receives peak rainfall during January.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q12",
        prompt = "12. Under what climatic regions of Africa are areas that have high temperature and heavy rainfall throughout the year categorized?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Tropical monsoon climate",
            "The Tropical savanna climate",
            "The Mediterranean climate",
            "The Tropical continental climate",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Climatic Regions of Africa",
        explanation = "Tropical savanna (wet-dry), Mediterranean (dry summer), and tropical continental/steppe climates all have marked dry seasons, whereas humid tropical/monsoon-equatorial coasts experience intense heat and heavy rainfall.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q13",
        prompt = "13. What makes the northern part of Senegal and the southern part of Mauritania similar?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Earthquake", "Recurrent drought", "Volcanism", "Air pollution"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Drought & Sahel Region",
        explanation = "Northern Senegal and southern Mauritania straddle the semi-arid West African Sahel belt, notorious for recurrent severe droughts and desertification.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q14",
        prompt = "14. Which of the following river is known for having the largest waterfall in Africa?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("The Zambezi River", "The Congo River", "The Nile River", "The Volta River"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Drainage Systems of Africa",
        explanation = "The Zambezi River is home to Victoria Falls (Mosi-oa-Tunya) on the Zambia–Zimbabwe border, Africa's largest waterfall.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q15",
        prompt = "15. One of the following Lakes belongs to Uganda and the Democratic Republic of Congo. Which one is it?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Lake Tanganyika", "Lake Turkana", "Lake Albert", "Lake Chad"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Lakes of Africa",
        explanation = "Lake Albert (part of the Western Rift / White Nile basin) forms the international border between Uganda and the Democratic Republic of Congo.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q16",
        prompt = "16. Which one describes the economic uses of the African rivers?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "They are highly navigable throughout the year.",
            "They are sources of construction materials.",
            "They are less suitable for hydroelectric power generation.",
            "They have been highly utilized for irrigation purposes.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Economic Uses of African Rivers",
        explanation = "Waterfalls, rapids, and seasonal fluctuations limit year-round navigation on most African rivers, while favoring hydroelectric power potential and widespread agricultural irrigation (e.g., Nile, Niger, Awash, Orange).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q17",
        prompt = "17. What is the foundation of the hydro politics of the Nile River?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The degree to which the Nile River is utilized for different purposes in the upper and lower stream countries.",
            "The drought frequency, duration and intensity expected to occur in the Nile basin countries.",
            "The amount of budget that the basin countries are contributing to manage the physical environment of the Nile basin.",
            "The amount of water that the upper and lower stream countries are contributing to the Nile River.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Nile Basin Hydro-Politics",
        explanation = "Nile hydro-politics revolves around equitable vs. historic allocation and utilization of Nile waters for irrigation, hydropower, and domestic needs between upstream source nations and downstream Egypt and Sudan.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q18",
        prompt = "18. Which one of the following wild animal of Africa is highly hunted for economic reasons?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Gorilla", "Elephant", "Zebra", "Oryx"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "African Wildlife Conservation",
        explanation = "African elephants face severe commercial poaching driven by illicit international demand for ivory tusks.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q19",
        prompt = "19. Why are some rare animals of Ethiopia approaching extinction? This is due to the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "extreme fight among the animals.",
            "widespread practice of legal hunting.",
            "prevalence of harsh climatic conditions.",
            "rapid expansion of settlements.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Ethiopian Wildlife Threats",
        explanation = "Rapid expansion of human settlements and agricultural cultivation into highland and parkland ecosystems destroys wildlife habitats and threatens rare endemic species.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q20",
        prompt = "20. Which of the following soils of Africa are correctly paired with respect to their characteristics?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Calcisols — rich in humus",
            "Acrisols — acidic and shallow",
            "Vertisols — shallow and stony",
            "Fluvisols — black basaltic",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Soils of Africa",
        explanation = "Acrisols are heavily leached, strongly acidic tropical soils of low fertility and shallow/erodible topsoil. (Vertisols are deep cracking clays, Fluvisols are alluvial river soils, and Calcisols are arid lime-rich soils low in humus.)",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q21",
        prompt = "21. In Ethiopian context, which impact of rapid population growth is critical, compared to others?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Massive air pollution",
            "High rate of deforestation",
            "Shortage of pasture land",
            "Occurrence of water pollution",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Population & Environment in Ethiopia",
        explanation = "Rapid demographic expansion in Ethiopia puts acute pressure on forests for fuelwood, timber, and new cropland, causing severe deforestation and land degradation.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q22",
        prompt = "22. What important message do you expect to hear in a speech to be delivered on the population policy of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Establishing youth reproductive health counselling centers",
            "Promoting men-focused family planning strategies",
            "Encouraging early marriage of females",
            "Discouraging use of contraceptive methods",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Population Policy of Ethiopia",
        explanation = "Ethiopia's National Population Policy promotes youth reproductive health education, raising minimum marriage age, women's empowerment, and voluntary access to family planning.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q23",
        prompt = "23. Which one of the following National Regional State of Ethiopia has the lowest percentage urban from the regional total population?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Afar", "Tigray", "Somali", "SNNP"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Urbanization in Ethiopia",
        explanation = "According to Ethiopian CSA census data, SNNPR historically has the lowest level of urbanization (~10%) among these regions, compared to Afar (~13%), Somali (~14%), and Tigray (~19.5%).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q24",
        prompt = "24. Which one of the following describes the socioeconomic characteristics of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "More than a half of the rural population has access to electricity.",
            "The illiteracy rate has been decreasing significantly since the 1990s.",
            "Currently, Ethiopia is one of the middle income countries.",
            "The majority of Ethiopian population has access to clean water.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Socioeconomic Development of Ethiopia",
        explanation = "Primary and adult education expansion since the 1990s has markedly raised literacy rates and steadily reduced illiteracy across Ethiopia.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q25",
        prompt = "25. One of the following conditions can be taken as evidence of a promising future for socioeconomic development in Ethiopia. Which one is it?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Rapid rate of population growth",
            "High rate of rural-to-urban migration",
            "Diverse nature of imported goods",
            "Availability of various natural resources",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Socioeconomic Potential of Ethiopia",
        explanation = "Ethiopia's diverse natural endowments—fertile arable land, abundant hydropower rivers, livestock, geothermal potential, and minerals—offer a strong base for future growth.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q26",
        prompt = "26. Why has the effectiveness of Ethiopia's Plan for Accelerated and Sustained Development to End Poverty (PASDEP) remained below the anticipated level? This is due to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "high dependency on foreign aid.",
            "shortage of human resource.",
            "the diverse agro-climatic nature.",
            "limited road network and infrastructure.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Development Plans of Ethiopia • PASDEP",
        explanation = "Ethiopian development plans like PASDEP have faced structural vulnerability from heavy reliance on external foreign aid and loans alongside climate shocks.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q27",
        prompt = "27. In Action Research, which of the following steps will help you to state the assumption you want to be verified in the research?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Reviewing literature",
            "Stating objectives of the study",
            "Analyzing and interpreting data",
            "Formulating hypothesis",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Geographic Research Methods",
        explanation = "A hypothesis is a tentative statement or educated assumption formulated for empirical testing and verification during research.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q28",
        prompt = "28. Which of the following bounds the southern part of the Horn of Africa?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("The Indian Ocean", "The Red Sea", "Kenya", "Sudan"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Location of the Horn of Africa",
        explanation = "The Horn of Africa (Ethiopia, Eritrea, Djibouti, Somalia) is bordered on the south by Kenya, to the west/northwest by Sudan and South Sudan, to the northeast by the Red Sea, and to the east/southeast by the Indian Ocean.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q29",
        prompt = "29. In which one of the following countries do you expect very diverse natural resources?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Ethiopia", "Eritrea", "Djibouti", "Somalia"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Horn of Africa Resources",
        explanation = "Because of its large territorial size, extreme altitudinal range (from -125 m to 4,550 m), and climatic diversity, Ethiopia possesses the widest variety of agro-ecological and water resources in the Horn.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q30",
        prompt = "30. One of the following demonstrates the strategic relative location of Ethiopia. Which one is it?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is found in the lower Nile basin.",
            "It is situated to the southeast of Asia.",
            "It is one of the Middle East countries.",
            "It is located in northeastern Africa.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Relative Location of Ethiopia",
        explanation = "Vicinal/relative location places Ethiopia in northeastern Africa (the Horn), occupying the upper Nile basin and lying southwest of Asia/Middle East.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q31",
        prompt = "31. What is the advantage of compact shape of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Easily direct access to the sea",
            "Possessing similar type of resources",
            "High economic integration",
            "High communication gap",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Size & Shape of Ethiopia",
        explanation = "A compact territorial shape minimizes peripheral distance from the capital, lowering transport/communication costs and strengthening national defense and economic integration.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q32",
        prompt = "32. What kind of geological event occurred during the Precambrian Era in the Horn of Africa?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Intensive volcanic activities",
            "Formation of the Rift Valley",
            "Transgression and regression of sea",
            "Denudation and peneplanation",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Geological History of Ethiopia",
        explanation = "During the vast Precambrian Era, intense orogeny and metamorphism formed Basement Complex mountains that were subsequently eroded down through prolonged denudation and peneplanation. (Sea transgression/regression occurred in the Mesozoic; Rift Valley and Trap volcanism occurred in the Cenozoic.)",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q33",
        prompt = "33. While Mount Tsibet is located in Tigray plateau, which mountain is located in the southwestern highlands?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Mount Batu", "Mount Kaka", "Mount Gughe", "Mount Analu"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Physiography of Ethiopia",
        explanation = "Mount Gughe (~4,200 m) is the highest peak of the Southwestern Highlands (Gamo–Gofa). Mount Batu and Mount Kaka lie in the Southeastern (Bale–Arsi) Highlands.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q34",
        prompt = "34. Which landform of the Horn serves as a watershed between the Awash and the Abbay River basins?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Plateau of Tigray",
            "The Plateau of Shewa",
            "The North-Central massifs",
            "The Plateau of Eritrea",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Drainage & Relief of Ethiopia",
        explanation = "The Shewan (Central) Plateau forms the drainage divide separating waters flowing northwest into the Abbay (Blue Nile) from those draining east into the Awash Rift basin.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q35",
        prompt = "35. Which one of the following best describes the major rivers of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "They have high navigation potential.",
            "Most have no outlet to the sea.",
            "They have steady water volume.",
            "They have steep long profile.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Characteristics of Ethiopian Rivers",
        explanation = "Ethiopian rivers originate at high elevations and plunge rapidly through deep gorges with rapids and waterfalls, giving them a steep long profile and marked seasonal flow fluctuation.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q36",
        prompt = "36. Which of the following Ethiopian lakes is classified as the Rift Valley Lake?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Lake Haik", "Lake Hashenge", "Lake Tana", "Lake Abaya"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Lakes of Ethiopia",
        explanation = "Lake Abaya (along with Ziway, Langano, Abijatta, Shalla, Hawassa, and Chamo) sits inside the Main Ethiopian Rift Valley floor; Tana, Haik, and Hashenge are highland lakes.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q37",
        prompt = "37. In Ethiopia, when is a given settlement considered as an urban settlement?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "When the residents depend on different economic activities",
            "When houses are made up of simple construction materials",
            "When the inhabitants are primarily engaged in agriculture",
            "When population size exceeds one thousand people",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Urban Settlements • Definitions",
        explanation = "In Ethiopia's Central Statistical Agency (CSA) classification, urban localities typically have 2,000+ inhabitants and residents engaged predominantly in diverse non-agricultural economic activities (trade, services, industry).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q38",
        prompt = "38. What kind of economic activity involves the production of food stuffs and raw materials?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Tertiary", "Secondary", "Primary", "Quaternary"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Economic Activities",
        explanation = "Primary economic activities (agriculture, forestry, fishing, mining) directly extract raw materials and produce basic foodstuffs from the natural environment.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q39",
        prompt = "39. Why is most of the farming activity practiced in the highland parts of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The availability of large-scale irrigation schemes",
            "The presence of vast areas of agricultural fields",
            "Favorable topographic nature of the area",
            "The availability of reliable rainfall",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Ethiopian Agriculture",
        explanation = "Most Ethiopian rain-fed agriculture concentrates in the highlands because they receive relatively reliable rainfall and moderate temperatures compared to arid, drought-prone lowlands.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q40",
        prompt = "40. Among the following, which one is an example of a renewable natural resource?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Minerals", "Soil", "Coal", "Natural gas"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Natural Resources",
        explanation = "Soil (when conserved properly), water, forests, and solar energy are potentially renewable resources, whereas coal, natural gas, and metallic minerals are finite and non-renewable.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q41",
        prompt = "41. Currently, which one of the following wood is an important source of raw material for the furniture industries of Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Bisana", "Girar", "Wanza", "Shola"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Forestry & Industries of Ethiopia",
        explanation = "Wanza (Cordia africana) is Ethiopia's most prized indigenous hardwood timber for furniture making and joinery.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q42",
        prompt = "42. Among the following minerals, which one is used as an agricultural input in making fertilizers?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Tin", "Nitrates", "Copper", "Lead"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Minerals & Agriculture",
        explanation = "Nitrates supply essential nitrogen nutrients required in commercial agricultural fertilizers (alongside phosphates and potash).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q43",
        prompt = "43. Which one of the following is considered as an economic impact of HIV/AIDS in Ethiopia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Family breakup",
            "Feeling of guilty conscience",
            "School dropout",
            "Loss of skilled labor",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Population Health & Development",
        explanation = "Premature morbidity and mortality among working-age adults directly reduces skilled labor supply, productivity, and household income.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q44",
        prompt = "44. If you were a member of your school environmental conservation club, which of the following would you advice the community to do?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Protecting water bodies from disposal of waste materials",
            "Encouraging extraction of forest resources for furniture purposes",
            "Promoting free grazing of domestic animals in national parks",
            "Encouraging expansion of agricultural lands",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Environmental Conservation",
        explanation = "Preventing waste dumping into rivers and lakes preserves water quality, aquatic biodiversity, and community health.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q45",
        prompt = "45. Which of the following explains the structure of the earth?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Mantle is the thinnest layer of the earth.",
            "Inner core is the origin of molten magma.",
            "Continental crust is composed of thin granite.",
            "Crust has more intense pressure than other layers.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Internal Structure of the Earth",
        explanation = "The Earth's thin outer rocky crust includes granitic (SIAL) continental blocks overlying denser basaltic oceanic crust and the much thicker mantle and high-pressure solid inner core.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q46",
        prompt = "46. Which physical environment of the earth is associated with the ground water potential of an area?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("The biosphere", "The hydrosphere", "The atmosphere", "The lithosphere"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Earth's Spheres • Hydrosphere",
        explanation = "The hydrosphere encompasses all Earth's water—oceans, rivers, lakes, ice, atmospheric moisture, and underground aquifers (groundwater).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q47",
        prompt = "47. How does the World Bank contribute to the economic development of the developing countries?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "By financing mega projects",
            "By enforcing trade regulations",
            "By promoting trade barriers",
            "By stabilizing currency values",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "International Economic Institutions",
        explanation = "The World Bank provides long-term development loans and grants for large infrastructure, energy, education, and agriculture projects (while the WTO handles trade rules and the IMF handles currency/balance-of-payments stability).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q48",
        prompt = "48. One of the following can be considered as an advantage of globalization for the developing countries. Which one is it?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It has maintained the benefits of the developing countries.",
            "It has encouraged local consumption of domestic products.",
            "It has ensured equality between countries of the world.",
            "It has increased remittance flows to the developing countries.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Globalization & Developing Nations",
        explanation = "Greater international labor mobility and global financial connectivity have substantially increased diaspora remittance inflows supporting families and foreign reserves in developing economies.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q49",
        prompt = "49. Which one of the following best describes the subject of Geography?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is especially interested in describing the shape and size of the earth.",
            "It focuses on examining man-environment interactions from spatial perspective.",
            "It studies about the distribution of human population and their economic activities.",
            "It focuses more on the physical features including their names and their whereabouts.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Nature & Scope of Geography",
        explanation = "Modern geography investigates the spatial distribution of physical and human phenomena and the dynamic interrelationships between humans and their environment.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q50",
        prompt = "50. Which one of the following can be addressed through topical approach?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Describing the geography of sub-Saharan African region",
            "Surveying the geography of the Antarctica continent",
            "Studying the different regions of the world",
            "Analyzing the hydro politics of the Nile River",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Approaches in Geography",
        explanation = "The topical (systematic) approach examines a specific geographic theme or phenomenon (such as Nile hydro-politics or climate) across space, whereas the regional approach studies all characteristics of a defined area.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q51",
        prompt = "51. In which of the following ways does the quantitative revolution contributed to the development of geography?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "By advocating the idea that physical factors should be investigated from different perspectives.",
            "By integrating the idea that geography can be used to solve socio-economic and political problems.",
            "By integrating statistical techniques, spatial reasoning and digital system in geographical research.",
            "Through formulating theory such as human beings can change their environment using the latest technology.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Evolution of Geographic Thought",
        explanation = "The Quantitative Revolution (1950s–1960s) transformed geography from purely descriptive storytelling into an analytical science employing mathematical models, inferential statistics, and spatial analysis.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q52",
        prompt = "52. Which one of the following is considered as the turning point in the development of Geographic Information Systems (GIS)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The integration of GIS in many disciplines",
            "The advancement of computer technology",
            "The increasing demand of GIS from different users",
            "The advancement of quantitative geography",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "GIS & Geospatial Technology",
        explanation = "Rapid advances in computer hardware, processing speed, storage, and digital graphics enabled automated spatial databases and modern GIS software.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q53",
        prompt = "53. Which one of the following water bodies shares the longest boundary with Africa?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Red sea",
            "The Mediterranean Sea",
            "The Indian Ocean",
            "The Atlantic Ocean",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Position & Coastline of Africa",
        explanation = "The Atlantic Ocean borders Africa's entire sweeping western coastline from northern Morocco to Cape Agulhas in South Africa, forming Africa's longest maritime boundary.",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q54",
        prompt = "54. What is the distinctive feature of the Central Africa?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Direct access to the sea",
            "The smallest in Africa",
            "Diverse climate",
            "Highland topography",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Regions of Africa • Central Africa",
        explanation = "Spanning from arid northern Chad in the Sahara through the humid equatorial Congo Basin rainforest down to southern Angola savannas, Central Africa exhibits wide climatic diversity (and includes landlocked Chad and CAR; Southern Africa is Africa's smallest region in area).",
    ),
    ExamQuestion(
        id = "ee2014_soc_geo_q55",
        prompt = "55. During which geological era did the Pangea break into the Laurasia and the Gondwanaland?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Mesozoic Era",
            "The Precambrian Era",
            "The Cenozoic Era",
            "The Paleozoic Era",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Plate Tectonics & Geological Eras",
        explanation = "The supercontinent Pangaea began rifting during the early Mesozoic Era (~Triassic/Jurassic), separating into northern Laurasia and southern Gondwanaland.",
    ),
)
