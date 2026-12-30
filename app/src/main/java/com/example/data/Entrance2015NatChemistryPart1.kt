package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val CHEM_2015_CONTEXT =
    "ESSLCE Hamlie 2015 E.C. (July 2023) — Chemistry (Natural Science) | Subject Code: 05 | Booklet Code: 495"

/**
 * ESSLCE Hamlie 2015 E.C. (July 2023) — Chemistry (Natural Science) Part 1 (Q1 – Q40)
 * Subject Code: 05 | Booklet Code: 495
 */
fun createEntrance2015NatChemistryPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_nat_chem_q01",
        prompt = "1. Which of the following statements describes chemical industries? It is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "a process in which dissolved solute comes out of solution and forms crystals.",
            "a firm that involves usage of raw material to produce desired products by using chemical reactions and refining methods.",
            "an area of chemistry concerned with the speeds, or rates, at which chemical reactions occur.",
            "an expression for the chemical composition of a compound in terms of the symbols of the atoms of the elements involved.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = CHEM_2015_CONTEXT,
        topicTag = "Industrial Chemistry",
        explanation = "Chemical industries convert raw materials (minerals, petroleum, air, water) into useful products using chemical reactions and refining processes.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q02",
        prompt = "2. What will be the product if phosphorus reacts with excess amount of oxygen?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("P₄O₁₀", "P₄O₆", "H₃PO₃", "H₃PO₄"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Non-Metals & Oxides",
        explanation = "Burning phosphorus in excess oxygen produces phosphorus(V) oxide: P₄ + 5 O₂ → P₄O₁₀ (limited O₂ gives P₄O₆).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q03",
        prompt = "3. One of the basic differences between metallic conduction and electrolytic conduction is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The charge carriers in metals are localized electrons while strongly held ions are in electrolytic conduction.",
            "The conduction of electricity is due to the movement of ions in metallic conduction while the flow of mobile electrons in electrolytic conduction.",
            "The conduction of electricity is due to the movement of ions in an electrolytic conduction while the flow of mobile electrons in metallic conduction.",
            "The charge carriers in metals are cations and anions while mobile electrons are in electrolytic conduction.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Electrochemistry & Conduction",
        explanation = "Metallic conduction occurs through delocalized mobile electrons without mass transfer, whereas electrolytic conduction occurs through moving cations and anions in solution or molten salts.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q04",
        prompt = "4. Which one of the following gases is released from combustion of a fuel in an industrial machinery causing global warming?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("NO", "SO₂", "CO", "CO₂"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Environmental Chemistry",
        explanation = "Fossil fuel combustion emits carbon dioxide (CO₂), the principal anthropogenic greenhouse gas driving global warming.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q05",
        prompt = "5. The number of digits to the right of the decimal point denotes:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Conversion factor",
            "Scientific notation",
            "Significant figures",
            "Decimal places",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Measurement & Uncertainty",
        explanation = "Decimal places refer specifically to the count of digits appearing to the right of the decimal point.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q06",
        prompt = "6. The heat change at constant pressure that results when 1 mole of a compound is formed from its elements in their standard states is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "standard reduction potential",
            "standard enthalpy of formation",
            "standard entropy of reaction",
            "standard enthalpy of reaction",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Thermochemistry",
        explanation = "Standard enthalpy of formation (ΔH°_f) is the enthalpy change at constant pressure when 1 mol of a substance forms from its constituent elements in their most stable states at 1 atm and 25°C.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q07",
        prompt = "7. What is a redox reaction? It is a reaction in which",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "atoms or ions of two compounds exchange bonding partners.",
            "an acid and a base neutralize each other.",
            "two insoluble ions in compounds form an insoluble product.",
            "electrons are transferred between species.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Oxidation-Reduction",
        explanation = "Redox reactions involve simultaneous electron loss (oxidation) and electron gain (reduction), i.e., electron transfer between reacting species.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q08",
        prompt = "8. Which one of the following explains how electroplating takes place?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The cations in the electrolyte are supplied either by the added salt or from oxidation of the anode.",
            "Metal is deposited on the anode by reduction of ions in the electrolyte solution.",
            "The electrolyte is an aqueous solution of a salt of the plated metal.",
            "The object to be electroplated, either metal or graphite-coated plastic, constitutes the anode.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Electroplating & Electrolysis",
        explanation = "During electroplating, metal cations from the dissolved salt or oxidized active anode migrate to the cathode (the object to be plated) and are reduced into a thin metallic coating.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q09",
        prompt = "9. How does the equivalent mass of a base is obtained?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "By multiplying its number of equivalent by the number of OH⁻ ions furnished by one formula unit of a base.",
            "By dividing its number of equivalent by the number of OH⁻ ions furnished by one formula unit of a base.",
            "By multiplying its molar mass by the number of OH⁻ ions furnished by one formula unit of a base.",
            "By dividing its molar mass by the number of OH⁻ ions furnished by one formula unit of a base.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Solutions & Equivalents",
        explanation = "Equivalent mass of a base = Molar mass / acidity (number of replaceable OH⁻ ions per formula unit).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q10",
        prompt = "10. Which one of the following reactions would occur spontaneously in an aqueous solution at 25°C? Assume that the initial concentrations of the dissolved species are all 1.0 M.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Cu²⁺(aq) + Fe²⁺(aq) → Cu⁺(aq) + Fe³⁺(aq)",
            "Ca(s) + Cd²⁺(aq) → Ca²⁺(aq) + Cd(s)",
            "2Ag(s) + Ni²⁺(aq) → 2Ag⁺(aq) + Ni(s)",
            "2Br⁻(aq) + Sn²⁺(aq) → Br₂(l) + Sn(s)",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = "Standard Reduction Potentials E° (V):\n" +
            "Sn²⁺(aq) + 2e⁻ → Sn(s) : -0.14 V | Br₂(l) + 2e⁻ → 2Br⁻(aq) : +1.07 V\n" +
            "Ag⁺(aq) + e⁻ → Ag(s) : +0.80 V | Ni²⁺(aq) + 2e⁻ → Ni(s) : -0.25 V\n" +
            "Ca²⁺(aq) + 2e⁻ → Ca(s) : -2.87 V | Cd²⁺(aq) + 2e⁻ → Cd(s) : -0.40 V\n" +
            "Cu²⁺(aq) + e⁻ → Cu⁺(aq) : +0.15 V | Fe³⁺(aq) + e⁻ → Fe²⁺(aq) : +0.77 V",
        topicTag = "Galvanic Cells & Spontaneity",
        explanation = "For Ca(s) + Cd²⁺(aq) → Ca²⁺(aq) + Cd(s), E°_cell = E°_red(Cd²⁺/Cd) - E°_red(Ca²⁺/Ca) = -0.40 - (-2.87) = +2.47 V > 0, so it is spontaneous.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q11",
        prompt = "11. Which one of the following IS TRUE about isotopes?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Isotopes of the same elements contain the same number of neutrons.",
            "Isotopes of an element have the same chemical properties.",
            "Isotopes of an element are atoms that have different number of electrons and protons.",
            "Isotopes of an element are identical in mass number.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Atomic Structure & Isotopes",
        explanation = "Isotopes of an element have identical proton and electron counts (differing only in neutrons), so they share identical chemical properties.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q12",
        prompt = "12. Which one of the following describes the quantum mechanical model?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "An atom is a sphere with a positively charged matter, in which electrons are embedded.",
            "Electrons moved around the nucleus of an atom in circular orbits.",
            "The locations of electrons in an atom are described in terms of probability.",
            "An atom is represented by a solid indestructible sphere.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Quantum Mechanical Model",
        explanation = "The Schrödinger quantum mechanical model represents electrons as matter waves described by orbitals—regions of high probability density (ψ²).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q13",
        prompt = "13. Which one of the following is the diagrammatic representation of ₁₇³⁵Cl?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Diagram A (Shells: 2, 6, 8 — 16 electrons)",
            "Diagram B (Shells: 2, 6, 8 with uneven spacing)",
            "Diagram C (Shells: 2, 8, 8 — 18 electrons)",
            "Diagram D (Shells: 2, 8, 7 — 17 electrons)",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        diagramId = "e2015_nat_chem_q13_bohr",
        topicTag = "Electron Configuration",
        explanation = "Neutral chlorine-35 (Z = 17, A = 35) has 17 protons, 18 neutrons, and 17 electrons arranged by shell as 2, 8, 7 (shown in Diagram D).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q14",
        prompt = "14. Which one of the following is an ionic compound?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("PCl₃", "H₂O₂", "CaCl₂", "CO₂"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Chemical Bonding",
        explanation = "CaCl₂ forms between the alkaline earth metal calcium (Ca²⁺) and non-metal chlorine (Cl⁻) via electron transfer; PCl₃, H₂O₂, and CO₂ are covalent.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q15",
        prompt = "15. An element is located in Group VIIA and 3rd period of the modern periodic table. On the basis of this the element:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "forms an acidic oxide.",
            "has extremely low electron affinity.",
            "generally forms an ion with -2 charges.",
            "has very low ionization energy.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Periodic Table & Properties",
        explanation = "Group VIIA, Period 3 is Chlorine (Cl), a strongly electronegative non-metal with high electron affinity and ionization energy that forms -1 anions and acidic oxides (e.g., Cl₂O₇).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q16",
        prompt = "16. Which one of the following is a colorless, flammable volatile liquid, miscible with non-polar solvents?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Methanol", "Methane", "Benzene", "Ethanol"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Aromatic Hydrocarbons",
        explanation = "Benzene (C₆H₆) is a colorless, volatile, flammable non-polar liquid that mixes freely with non-polar organic solvents.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q17",
        prompt = "17. The IUPAC name of the compound with the following structure is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "4-Ethyl-2, 3-dimethylpentane",
            "2, 3, 4-Trimethylhexane",
            "3, 4, 5-Trimethylhexane",
            "2-Ethyl-3, 4-dimethylpentane",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        diagramId = "e2015_nat_chem_q17_iupac",
        topicTag = "Organic Nomenclature",
        explanation = "Tracing the longest continuous chain through the ethyl group gives a 6-carbon hexane chain with methyl substituents at C2, C3, and C4: 2,3,4-trimethylhexane.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q18",
        prompt = "18. Which one of the following petroleum products is used as a solvent and in dry cleaning?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Paraffin wax", "Diesel oil", "Kerosene", "Petroleum ether"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Petroleum Refining",
        explanation = "Petroleum ether (C5–C7 light distillate fraction) is volatile and non-polar, making it ideal as an organic solvent and dry-cleaning agent.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q19",
        prompt = "19. Which one of the following is NOT TRUE about laboratory preparation of ethylene by dehydration of ethanol?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Combustion of ethylene produces a non-luminous flame.",
            "The collected ethylene gas in the experiment decolorizes alkaline KMnO₄.",
            "The collected ethylene gas in the experiment decolorizes Br₂ in CCl₄.",
            "Concentrated sulphuric acid is used as a dehydrating agent.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Alkenes & Dehydration",
        explanation = "Due to its higher carbon-to-hydrogen ratio, ethylene burns with a luminous, smoky yellow flame—not a non-luminous flame.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q20",
        prompt = "20. Which one of the following is an essential nutrient of plants?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Sodium", "Potassium", "Aluminum", "Lead"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Applied & Soil Chemistry",
        explanation = "Potassium (K), alongside nitrogen (N) and phosphorus (P), is one of the primary macronutrients essential for plant growth.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q21",
        prompt = "21. Which one of the following is TRUE about the electrolysis of a molten hypothetical electrolyte, MX?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Electrons are not transferred from one species to the other.",
            "The overall reaction is redox reaction.",
            "X is produced at the negative electrode.",
            "M is produced at the anode.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Electrolysis",
        explanation = "Electrolysis forces a non-spontaneous redox reaction: cations (M⁺) reduce at the negative cathode and anions (X⁻) oxidize at the positive anode.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q22",
        prompt = "22. During the extraction of an unknown metal, the metallic ore was fused with NaOH in air and then dissolved in water to obtain the soluble unknown metal containing species. Reduction with carbon is followed after the solution is treated with HCl. Finally the obtained oxide is reduced to its metallic form by aluminum. The most probable unknown metal would be",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Cr", "Pb", "Ca", "Zn"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Metallurgy",
        explanation = "Chromite ore undergoes alkaline oxidative fusion to chromate, acidification/reduction to Cr₂O₃, and final aluminothermic reduction (Cr₂O₃ + 2Al → 2Cr + Al₂O₃) to yield chromium (Cr).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q23",
        prompt = "23. Why tin does NOT react with cold water but calcium reacts with cold water quite readily?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Due to its physical state.",
            "Due to the pH of water.",
            "Due to its less reactive nature.",
            "Due to the formation of a thin oxide layer.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Reactivity Series of Metals",
        explanation = "Calcium sits high in the reactivity series (E° = -2.87 V) and displaces hydrogen from cold water, whereas tin (E° = -0.14 V) is much less reactive and only reacts with steam at high temperatures.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q24",
        prompt = "24. Why is vulcanization performed in natural rubber?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "To decrease the number of monomer unit in the natural rubber.",
            "To increase the number of monomer unit in the natural rubber.",
            "To convert the monomer unit in natural rubber into polymer.",
            "To establish cross-links between polymer chain in the natural rubber.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Polymers & Rubber",
        explanation = "Heating natural rubber with sulfur introduces disulfide cross-links between polyisoprene chains, enhancing elasticity, strength, and durability.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q25",
        prompt = "25. Which one of the following explains the determination of the cell potential of Zn-Cu cell using voltmeter?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "A U-tube served as a salt bridge that can be filled with saturated KCl.",
            "After the experiment the mass of zinc is increased.",
            "In the Cu half-cell, Cu metal will be dipped in ZnSO₄ solution.",
            "In the Zn half-cell, Zn metal will be dipped in CuSO₄ solution.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Daniell Cell",
        explanation = "In a Zn–Cu galvanic cell, a U-tube filled with saturated KCl acts as the salt bridge, Zn dips in ZnSO₄ (and loses mass as anode), and Cu dips in CuSO₄.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q26",
        prompt = "26. Which one of the following is the main reason for the large difference in dipole-moment between the triatomic molecules water (H₂O) and carbon dioxide (CO₂)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The presence of multiple bonds in carbon dioxide (CO₂) while single bonds in water.",
            "The bonds in carbon dioxide (CO₂) are directed 180° and bond polarity reinforces each other.",
            "The presence of lone pairs of electrons in water (H₂O) partially reinforces bond polarities.",
            "The higher electronegativity difference among atoms in water (H₂O) than in carbon dioxide (CO₂).",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Molecular Polarity",
        explanation = "CO₂ is linear (180°) so its two equal C=O bond dipoles cancel completely (μ = 0). In H₂O, two lone pairs bend the molecule and reinforce the net dipole moment.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q27",
        prompt = "27. How many non-bonding pairs of electrons are present in the valence shell of the central atom in ClF₃?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3", "2", "1", "0"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Lewis Structures & VSEPR",
        explanation = "Chlorine has 7 valence electrons; 3 form single bonds to F atoms, leaving 4 electrons = 2 lone (non-bonding) pairs.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q28",
        prompt = "28. Which one would be observed in a laboratory activity that is applied on naphthalene?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It shows relatively high melting point.",
            "It is soluble in water.",
            "It is soluble in benzene.",
            "It conducts electricity in molten state.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Covalent Solids & Solubility",
        explanation = "Naphthalene is a non-polar molecular solid with a low melting point (~80°C) that is insoluble in water and non-conducting, but dissolves readily in non-polar benzene.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q29",
        prompt = "29. Which one of the following statements is CORRECT?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In Lewis model, electrons repel one another and a pair of bonding electrons lies far apart as possible.",
            "Valence bond model explains molecular shape from the interaction of atomic orbitals.",
            "Valence bond model simply shows the linkage between atoms and presence of lone pairs.",
            "Lewis model predicts the shapes of molecules based on electron repulsions around a central atom.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Bonding Theories",
        explanation = "Valence bond theory explains covalent bonding and molecular geometry through directional overlap and hybridization of atomic orbitals (electron repulsion geometry belongs to VSEPR).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q30",
        prompt = "30. The energy required to completely separate one mole of a solid ionic compound into gaseous ions is a/an",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Lattice energy", "Bond energy", "Ionization energy", "Activation energy"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Ionic Bonding & Lattice Energy",
        explanation = "Lattice energy measures the strength of ionic solids as the energy required to separate 1 mole of an ionic crystal into isolated gaseous ions.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q31",
        prompt = "31. The rate law for (CH₃)₃C-Br(aq) + H₂O(l) → (CH₃)₃C-OH(aq) + H⁺ + Br⁻(aq) is rate = k[(CH₃)₃C-Br].\nThe accepted mechanism for the reaction is:\nI. (CH₃)₃C-Br(aq) → (CH₃)₃C⁺(aq) + Br⁻(aq) [slow]\nII. (CH₃)₃C⁺(aq) + H₂O(l) → (CH₃)₃C-OH₂⁺(aq) [fast]\nIII. (CH₃)₃C-OH₂⁺(aq) → H⁺ + (CH₃)₃C-OH(aq) [fast]\nWhy DOES NOT H₂O appear in the rate law? Because",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "water exists in the liquid state in the reaction.",
            "water is missing in the rate determining step.",
            "water is a catalyst in the reaction.",
            "water is an intermediate species.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reaction Mechanisms & Kinetics",
        explanation = "The overall rate law depends solely on the species participating in the slowest (rate-determining) step—Step I—in which H₂O does not appear.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q32",
        prompt = "32. Which type of substances has the following general formula? (R₁, R₂ and R₃ hydrocarbon groups.)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Alcohols", "Fatty acids", "Carboxylic acids", "Fats"),
        correctOptionIndex = 3, // D
        marks = 1,
        diagramId = "e2015_nat_chem_q32_fat",
        topicTag = "Biomolecules & Lipids",
        explanation = "The diagram depicts a triglyceride—a triester formed from glycerol and three fatty acid chains (R₁, R₂, R₃)—which is the general formula of fats and oils.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q33",
        prompt = "33. The rate law for this reaction: CO(g) + NO₂(g) → CO₂(g) + NO(g) is rate = k[NO₂]². Which one of the following could be a plausible mechanism for the reaction?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "NO₃(g) + NO(g) → NO₂(g) + NO₂(g) [slow]; NO₂(g) + CO₂(g) → NO₃(g) + CO(g) [fast]",
            "NO₂(g) + NO₂(g) → NO₃(g) + NO(g) [fast]; NO₃(g) + CO(g) → NO₂(g) + CO₂(g) [slow]",
            "NO₂(g) + NO₂(g) → NO₃(g) + NO(g) [slow]; NO₃(g) + CO(g) → NO₂(g) + CO₂(g) [fast]",
            "NO₃(g) + NO(g) → NO₂(g) + NO₂(g) [slow]; NO₃(g) + CO(g) → NO₂(g) + CO₂(g) [fast]",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Reaction Mechanisms",
        explanation = "Option C sums to CO + NO₂ → CO₂ + NO and has a slow bimolecular elementary step between two NO₂ molecules, directly yielding rate = k[NO₂]².",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q34",
        prompt = "34. The speed with which a solute goes into solution is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "rate of dissolution",
            "extent of dissolution",
            "degree of solvation",
            "heat of solution",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Solutions",
        explanation = "The rate of dissolution measures how rapidly a solute dissolves into a solvent under given conditions.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q35",
        prompt = "35. Which one of the following explains how 2 L of 1 M NaOH aqueous stock solution is converted into a 0.25 M NaOH solution?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Evaporating 0.25 L of water from the stock solution",
            "Evaporating 1 L of water from the stock solution",
            "Adding 6 L water to the stock solution",
            "Adding 8 L water to the stock solution",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Dilution Calculations",
        explanation = "Using M₁V₁ = M₂V₂: 1 M × 2 L = 0.25 M × V₂ ⇒ V₂ = 8 L total volume. Thus 8 L - 2 L = 6 L of water must be added.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q36",
        prompt = "36. Which one of the following statements is TRUE about gases?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "When a gas sample is heated at constant pressure, its volume decreases.",
            "The volume of a gas is equal to the volume of its container.",
            "The particles of gases are closely packed together.",
            "The volume of a gas is kept constant as pressure increases.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "States of Matter & Gases",
        explanation = "Because gas molecules have negligible intermolecular forces and move freely, they expand to occupy the entire volume of their container.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q37",
        prompt = "37. Which one of the following mathematical expressions is derived from the combination of Boyle's law, Charles' law and Avogadro's law?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("V ∝ nP / T", "V ∝ P / (nT)", "V ∝ nT / P", "V ∝ T / (nP)"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Ideal Gas Law",
        explanation = "Combining V ∝ 1/P (Boyle), V ∝ T (Charles), and V ∝ n (Avogadro) yields V ∝ nT/P, i.e., PV = nRT.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q38",
        prompt = "38. 180 g of calcium carbonate (CaCO₃) is allowed to react with 156 gram of hydrochloric acid (HCl), according to the following reaction. Which of the following substances is the limiting reagent?\nCaCO₃ + 2HCl → CaCl₂ + CO₂ + H₂O\n(Atomic masses: Ca=40, Cl=35.5, O=16, C=12, H=1)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("H₂O", "CO₂", "HCl", "CaCO₃"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Stoichiometry & Limiting Reactant",
        explanation = "Moles CaCO₃ = 180/100 = 1.80 mol; moles HCl = 156/36.5 = 4.27 mol. Complete consumption of 1.80 mol CaCO₃ requires 3.60 mol HCl (< 4.27 mol), so CaCO₃ is limiting.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q39",
        prompt = "39. Which one of the following isomers differs in the arrangement of carbon atoms in the longest continuous carbon chain?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Cis-trans", "Structural", "Geometric", "Position"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Isomerism",
        explanation = "Chain isomerism (differing carbon skeleton length/branching) is a class of structural isomerism.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q40",
        prompt = "40. Which one of the following methods can be used in the laboratory for the preparation of alkynes?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Dehydrohalogenation of adjacent dihalides with sodium hydroxide.",
            "Hydrogenation of alkenes with a metal catalyst.",
            "Dehydration of alcohols with concentrated sulphuric acid.",
            "Heating of sodium salt of an organic acid with soda lime.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Alkynes Preparation",
        explanation = "Double dehydrohalogenation of vicinal (adjacent) or geminal dihalides using strong base forms a carbon-carbon triple bond (alkyne). The other methods yield alkanes or alkenes.",
    ),
)
