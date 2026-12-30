package com.example.data

import com.example.model.*

object GeographyGrade12Course {

    fun createCourse(): Course = Course(
        id = "course_g12_soc_geo",
        title = "Geography",
        subject = "Geography",
        levelBadge = "Grade 12 • Social Sci",
        grade = GradeLevel.GRADE_12,
        description = "Complete 5-unit Grade 12 Social Science Geography curriculum (FDRE MoE): Geographic Research Methodologies, Map Use & Map Work, Physical Geography of Ethiopia & the Horn, Population Dynamics, and Economic Development.",
        instructor = "Mr. Yohannes Abebe",
        durationText = "11h 50m",
        totalLessonsLabel = "5 Units • 28 Lessons",
        rating = 4.9,
        progressPercent = 0,
        isEnrolled = true,
        isFavorite = false,
        isDownloaded = true,
        theme = SubjectTheme.GEOGRAPHY,
        stream = AcademicStream.SOCIAL_SCIENCE,
        curriculumOrder = 2,
        coverTag = "5 Units • Horn & Research",
        overviewSummary = "Covers all 5 units of the Grade 12 Geography curriculum plus Extreme Series notes: Geographic Field Research, Topographic Map Reading/Scale/Projections, Ethiopia & Horn Geology/Relief/Climate/Drainage, Demographic Dynamics, and Economic Development Trends.",
        lessons = listOf(
            CourseLesson(
                id = "g12geo_u1",
                number = 1,
                unitTitle = "Unit 1 • Research Methodology",
                title = "Geographic Research Approaches, Sampling & Action Research",
                subtitle = "1.1–1.5 Qualitative vs. Quantitative Inquiry & Field Data Design",
                objectives = listOf(
                    "Explain the significance of spatial and human-environment geographic research",
                    "Contrast qualitative (interviews, focus groups) and quantitative (surveys, GIS statistics) approaches",
                    "Design sampling frames and execute school/community geographic action research",
                ),
                durationMinutes = 40,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Field Research",
                lessonText = TextbookBookRepository.unitFullText("geography_g12", 1, "Geographic research investigates spatial patterns ('where') and causal human–environment processes ('why there'). Quantitative research tests measurable variables via structured surveys, censuses, and GIS spatial statistics, while qualitative research explores lived perceptions through open interviews, field observation, and focus groups (mixed-methods combines both). Scientific geographic inquiry progresses sequentially: problem identification → literature review → hypothesis/research questions → sampling (random, stratified, systematic, cluster) → data collection & analysis → actionable conclusions. Action research empowers local communities and students to diagnose and solve immediate environmental challenges such as urban drainage or soil erosion."),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g12",
                    1,
                    listOf(
                        "Research Pipeline: Problem → Literature → Hypothesis → Sampling → Analysis → Action/Report",
                        "Approaches: Quantitative (Numeric/Statistical) vs. Qualitative (Narrative/Descriptive) vs. Mixed",
                    ),
                ),
                workedExamples = listOf(
                    "Studying urban flood risk in Dire Dawa combines quantitative rainfall/elevation GIS maps with qualitative resident interviews.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12geo_ex1",
                        question = "Which research characteristic uniquely distinguishes Geographic research from non-spatial disciplines?",
                        options = listOf(
                            "Explicit analysis of spatial distribution, location, and human-environment interactions",
                            "Exclusive reliance on laboratory test tubes",
                            "Ignoring field observations completely",
                            "Studying only fictional maps",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Geography centers on spatial patterns, place interconnections, and human–environment dynamics.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12geo_u2",
                number = 2,
                unitTitle = "Unit 2 • Map Use & Map Work",
                title = "Marginal Info, Scale/Gradient Math, Projections & Sketch Maps",
                subtitle = "2.1–2.5 Topographic Contours, RF Scale, Intervisibility & Map Projections",
                objectives = listOf(
                    "Distinguish general reference topographic maps from specialized thematic maps",
                    "Convert statement, RF, and linear scales and calculate map area, distance, and slope gradient",
                    "Compare cylindrical (Mercator), conic, and azimuthal map projections and draw sketch maps",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "RF 1:50,000",
                lessonText = TextbookBookRepository.unitFullText("geography_g12", 2, "Maps communicate spatial reality through essential marginal elements: Title, Key/Legend, Scale, North Arrow/Bearing, Grid Coordinates, Date, and Source. Topographic maps depict natural and cultural relief via contour lines (closely spaced = steep; concentric decreasing inward = depression; V-pointing upstream = river valley), whereas thematic maps isolate one variable such as rainfall or population density. Scale converts map measurement to ground reality (Ground Distance = Map Distance × Scale Denominator; Ground Area = Map Area × Denominator²). Because Earth is an oblate spheroid, every flat map projection introduces controlled distortion in area, shape, distance, or direction—Mercator preserves local angles/shapes (conformal) while exaggerating polar areas."),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g12",
                    2,
                    listOf(
                        "Ground Distance = Map Distance × Scale Denominator (1 km = 100,000 cm)",
                        "Ground Area = Map Area × (Scale Denominator / 100,000)² km²",
                        "Gradient = Vertical Interval (ΔH) / Horizontal Equivalent (D)  (express as 1:n or %)",
                    ),
                ),
                workedExamples = listOf(
                    "On a 1:50,000 map (where 1 cm = 0.5 km), a 2 cm × 3 cm farm equals 1 km × 1.5 km = 1.5 km².",
                    "A trail rising 250 m over 2.5 km (2,500 m) has gradient 250/2500 = 1/10 (1:10 or 10%).",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12geo_ex2",
                        question = "On a 1:50,000 topographic map, what ground distance does a straight 6 cm road segment represent?",
                        options = listOf("0.3 km", "3.0 km", "30 km", "50 km"),
                        correctOptionIndex = 1,
                        answerExplanation = "6 cm × 50,000 = 300,000 cm = 3,000 m = 3.0 km.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12geo_u3",
                number = 3,
                unitTitle = "Unit 3 • Ethiopia & the Horn Physical",
                title = "Location, Geology, Landforms, Drainage & Climate Belts",
                subtitle = "3.1–3.5 Rift Valley Tectonics, River Basins & Traditional Altitude Zones",
                objectives = listOf(
                    "Describe Ethiopia's astronomical (3°N–15°N, 33°E–48°E) and relative Horn location and compactness",
                    "Trace Precambrian/Paleozoic/Mesozoic/Cenozoic geology (Trap Lava & Great Rift Valley) and major physiographic divisions",
                    "Analyze drainage basins (Abay, Awash, Tekeze, Wabe Shebelle, Genale) and Bereha-to-Wurch altitude climate belts",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "3°N–15°N • 33°–48°E",
                lessonText = TextbookBookRepository.unitFullText("geography_g12", 3, "Ethiopia (~1.14 million km²) occupies a compact central position in the Horn of Africa (~3°N–15°N, 33°E–48°E), making its climate tropical by latitude yet strongly modified by extreme highland elevation. Cenozoic uplift, Trappean basalt flood volcanism, and Great Rift Valley rifting split the country into three physiographic zones: the Western Highlands & Lowlands (host to Ras Dejen 4,550+ m), the Southeastern Highlands & Lowlands, and the Central Rift Valley corridor (Awash & Rift Lakes). Perennial rivers radiate outward across three main drainage systems: Western/Mediterranean (Abay/Blue Nile, Tekeze, Baro-Akobo—carrying the vast majority of runoff), Indian Ocean (Wabe Shebelle, Genale-Dawa), and Inland Rift (Awash, Omo-Gibe). Altitude governs Ethiopia's five traditional agro-climatic belts: Bereha (<500 m, arid hot), Kolla (500–1500 m), Woina Dega (1500–2300 m temperate highland), Dega (2300–3300 m cool), and Wurch (>3300 m alpine)."),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g12",
                    3,
                    listOf(
                        "Traditional Belts: Bereha (<500 m) • Kolla (500–1500) • Woina Dega (1500–2300) • Dega (2300–3300) • Wurch (>3300 m)",
                        "Drainage: Mediterranean (Abay, Tekeze, Baro) • Indian Ocean (Wabe Shebelle, Genale) • Rift (Awash, Omo)",
                        "Lapse Rate ≈ −6.5 °C per 1,000 m ascent",
                    ),
                ),
                workedExamples = listOf(
                    "Woina Dega (1,500–2,300 m) contains most of Ethiopia's population and cereal/coffee agriculture because rainfall is reliable and malaria risk drops above 1,500–2,000 m.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12geo_ex3",
                        question = "Which traditional Ethiopian agro-climatic belt lies between roughly 1,500 m and 2,300 m elevation and supports the densest highland settlement?",
                        options = listOf("Woina Dega", "Bereha", "Wurch", "Kolla"),
                        correctOptionIndex = 0,
                        answerExplanation = "Woina Dega (sub-tropical/temperate highland, 1,500–2,300 m) offers optimal temperatures and rainfall for settlement and crops.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12geo_u4",
                number = 4,
                unitTitle = "Unit 4 • Population of Ethiopia & Horn",
                title = "Fertility, Mortality, Migration, Pyramids & Urbanization",
                subtitle = "4.1–4.5 Demographic Rates, Dependency Ratio & Spatial Settlement Patterns",
                objectives = listOf(
                    "Calculate CBR, CDR, Natural Increase Rate (NIR), TFR, and Age-Dependency Ratio",
                    "Interpret broad-base youthful population pyramids vs. aging stationary pyramids",
                    "Explain rural-to-urban migration drivers and uneven highland vs. lowland distribution",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "NIR = (CBR−CDR)/10",
                lessonText = TextbookBookRepository.unitFullText("geography_g12", 4, "Demographic change responds to three core processes: Fertility (Crude Birth Rate CBR, Total Fertility Rate TFR), Mortality (Crude Death Rate CDR, Infant Mortality Rate IMR), and Migration (push/pull rural-to-urban and international flows). Natural Increase Rate equals (CBR − CDR)/10 (%). Ethiopia's broad-based triangular population pyramid reflects high youthful fertility and a high Youth Dependency Ratio = [(Pop <15 + Pop ≥65) / Pop 15–64] × 100%, stressing schools and job creation—yet promising a 'demographic dividend' as fertility declines and working-age share grows. Population density concentrates heavily in fertile Woina Dega/Dega highlands (>100–400/km²) compared to arid pastoral lowlands."),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g12",
                    4,
                    listOf(
                        "Natural Increase: NIR (%) = (CBR − CDR) / 10   •   Doubling Time ≈ 70 / Growth Rate(%)",
                        "Dependency Ratio = [(Pop 0–14 + Pop 65+) / Pop 15–64] × 100%",
                        "Sex Ratio = (Males / Females) × 100",
                    ),
                ),
                workedExamples = listOf(
                    "If CBR = 31 per 1,000 and CDR = 6 per 1,000, NIR = (31 − 6)/10 = 2.5% per year ⇒ doubling time ≈ 70 / 2.5 = 28 years.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12geo_ex4",
                        question = "What shape characterizes the population pyramid of a rapidly growing youthful nation like Ethiopia?",
                        options = listOf(
                            "Broad wide base tapering sharply to a narrow apex",
                            "Inverted top-heavy mushroom",
                            "Uniform vertical rectangle",
                            "Pinched bottom narrower than the top",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "High birth rates create a wide base of children (0–14) while shorter historical cohorts narrow rapidly toward old age.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12geo_u5",
                number = 5,
                unitTitle = "Unit 5 • Economic Growth & Development",
                title = "Growth vs. Development, Sector Transitions & Sustainability",
                subtitle = "5.1–5.4 GDP/GNI/HDI Indicators, ADLI, Infrastructure & Green Legacy",
                objectives = listOf(
                    "Contrast narrow quantitative Economic Growth (GDP/GNI) with broad qualitative Development (HDI)",
                    "Evaluate Ethiopian agriculture, agro-processing industrialization, hydropower, and transport corridors",
                    "Connect climate mitigation, watershed conservation, and sustainable development goals",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "GDP vs HDI",
                lessonText = TextbookBookRepository.unitFullText("geography_g12", 5, "Economic growth measures rising real output (GDP and GNI per capita), whereas economic development encompasses broader human well-being tracked by the Human Development Index (HDI): life expectancy at birth, mean/expected years of schooling, and GNI per capita (PPP). Ethiopia's development trajectory has pivoted from smallholder rain-fed agriculture (ADLI) toward value-added manufacturing, industrial parks, geothermal/wind/hydro electrification (including GERD), rail/highway trade corridors, and climate-resilient watershed reforestation (Green Legacy) to ensure sustainable intergenerational growth."),
                formulas = TextbookBookRepository.unitFormulas(
                    "geography_g12",
                    5,
                    listOf(
                        "HDI Three Dimensions: Health (Life Expectancy) + Education (Schooling Years) + Income (GNI/capita PPP)",
                        "Climate Strategy: Mitigation (Cut emissions/reforest) vs. Adaptation (Drought-tolerant crops/irrigation)",
                    ),
                ),
                workedExamples = listOf(
                    "Exporting roasted/packaged Ethiopian coffee rather than raw green beans multiplies value added and foreign exchange resilience.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12geo_ex5",
                        question = "Which three core dimensions compose the UN Human Development Index (HDI)?",
                        options = listOf(
                            "Life expectancy (health), educational attainment, and GNI per capita (PPP)",
                            "Military spending, total land area, and coastline length",
                            "Crude oil output, annual rainfall, and mountain height",
                            "Import tariffs, inflation rate, and highway length",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "HDI evaluates human capability across health (longevity), knowledge (education), and decent standard of living (GNI per capita).",
                    ),
                ),
            ),
        ),
        notes = TextbookBookRepository.buildVerbatimUnitNotes(
            slug = "geography_g12",
            coursePrefix = "g12geo",
            chapterLabelPrefix = "Grade 12 Geography",
            unitTitles = listOf(
                "Major Geological Processes Associated with Plate Tectonics",
                "Climate Change",
                "Management of Conflict Over Resources",
                "Population Policies, Programs and the Environment",
                "Challenges of Economic Development",
            ),
        ) + listOf(
            NoteArticle(
                id = "note_g12geo_u1_u3",
                title = "Units 1–3: Research, Map Math & Ethiopian Physical Geography",
                chapter = "Grade 12 Geography • Units 1–3",
                readTimeMinutes = 11,
                definition = "Master field research designs, map scale/area conversions, Ethiopian Cenozoic Rift geology, river drainage basins, and five agro-climatic belts.",
                formula = "Ground Area = Map Area × (Scale/100,000)² | Gradient = ΔH/D | Bereha→Kolla→Woina Dega→Dega→Wurch",
                explanation = """
### Unit 2: Topographic Map Formula Traps
• Remember LENGTH scales linearly (× Scale), whereas AREA scales SQUARED (× Scale²)! A common ESSLCE error forgets to square the scale factor for area.
• Contours crossing a stream bend in a 'V' pointing UPHILL (upstream).

### Unit 3: Geology & Drainage of Ethiopia
• Precambrian basement rocks hold metallic minerals (gold, tantalite, platinum); Mesozoic Adigrat Sandstone / Antalo Limestone hold fossils & gypsum; Cenozoic Trappean basalts formed the plateaus and Rift Valley.
• Wabe Shebelle flows southeast into Somalia toward the Indian Ocean, often disappearing in sand dunes before the coast during dry seasons; Awash ends inland at Lake Abe in the Afar Rift.
                """.trimIndent(),
                example = "Area Scaling Check: On 1:100,000 (1 cm = 1 km), 1 cm² = 1 km². On 1:50,000 (1 cm = 0.5 km), 1 cm² = 0.25 km²!",
                keyTakeaways = listOf(
                    "Western/Mediterranean rivers (Abay, Tekeze, Baro) carry Ethiopia's largest drainage volume.",
                    "Mercator projection preserves local shape/direction (conformal) but inflates high-latitude areas.",
                ),
                isBookmarked = false,
                isRead = false,
            ),
            NoteArticle(
                id = "note_g12geo_u4_u5",
                title = "Units 4–5: Demographic Transition, Pyramids & Development",
                chapter = "Grade 12 Geography • Units 4–5",
                readTimeMinutes = 10,
                definition = "Demographic rates, dependency burdens, urban migration, and growth vs. HDI sustainability conclude Grade 12 Social Science Geography.",
                formula = "NIR = (CBR−CDR)/10 | Doubling Time ≈ 70/NIR | Dependency = (0–14 + 65+)/(15–64) × 100%",
                explanation = """
### Unit 4: Demographic Indicators & Migration
• Push factors (land fragmentation, drought, underemployment) and Pull factors (education, clinics, non-farm wages) drive rural–urban migration.
• High Total Fertility Rate (TFR) keeps the dependency ratio elevated; educating women and expanding healthcare accelerate demographic transition toward a productive working-age dividend.

### Unit 5: Sustainable Development Indicators
[COMPARISON] Economic Growth = narrow rise in real GDP output; Economic Development = structural transformation raising literacy, health, equity, and environmental sustainability (HDI).
                """.trimIndent(),
                example = "If 42% of a country is aged 0–14, 3% aged 65+, and 55% aged 15–64, Dependency Ratio = (45 / 55) × 100% ≈ 81.8 dependents per 100 workers.",
                keyTakeaways = listOf(
                    "Remember NIR divides (CBR − CDR) by 10 to convert 'per 1,000' into percentage (%).",
                    "GDP can grow rapidly while inequality or environmental degradation persists—hence HDI and green growth metrics.",
                ),
            ),
        ) + ExtremeSeriesNotesSocial.geographyNotes.map { it.copy(isBookmarked = false, isRead = false) },
        flashcards = listOf(
            FlashcardItem("fc_g12geo_1", "Unit 1 • Research", "Contrast quantitative and qualitative geographic research methods.", "Quantitative analyzes numeric surveys/spatial stats; qualitative interprets interviews, field observations, and narratives."),
            FlashcardItem("fc_g12geo_2", "Unit 2 • Map Work", "What is the ground area (in km²) represented by 4 cm² on a 1:50,000 map?", "1 cm = 0.5 km, so 1 cm² = 0.25 km²; thus 4 cm² = 1.0 km²."),
            FlashcardItem("fc_g12geo_3", "Unit 3 • Ethiopia", "Name Ethiopia's three main drainage systems and one major river in each.", "Western/Mediterranean (Abay/Tekeze), Indian Ocean (Wabe Shebelle/Genale), and Inland Rift (Awash/Omo-Gibe)."),
            FlashcardItem("fc_g12geo_4", "Unit 4 • Population", "Write the formula for Natural Increase Rate (NIR %) from CBR and CDR.", "NIR (%) = (CBR − CDR) / 10."),
            FlashcardItem("fc_g12geo_5", "Unit 5 • Development", "How does Human Development Index (HDI) improve upon GDP alone?", "HDI blends health (life expectancy) and education alongside GNI per capita to reflect human well-being."),
        ),
        videos = listOf(
            VideoLesson("vid_g12geo_1", 1, "Units 1–3: Topographic Scale, Gradients & Ethiopian Highlands", "Solved ESSLCE map scale/area drills and Ethiopian geological & climate profile.", "15:45", "smart_g12geo_1", 0.0f, false),
            VideoLesson("vid_g12geo_2", 2, "Units 4–5: Population Pyramids, Dependency Math & Development", "Master demographic calculations and sustainable economic indicators.", "14:50", "smart_g12geo_2", 0.0f, false),
        ),
    )
}
