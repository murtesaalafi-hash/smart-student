package com.example.data

import com.example.model.NoteArticle
import com.example.model.NoteCategory

object ExtremeSeriesNotesSocial {

    val mathNotes: List<NoteArticle> = listOf(
        NoteArticle(
            id = "ext_soc_math_1",
            title = "Extreme Series: Linear Programming, Sequences & Financial Math",
            chapter = "Extreme Series • Business & Finite Math (Soc)",
            readTimeMinutes = 11,
            category = NoteCategory.EXTREME_SERIES,
            definition = "High-yield Grade 12 Social Science Math playbook for feasible-region vertex optimization, arithmetic/geometric series sums, compound interest, and annuity formulas.",
            formula = "A = P(1 + r/n)^(nt)   •   S_n (GP) = a(r^n − 1)/(r − 1)   •   S_∞ = a/(1 − r) for |r| < 1",
            explanation = """
### Linear Programming Corner-Point Speed Method
• Four Steps Every Problem Follows: (1) Convert word constraints ("at most" → ≤; "at least" → ≥; non-negativity x, y ≥ 0); (2) Find x- and y-intercepts of each boundary line; (3) Test (0,0) to shade the valid half-plane; (4) Solve intersecting constraint pairs via elimination and plug every corner vertex into objective Z = c₁x + c₂y.
[EXAM ALERT] Always check whether a question asks for the MAXIMUM VALUE of Z OR the COORDINATES (x, y) producing that maximum—Social Math MCQs love mixing both in the four choices!

### Sequences, Annuities & Amortization
[FORMULA] Ordinary Annuity Future Value: FV = R · [((1 + i)^n − 1) / i] where i = (annual rate / compounding periods per year) and n = (years × periods per year). Present Value of Annuity: PV = R · [(1 − (1 + i)^(−n)) / i].
[COMPARISON] Arithmetic Progression (constant difference d: a_n = a₁ + (n − 1)d, S_n = (n/2)(a₁ + a_n)) vs. Geometric Progression (constant ratio r: a_n = a₁·r^(n−1), infinite sum exists ONLY when −1 < r < 1).
            """.trimIndent(),
            example = "Maximize Z = 5x + 4y subject to x + y ≤ 8, x ≤ 5, y ≤ 6, x,y ≥ 0. Vertices: (0,0)→0, (5,0)→25, (5,3)→37, (2,6)→34, (0,6)→24. Maximum Z = 37 at (5,3).",
            keyTakeaways = listOf(
                "Semi-annual compounding halves annual rate r and doubles number of years n; quarterly divides by 4 and multiplies by 4.",
                "Infinite geometric series diverges whenever |r| ≥ 1.",
            ),
            isBookmarked = false,
        ),
        NoteArticle(
            id = "ext_soc_math_2",
            title = "Extreme Series: Statistics, Probability & Calculus Applications",
            chapter = "Extreme Series • Data & Marginal Analysis (Soc)",
            readTimeMinutes = 10,
            category = NoteCategory.EXTREME_SERIES,
            definition = "Entrance shortcuts for variance/standard deviation scaling rules, Bayes & conditional probability, and marginal cost/revenue/profit derivatives.",
            formula = "MR(x) = R'(x)   •   MC(x) = C'(x)   •   Max Profit when MR = MC (P'(x) = 0, P''(x) < 0)",
            explanation = """
### Descriptive Statistics Transformation Laws
• Scaling & Shifting Rule: If every observation x_i becomes y_i = a·x_i + b:
  - Mean, Median, Mode all shift AND scale: μ_y = a·μ_x + b.
  - Standard Deviation & Range scale ONLY by |a| (adding constant b adds ZERO spread!): σ_y = |a|·σ_x, Variance_y = a²·Var_x.
[EXAM ALERT] Skewness Sign Test: Right-skewed (positively skewed) → Mean > Median > Mode; Symmetric → Mean = Median = Mode; Left-skewed → Mean < Median < Mode.

### Probability & Business Calculus
[FORMULA] Conditional & Independence: P(A|B) = P(A ∩ B)/P(B). Two events are independent iff P(A ∩ B) = P(A)·P(B), whereas mutually exclusive events satisfy P(A ∩ B) = 0 (cannot occur together).
• Marginal Business Interpretations: Total Revenue R(x) = p(x)·x. Marginal Revenue MR = R'(x) approximates the extra revenue from selling one more unit; Profit P(x) = R(x) − C(x) is maximized where R'(x) = C'(x).
            """.trimIndent(),
            example = "If a dataset has mean 50 and standard deviation 6, and every score is multiplied by 2 then increased by 5 (y = 2x + 5), the new mean is 2(50) + 5 = 105 and the new SD is 2(6) = 12 (NOT 17!).",
            keyTakeaways = listOf(
                "Adding a constant to all observations changes mean/median/mode but NEVER changes range, IQR, variance, or SD.",
                "Independent events with non-zero probability can NEVER be mutually exclusive.",
            ),
        ),
    )

    val geographyNotes: List<NoteArticle> = listOf(
        NoteArticle(
            id = "ext_soc_geo_1",
            title = "Extreme Series: Climate Change, Köppen Belts & Mapwork Math",
            chapter = "Extreme Series • Climatology & Cartography (Soc)",
            readTimeMinutes = 11,
            category = NoteCategory.EXTREME_SERIES,
            definition = "High-yield Social Geography master sheet covering scale/gradient calculations, Ethiopian agro-ecological belts, Köppen climate codes, and mitigation vs. adaptation distinctions.",
            formula = "Gradient = (ΔElevation in m) / (Ground Distance in m) × 100%   •   Lapse Rate ≈ 0.65°C / 100 m",
            explanation = """
### Map Reading & Agro-Ecological Zones
• Three Scale Conversions: RF 1 : 50,000 means 1 cm on map = 50,000 cm = 500 m = 0.5 km on ground. For AREA, square the linear scale: (1 cm)² = (0.5 km)² = 0.25 km²!
• Vertical Relief Recognition on Contours: Tightly packed contours = steep slope; widely spaced = gentle slope; V-pointing UPSTREAM toward higher ground = river valley; V-pointing DOWNHILL = spur.
• Five Ethiopian Thermal Belts: Bereha (<500 m, arid hot), Qolla (500–1500 m, tropical), Woina Dega (1500–2300/2400 m, subtropical—most populated & agricultural), Dega (2300–3200/3300 m, temperate), Wurch (>3200/3300 m, alpine frost).
[EXAM ALERT] Don't forget to SQUARE linear ground scales when converting map cm² to real km²—this single step prevents the top geography calculation error!

### Climate Science & International Conventions
[COMPARISON] Mitigation (cuts greenhouse emissions at the source: hydro/solar transition, REDD+ reforestation, carbon taxes) vs. Adaptation (manages unavoidable impacts: drought-tolerant seeds, flood levees, early warning systems).
• Key Milestones: UNFCCC Rio Earth Summit (1992), Kyoto Protocol (1997—legally binding Annex I targets), Paris Agreement (2015—hold warming well below 2°C, pursuing 1.5°C).
            """.trimIndent(),
            example = "Two contour points sit 4 cm apart on a 1:50,000 map with elevations 1,800 m and 2,000 m. Ground run = 4 × 500 m = 2,000 m; Rise = 200 m → Gradient = 200/2000 = 10% (or 1 in 10).",
            keyTakeaways = listOf(
                "Contours pointing toward higher elevation ALWAYS indicate a valley/river channel.",
                "Woina Dega (1500–2300 m) concentrates Ethiopia's densest population and staple cereal agriculture.",
            ),
            isBookmarked = false,
        ),
        NoteArticle(
            id = "ext_soc_geo_2",
            title = "Extreme Series: Geographic Research, Population & Development",
            chapter = "Extreme Series • Field Methods & Demography (Soc)",
            readTimeMinutes = 10,
            category = NoteCategory.EXTREME_SERIES,
            definition = "Core Grade 12 Geography conceptual synthesis covering demographic transition stages, dependency ratios, spatial sampling methods, and conflict/resource geopolitics.",
            formula = "CBR − CDR = Natural Increase Rate (%)   •   Dependency Ratio = ((Pop 0–14 + 65+) / Pop 15–64) × 100",
            explanation = """
### Geographic Research Methodology (Grade 12 Unit 7/8 Focus)
• Logical Sequence: Identify Problem & Research Questions → Review Literature → Formulate Testable Hypothesis → Design Sampling (Simple Random, Stratified for heterogeneous zones, Systematic interval, Cluster) → Collect Primary (questionnaires, interviews, GPS observation) & Secondary Data → Analyze (GIS overlays, choropleth/dot maps, correlations) → Policy Report.
[COMPARISON] Probability Sampling (every unit has known non-zero selection odds: simple random, stratified, systematic) vs. Non-Probability Sampling (purposive expert selection, snowball, convenience—cannot generalize statistically without bias).

### Population Pyramids & Geopolitics
• Demographic Transition Model: Stage 1 (high birth & death, slow growth) → Stage 2 (steep CDR drop via medicine, high CBR → population explosion, wide-base pyramid) → Stage 3 (declining CBR via urbanization/education) → Stage 4 (low CBR & CDR, aging/stationary pyramid).
[EXAM ALERT] Youthful wide-base pyramids signal high youth dependency requiring urgent investments in schooling, health, and job creation rather than elder pensions!
            """.trimIndent(),
            example = "If a district has 420k youth (0–14), 500k working adults (15–64), and 30k elders (65+), Total Dependency Ratio = (450k / 500k) × 100 = 90 dependents per 100 workers.",
            keyTakeaways = listOf(
                "Stratified sampling guarantees proportionate coverage across distinct highland, midland, and lowland zones.",
                "Total Fertility Rate (TFR) ~ 2.1 marks replacement-level fertility in Stage 4 countries.",
            ),
        ),
    )

    val historyNotes: List<NoteArticle> = listOf(
        NoteArticle(
            id = "ext_soc_hist_1",
            title = "Extreme Series: 1855–1991 Ethiopian Chronology & Treaty Matrix",
            chapter = "Extreme Series • Master Timeline & Treaties (Soc)",
            readTimeMinutes = 11,
            category = NoteCategory.EXTREME_SERIES,
            definition = "Ultra-condensed comparison of every pivotal Ethiopian battle, treaty, and regime transition from Zemene Mesafint to 1995 tested repeatedly in ESSLCE Social History.",
            formula = "Ayshal 1853 → Meqdela 1868 → Gundet 1875 / Gura 1876 → Adwa 1896 → Anchim 1930 → Addis Liberation 1941 → Revolution 1974 → May 28 1991",
            explanation = """
### Must-Know Treaties & What Each Decided
• Hewett (Adwa) Treaty (June 3, 1884): Britain promised Yohannes IV Massawa access in return for evacuating Egyptian garrisons—yet gave Massawa to Italy in 1885!
• Treaty of Wuchale (May 2, 1889): Article 3 fixed northern borders; bilingual fraud in Article 17 ("may use" Amharic vs. obligatory protectorate Italian) provoked Adwa (March 1, 1896).
• Treaty of Addis Ababa (Oct 26, 1896): Abrogated Wuchale and forced Italy to recognize unconditional Ethiopian independence.
• Tripartite Treaty (Dec 1906): Britain, France, and Italy privately carved Ethiopia into spheres of influence upon Menilek's illness—without Ethiopian consent.
• Algiers Agreement (2000): Ended the 1998–2000 Ethio-Eritrean War and created UNMEE and the EEBC boundary commission.

### Rival Battles & Leaders Pairings
[COMPARISON] Emperor-Making Battles: Ayshal (Jun 1853: Kassa Hailu defeats Ras Ali II, ends Yejju Worashe) | Deresge (Feb 1855: vs Wube → Tewodros II) | Asem (Jul 1871: Kassa Mircha defeats Tekle Giorgis II → Yohannes IV) | Embabo (Jun 1882: Shewa defeats Gojjam) | Metemma (Mar 1889: Yohannes IV killed) | Segele (Oct 1916: vs Ras Mikael) | Anchim (Mar 1930: Teferi defeats Gugsa Wole).
[EXAM ALERT] Don't confuse the 1943 Woyane Rebellion (Tigray under Blatta Haile Mariam Redda) with the 1963–70 Bale Rebellion (Waqo Gutu & Kahin Abdi) or 1968 Gojjam Tax Revolt!
            """.trimIndent(),
            example = "Quick Recall Match: Which agreement immediately preceded Ethiopia's 1953 25-year Kagnew lease with the USA? UN Resolution 390 A (V) federating Eritrea in 1950 (implemented 1952).",
            keyTakeaways = listOf(
                "Gundet (1875) & Gura (1876) halted Egyptian expansion; Dogali (1887) & Adwa (1896) halted Italian conquest.",
                "Lij Iyasu (1911–16) fell in Sept 1916; Zewditu's Diarchy ended at Anchim (March 1930).",
            ),
            isBookmarked = false,
        ),
        NoteArticle(
            id = "ext_soc_hist_2",
            title = "Extreme Series: World Wars, Cold War & Pan-African Milestones",
            chapter = "Extreme Series • Global Geopolitics & Africa (Soc)",
            readTimeMinutes = 10,
            category = NoteCategory.EXTREME_SERIES,
            definition = "Rapid-review reference pairing global European unifications, WWI/WWII diplomacy, Cold War flashpoints, and African liberation leaders without chronological confusion.",
            formula = "Berlin Conf 1884–85 → Versailles 1919 → Munich 1938 → Bandung 1955 → OAU May 1963 → Belavezha Dec 1991",
            explanation = """
### European & Cold War Turning Points
• Unification Architectures: Bismarck defeated Denmark (1864), Austria at Königgrätz (1866), and France (1870–71, Versailles); Cavour allied with Napoleon III (Plombières 1858, Magenta/Solferino 1859) while Garibaldi swept Sicily/Naples (1860).
• World War Turning Dates: June 28, 1914 (Sarajevo) → March 3, 1918 (Brest-Litovsk) → Nov 11, 1918 (Armistice) → Sept 1, 1939 (Poland) → June 22, 1941 (Barbarossa) → Dec 7, 1941 (Pearl Harbor) → June 6, 1944 (D-Day) → Aug 6 & 9, 1945 (Hiroshima & Nagasaki).
• Cold War Counterparts: Marshall Plan (US) ↔ Molotov Plan/COMECON (USSR); NATO (1949) ↔ Warsaw Pact (1955); Containment & Truman Doctrine (1947) ↔ Perestroika & Glasnost (Gorbachev, 1985).

### Decolonization & Pan-African Blocs
[COMPARISON] Casablanca Group (Ghana/Nkrumah, Guinea/Sékou Touré, Egypt/Nasser, Morocco, Mali, Libya, Algeria: immediate federal unity) vs. Monrovia Group (Ethiopia/Haile Selassie, Liberia, Nigeria: gradual economic integration).
• African Anti-Colonial Flashpoints: Gold Coast/Ghana (Nkrumah 1957), Algeria (FLN/Ben Bella 1962), Guinea-Bissau (PAIGC/Cabral 1973–74), Mozambique (FRELIMO/Mondlane & Machel 1975), Angola (MPLA/Neto 1975), Zimbabwe (Mugabe ZANU/Nkomo ZAPU 1980), South Africa (ANC Mandela/Biko 1994).
[EXAM ALERT] Remember that Morocco left the OAU in November 1984 after OAU admitted the Sahrawi Arab Democratic Republic (Western Sahara)—only rejoining the AU decades later in 2017!
            """.trimIndent(),
            example = "Compare 1878 treaties: San Stefano (March 1878) expanded pro-Russian Bulgaria, whereas Congress of Berlin (July 1878) cut Bulgaria back and handed Bosnia-Herzegovina's administration to Austria-Hungary.",
            keyTakeaways = listOf(
                "38th parallel divided Korea; 17th parallel temporarily split Vietnam under the 1954 Geneva Accords.",
                "Nuremberg (1945–46) and Tokyo (1946–48) prosecuted WWII war crimes and crimes against humanity.",
            ),
        ),
    )

    val economicsNotes: List<NoteArticle> = listOf(
        NoteArticle(
            id = "ext_soc_econ_1",
            title = "Extreme Series: GDP Accounting, Multipliers & AD/AS Policy",
            chapter = "Extreme Series • Macroeconomic Equations (Soc)",
            readTimeMinutes = 11,
            category = NoteCategory.EXTREME_SERIES,
            definition = "Must-know Grade 12 Economics formulas for GDP expenditure/income identities, MPC/MPS multipliers, inflation/unemployment tradeoffs, and fiscal-monetary stabilization.",
            formula = "GDP = C + I + G + (X − M)   •   MPC + MPS = 1   •   k_G = 1/(1 − MPC)   •   k_T = −MPC/(1 − MPC)",
            explanation = """
### National Income & Balanced-Budget Rules
• Expenditure vs. GNP: GDP measures final output within domestic borders; GNP = GDP + Net Factor Income from Abroad (NFI). Real GDP adjusts Nominal GDP for inflation: Real GDP = (Nominal GDP / GDP Deflator) × 100.
• Multiplier Rules: Notice the Government Spending Multiplier k_G = 1/MPS is ALWAYS 1 unit larger in magnitude than the Lump-Sum Tax Multiplier k_T = −MPC/MPS. Hence equal ΔG = ΔT produces a **Balanced Budget Multiplier = +1**!
[EXAM ALERT] Exclude intermediate inputs (double counting), second-hand resales, purely financial stock transfers, and government transfer payments (like pensions) from GDP!

### Fiscal vs. Monetary Stabilization Mix
[COMPARISON] Expansionary Policy (Recessionary Gap: Cut taxes, raise G spending, Lower reserve ratio r, Lower discount/policy rate, BUY government bonds via Open Market Operations) vs. Contractionary Policy (Inflationary Gap: Raise taxes, cut G, Raise reserve ratio/interest rates, SELL government bonds).
• AD–AS Shifts: Rising input/oil costs shift Short-Run Aggregate Supply (SRAS) LEFT causing **stagflation** (higher prices + higher unemployment simultaneously).
            """.trimIndent(),
            example = "If MPC = 0.80, then MPS = 0.20, spending multiplier k_G = 1/0.20 = 5, and tax multiplier k_T = −0.80/0.20 = −4. Raising G by 200M ETB lifts equilibrium income by 1,000M ETB.",
            keyTakeaways = listOf(
                "Open Market Purchase INCREASES money supply and lowers interest rates; Open Market Sale SHRINKS reserves.",
                "Balanced Budget Multiplier equals 1 because ΔG = ΔT still expands output by ΔG.",
            ),
            isBookmarked = false,
        ),
        NoteArticle(
            id = "ext_soc_econ_2",
            title = "Extreme Series: Trade Theory, Balance of Payments & Tax Systems",
            chapter = "Extreme Series • International & Public Finance (Soc)",
            readTimeMinutes = 10,
            category = NoteCategory.EXTREME_SERIES,
            definition = "High-score Economics concepts covering Ricardo's comparative advantage, exchange-rate depreciation effects, progressive vs. regressive taxes, and Ethiopian poverty/growth policy.",
            formula = "BoP = Current Account + Capital/Financial Account + Official Reserves = 0   •   Terms of Trade = (P_export / P_import) × 100",
            explanation = """
### Comparative Advantage & Exchange Rates
• Absolute vs. Comparative Advantage: Even if Nation A is more productive in EVERY good (absolute advantage), both nations still gain from trade whenever opportunity costs differ—each specializes where its OPPORTUNITY COST is lower.
• Depreciation Impact: When Birr depreciates (more Birr needed per $1 USD), Ethiopian coffee/textile exports become cheaper abroad (exports rise) while foreign imports become costlier domestically (imports fall), improving the Trade Balance (X − M) if Marshall-Lerner elasticities hold.
[COMPARISON] Progressive Tax (average tax rate rises with income—e.g. Ethiopian income tax brackets) vs. Proportional/Flat Tax (constant % rate) vs. Regressive Tax (takes higher % share of low incomes—e.g. uniform VAT on staple essentials).

### Ethiopian Macroeconomic & Development Priorities
• Structural Bottlenecks: Primary commodity dependence, high-import capital requirements, agricultural rain vulnerability, and inflation expectations.
• Key Instruments: Tax base broadening, digital revenue collection, import substitution alongside value-added agro-processing exports, and infrastructure (power/rail corridors) raising Long-Run Aggregate Supply (LRAS).
[EXAM ALERT] In Comparative Advantage tables, ALWAYS invert productivity if the table gives HOURS PER UNIT instead of UNITS PER HOUR before calculating opportunity cost!
            """.trimIndent(),
            example = "Country X produces 10 wheat or 5 cloth/day (1 cloth costs 2 wheat). Country Y produces 4 wheat or 4 cloth/day (1 cloth costs 1 wheat). Country Y has comparative advantage in cloth (1 < 2), while Country X leads in wheat (0.5 < 1).",
            keyTakeaways = listOf(
                "Check whether trade tables measure OUTPUT per worker or INPUT hours per unit before computing opportunity costs.",
                "Depreciation helps exporters and domestic import-competing producers while raising import costs.",
            ),
        ),
    )

    val englishNotes: List<NoteArticle> = listOf(
        NoteArticle(
            id = "ext_soc_eng_1",
            title = "Extreme Series: Discourse Markers, Rhetoric & Critical Reading",
            chapter = "Extreme Series • Policy Discourse & Comprehension (Soc)",
            readTimeMinutes = 10,
            category = NoteCategory.EXTREME_SERIES,
            definition = "Strategic ESSLCE English playbook for Social Science passages—identifying concession vs. cause-effect transitions, author bias, logical fallacies, and reference pronouns.",
            formula = "Concession: Although/Despite/Nevertheless   •   Result: Consequently/Hence/Therefore   •   Refutation: Conversely/Notwithstanding",
            explanation = """
### Connector & Transition Precision
• Grammatical Pairings Trap: *Although / Even though / Whereas* take a FULL CLAUSE (Subject + Verb); *Despite / In spite of / Owing to / Due to* take a NOUN PHRASE or GERUND (V-ing). Never write *"Despite he studied hard..."*—write *"Despite studying hard..."* or *"Despite the fact that he studied hard..."*.
• Pronoun Antecedent Rule: When a question asks *"What does 'those' / 'the former' / 'such initiatives' refer to in line 14?"*, always inspect the grammatical number (singular/plural) and read the immediately preceding sentence carefully.
[EXAM ALERT] Spot 'Either/Neither' and 'Not only...but also' connectors testing Social Science policy passages: 'Notwithstanding' and 'Albeit' remain favorite distractor options!

### Logical Fallacies & Argument Evaluation
[COMPARISON] Strawman (distorts opponent's view to refute an easier caricature) vs. Ad Hominem (attacks person rather than argument) vs. False Dichotomy (offers only two extreme choices ignoring middle options) vs. Post Hoc (mistakes sequence 'after X' for causation 'caused by X').
            """.trimIndent(),
            example = "Choose the grammatically accurate bridge: '____ strict austerity measures, inflation remained stubbornly elevated.' → 'Despite' (followed by noun phrase 'strict austerity measures', NOT 'Although').",
            keyTakeaways = listOf(
                "Match 'Although/Though' with full Subject+Verb clauses; match 'Despite/In spite of' with noun phrases or -ing forms.",
                "Eliminate reading answers that generalize beyond passage evidence using 'never', 'always', or 'exclusively'.",
            ),
            isBookmarked = false,
        ),
        NoteArticle(
            id = "ext_soc_eng_2",
            title = "Extreme Series: Formal Syntax, Direct/Indirect Speech & Phrasal Verbs",
            chapter = "Extreme Series • Exam Syntax & Dialogue (Soc)",
            readTimeMinutes = 10,
            category = NoteCategory.EXTREME_SERIES,
            definition = "High-accuracy grammar drill covering reported speech tense backshifts, relative clause punctuation, causative verbs, and top 25 ESSLCE phrasal verbs.",
            formula = "Direct Past Simple → Reported Past Perfect (had + V3)   •   Causative: have/get + object + V3 (passive service)",
            explanation = """
### Reported Speech & Causative Traps
• Backshift & Universal Truths: Statements shift backward (*am → was, saw → had seen, will → would, tomorrow → the following day*), EXCEPT permanent scientific facts (*"The Nile flows north"* stays present!). In reported YES/NO questions and WH-questions, drop auxiliary *do/did* and restore **Subject + Verb** order ("He asked where the ministry **was located**", NOT *was located the ministry*).
• Causative Contrast: *have + person + V1* ("We had the economist review the budget") vs. *get + person + TO V1* ("We got the economist to review...") vs. *have/get + thing + V3* ("We had the policy drafted").
[EXAM ALERT] Non-defining relative clauses (with commas) NEVER accept 'that'—always use 'which' for things and 'who/whom' for people!

### High-Frequency ESSLCE Phrasal Verbs & Collocations
[FORMULA] Top Entrance Phrasals: call off (cancel), put off (postpone), put up with (tolerate), look up to (admire), look down on (despise), turn down (reject), bring about (cause), carry out (execute), run out of (exhaust supply), come across (find by chance).
            """.trimIndent(),
            example = "Transform to reported speech: She asked me, 'Did you attend yesterday's summit?' → She asked me whether I had attended the previous day's summit.",
            keyTakeaways = listOf(
                "Reported questions MUST use statement word order (Subject before Verb), never inverted question order.",
                "Never put 'that' inside a comma-separated non-defining relative clause.",
            ),
        ),
    )
}
