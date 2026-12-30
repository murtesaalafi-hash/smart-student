package com.example.data

import com.example.model.*

object ChemistryGrade12Course {

    fun createCourse(): Course = Course(
        id = "course_g12_chem",
        title = "Chemistry",
        subject = "Chemistry",
        levelBadge = "Grade 12 • Natural Sci",
        grade = GradeLevel.GRADE_12,
        description = "Complete 6-unit Grade 12 Natural Science Chemistry course: Solutions & Colligative Properties, Acid-Base Equilibria, Chemical Thermodynamics & Equilibrium, Electrochemistry, Elements in Industry, and Polymers.",
        instructor = "Prof. Hanna Girma",
        durationText = "13h 40m",
        totalLessonsLabel = "6 Units • 36 Lessons",
        rating = 4.8,
        progressPercent = 0,
        isEnrolled = true,
        isFavorite = false,
        isDownloaded = true,
        theme = SubjectTheme.CHEMISTRY,
        stream = AcademicStream.NATURAL_SCIENCE,
        curriculumOrder = 3,
        coverTag = "6 Units • pH & E°cell",
        overviewSummary = "Covers every unit of Grade 12 Chemistry plus Extreme Series ESSLCE summaries: Solutions & Raoult/Colligative Properties, Acid-Base Buffers & Titrations, Thermodynamics & Kc/Kp Equilibrium, Galvanic/Faraday Electrochemistry, Ethiopian & Global Chemical Industries, and Polymers.",
        lessons = listOf(
            CourseLesson(
                id = "g12ch_u1",
                number = 1,
                unitTitle = "Unit 1 • Solutions",
                title = "Mixtures, Solubility, Concentration & Colligative Properties",
                subtitle = "Tyndall Colloids, Lattice/Hydration Enthalpy, Molarity, Molality & ΔTb/ΔTf",
                objectives = listOf(
                    "Distinguish true solutions, colloids (Tyndall effect), and suspensions by particle size",
                    "Interconvert %w/w, ppm, Molarity (M), Molality (m), Normality (N), and mole fraction χ",
                    "Calculate vapor-pressure lowering, ΔTb, ΔTf, and osmotic pressure Π = i M R T",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "ΔTf = i Kf m",
                lessonText = TextbookBookRepository.unitFullText("chemistry_g12", 1, "True solutions are homogeneous mixtures (<1 nm particles, no Tyndall scattering), colloids scatter light via the Tyndall effect (1–1000 nm), and suspensions settle on standing (>1000 nm). Solution enthalpy ΔH_soln = ΔH_lattice + ΔH_hydration determines whether dissolving is endothermic or exothermic following 'like dissolves like'. Concentration is expressed as Molarity M = moles/L_soln, Molality m = moles/kg_solvent, Normality N = M × n_eq, or mole fraction χ. Colligative properties depend strictly on solute particle count (van 't Hoff factor i): vapor pressure lowering (Raoult's Law P = χ_solvent P°), boiling-point elevation ΔTb = i Kb m, freezing-point depression ΔTf = i Kf m, and osmotic pressure Π = i M R T."),
                formulas = TextbookBookRepository.unitFormulas(
                    "chemistry_g12",
                    1,
                    listOf(
                        "Molarity M = n / V(L)   •   Molality m = n / mass_solvent(kg)   •   Normality N = M × eq",
                        "Raoult's Law: ΔP = χ_solute · P°_solvent",
                        "ΔTb = i Kb m   •   ΔTf = i Kf m   •   Osmotic Pressure: Π = i M R T",
                    ),
                ),
                workedExamples = listOf(
                    "Dissolving 1 mol NaCl (i ≈ 2) in 1 kg water (Kf = 1.86 °C/m) lowers freezing point by ΔTf = 2 × 1.86 × 1 = 3.72 °C → −3.72 °C.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ch_ex1",
                        question = "Which 0.1 m aqueous solution exhibits the lowest freezing point?",
                        options = listOf("0.1 m AlCl₃ (i = 4)", "0.1 m CaCl₂ (i = 3)", "0.1 m NaCl (i = 2)", "0.1 m Glucose (i = 1)"),
                        correctOptionIndex = 0,
                        answerExplanation = "ΔTf = i Kf m; 0.1 m AlCl₃ dissociates into 4 ions per formula unit (i = 4), producing the largest freezing-point drop.",
                    ),
                ),
            ),
            // Preserve exact "ch_l2" ID on Acid-Base Equilibria!
            CourseLesson(
                id = "ch_l2",
                number = 2,
                unitTitle = "Unit 2 • Acid-Base Equilibria",
                title = "Brønsted–Lowry, Lewis, Ka/Kb, Buffers & Titrations",
                subtitle = "Common-Ion Effect, Henderson–Hasselbalch, Salt Hydrolysis & Indicators",
                objectives = listOf(
                    "Compare Arrhenius, Brønsted–Lowry (conjugate pairs), and Lewis (electron pair) definitions",
                    "Compute pH/pOH of strong/weak acids & bases using Ka, Kb, Kw = 10⁻¹⁴, and percent ionization",
                    "Calculate buffer pH via Henderson–Hasselbalch and choose titration equivalence indicators",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "pH = -log[H⁺]",
                lessonText = TextbookBookRepository.unitFullText("chemistry_g12", 2, "Acids donate protons (H⁺) and bases accept protons according to Brønsted–Lowry theory, while Lewis acids accept electron pairs and Lewis bases donate electron pairs. Water autoionizes with Kw = [H⁺][OH⁻] = 1.0×10⁻¹⁴ at 25 °C (pH + pOH = 14). Weak acids satisfy Ka = [H⁺][A⁻]/[HA] with Ka × Kb = Kw for conjugate pairs. Buffer solutions—mixtures of a weak acid and its conjugate salt (or weak base + conjugate salt)—resist large pH swings via the common-ion effect and obey Henderson–Hasselbalch: pH = pKa + log([A⁻]/[HA]). Salt hydrolysis makes salts of strong acid + weak base acidic (NH₄Cl), weak acid + strong base basic (CH₃COONa), and strong+strong neutral (NaCl)."),
                formulas = TextbookBookRepository.unitFormulas(
                    "chemistry_g12",
                    2,
                    listOf(
                        "pH = −log₁₀[H⁺]   •   pH + pOH = 14 (25 °C)   •   Ka · Kb = Kw = 10⁻¹⁴",
                        "Henderson–Hasselbalch: pH = pKa + log([A⁻]/[HA])   •   pOH = pKb + log([BH⁺]/[B])",
                        "Titration Dilution/Endpoint: Nₐ Vₐ = N_b V_b",
                    ),
                ),
                workedExamples = listOf(
                    "For 0.01 M HCl (strong acid), [H⁺] = 10⁻² M, so pH = 2. For an equimolar acetic acid/acetate buffer (pKa = 4.76), [A⁻]=[HA] ⇒ pH = 4.76.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ch_ex2",
                        question = "What is the pH of a 0.01 M HCl solution at 25°C?",
                        options = listOf("1", "2", "7", "12"),
                        correctOptionIndex = 1,
                        answerExplanation = "HCl ionizes completely: [H⁺] = 10⁻² M ⇒ pH = −log₁₀(10⁻²) = 2.",
                    ),
                ),
            ),
            // Preserve exact "ch_l1" ID on Chemical Thermodynamics & Equilibrium (needed for equilibrium test anchors!)
            CourseLesson(
                id = "ch_l1",
                number = 3,
                unitTitle = "Unit 3 • Chemical Thermodynamics & Equilibrium",
                title = "Thermochemistry, ΔG Spontaneity & Chemical Equilibrium",
                subtitle = "1st/2nd Laws, Hess's Law, ΔG = ΔH − TΔS, Kc/Kp & Le Chatelier",
                objectives = listOf(
                    "Compute reaction enthalpy ΔH° via Hess's Law and standard enthalpies of formation",
                    "Predict spontaneous reactions from entropy ΔS and Gibbs Free Energy ΔG = ΔH − TΔS",
                    "Write Kc and Kp expressions and predict shifts using Le Chatelier's Principle",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Kc = [C]/[A][B]",
                lessonText = TextbookBookRepository.unitFullText("chemistry_g12", 3, "Thermodynamics distinguishes systems from surroundings: ΔE = q + w, while constant-pressure heat equals enthalpy ΔH = ΣΔH°f(products) − ΣΔH°f(reactants) via Hess's Law. Spontaneity depends on Gibbs Free Energy ΔG = ΔH − TΔS (negative ΔG is spontaneous). Chemical equilibrium occurs in a reversible reaction when the rate of the forward reaction equals the rate of the reverse reaction, so reactant and product concentrations remain constant over time with Kp = Kc (RT)^Δn_gas. According to Le Chatelier's Principle, disturbing concentration, pressure, or temperature causes the system to shift to oppose the change; catalysts accelerate reaching equilibrium without altering Kc."),
                formulas = TextbookBookRepository.unitFormulas(
                    "chemistry_g12",
                    3,
                    listOf(
                        "Gibbs Spontaneity: ΔG = ΔH − T ΔS (ΔG < 0 spontaneous; ΔG = 0 at equilibrium)",
                        "Equilibrium Constant: Kc = ([C]^c [D]^d) / ([A]^a [B]^b)   •   Kp = Kc (RT)^Δn",
                        "Haber Equilibrium: N₂(g) + 3H₂(g) ⇌ 2NH₃(g),  ΔH = −92 kJ/mol",
                    ),
                ),
                workedExamples = listOf(
                    "Increasing pressure on N₂(g) + 3H₂(g) ⇌ 2NH₃(g) shifts chemical equilibrium right toward 2 gas moles of NH₃; lowering temperature favors the exothermic forward direction.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ch_ex3",
                        question = "Does adding a catalyst change the value of the equilibrium constant Kc?",
                        options = listOf("No, Kc depends only on temperature", "Yes, Kc doubles", "Yes, Kc becomes zero", "Only for gases"),
                        correctOptionIndex = 0,
                        answerExplanation = "A catalyst speeds forward and reverse reaction rates equally without altering equilibrium position or Kc.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12ch_u4",
                number = 4,
                unitTitle = "Unit 4 • Electrochemistry",
                title = "Redox Balancing, Galvanic Cells & Faraday Electrolysis",
                subtitle = "Half-Reactions, E°cell = E°cathode − E°anode, Nernst & Industrial Cells",
                objectives = listOf(
                    "Balance oxidation–reduction equations in acidic and basic media",
                    "Calculate standard cell potential E°cell and distinguish Galvanic vs. Electrolytic cells",
                    "Solve quantitative Faraday's Law problems m = (M · I · t) / (n · F)",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "E° = E_c − E_a",
                lessonText = TextbookBookRepository.unitFullText("chemistry_g12", 4, "Oxidation (electron loss) always occurs at the Anode and Reduction (electron gain) at the Cathode ('An Ox, Red Cat'). Galvanic (Voltaic) cells convert spontaneous redox chemistry (E°cell > 0, ΔG° = −nFE° < 0) into electric current with a negative anode and positive cathode, separated by a salt bridge. Electrolytic cells drive non-spontaneous decompositions using external DC power (positive anode, negative cathode)—predicting preferential ion discharge via reduction potentials. Faraday's Laws establish that deposited mass scales directly with total charge Q = I·t: m = (M · I · t) / (n · F) where F = 96,485 C/mol e⁻."),
                formulas = TextbookBookRepository.unitFormulas(
                    "chemistry_g12",
                    4,
                    listOf(
                        "Standard Cell EMF: E°cell = E°reduction(cathode) − E°reduction(anode)",
                        "Free Energy & Nernst: ΔG° = −n F E°cell   •   E = E° − (0.0592/n) log Q",
                        "Faraday's Law: m = (M · I · t) / (n · 96485)",
                    ),
                ),
                workedExamples = listOf(
                    "In a Daniell cell Zn|Zn²⁺||Cu²⁺|Cu: E°cell = +0.34 V − (−0.76 V) = +1.10 V.",
                    "Passing 9.65 A through CuSO₄ for 1000 s deposits m = (63.5 × 9.65 × 1000) / (2 × 96500) ≈ 3.175 g of Cu.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ch_ex4",
                        question = "In ANY electrochemical cell (whether Galvanic or Electrolytic), which half-reaction always occurs at the anode?",
                        options = listOf("Oxidation", "Reduction", "Neutralization", "Polymerization"),
                        correctOptionIndex = 0,
                        answerExplanation = "By definition, the anode is always the electrode where oxidation (loss of electrons) takes place.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12ch_u5",
                number = 5,
                unitTitle = "Unit 5 • Elements in Industry",
                title = "Natural Cycles, Metallurgy & Industrial Chemical Plants",
                subtitle = "C/N/P Cycles, Metal Extraction & Haber/Contact/Ostwald/Solvay Processes",
                objectives = listOf(
                    "Trace the biogeochemical Carbon, Nitrogen, and Phosphorus cycles",
                    "Explain concentration (froth flotation, roasting/calcination) and extraction of Na, Ca, Sn, Pb, Zn, Cr, Si",
                    "Summarize industrial catalysts and feedstocks for NH₃, HNO₃, H₂SO₄, Na₂CO₃, and DAP fertilizer",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Haber & Contact",
                lessonText = TextbookBookRepository.unitFullText("chemistry_g12", 5, "Industry connects natural biogeochemical cycles (C, N, P) with chemical manufacturing. Metallurgy concentrates ores (gravity separation, magnetic separation, froth flotation for sulfides), converts them to oxides by roasting (sulfides + O₂) or calcination (carbonates heated), and reduces/refines metals: active Na and Ca via Downs/fused-chloride electrolysis, Zn/Pb/Sn by carbon reduction, and Cu by electrolytic refining. Key industrial plants include: Haber-Bosch (N₂ + 3H₂ → 2NH₃ over Fe catalyst at 450°C, 200 atm), Ostwald (NH₃ → HNO₃ over Pt-Rh), Contact Process (SO₂ → SO₃ over V₂O₅ → H₂SO₄), Solvay Process (NaCl + CaCO₃ → Na₂CO₃ using NH₃), and Diammonium Phosphate (DAP) fertilizer."),
                formulas = TextbookBookRepository.unitFormulas(
                    "chemistry_g12",
                    5,
                    listOf(
                        "Haber Process: N₂ + 3H₂ ⇌ 2NH₃ (Fe catalyst)   •   Ostwald: 4NH₃ + 5O₂ → 4NO + 6H₂O (Pt-Rh)",
                        "Contact Process: 2SO₂ + O₂ ⇌ 2SO₃ (V₂O₅, 450°C) → H₂S₂O₇ (oleum) → H₂SO₄",
                        "DAP Fertilizer: 2NH₃ + H₃PO₄ → (NH₄)₂HPO₄",
                    ),
                ),
                workedExamples = listOf(
                    "During Contact synthesis, SO₃ is absorbed in 98% H₂SO₄ to form oleum H₂S₂O₇ rather than water directly, avoiding corrosive acid mist.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ch_ex5",
                        question = "Which catalyst accelerates oxidation of SO₂ to SO₃ in the industrial Contact Process for sulfuric acid?",
                        options = listOf("Vanadium(V) oxide (V₂O₅)", "Finely divided iron", "Nickel powder", "Ziegler-Natta catalyst"),
                        correctOptionIndex = 0,
                        answerExplanation = "Vanadium pentoxide (V₂O₅) catalyzes 2SO₂ + O₂ ⇌ 2SO₃ at ~450°C in the Contact Process.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12ch_u6",
                number = 6,
                unitTitle = "Unit 6 • Polymers",
                title = "Addition vs. Condensation Polymers, Elastomers & Biopolymers",
                subtitle = "PE, PP, PVC, Teflon, Nylon-6,6, PET, Vulcanized Rubber & Proteins",
                objectives = listOf(
                    "Classify polymers by source (natural/synthetic), thermal response (thermoplastic/thermoset), and mechanism",
                    "Write monomer-to-polymer repeat units for addition plastics (PE, PP, PVC, PS, PMMA, PTFE)",
                    "Compare condensation polyamides/polyesters (Nylon-6,6, Dacron/PET, Bakelite) and natural polypeptides",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "[–CH₂–CH₂–]ₙ",
                lessonText = TextbookBookRepository.unitFullText("chemistry_g12", 6, "Polymers are macromolecules assembled from repeating monomer units. Addition (chain-growth) polymerization joins unsaturated alkene monomers without losing atoms—producing polyethylene (PE), polypropylene (PP), polyvinyl chloride (PVC), polystyrene (PS), Perspex/PMMA, and Teflon (PTFE). Condensation (step-growth) polymerization links bifunctional monomers while eliminating small molecules such as H₂O or HCl—forming Nylon-6,6 (hexamethylenediamine + adipic acid), Dacron/PET (ethylene glycol + terephthalic acid), and thermoset Bakelite (phenol + formaldehyde). Natural rubber (poly-cis-isoprene) gains elasticity and strength when vulcanized with sulfur cross-links. Biological polymers include polysaccharides (starch/cellulose of α/β-glucose) and proteins built from amino acids via peptide bonds."),
                formulas = TextbookBookRepository.unitFormulas(
                    "chemistry_g12",
                    6,
                    listOf(
                        "Addition: n CH₂=CHX → −(CH₂−CHX)ₙ−  (X = H → PE; Cl → PVC; C₆H₅ → PS)",
                        "Nylon-6,6: H₂N(CH₂)₆NH₂ + HOOC(CH₂)₄COOH → Polyamide + H₂O",
                        "Thermoplastics soften reversibly on heating; Thermosets form rigid 3D cross-links",
                    ),
                ),
                workedExamples = listOf(
                    "Natural polyisoprene becomes vulcanized tire rubber when sulfur forms –S–S– bridges between polymer chains.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ch_ex6",
                        question = "Which pair correctly identifies Nylon-6,6 and polyethylene by polymerization type?",
                        options = listOf(
                            "Nylon-6,6 = Condensation; Polyethylene = Addition",
                            "Both are addition polymers",
                            "Nylon-6,6 = Addition; Polyethylene = Condensation",
                            "Both are thermosetting vulcanized elastomers",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Nylon-6,6 eliminates water between amine and carboxylic acid groups (condensation), whereas ethylene double bonds open directly (addition).",
                    ),
                ),
            ),
        ).map { l ->
            FiveCoursesSubLessonsPart2.supplementFor(l.id)?.let { sup ->
                l.copy(subLessons = sup.subLessons, exercises = l.exercises + sup.extraExercises)
            } ?: l
        },
        notes = TextbookBookRepository.buildVerbatimUnitNotes(
            slug = "chemistry_g12",
            coursePrefix = "g12ch",
            chapterLabelPrefix = "Grade 12 Chemistry",
            unitTitles = listOf(
                "Solutions",
                "Acid-Base Equilibria",
                "Chemical Thermodynamics & Equilibrium",
                "Electrochemistry",
                "Some Elements in Nature and Industry",
                "Polymers",
            ),
        ) + listOf(
            NoteArticle(
                id = "note_g12ch_u1_u3",
                title = "Units 1–3: Solutions, Buffers & Chemical Equilibrium",
                chapter = "Grade 12 Chemistry • Units 1–3",
                readTimeMinutes = 12,
                definition = "Colligative behavior, weak acid/base buffer equilibria, Gibbs spontaneity, and Le Chatelier's Principle form the quantitative heart of Grade 12 Chemistry.",
                formula = "ΔTf = i Kf m | pH = pKa + log([A⁻]/[HA]) | ΔG = ΔH − TΔS | Kp = Kc(RT)^Δn",
                explanation = """
### Unit 1: Concentration & Colligative Check
• Unlike Molarity (M), Molality (m) uses solvent mass in kg and is independent of temperature.
• Non-electrolytes (sugar, urea) have i = 1; NaCl has i ≈ 2; CaCl₂ has i ≈ 3; Al₂(SO₄)₃ has i = 5.

### Unit 2: Buffers & Salt Hydrolysis
• Common-Ion Effect suppresses weak electrolyte ionization when a shared ion salt is added.
• Indicators match the steep equivalence pH: Phenolphthalein (pH 8.2–10) for weak acid + strong base; Methyl orange (pH 3.1–4.4) for strong acid + weak base.

### Unit 3: Le Chatelier & Thermodynamics
[COMPARISON] ΔH < 0 & ΔS > 0: Spontaneous at ALL temperatures. ΔH > 0 & ΔS < 0: Non-spontaneous at ALL temperatures. Same signs: spontaneity depends on temperature T!
                """.trimIndent(),
                example = "Check Δn for N₂ + 3H₂ ⇌ 2NH₃: Δn = 2 − (1+3) = −2, so Kp = Kc(RT)⁻².",
                keyTakeaways = listOf(
                    "Only temperature changes equilibrium constant Kc or Kp.",
                    "Pure solids and pure liquids are omitted from Kc/Kp equilibrium expressions.",
                    "Maximum buffer capacity occurs when [Weak Acid] = [Conjugate Base] (pH = pKa).",
                ),
                isBookmarked = false,
                isRead = false,
            ),
            NoteArticle(
                id = "note_g12ch_u4_u6",
                title = "Units 4–6: Electrochemistry, Industrial Processes & Polymers",
                chapter = "Grade 12 Chemistry • Units 4–6",
                readTimeMinutes = 12,
                definition = "Galvanic & Faraday calculations, Ethiopia-relevant industrial chemistry (Haber, Contact, Ostwald, Solvay), and synthetic/natural polymers complete Grade 12 Chemistry.",
                formula = "E°cell = E°c − E°a | m = MIt/(nF) | 1 F = 96,485 C/mol e⁻",
                explanation = """
### Unit 4: Galvanic vs. Electrolytic Sign Flip
• Always true: Oxidation at Anode, Reduction at Cathode, electrons flow Anode → Cathode externally.
• In Galvanic cells, Anode is (−) and Cathode is (+); in Electrolytic cells, external battery makes Anode (+) and Cathode (−).

### Unit 5: Industrial Chemistry Cheat Sheet
• Haber (NH₃): Fe catalyst; Ostwald (HNO₃): Pt-Rh; Contact (H₂SO₄): V₂O₅; Solvay (Na₂CO₃): recycles NH₃, wastes only CaCl₂.
• Roasting heats sulfide ores WITH air (2ZnS + 3O₂ → 2ZnO + 2SO₂); Calcination heats carbonate ores WITHOUT air (CaCO₃ → CaO + CO₂).

### Unit 6: Polymer Structures
[EXAM ALERT] Thermoplastics (PE, PVC, PS, Nylon) have linear/branched chains and can be remelted; Thermosets (Bakelite, epoxy, melamine) have covalent 3D cross-links and char rather than melt.
                """.trimIndent(),
                example = "1 Faraday (96,485 C) always deposits 1 gram-equivalent mass of any ion (e.g., 108 g Ag⁺, 31.75 g Cu²⁺, or 9 g Al³⁺).",
                keyTakeaways = listOf(
                    "More positive E°reduction identifies the stronger oxidizing agent (reduced at cathode).",
                    "Vulcanization adds sulfur cross-links to improve natural rubber durability.",
                    "Peptide bonds are amide linkages (–CONH–) formed by amino acid condensation.",
                ),
            ),
        ) + ExtremeSeriesNotesNatural.chemistryNotes.map { it.copy(isBookmarked = false, isRead = false) },
        flashcards = listOf(
            FlashcardItem("fc_g12ch_1", "Unit 1 • Solutions", "Why do colligative properties depend on molality (m) rather than molarity (M)?", "Molality relies on temperature-independent solvent mass rather than temperature-varying solution volume."),
            FlashcardItem("fc_g12ch_2", "Unit 2 • Acid-Base", "How does a buffer resist pH change when small acid or base is added?", "The conjugate base neutralizes added H⁺ while the weak acid neutralizes added OH⁻."),
            FlashcardItem("fc_g12ch_3", "Unit 3 • Equilibrium", "Does a catalyst change the equilibrium constant Kc?", "No. It lowers activation energy equally for forward and reverse reactions; only temperature changes Kc."),
            FlashcardItem("fc_g12ch_4", "Unit 4 • Electrochemistry", "State the formula for mass deposited during electrolysis (Faraday's Law).", "m = (M · I · t) / (n · F), where F = 96,485 C/mol e⁻."),
            FlashcardItem("fc_g12ch_5", "Unit 5 • Industry", "Distinguish roasting from calcination in metallurgy.", "Roasting heats sulfide ores in excess air; calcination heats carbonate/hydroxide ores strongly with little or no air."),
            FlashcardItem("fc_g12ch_6", "Unit 6 • Polymers", "Contrast addition polymers (like PVC/PE) with condensation polymers (like Nylon-6,6/PET).", "Addition links unsaturated C=C monomers with zero byproduct; condensation joins bifunctional monomers while eliminating H₂O or HCl."),
        ),
        videos = listOf(
            VideoLesson("vid_g12ch_1", 1, "Units 1–3: Colligative Math, Buffers & Equilibrium Shifts", "Worked ESSLCE drills on ΔTf, Henderson-Hasselbalch buffers, and Kp = Kc(RT)^Δn.", "17:20", "smart_g12ch_1", 0.0f, false),
            VideoLesson("vid_g12ch_2", 2, "Units 4–6: Faraday Electrolysis, Haber/Contact & Polymers", "Visual walkthrough of Galvanic cells, industrial flowcharts, and addition vs condensation polymers.", "18:05", "smart_g12ch_2", 0.0f, false),
        ),
    )
}
