package com.example.data

import com.example.model.*

object GeographyGrade11Course {

    fun createCourse(): Course = Course(
        id = "course_g11_soc_geo",
        title = "Geography",
        subject = "Geography",
        levelBadge = "Grade 11 • Social Sci",
        grade = GradeLevel.GRADE_11,
        description = "Complete 8-unit Grade 11 New Curriculum Geography course (FDRE MoE): Formation of Continents, Climate Classification, Natural Resources & Transboundary Water Conflicts, Global Population Dynamics, Geographic Development, Environmental Changes, Public Geographic Issues, and Geo-Spatial Data & GIS.",
        instructor = "Mr. Yohannes Abebe",
        durationText = "14h 10m",
        totalLessonsLabel = "8 Units • 24 Lessons",
        rating = 4.9,
        progressPercent = 0,
        isEnrolled = true,
        isFavorite = false,
        isDownloaded = true,
        theme = SubjectTheme.GEOGRAPHY,
        stream = AcademicStream.SOCIAL_SCIENCE,
        curriculumOrder = 2,
        coverTag = "8 Units • Climate & GIS",
        overviewSummary = "Covers every unit of the FDRE MoE Grade 11 New Curriculum Geography textbook: Plate tectonics & geological timescale, Köppen/Trewartha & Ethiopian altitude climate belts, Land/transboundary river conflicts, LDC vs MDC population & migration, Economic location models & landlocked trade, Global environmental degradation, Drought/famine/digital divide, and Relief contours & ArcMap GIS.",
        updatedAtMillis = 1765700000000L,
        lessons = listOf(
            CourseLesson(
                id = "g11geo_u1",
                number = 1,
                unitTitle = "Unit 1 • Formation of Earth's Continents",
                title = "Continental Formation, Geological Timescale & Plate Tectonics",
                subtitle = "1.1–1.4 Continents & Oceans, Relative/Absolute Dating, Pangaea & Tectonic Drift",
                objectives = listOf(
                    "Explain the accretion of Earth (~4.6 billion years) and formation of oceans and continental crust",
                    "Distinguish relative dating principles (superposition, cross-cutting) from radiometric absolute dating across Precambrian, Paleozoic, Mesozoic, and Cenozoic eras",
                    "Trace continental drift from Rodinia and Pangaea (Laurasia + Gondwanaland) to present ocean basins",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "4.6 Ga • Pangaea",
                lessonText = TextbookBookRepository.unitFullText(
                    "geography_g11",
                    1,
                    "Continents and ocean basins evolved alongside Solar System differentiation ~4.6 billion years ago. Geologists determine relative rock sequences using superposition, original horizontality, and cross-cutting relationships, while absolute ages rely on radioactive half-life decay across the Precambrian, Paleozoic, Mesozoic ('Age of Dinosaurs'), and Cenozoic ('Age of Mammals & Humans') eras. Alfred Wegener's continental drift and modern plate tectonics explain how ancient supercontinents (Rodinia, then Pangaea breaking into Laurasia and Gondwanaland) shaped today's uneven landmasses—where oceans cover ~71% of Earth and continents cluster disproportionately in the Northern Hemisphere.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g11",
                    1,
                    listOf(
                        "Geologic Eras: Precambrian (>541 Ma) → Paleozoic (541–252 Ma) → Mesozoic (252–66 Ma) → Cenozoic (66 Ma–Present)",
                        "Surface Split: ~71% Ocean Water vs. ~29% Continental Landmass (Mariana Trench = deepest Pacific basin)",
                        "Dating Laws: Superposition (oldest bottom) • Cross-Cutting (intrusion younger than host rock)",
                    ),
                ),
                workedExamples = listOf(
                    "Matching Mesosaurus fossils, glacial striations, and coal seams across South America and Africa supports Wegener's Pangaea reconstruction.",
                    "A dike cutting cleanly across horizontal sandstone beds must be geologically younger than every layer it intersects.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11geo_ex_u1_1",
                        question = "Which relative dating principle states that a magma intrusion or fault cutting across layered rocks is younger than the rocks it cuts?",
                        options = listOf(
                            "Principle of cross-cutting relationships",
                            "Principle of original horizontality",
                            "Principle of lateral continuity",
                            "Uniform radioactive half-life decay",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Any igneous intrusion or fault cutting across pre-existing strata must have formed after those strata were deposited.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u1_2",
                        question = "The Mariana Trench (Challenger Deep), the lowest point in Earth's oceanic crust, lies in which ocean?",
                        options = listOf("Pacific Ocean", "Atlantic Ocean", "Indian Ocean", "Arctic Ocean"),
                        correctOptionIndex = 0,
                        answerExplanation = "The Mariana Trench sits along a convergent subduction boundary in the western Pacific Ocean.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u1_3",
                        question = "Which statement accurately describes the modern global distribution of continents and oceans?",
                        options = listOf(
                            "Continental landmass covers a larger proportion of the Northern Hemisphere than the Southern Hemisphere",
                            "Continents and oceans occupy exactly 50% each of Earth's surface",
                            "Continental landmasses occupy more surface area in the Southern Hemisphere",
                            "All continents formed permanently without plate movement 6,000 years ago",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Oceans cover over 71% of Earth globally, with continental land concentrated heavily north of the equator.",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11geo_u1_s1",
                        number = 1,
                        title = "1.1 Formation of Continents and Ocean Basins",
                        content = "Early Earth cooled from a molten protoplanet into a dense iron core, silicate mantle, light granitic continental shields, and denser basaltic ocean floors. Steam outgassing and comet/water-rich condensation filled oceanic depressions over ~71% of Earth's crust.",
                        keyPoints = listOf(
                            "Continental crust is thicker and less dense (granitic/sial) than thin basaltic oceanic crust (sima).",
                            "Ancient Precambrian shields form the stable tectonic nuclei of every modern continent.",
                        ),
                        formulas = listOf("Continental Shields (~2.7–4.0 Ga) + Marine Basins (~71% coverage)"),
                    ),
                    SubLesson(
                        id = "g11geo_u1_s2",
                        number = 2,
                        title = "1.2 The Geological Timescale & Dating Methods",
                        content = "Relative dating orders rock beds via Steno's laws (superposition, original horizontality, cross-cutting), whereas absolute radiometric dating counts parent-to-daughter isotope ratios (U-238, K-40, C-14). Earth's history spans the long Precambrian Eon followed by the Paleozoic (trilobites, Pangaea assembly), Mesozoic (Pangaea rifting, dinosaurs), and Cenozoic (modern mountains, Ice Ages, humans).",
                        keyPoints = listOf(
                            "Precambrian accounts for roughly 88% of all geologic time before abundant shelly fossils.",
                            "Radioactive decay occurs at fixed half-lives independent of temperature or pressure.",
                        ),
                        formulas = listOf("Pangaea Rifting: Laurasia (North) + Gondwanaland (South) in Mesozoic"),
                    ),
                    SubLesson(
                        id = "g11geo_u1_s3",
                        number = 3,
                        title = "1.3–1.4 Continental Drift & Plate Tectonics",
                        content = "Wegener proposed Pangaea's breakup supported by coastline jig-saw fits, identical Gondwana fossils (Glossopteris, Cynognathus), rock belts, and paleoclimate indicators. Modern plate tectonics supplies the driving mechanism: mantle convection moves lithospheric plates along divergent mid-ocean ridges, convergent trenches, and transform faults.",
                        keyPoints = listOf(
                            "Pre-Pangaea supercontinent Rodinia assembled and broke apart long before Pangaea formed.",
                            "Eastern Africa's Great Rift Valley marks an active divergent continental rifting zone.",
                        ),
                        formulas = listOf("Rodinia → Pangaea → Laurasia / Gondwanaland → Modern Plates"),
                    ),
                ),
            ),
            CourseLesson(
                id = "g11geo_u2",
                number = 2,
                unitTitle = "Unit 2 • Climate Classification & World Regions",
                title = "Köppen, Trewartha, Global Climates & Ethiopian Zones",
                subtitle = "2.1–2.5 Empirical vs. Genetic Classification, Climate Controls & Indigenous Belts",
                objectives = listOf(
                    "Contrast empirical classification (observable temperature/precipitation/vegetation) with genetic classification (air-mass origins)",
                    "Interpret Köppen's 5 major climate groups (A, B, C, D, E) and Trewartha's simplified hybrid scheme",
                    "Compare world climate controls with Ethiopia's five altitude-based climate zones (Bereha to Wurch)",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Köppen A–E • Bereha→Wurch",
                lessonText = TextbookBookRepository.unitFullText(
                    "geography_g11",
                    2,
                    "Climate classifications organize regional temperature and moisture patterns using empirical schemes (observable vegetation, monthly rainfall, and mean temperatures as in Köppen's A–E groups) or genetic schemes (causal air masses and pressure belts as incorporated into Trewartha's A–F system). Global climates span Low-Latitude (Af equatorial rainforest, Am monsoon, Aw savanna, BW desert, BS steppe), Mid-Latitude (Cfa humid subtropical, Cfb marine west coast, Csa Mediterranean, Df/Dw continental), High-Latitude polar/tundra, and Highland zones. Across Ethiopia, sharp elevation changes override tropical latitude, creating five traditional climatic zones: Bereha, Kolla, Woina Dega, Dega, and Wurch.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g11",
                    2,
                    listOf(
                        "Köppen Major Groups: A (Tropical >18°C) • B (Arid/Dry) • C (Mesothermal) • D (Microthermal) • E (Polar <10°C warmest month)",
                        "Ethiopian Zones: Bereha (<500 m) • Kolla (500–1500) • Woina Dega (1500–2300) • Dega (2300–3300) • Wurch (>3300 m)",
                        "Trewartha Hybrid Groups: A, B, C, D, E, and F (combining empirical + air-mass genesis)",
                    ),
                ),
                workedExamples = listOf(
                    "Addis Ababa (~2,350 m) has a highland Woina Dega/Dega climate despite sitting at ~9°N tropical latitude due to altitude cooling (~−6.5 °C/km).",
                    "Savanna Aw climate alternates summer ITCZ wet convection with winter subtropical high-pressure dry trade winds.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11geo_ex_u2_1",
                        question = "Which criterion is NOT used in a purely empirical climate classification system like Köppen's?",
                        options = listOf(
                            "Source-region air-mass trajectories and upper-air jet origin",
                            "Mean monthly and annual air temperature",
                            "Seasonal and annual precipitation totals",
                            "Natural vegetation distribution patterns",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Empirical classifications measure observable surface outcomes (temperature, precipitation, vegetation); air-mass genesis belongs to genetic schemes.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u2_2",
                        question = "Which climate classification system blends empirical temperature-precipitation rules with genetic atmospheric controls in groups A through F?",
                        options = listOf("Trewartha's classification scheme", "Purely genetic air-mass classification", "Aristotle's ancient torrid-frigid zones", "Hydrological soil budget only"),
                        correctOptionIndex = 0,
                        answerExplanation = "Glenn Trewartha modified Köppen's empirical scheme by integrating genetic climate dynamics and designating Highland climates cleanly.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u2_3",
                        question = "Which tropical climate features savanna grasslands, wet summers under the migrating ITCZ, and dry winters dominated by trade winds?",
                        options = listOf("Tropical Wet and Dry Climate (Aw)", "Tropical Wet Rainforest (Af)", "Ice Cap Climate (EF)", "Marine West Coast (Cfb)"),
                        correctOptionIndex = 0,
                        answerExplanation = "Aw savanna climates alternate distinctly between summer ITCZ rains and winter dry subtropical anticyclone winds.",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11geo_u2_s1",
                        number = 1,
                        title = "2.1–2.2 Classification Criteria, Köppen & Trewartha",
                        content = "Empirical systems rely on measurable surface temperature, precipitation, and plant cover, making Köppen's alpha-numeric system (e.g., Af, Csa, BWh) easy to map globally even though it omits winds and solar radiation intensity. Trewartha improved Köppen by balancing empirical simplicity with atmospheric circulation.",
                        keyPoints = listOf(
                            "In Köppen's Mesothermal (C) climates, lowercase 'a' denotes hot summers, 'b' warm, 'c' cool.",
                            "Dry (B) climates occur wherever annual potential evapotranspiration exceeds precipitation.",
                        ),
                        formulas = listOf("Koppen B boundary depends on BOTH annual rainfall and temperature seasonality"),
                    ),
                    SubLesson(
                        id = "g11geo_u2_s2",
                        number = 2,
                        title = "2.3–2.4 World Climate Regions & Controls",
                        content = "Eight physical controls shape Earth's climates: latitude (solar insolation angle), rotation/revolution/23.5° axial tilt, continentality vs maritime proximity, global pressure/wind belts, subtropical high migration, Coriolis deflection, warm/cold ocean currents, and mountain elevation.",
                        keyPoints = listOf(
                            "Maritime coasts stay milder year-round than continental interiors because water has higher heat capacity.",
                            "Humid Subtropical (Cfa) receives moist onshore flow, whereas Mediterranean (Csa) dries in summer under subtropical highs.",
                        ),
                        formulas = listOf("Axial Tilt = 23.5° drives migration of ITCZ & seasons"),
                    ),
                    SubLesson(
                        id = "g11geo_u2_s3",
                        number = 3,
                        title = "2.5 Indigenous Climate Zones of Ethiopia",
                        content = "Ethiopian communities classify climates practically by altitude, growing-season length, and suitable crops: Bereha (hot lowland desert), Kolla (warm semi-arid lowland), Woina Dega (temperate agricultural plateau), Dega (cool highland barley/teff belt), and Wurch (afro-alpine summit frost zone).",
                        keyPoints = listOf(
                            "Highland topography allows Ethiopia to cultivate both tropical lowland and temperate crops.",
                            "Bereha and Kolla receive higher mean temperatures (>20–30 °C) and greater evaporation.",
                        ),
                        formulas = listOf("Bereha (<500 m) → Kolla → Woina Dega → Dega → Wurch (>3300 m)"),
                    ),
                ),
            ),
            CourseLesson(
                id = "g11geo_u3",
                number = 3,
                unitTitle = "Unit 3 • Natural Resources & Conflicts",
                title = "Land Functions, Resource Pressure & Transboundary Waters",
                subtitle = "3.1–3.7 Land Management, Depletion, Nile/Congo/Amazon Basins, NBI, GERD & Conflicts",
                objectives = listOf(
                    "Identify physical, economic, ecological, and cultural functions of land and sustainable management practices",
                    "Analyze population pressure driving soil erosion, deforestation, and renewable vs non-renewable depletion",
                    "Compare transboundary river basins (Nile, Congo, Amazon, Zambezi, Ganges) and evaluate equitable cooperation frameworks (NBI, ZRA, GERD)",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "NBI • ZRA • GERD",
                lessonText = TextbookBookRepository.unitFullText(
                    "geography_g11",
                    3,
                    "Land supports agriculture, mineral extraction, biodiversity, hydrology, settlement, and human cultural identity. Rapid population growth, conventional tillage, overgrazing, and farmland clearing place soil, water, and forest resources under severe pressure—especially across degraded pasture and croplands in Africa and Asia. Over 260 major transboundary river basins cross political borders (including the Nile, Congo, Zambezi, Amazon, and Ganges), acting either as catalysts for basin-wide cooperation—such as the Nile Basin Initiative (NBI), Zambezi River Authority (ZRA), and Ethiopia's Grand Ethiopian Renaissance Dam (GERD)—or triggers for upstream–downstream disputes.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g11",
                    3,
                    listOf(
                        "Major Transboundary Basins: Nile (Bahr-Al-Jabal / Abay / GERD) • Congo (Inga Falls) • Zambezi (Victoria Falls / ZRA) • Amazon (Andes) • Ganges (Himalaya → Bay of Bengal)",
                        "Soil Nutrient Restoration: Organic Animal Manure + Legume Crop Rotation + Contour Terracing",
                        "Nile Water Potential: Ethiopian Highlands supply ~85–86% of total Nile flow",
                    ),
                ),
                workedExamples = listOf(
                    "Matching River Features: Inga Falls belongs to the Congo Basin; Victoria Falls & ZRA to the Zambezi Basin; GERD & NBI to the Nile Basin.",
                    "Equitable utilization principles (Helsinki/UN Watercourses conventions) help upstream states like Ethiopia harness hydropower without causing significant downstream harm.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11geo_ex_u3_1",
                        question = "Which statement about land and natural resources is INCORRECT?",
                        options = listOf(
                            "Land resources like soil are worthless dirt with no significant ecosystem function",
                            "Renewable resources replenish themselves when managed within sustainable rates",
                            "Non-renewable resources decline in quantity and quality under excessive extraction",
                            "Human land-use history leaves lasting imprints on landscape productivity",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Soil is a living ecological foundation regulating plant nutrients, water filtration, carbon cycling, and food production.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u3_2",
                        question = "Which agricultural practice directly replaces depleted organic nutrients in cultivated soils?",
                        options = listOf("Adding compost and animal manure", "Repeated monoculture burning", "Plowing straight down steep hills", "Over-pumping saline groundwater"),
                        correctOptionIndex = 0,
                        answerExplanation = "Animal manure and organic compost replenish humus, nitrogen, phosphorus, and soil structure directly.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u3_3",
                        question = "Which region's rivers match Inga Falls (Congo Basin) and Victoria Falls (Zambezi Basin), while the GERD and NBI anchor cooperation on the:",
                        options = listOf("Nile Basin", "Amazon Basin", "Ganges Basin", "Danube Basin"),
                        correctOptionIndex = 0,
                        answerExplanation = "The Grand Ethiopian Renaissance Dam (GERD) and Nile Basin Initiative (NBI) govern shared development within the Nile Basin.",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11geo_u3_s1",
                        number = 1,
                        title = "3.1–3.3 Functions of Land & Resource Depletion",
                        content = "Land provides biotic habitats, agricultural food, timber, freshwater catchments, mineral stocks, and living space. Deforestation for farmland expansion, fuelwood harvesting, excessive tillage, and poor land tenure trigger severe soil degradation across Africa and Asia unless paired with manuring, reforestation, and land-use planning.",
                        keyPoints = listOf(
                            "Forests act as vulnerable common-pool resources requiring community management.",
                            "Immediate forest loss stems overwhelmingly from clearing trees for farmland and fuelwood.",
                        ),
                        formulas = listOf("Renewable Yield ≤ Regeneration Rate   •   Zero-Deforestation Farming"),
                    ),
                    SubLesson(
                        id = "g11geo_u3_s2",
                        number = 2,
                        title = "3.4–3.6 Transboundary Rivers & Nile Water Dynamics",
                        content = "Rivers such as the Nile, Congo, Zambezi, Amazon, and Ganges transcend national boundaries. Although Ethiopia contributes ~85–86% of Nile flow via the Abay, Tekeze, and Baro-Akobo, colonial-era treaties excluded upstream states—driving modern dialogue through the Nile Basin Initiative (NBI) and GERD clean hydropower.",
                        keyPoints = listOf(
                            "Shared basins create both friction and strong incentives for joint flood-control, irrigation, and hydropower trade.",
                            "River organizations such as NBI (Nile) and ZRA (Zambezi) coordinate data sharing and infrastructure.",
                        ),
                        formulas = listOf("Upstream Ethiopia (~85% Nile runoff) + Sudan + Egypt → Cooperative Basin Benefit"),
                    ),
                    SubLesson(
                        id = "g11geo_u3_s3",
                        number = 3,
                        title = "3.7 Natural Resource Conflicts & Indigenous Resolution",
                        content = "Water shortages, pasture boundary disputes, mineral competition, and inequitable resource access can spark local and interstate tensions. Indigenous institutions (elders' councils, shared grazing bylaws) alongside transparent legal frameworks mediate resource scarcity peacefully.",
                        keyPoints = listOf(
                            "Not scarcity alone—unfair governance and exclusion often trigger acute resource conflict.",
                            "Community conflict-resolution systems remain vital across rural Ethiopian pastoral and agrarian watersheds.",
                        ),
                        formulas = listOf("Resource Conflict Triggers = Scarcity + Inequitable Governance + Weak Institutions"),
                    ),
                ),
            ),
            CourseLesson(
                id = "g11geo_u4",
                number = 4,
                unitTitle = "Unit 4 • Global Population Dynamics",
                title = "Population Trends, Fertility, Migration & Policies",
                subtitle = "4.1–4.4 LDC vs. MDC Growth, Demographic Transition, Migration & Dividend",
                objectives = listOf(
                    "Contrast youthful rapid population growth in Least Developed Countries (LDCs) with aging slow/negative growth in More Developed Countries (MDCs)",
                    "Calculate fertility/mortality measures and analyze all 4–5 stages of the Demographic Transition Model",
                    "Evaluate push-pull international migration drivers and pro-natalist vs anti-natalist population policies",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "DTM • GFR • Dividend",
                lessonText = TextbookBookRepository.unitFullText(
                    "geography_g11",
                    4,
                    "World population surged past 8 billion largely due to rapid post-WWII infant and child mortality declines across Least Developed Countries (LDCs)—driven by vaccines, piped clean water, antibiotics, and primary healthcare—while birth rates lagged behind (Stage 2 of the Demographic Transition Model). In contrast, More Developed Countries (MDCs) reached low stationary or declining growth (Stage 4–5) with aging populations. International migration shifts skilled and manual labor in response to economic, conflict, and climate pressures, while lowering birth rates opens a window for a 'demographic dividend' when working-age adults outnumber young dependents.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g11",
                    4,
                    listOf(
                        "General Fertility Rate (GFR) = (Annual Live Births / Women aged 15–49) × 1,000",
                        "Age Dependency Ratio = [(Pop <15 + Pop ≥65) / Pop 15–64] × 100%",
                        "Demographic Transition: Stage 1 (High Birth/High Death) → Stage 2 (High Birth/Falling Death) → Stage 3 (Falling Birth) → Stage 4 (Low Stationary)",
                    ),
                ),
                workedExamples = listOf(
                    "Ethiopia (2020 example from unit review): with 56.55% working-age and 43.45% dependent (<15 plus >64), Dependency Ratio ≈ (43.45 / 56.55) × 100 ≈ 76.8 dependents per 100 workers.",
                    "Educating girls and delaying marriage lowers Total Fertility Rate indirectly while accelerating economic productivity.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11geo_ex_u4_1",
                        question = "Which condition characterizes Stage 1 of the Demographic Transition Model?",
                        options = listOf(
                            "Both fertility (birth rates) and mortality (death rates) are high, producing slow population growth",
                            "Death rates fall sharply while birth rates remain high, causing a population explosion",
                            "Contraceptives pull birth rates far below zero growth",
                            "Elderly dependency exceeds youth dependency",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Stage 1 combines high birth and high death rates (famine, epidemic disease), leaving net natural increase near zero.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u4_2",
                        question = "What caused the dramatic fall in childhood mortality in Less Developed Countries (LDCs) after World War II?",
                        options = listOf(
                            "Access to vaccines/medical clinics, clean piped water, sanitation, and disease control",
                            "Mandatory universal emigration abroad",
                            "Sudden drop in agricultural output",
                            "Complete elimination of urban housing",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Modern antibiotics, immunization, clean drinking water, and health education slashed infant mortality rapidly.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u4_3",
                        question = "Which government intervention exerts an INDIRECT (rather than direct fertility-quota) demographic effect?",
                        options = listOf(
                            "Promoting female education and expanding women's socio-economic status",
                            "Taxing households for every additional child",
                            "Direct distribution of free clinical contraceptives only",
                            "Enforcing mandatory birth caps",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Educating girls raises marriage age, expands career opportunities, and naturally lowers desired family size.",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11geo_u4_s1",
                        number = 1,
                        title = "4.1–4.2 LDC vs. MDC Population & Demographic Transition",
                        content = "Sub-Saharan Africa and parts of South Asia drive most projected 21st-century growth due to high Total Fertility Rates and wide-based youthful pyramids, whereas Europe and East Asia face shrinking workforces and pension strain.",
                        keyPoints = listOf(
                            "Crude Birth Rate, General Fertility Rate (GFR), and TFR quantify childbearing precisely.",
                            "Demographic dividend arises when declining fertility swells the productive 15–64 workforce share.",
                        ),
                        formulas = listOf("Rate of Natural Increase (%) = (CBR − CDR) / 10"),
                    ),
                    SubLesson(
                        id = "g11geo_u4_s2",
                        number = 2,
                        title = "4.3 International Migration Patterns",
                        content = "Economic wage differentials, higher education, political instability, and climate stress propel migration toward North America, Western Europe, Gulf states, and regional African hubs—creating remittance inflows alongside brain-drain trade-offs.",
                        keyPoints = listOf(
                            "Emigration subtracts working-age talent if domestic job creation lags.",
                            "Diaspora remittances contribute major foreign-exchange earnings for developing economies.",
                        ),
                        formulas = listOf("Net Migration = Immigrants − Emigrants"),
                    ),
                    SubLesson(
                        id = "g11geo_u4_s3",
                        number = 3,
                        title = "4.4 Population Policies & Development Planning",
                        content = "Countries design anti-natalist policies (voluntary family planning, girls' schooling, maternal health) to curb unsustainable youth dependency, or pro-natalist incentives (paid parental leave, childcare subsidies) where fertility drops below replacement (TFR < 2.1).",
                        keyPoints = listOf(
                            "Replacement fertility averages ~2.1 children per woman in low-mortality countries.",
                            "Human capital investment (health + skills) turns young cohorts into an economic asset.",
                        ),
                        formulas = listOf("Replacement Level Fertility ≈ 2.1 births/woman"),
                    ),
                ),
            ),
            CourseLesson(
                id = "g11geo_u5",
                number = 5,
                unitTitle = "Unit 5 • Geography & Economic Development",
                title = "Location Theory, Landlocked Barriers & African Trade",
                subtitle = "5.1–5.4 Determinism vs. Possibilism, von Thünen/Weber/Christaller, Poverty Traps & AfCFTA",
                objectives = listOf(
                    "Contrast environmental determinism (Ritter, Semple, Huntington) with possibilism (Vidal de la Blache, Febvre)",
                    "Apply classic location models: von Thünen's agricultural rings, Weber's industrial triangle, and Christaller's hexagonal Central Places",
                    "Diagnose how climate extremes, landlocked geography (16 African states), and infrastructure gaps hinder intraregional trade",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Weber • Christaller • SADC",
                lessonText = TextbookBookRepository.unitFullText(
                    "geography_g11",
                    5,
                    "Geographic location influences agricultural zones, industrial transport costs, and urban market hierarchies, though human technology and institutions empower societies to overcome physical limits (Possibilism rather than strict Determinism). Classic spatial economics explains land use through von Thünen's concentric agricultural rings, Weber's least-transport-cost industrial triangle, and Christaller's hexagonal central-place hierarchy. Globally, climate shocks (droughts, flash floods) push vulnerable households below critical poverty traps, while Africa's 16 landlocked nations (including Ethiopia) face higher freight costs, transit dependency, and tariff/infrastructure hurdles inside intraregional trade blocs.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g11",
                    5,
                    listOf(
                        "Location Models: von Thünen (Circular Agricultural Rings) • Alfred Weber (Least-Cost Industrial Triangle) • Walter Christaller (Hexagonal Central Places)",
                        "Schools of Thought: Determinism (Ritter, Semple, Huntington) vs. Possibilism (Vidal de la Blache, Lucien Febvre)",
                        "African Trade Hurdle: Unprocessed primary commodity exports + transport bottlenecks + 16 landlocked states",
                    ),
                ),
                workedExamples = listOf(
                    "Landlocked Ethiopia coordinates rail corridors to Djibouti and Berbera to lower import/export freight premiums.",
                    "Perishable dairy/horticulture farms locate closest to urban markets in von Thünen's model due to rapid spoilage and high freight per km.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11geo_ex_u5_1",
                        question = "Which pairing of classic geographic location theorists and their models is CORRECT?",
                        options = listOf(
                            "von Thünen – Circular agricultural land-use model; Weber – Least-cost industrial triangle; Christaller – Hexagonal central place model",
                            "Weber – Circular agricultural model; von Thünen – Central place model; Christaller – Industrial triangle",
                            "Christaller – Industrial triangle; von Thünen – Hexagonal model",
                            "Semple – Central place theory; Weber – Climate determinism",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Johann Heinrich von Thünen modeled concentric farming rings; Alfred Weber modeled least-cost factory location; Walter Christaller modeled hexagonal market centers.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u5_2",
                        question = "Which trade problems do landlocked African countries commonly face in international commerce?",
                        options = listOf(
                            "Higher transport freight costs, dependence on coastal transit neighbors, and vulnerability to border disruptions",
                            "Zero import tariffs worldwide automatically",
                            "Unlimited deep-sea fishing rights inside domestic borders",
                            "Lower shipping costs than coastal port cities",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Landlocked nations pay extra transit/border fees and depend on neighbors' port stability and customs speed.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u5_3",
                        question = "Which statement about Africa's intraregional trade is INCORRECT?",
                        options = listOf(
                            "Most African countries export finished high-tech industrial goods and import unprocessed farm crops",
                            "SADC accounts for the largest share of Africa's intraregional trade",
                            "Most African states export raw agricultural/mineral commodities and import processed manufactures",
                            "Poor transport links and administrative border delays restrict intra-African trade",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Historically, most African exports have been raw commodities while imports consist heavily of processed food and manufactured goods.",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11geo_u5_s1",
                        number = 1,
                        title = "5.1 Determinism vs. Possibilism & Location Models",
                        content = "Early geographers (Ritter, Semple) viewed climate as dictating human destiny, whereas Vidal de la Blache and Febvre showed cultures choose among environmental possibilities. Spatial economists formalized farming bid-rent (von Thünen), factory bulk-gaining/losing orientation (Weber), and service thresholds/ranges (Christaller).",
                        keyPoints = listOf(
                            "Weight-losing raw industries (smelting, timber milling) locate near raw resources.",
                            "Market-oriented perishable/weight-gaining goods (beverages, bread) locate near consumers.",
                        ),
                        formulas = listOf("Locational Rent = Yield × (Market Price − Production Cost − Freight·Distance)"),
                    ),
                    SubLesson(
                        id = "g11geo_u5_s2",
                        number = 2,
                        title = "5.2 Climate Extremes & Poverty Traps",
                        content = "Repeated droughts, floods, and heatwaves destroy livestock, roads, and crops faster than low-income families can rebuild savings—locking households below critical asset thresholds unless social safety nets, crop insurance, and climate adaptation break the cycle.",
                        keyPoints = listOf(
                            "Poverty traps deepen when shocks force distress sales of productive assets (oxen, seeds, land).",
                            "Early-warning weather systems and micro-irrigation build rural economic resilience.",
                        ),
                        formulas = listOf("Shock → Asset Loss → Lower Productivity → Poverty Trap"),
                    ),
                    SubLesson(
                        id = "g11geo_u5_s3",
                        number = 3,
                        title = "5.3–5.4 Landlocked Disadvantages & Intra-African Trade",
                        content = "Africa holds 16 landlocked states (including Ethiopia, Uganda, Rwanda, Mali, Zambia, Zimbabwe) facing high overland transit premiums. Expanding value-added agro-processing, cross-border rail/highway corridors, and AfCFTA tariff harmonization boosts intraregional integration beyond SADC.",
                        keyPoints = listOf(
                            "Intra-African trade remains lower (~15–18%) than intra-European or intra-Asian trade due to missing infrastructure.",
                            "Harmonized customs checkpoints cut transit dwell times sharply.",
                        ),
                        formulas = listOf("16 Landlocked African States → AfCFTA Regional Corridors"),
                    ),
                ),
            ),
            CourseLesson(
                id = "g11geo_u6",
                number = 6,
                unitTitle = "Unit 6 • Major Global Environmental Changes",
                title = "Biodiversity Loss, Invasive Species & Poverty–Environment Nexus",
                subtitle = "6.1–6.3 Habitat Fragmentation, Overexploitation, Extinction Debt & Sustainability",
                objectives = listOf(
                    "Analyze four drivers of persistent environmental change: habitat fragmentation, agricultural intensification, overexploitation, and invasive alien species",
                    "Trace the stages of invasive species establishment (Introduction → Colonization → Naturalization → Dispersal)",
                    "Explain the vicious cycle linking poverty with deforestation/land degradation and strategies for sustainable development",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "HIPPO • Sustainability",
                lessonText = TextbookBookRepository.unitFullText(
                    "geography_g11",
                    6,
                    "Human pressures drive persistent global ecosystem changes: habitat destruction and fragmentation (creating time-delayed 'extinction debt'), chemical-heavy monoculture agricultural intensification, overexploitation (overfishing, over-logging, over-drafting groundwater aquifers like Ogallala faster than recharge), and invasive alien species (such as water hyacinth *Eichhornia crassipes* on Lake Tana/Rift lakes, *Prosopis juliflora*, and purple loosestrife). In low-income settings, poverty and environmental degradation reinforce each other in a downward spiral until sustainable development balances ecological vitality with human livelihoods.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g11",
                    6,
                    listOf(
                        "Invasion Stages: Introduction → Colonization (fast resource competition) → Naturalization → Dispersal",
                        "Overexploitation Forms: Overfishing (< MSY) • Over-logging (> reforestation) • Over-drafting (> aquifer recharge)",
                        "Extinction Debt = Delayed future species loss triggered by earlier habitat fragmentation",
                    ),
                ),
                workedExamples = listOf(
                    "Water hyacinth (Eichhornia crassipes) mats choke Lake Tana wetlands, blocking sunlight, lowering dissolved oxygen, and disrupting fisheries.",
                    "Agroforestry, clean cookstoves, and off-farm jobs break the poverty–deforestation vicious circle.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11geo_ex_u6_1",
                        question = "Which invasion phase involves an introduced alien species outcompeting natives through rapid growth and efficient resource capture to establish locally?",
                        options = listOf("Colonization", "Dormant quarantine", "Geological subduction", "Extinction remission"),
                        correctOptionIndex = 0,
                        answerExplanation = "After introduction, colonization occurs when the alien species multiplies rapidly and outcompetes native biota for space, light, or nutrients.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u6_2",
                        question = "Which aquatic invader is NOT excluded from (i.e., belongs to) invasive water weeds threatening freshwater ecosystems such as Ethiopian lakes?",
                        options = listOf("Water hyacinth (Eichhornia crassipes)", "Native alpine bamboo", "Highland acacia scrub", "Sub-arctic lichen"),
                        correctOptionIndex = 0,
                        answerExplanation = "Eichhornia crassipes (water hyacinth) is an aggressive floating aquatic invasive species damaging lakes and waterways.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u6_3",
                        question = "What best explains the 'vicious cycle' between poverty and environmental degradation?",
                        options = listOf(
                            "Poverty forces desperate over-harvesting of wood and soils, which degrades land and deepens poverty further",
                            "Higher poverty permanently eliminates soil erosion",
                            "Rich nations cause zero greenhouse emissions",
                            "Environmental destruction raises rural crop yields long-term",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Without alternative energy or livelihoods, poor households depend directly on fragile soils and forests, worsening degradation and future poverty.",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11geo_u6_s1",
                        number = 1,
                        title = "6.1 Habitat Loss, Intensification & Overexploitation",
                        content = "Clearing ecosystems fragments continuous habitats into isolated islands too small for viable wildlife populations (extinction debt). Overfishing beyond maximum sustainable yield, logging faster than regrowth, and pumping aquifers faster than rainfall recharge undermine global carrying capacity.",
                        keyPoints = listOf(
                            "Monoculture intensification raises short-term output per hectare while risking fertilizer eutrophication and biodiversity loss.",
                            "Sustainable agriculture protects pollinators, soil microbes, and watershed buffers simultaneously.",
                        ),
                        formulas = listOf("Sustainable Harvest ≤ Natural Replenishment (MSY)"),
                    ),
                    SubLesson(
                        id = "g11geo_u6_s2",
                        number = 2,
                        title = "6.1.4 Invasive Alien Species",
                        content = "Global shipping, horticulture, and accidental transport spread non-native terrestrial (*Prosopis juliflora*, *Parthenium*) and aquatic (*Eichhornia crassipes*, purple loosestrife) species that lack natural predators and displace native biodiversity.",
                        keyPoints = listOf(
                            "Ecological invasion moves from Introduction → Colonization → Naturalization → Dispersal.",
                            "Mechanical clearing, biological weevils, and watershed nutrient reduction control aquatic invaders.",
                        ),
                        formulas = listOf("Invasive Success = High Reproduction + Absence of Native Predators"),
                    ),
                    SubLesson(
                        id = "g11geo_u6_s3",
                        number = 3,
                        title = "6.2–6.3 Poverty–Environment Nexus & Sustainability",
                        content = "Distinguishing land degradation (declining biological soil productivity) from broader environmental degradation (air/water pollution + habitat collapse) clarifies how sustainable development preserves Earth's diversity while lifting rural incomes.",
                        keyPoints = listOf(
                            "Environmental restoration and poverty reduction must advance together.",
                            "Renewable energy adoption slows fuelwood-driven deforestation immediately.",
                        ),
                        formulas = listOf("Sustainable Development = Economic Equity + Ecological Vitality"),
                    ),
                ),
            ),
            CourseLesson(
                id = "g11geo_u7",
                number = 7,
                unitTitle = "Unit 7 • Geographic Issues & Public Concerns",
                title = "Rapid Population, Desertification, Famine & Digital Divide",
                subtitle = "7.1–7.5 Unemployment, Land Degradation, Recurrent Drought, Deforestation & Tech Gap",
                objectives = listOf(
                    "Connect family size, female education, and economic growth to youth unemployment and underemployment",
                    "Diagnose indicators of land degradation and desertification in arid/semi-arid belts",
                    "Distinguish meteorological drought from famine and identify strategies closing the worldwide digital divide",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Desertification • Divide",
                lessonText = TextbookBookRepository.unitFullText(
                    "geography_g11",
                    7,
                    "Contemporary geographic concerns link demographic strain with environmental and technological inequality. When population growth outpaces job creation, unemployment and underemployment deepen urban slums, food insecurity, and resource depletion. Clearing vegetation and overgrazing in drylands trigger desertification, magnifying the impact of recurrent rainfall droughts into acute famines when early-warning reserves fail. Meanwhile, the worldwide digital divide separates connected regions from under-resourced communities lacking ICT infrastructure, electricity, affordability, and digital know-how.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g11",
                    7,
                    listOf(
                        "Key Terms: Drought (prolonged moisture deficit) ≠ Famine (acute widespread starvation) • Desertification (dryland degradation)",
                        "Environmental Indicators: Soil nutrient loss • Leaf yellowing/soil compaction • Watercourse drying • Freshwater eutrophication",
                        "Digital Divide Drivers: Infrastructure access + Affordability + Education/Know-how",
                    ),
                ),
                workedExamples = listOf(
                    "Investing in human capital (vocational skills + women's education) simultaneously eases youth unemployment and lowers unsustainable fertility.",
                    "Early-warning rainfall monitoring and grain buffers prevent seasonal drought from escalating into famine.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11geo_ex_u7_1",
                        question = "Which observation is NOT an indicator of ongoing environmental degradation?",
                        options = listOf(
                            "Healthy greening of forest leaves, deepening topsoil, and steady perennial stream flow",
                            "Color degradation of soil, water, and plant foliage",
                            "Nutrient depletion in topsoil and eutrophication of lakes",
                            "Drying watercourses, uprooted vegetation, and surface compaction",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Deepening soils, vigorous green foliage, and perennial streams signify ecosystem health rather than degradation.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u7_2",
                        question = "Which statement accurately explains the worldwide digital divide?",
                        options = listOf(
                            "Unequal ICT infrastructure, financial resources, and digital education create gaps between regions and socio-economic groups",
                            "Digital access depends solely on altitude and never on income or education",
                            "Every household worldwide already enjoys identical broadband speeds",
                            "Education and technical know-how play zero role in technology adoption",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Disparities in income, network coverage, electricity, and digital literacy widen productivity gaps across nations.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u7_3",
                        question = "What strategic policy best addresses the challenges of rapid population growth in developing countries?",
                        options = listOf(
                            "Sustained investment in human capital (education, healthcare, job creation, and women's empowerment)",
                            "Cutting school budgets permanently",
                            "Encouraging higher childhood mortality",
                            "Closing rural health centers",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Quality education, health services, and productive employment harness young populations into sustainable growth.",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11geo_u7_s1",
                        number = 1,
                        title = "7.1 Population Pressure, Jobs & Household Welfare",
                        content = "Distinguishing families (kinship ties) from households (shared residence) reveals how smaller, educated households invest higher per-child health and schooling budgets—preventing unemployment, underemployment, and unplanned squatter settlements.",
                        keyPoints = listOf(
                            "Underemployment includes workers stuck in part-time or low-productivity jobs below their training.",
                            "Women's educational attainment strongly correlates with improved child nutrition and slower population growth.",
                        ),
                        formulas = listOf("Human Capital Investment = Health + Education + Job Absorption"),
                    ),
                    SubLesson(
                        id = "g11geo_u7_s2",
                        number = 2,
                        title = "7.2–7.4 Desertification, Drought, Famine & Deforestation",
                        content = "Desertification degrades arid, semi-arid, and dry sub-humid lands through over-cultivation, deforestation, and salinization. While drought is climatic moisture scarcity, famine reflects a socio-economic failure in food distribution, reserves, and conflict peace.",
                        keyPoints = listOf(
                            "Eutrophication turns nutrient-polluted rivers/lakes green and oxygen-depleted.",
                            "Shelterbelts, rainwater harvesting, and reforestation check spreading dryland erosion.",
                        ),
                        formulas = listOf("Drought (Climate Hazard) + Vulnerability → Famine Risk"),
                    ),
                    SubLesson(
                        id = "g11geo_u7_s3",
                        number = 3,
                        title = "7.5 Closing the Worldwide Digital Divide",
                        content = "Modern economies run on digital connectivity; unequal access to computers, mobile broadband, local-language software, and STEM literacy leaves disadvantaged regions behind unless public-private infrastructure and digital schools expand inclusion.",
                        keyPoints = listOf(
                            "Offline educational apps bridge remote classroom gaps even before universal fiber broadband arrives.",
                            "Know-how matters just as much as hardware cost in closing digital inequality.",
                        ),
                        formulas = listOf("Digital Equity = Connectivity + Devices + Digital Literacy"),
                    ),
                ),
            ),
            CourseLesson(
                id = "g11geo_u8",
                number = 8,
                unitTitle = "Unit 8 • Geo-Spatial Info & GIS",
                title = "Topographic Relief Contours, GIS & ArcMap Operations",
                subtitle = "8.1–8.3 Contours & Hachures, Catchment/Drainage Maps & ArcMap Spatial Layers",
                objectives = listOf(
                    "Identify hills, mountain ranges, ridges, plateaus, valleys, spurs, cliffs, and depressions from contour geometry",
                    "Recognize dendritic, trellis, radial, centripetal, and rectangular drainage patterns on contour maps",
                    "Explain the five components of GIS (Hardware, Software, Data, People, Methods) and operate ArcMap Data/Layout views",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "GIS • Contours • ArcMap",
                lessonText = TextbookBookRepository.unitFullText(
                    "geography_g11",
                    8,
                    "Topographic maps quantify 3D terrain relief via hachures (short slope ticks) and contour lines connecting points of equal elevation. Concentric circles depict hills; elongated closed ovals form mountain ranges; downward-bending U/V contours mark spurs; upward-bending V contours indicate river valleys; merged/tight contours reveal cliffs; and inward-ticked circles show depressions. Geographic Information Systems (GIS) integrate five pillars—hardware, software, geospatial data, people, and methods—to capture, analyze, and display layers inside desktop applications such as ArcMap (Data View for spatial analysis with Table of Contents/ArcToolbox, and Layout View for titles, north arrows, and scale bars).",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g11",
                    8,
                    listOf(
                        "Contour Shapes: V pointing higher = Valley • V/U pointing lower = Spur • Ticks inward = Depression • Merged lines = Cliff",
                        "5 GIS Components: Hardware + Software + Data + People + Methods",
                        "ArcMap Views: Data View (add layers, ArcCatalog/ArcToolbox analysis) vs. Layout View (title, legend, north arrow, scale bar)",
                    ),
                ),
                workedExamples = listOf(
                    "A volcanic cone like Mt. Zuqualla displays closely concentric circular contours with rivers flowing outward in a radial drainage pattern.",
                    "Parallel ridges folded along alternating hard and soft rock strata guide streams into a perpendicular trellis drainage network.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11geo_ex_u8_1",
                        question = "On a topographic contour map, how are a river valley and a ridge spur distinguished?",
                        options = listOf(
                            "Valleys have V-shaped contours bending UPWARD toward higher elevations; spurs bend DOWNWARD toward lower ground",
                            "Valleys use inward depression ticks; spurs use dashed blue lines only",
                            "Spurs always merge into a single vertical line whereas valleys form closed squares",
                            "Contour values stay constant across every valley",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Contour Vs point upstream (uphill) along river valleys and project downhill along projecting hillside spurs.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u8_2",
                        question = "On an isolated volcanic peak or dome hill, which drainage pattern typically develops outward in all directions?",
                        options = listOf("Radial drainage pattern", "Centripetal drainage pattern", "Rectangular faulted pattern", "Parallel floodplain pattern"),
                        correctOptionIndex = 0,
                        answerExplanation = "Streams flow outward like wheel spokes down the flanks of conical volcanoes or domes, creating radial drainage.",
                    ),
                    LessonExercise(
                        id = "g11geo_ex_u8_3",
                        question = "Which ArcMap workspace mode is specifically used to arrange map marginal elements (title, scale bar, north arrow, legend) for printing?",
                        options = listOf("Layout View", "Attribute Table Console", "Catalog Metadata Editor", "Coordinate Raw Binary Dump"),
                        correctOptionIndex = 0,
                        answerExplanation = "Data View manages interactive spatial layers and geoprocessing, whereas Layout View composes page elements for publication.",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11geo_u8_s1",
                        number = 1,
                        title = "8.1 Topographic Relief, Contours & Drainage Basins",
                        content = "Hachures indicate slope steepness qualitatively, while contours record quantitative heights above sea level with uniform vertical intervals—allowing exact identification of hills, plateaus, valleys, spurs, cliffs, depressions, catchment watersheds, and stream networks.",
                        keyPoints = listOf(
                            "Contoured depressions add inward-pointing tick marks to distinguish pits from hills.",
                            "Dendritic drainage looks tree-like over uniform rocks; trellis develops along folded ridges.",
                        ),
                        formulas = listOf("Vertical Interval (VI) = Constant elevation difference between adjacent contours"),
                    ),
                    SubLesson(
                        id = "g11geo_u8_s2",
                        number = 2,
                        title = "8.2 GIS Concepts & Five Core Components",
                        content = "GIS combines computer hardware, spatial software, vector (point/polyline/polygon) & raster grid datasets, trained GIS analysts, and analytical workflows to solve urban, watershed, agricultural, and transport planning challenges.",
                        keyPoints = listOf(
                            "Vector models represent wells/schools as points, rivers/roads as polylines, and districts/lakes as polygons.",
                            "GPS field receivers capture real coordinates directly for GIS import.",
                        ),
                        formulas = listOf("Vector Geometries: Point (0D) • Polyline (1D) • Polygon (2D)"),
                    ),
                    SubLesson(
                        id = "g11geo_u8_s3",
                        number = 3,
                        title = "8.3 ArcMap Interface, Data Layers & Cartographic Layout",
                        content = "In ArcMap, users open documents (.mxd), toggle layer visibility in the Table of Contents, inspect datasets via ArcCatalog, run spatial tools in ArcToolbox, and switch to Layout View to add North arrows, legends, scale bars, and neatlines.",
                        keyPoints = listOf(
                            "Layers render top-to-bottom from the Table of Contents drawing order.",
                            "Always include scale, north orientation, and legend before exporting final maps.",
                        ),
                        formulas = listOf("Workflow: Add Data (Data View) → Geoprocess (ArcToolbox) → Design Print Map (Layout View)"),
                    ),
                ),
            ),
        ),
        notes = TextbookBookRepository.buildVerbatimUnitNotes(
            slug = "geography_g11",
            coursePrefix = "g11geo",
            chapterLabelPrefix = "Grade 11 Geography",
            unitTitles = listOf(
                "Formation of the Continents",
                "Climate Classification and Climate Regions of Our World",
                "Natural Resources and Conflicts Over Resources",
                "Global Population Dynamics and Challenges",
                "Geography and Economic Development",
                "Major Global Environmental Changes",
                "Geographic Issues and Public Concerns",
                "Geo-Spatial Information and Data Processing",
            ),
        ) + listOf(
            NoteArticle(
                id = "note_g11geo_u1_u4",
                title = "Units 1–4: Plate Tectonics, Climate Belts, Nile Waters & Population",
                chapter = "Grade 11 Geography • Units 1–4 Summary",
                readTimeMinutes = 11,
                definition = "Physical earth evolution, climate classifications, transboundary resource diplomacy, and population transitions anchor Units 1–4 of Grade 11 Geography.",
                formula = "Köppen A–E | Bereha→Wurch | GFR & Dependency Ratio | NBI & GERD",
                explanation = """
### Unit 1–2: Continents & Global Climate Zones
• Pangaea split into northern Laurasia and southern Gondwanaland; continental crust concentrates north of the Equator while oceans cover ~71%.
• Empirical Köppen maps measurable temperature/rain; Trewartha fuses empirical bands with air-mass genetics; Ethiopia adds altitude zones (Bereha, Kolla, Woina Dega, Dega, Wurch).

### Unit 3: Land & Transboundary Rivers
• Organic manure and contour conservation restore agricultural soils; Africa & Asia suffer heavy pasture/cropland pressure.
• Ethiopia supplies ~85% of Nile water via Abay/Tekeze/Baro; cooperation (NBI, GERD) prevents downstream friction.

### Unit 4: Demographic Transition & Dividend
[EXAM ALERT] Mortality drops sharply in Stage 2 (clean water, vaccines, clinics) BEFORE birth rates fall—creating youthful LDC growth until female education & family planning unlock the demographic dividend!
                """.trimIndent(),
                example = "Age Dependency Ratio = ((Pop <15 + Pop ≥65) / Pop 15–64) × 100% measures economic burden on active workers.",
                keyTakeaways = listOf(
                    "Cross-cutting intrusions are always younger than the horizontal beds they intersect.",
                    "Inga Falls is in Congo Basin; Victoria Falls & ZRA in Zambezi; GERD & NBI in Nile Basin.",
                    "Female schooling has powerful indirect effects in lowering high Total Fertility Rates.",
                ),
            ),
            NoteArticle(
                id = "note_g11geo_u5_u8",
                title = "Units 5–8: Location Theory, Environmental Change, Issues & GIS",
                chapter = "Grade 11 Geography • Units 5–8 Summary",
                readTimeMinutes = 11,
                definition = "Spatial economic models, biodiversity threats, desertification/digital inequality, and contour/ArcMap skills complete Grade 11 Geography.",
                formula = "von Thünen + Weber + Christaller | Invasion Stages | GIS: HW/SW/Data/People/Methods",
                explanation = """
### Unit 5: Location Models & Landlocked Trade
• von Thünen explains agricultural concentric rings; Weber locates minimum-transport factories; Christaller explains hexagonal service hierarchies.
• Sixteen African nations are landlocked, facing high transit premiums alongside intra-African commodity-export barriers.

### Unit 6–7: Environmental Change & Public Concerns
• Overfishing, over-logging, over-drafting, and invasive weeds (water hyacinth) accelerate biodiversity collapse unless poverty-environment spirals are broken.
• Distinguish drought (climatic rain deficit) from famine (acute socio-economic starvation) and recognize digital-divide drivers (access, finance, know-how).

### Unit 8: Topographic Contours & GIS
[EXAM ALERT] Contour Vs point UPWARD into higher ground along valleys and bend DOWNWARD along projecting spurs; closed circles with inward ticks mark depressions!
                """.trimIndent(),
                example = "ArcMap Data View builds vector Point/Polyline/Polygon layers; Layout View formats North arrows, scale bars, and titles.",
                keyTakeaways = listOf(
                    "Invasive progression follows Introduction → Colonization → Naturalization → Dispersal.",
                    "Human capital investment (skills, health, jobs) counters rapid-growth unemployment.",
                    "Five GIS pillars: Hardware, Software, Geospatial Data, People, and Methods.",
                ),
            ),
        ),
        flashcards = listOf(
            FlashcardItem("fc_g11geo_1", "Unit 1 • Dating", "Contrast relative dating with absolute radioactive dating.", "Relative dating orders events (superposition, cross-cutting) without exact years; radiometric dating measures isotope half-lives to assign numerical Ma/Ga ages."),
            FlashcardItem("fc_g11geo_2", "Unit 1 • Supercontinents", "Into which two Mesozoic landmasses did Pangaea first split?", "Northern Laurasia and southern Gondwanaland."),
            FlashcardItem("fc_g11geo_3", "Unit 2 • Classification", "Distinguish Köppen's scheme from Trewartha's climate scheme.", "Köppen is purely empirical (temperature, rainfall, vegetation); Trewartha blends empirical groups (A–F) with genetic air-mass dynamics."),
            FlashcardItem("fc_g11geo_4", "Unit 2 • Ethiopia", "List Ethiopia's five traditional climate belts from lowest to highest elevation.", "Bereha (<500 m), Kolla (500–1500 m), Woina Dega (1500–2300 m), Dega (2300–3300 m), and Wurch (>3300 m)."),
            FlashcardItem("fc_g11geo_5", "Unit 3 • River Basins", "Match Inga Falls, Victoria Falls, and GERD to their river basins.", "Inga Falls → Congo Basin; Victoria Falls / ZRA → Zambezi Basin; GERD / NBI → Nile Basin."),
            FlashcardItem("fc_g11geo_6", "Unit 3 • Soils", "What causes immediate forest depletion, and what practice restores soil nutrients?", "Clearing forest for farmland expansion causes immediate loss; adding animal manure and compost replenishes soil nutrients."),
            FlashcardItem("fc_g11geo_7", "Unit 4 • DTM", "Why does population surge rapidly during Stage 2 of the Demographic Transition?", "Death rates fall sharply from vaccines, clean water, and healthcare while birth rates stay high."),
            FlashcardItem("fc_g11geo_8", "Unit 4 • Policy", "Define the Demographic Dividend.", "Accelerated economic growth triggered when declining fertility swells the productive working-age (15–64) share relative to dependents."),
            FlashcardItem("fc_g11geo_9", "Unit 5 • Location Models", "Match von Thünen, Weber, and Christaller to their geographic models.", "von Thünen → circular agricultural rings; Weber → least-cost industrial triangle; Christaller → hexagonal central place settlements."),
            FlashcardItem("fc_g11geo_10", "Unit 5 • African Trade", "Why do landlocked countries suffer trade disadvantages?", "They incur extra overland freight costs, depend on transit neighbors, and face risk from border closures."),
            FlashcardItem("fc_g11geo_11", "Unit 6 • Ecology", "Define 'extinction debt'.", "Future delayed extinctions of species whose remaining fragmented habitats can no longer support viable populations long-term."),
            FlashcardItem("fc_g11geo_12", "Unit 6 • Invasives", "List the four biological invasion stages.", "Introduction → Colonization → Naturalization → Dispersal (e.g., water hyacinth Eichhornia crassipes)."),
            FlashcardItem("fc_g11geo_13", "Unit 7 • Drylands", "How does desertification differ from drought?", "Drought is a prolonged climatic deficit in rainfall; desertification is lasting land/soil degradation across arid and semi-arid ecosystems."),
            FlashcardItem("fc_g11geo_14", "Unit 7 • Digital Divide", "Name three core drivers creating the worldwide digital divide.", "Unequal ICT infrastructure, financial affordability gaps, and disparities in education/digital know-how."),
            FlashcardItem("fc_g11geo_15", "Unit 8 • Contours", "How do contoured depressions differ visually from hills on a topographic map?", "Depressions feature short tick marks pointing inward toward lower ground along closed contours."),
            FlashcardItem("fc_g11geo_16", "Unit 8 • GIS", "State the five interacting components of a Geographic Information System (GIS).", "Hardware, Software, Data, People, and Methods."),
        ),
        videos = listOf(
            VideoLesson("vid_g11geo_1", 1, "Units 1–4: Tectonics, Köppen Climates, Nile Basin & Demographics", "Structured walkthrough of geological dating, climate classifications, GERD/NBI basins, and DTM calculations.", "17:15", "smart_g11geo_1", 0.0f, false),
            VideoLesson("vid_g11geo_2", 2, "Units 5–8: Location Models, Biodiversity, Contours & ArcMap GIS", "Master von Thünen/Weber/Christaller, invasive species, drought vs famine, contour landforms, and GIS views.", "18:40", "smart_g11geo_2", 0.0f, false),
        ),
    )
}
