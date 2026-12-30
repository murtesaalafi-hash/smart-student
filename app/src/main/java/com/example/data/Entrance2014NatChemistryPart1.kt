package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Chemistry (Natural Science)
 * Subject Code: 05 | Booklet Code: 113 | Scanned Items 7 – 43
 * (Items 1 – 6 were omitted from the source scan; numbering preserves the official booklet.)
 */
fun createEntrance2014NatChemistryPart1(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_chem_q07",
        prompt = "7. What is the difference between reversible and irreversible reactions?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "In reversible reactions, the reaction goes to completion.",
            "In irreversible reactions, there is a mixture of products and reactants.",
            "In reversible reactions, there is equilibrium between reactants and products.",
            "In irreversible reactions, there is equilibrium between reactants and products.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Chemical Equilibrium",
        explanation = "In reversible reactions, forward and reverse processes occur simultaneously until dynamic equilibrium is reached between reactants and products, unlike irreversible reactions that proceed to completion.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q08",
        prompt = "8. Consider the reactions all given below are in gaseous state. For which of the following reactions is Kₚ less than K_c?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "N₂O₄ ⇌ 2NO₂",
            "2SO₂ + O₂ ⇌ 2SO₃",
            "2HI ⇌ H₂ + I₂",
            "N₂ + O₂ ⇌ 2NO",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Chemical Equilibrium",
        explanation = "Kₚ = K_c(RT)^Δn. For Kₚ < K_c, Δn (moles of gaseous products minus gaseous reactants) must be negative. In 2SO₂ + O₂ ⇌ 2SO₃, Δn = 2 - 3 = -1 < 0.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q09",
        prompt = "9. The heating curve shown below shows a substance in the solid, liquid and gas phase. Which segment represents only the liquid phase?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3", "5", "1", "2"),
        correctOptionIndex = 0, // A
        marks = 1,
        diagramId = "e2014_nat_chem_q09_heating",
        topicTag = "States of Matter & Heating Curves",
        explanation = "Segment 1 warms the solid, segment 2 is melting (solid + liquid at 0°C), segment 3 heats solely the liquid phase from 0°C to 100°C, segment 4 is boiling, and segment 5 heats the gas.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q10",
        prompt = "10. The general formula for saturated monocarboxylic acids is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("RCOOH", "RCOR", "RCHO", "ROR"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Organic Chemistry",
        explanation = "Carboxylic acids contain the carboxyl functional group (-COOH), giving saturated monocarboxylic acids the formula RCOOH.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q11",
        prompt = "11. What is enthalpy change? It is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the amount of heat given out or absorbed in a reaction at constant pressure and volume.",
            "the amount of heat absorbed in a reaction.",
            "the amount of heat given out in a reaction.",
            "the amount of heat given out or absorbed in a reaction at constant pressure.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Thermochemistry",
        explanation = "Enthalpy change (ΔH = qₚ) is defined as the heat absorbed or released by a system during a process occurring at constant pressure.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q12",
        prompt = "12. What is oxidation? Oxidation is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the addition of electron(s) to the oxidizing agent.",
            "the reduction of the oxidation state of the oxidizing agent.",
            "the addition of hydrogen to a substance and the removal of oxygen from a substance.",
            "the loss of electrons by a species, accompanied by an increase in oxidation number.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Redox Reactions",
        explanation = "Oxidation is defined as the loss of electrons (OIL) accompanied by an algebraic increase in oxidation number.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q13",
        prompt = "13. What is meant by preferential discharge, if a number of ions are present in a solution? It means that the one which requires",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "highest energy will be liberated first at a given electrode.",
            "highest energy will be liberated last at a given electrode.",
            "least energy will be liberated first at a given electrode.",
            "least energy will be liberated last at a given electrode.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Electrochemistry",
        explanation = "When competing ions migrate to an electrode during electrolysis, the ion requiring the least discharge energy (lowest overpotential/most favorable standard potential) is discharged first.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q14",
        prompt = "14. Faraday's Second Law states:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the amount of a substance consumed or produced at an electrode is directly proportional to the quantity of electricity passing through the solution.",
            "the amount of a substance consumed or produced at an electrode is inversely proportional to the quantity of electricity passing through the solution.",
            "passing the same quantity of electricity through solutions of different electrolytes produces masses of substances that are directly proportional to their molecular masses.",
            "passing the same quantity of electricity through solutions of different electrolytes produces masses of substances that are directly proportional to their equivalent masses.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Electrolysis & Faraday's Laws",
        explanation = "Faraday's second law states that when the same quantity of electric charge passes through different electrolytes, the masses deposited/liberated are proportional to their chemical equivalent masses (molar mass / n).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q15",
        prompt = "15. Which of the following is true about Zn-Cu voltaic cell?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The electrons flow from right to left through the external circuit.",
            "As the cell operates, electrons are continuously generated at the cathode and consumed at the anode.",
            "The anode half-cell consists of Cu electrode dipped into a Cu²⁺ solution.",
            "After the cell runs for several hours, the Zn electrode weighs less.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Galvanic Cells",
        explanation = "In a Zn–Cu galvanic cell, Zn is the anode where oxidation Zn(s) → Zn²⁺(aq) + 2e⁻ dissolves zinc into solution, causing the Zn electrode to lose mass over time.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q16",
        prompt = "16. What is the significance of electron probability distribution? It tells us about",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "finding the electron very close to the nucleus at all times.",
            "the probability of finding an electron is very far away from the nucleus.",
            "the uncertainty to assign fixed path for electrons.",
            "finding the electron in its orbit at a particular time.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Atomic Structure & Quantum Model",
        explanation = "Due to Heisenberg's uncertainty principle, electrons cannot be assigned exact trajectories; orbitals instead describe the probability distribution of finding an electron in space.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q17",
        prompt = "17. Which group in the periodic table contains elements with the valence electron configuration of ns²np¹?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("III", "IV", "I", "II"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Periodic Table & Electron Configuration",
        explanation = "ns²np¹ has 3 valence electrons with the last electron entering the p-subshell, characteristic of Group IIIA (Group 13).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q18",
        prompt = "18. Which of the following is a correct Lewis structure for diazomethane (CH₂N₂)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Structure A: H₂C⁺–N=N⁻ (carbon has only 3 bonds / 6 electrons)",
            "Structure B: H₂C=N⁺=N⁻ (with two lone pairs on terminal nitrogen)",
            "Structure C: H₂C=N(••)–N: (incomplete octet on terminal nitrogen)",
            "Structure D: H₂C⁻–N⁺≡N: (carbon missing lone-pair electrons in drawing)",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        diagramId = "e2014_nat_chem_q18_lewis",
        topicTag = "Chemical Bonding & Lewis Structures",
        explanation = "CH₂N₂ has 4 + 2(1) + 2(5) = 16 valence electrons. In Structure B (H₂C=N⁺=N⁻ with 2 lone pairs on terminal N), every heavy atom satisfies the octet rule and all 16 electrons are explicitly accounted for.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q19",
        prompt = "19. Which of the following is a property of covalent compounds? Covalent compounds",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "are generally insoluble in water.",
            "are crystalline solids at room temperature.",
            "are non-volatile.",
            "have high melting and boiling points.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Chemical Bonding",
        explanation = "Typical molecular covalent compounds have weak intermolecular forces, low melting/boiling points, high volatility, and are generally insoluble in polar solvents like water.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q20",
        prompt = "20. Which of the following is a covalent molecule?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("[NH₄]⁺", "CO₃²⁻", "PCl₅", "NaCl"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Chemical Bonding",
        explanation = "PCl₅ is a neutral covalent molecule formed between nonmetals (phosphorus and chlorine), whereas NaCl is ionic and [NH₄]⁺, CO₃²⁻ are charged polyatomic ions.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q21",
        prompt = "21. What is the concentration of a solution? It is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the amount of solute needed to make a concentrated solution.",
            "number of moles of solute and number of moles of solvent.",
            "the quantity of solute in a given quantity of solution.",
            "the amount of solvent needed to dissolve a solute.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Solutions",
        explanation = "Concentration expresses the amount of solute dissolved in a specified quantity (mass or volume) of solution or solvent.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q22",
        prompt = "22. How many moles of C₁₂H₂₂O₁₁ (sucrose molecular weight = 342.91 g/mol) is needed to prepare 2.0 L of 0.3 M solution?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("0.6", "6.6", "0.15", "0.43"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Molarity",
        explanation = "Moles n = M × V = 0.3 mol/L × 2.0 L = 0.6 moles.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q23",
        prompt = "23. At 75°C, the vapor pressure of pure water is 39 kPa. What is the vapor pressure of a solution obtained by dissolving 34.2 g sucrose in 180 mL of water? (Assume density of water = 1.000 g/mL)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("41.1 kPa", "44.5 kPa", "31.2 kPa", "38.6 kPa"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Colligative Properties & Raoult's Law",
        explanation = "Moles sucrose = 34.2 / 342 = 0.1 mol; moles water = 180 / 18 = 10 mol. X_water = 10 / 10.1 ≈ 0.9901. By Raoult's law, P = X_water P° = (10/10.1) × 39 kPa ≈ 38.6 kPa.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q24",
        prompt = "24. Which of the following statements is NOT true about the colligative properties of electrolytes and non-electrolytes?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The effect of non-electrolytes on colligative properties is very low compared to electrolytes.",
            "The effect of non-electrolytes on colligative properties is the same as those of electrolytes.",
            "The effect of electrolytes on colligative properties is very high compared to non-electrolytes.",
            "The colligative properties of non-electrolytes are not considerably changed.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Colligative Properties",
        explanation = "Electrolytes dissociate into multiple ions (van't Hoff factor i > 1), producing a significantly larger colligative effect per mole of solute than non-electrolytes (i = 1).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q25",
        prompt = "25. For the reaction HC₂O₄⁻(aq) + H₂O(l) ⇌ H₃O⁺ + C₂O₄²⁻, which of the following is a conjugate acid-base pair?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("H₃O⁺ and HC₂O₄⁻", "HC₂O₄⁻ and C₂O₄²⁻", "HC₂O₄⁻ and H₂O", "H₂O and C₂O₄²⁻"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Acids & Bases",
        explanation = "A conjugate acid-base pair differs by a single proton (H⁺). HC₂O₄⁻ donates H⁺ to form its conjugate base C₂O₄²⁻.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q26",
        prompt = "26. What is the purpose of synthetic cryolite in the extraction of aluminum by the Hall's process?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Cryolite increases the melting point of alumina.",
            "Cryolite is used as a catalyst in the extraction of aluminum.",
            "Cryolite increases the purity of the extracted aluminum.",
            "Cryolite reduces the melting point of alumina.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Metallurgy of Aluminum",
        explanation = "Alumina (Al₂O₃) melts above 2000°C; dissolving it in molten cryolite (Na₃AlF₆) lowers the operating melting temperature to ~950°C and increases conductivity.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q27",
        prompt = "27. Which of the following is a chemical property of aluminum?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Aluminum is a good conductor of heat and electricity.",
            "Aluminum has a lower density than any other commercial metal.",
            "Aluminum liberates hydrogen gas from dilute acids like HCl and H₂SO₄.",
            "Aluminum is a grey metal in color.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Chemistry of Metals",
        explanation = "Reaction with dilute acids to produce H₂ gas (2Al + 6H⁺ → 2Al³⁺ + 3H₂) describes chemical reactivity, whereas conductivity, density, and color are physical properties.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q28",
        prompt = "28. How is tanning carried out? In tanning the hides or skins are",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "treated with chromium salts.",
            "treated with dilute hydrochloric acid to remove the lime.",
            "soaked in water for several days.",
            "soaked in lime and water for several days.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Industrial Chemistry",
        explanation = "Modern chrome tanning stabilizes collagen fibers in hides using basic chromium(III) sulfate salts (chromium salts). Soaking, liming, and acid deliming are pre-tanning steps.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q29",
        prompt = "29. How can a project of establishing an industry that consumes coal affect the environment?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Production of high level of lead in the atmosphere",
            "By changing the pH of water",
            "Increment in concentration of nitric oxide",
            "Rise in global temperature",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Environmental Chemistry",
        explanation = "Burning coal releases large quantities of carbon dioxide (CO₂), a major greenhouse gas that drives global warming and rising global temperatures.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q30",
        prompt = "30. Which of the following is a fundamental quantity SI unit?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Pressure", "Length", "Speed", "Force"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Measurements & SI Units",
        explanation = "Length (meter, m) is one of the 7 SI base quantities; speed, force, and pressure are derived quantities.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q31",
        prompt = "31. Which of the following postulates of Dalton's atomic theory was modified by the modern atomic theory?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Atoms are neither created nor destroyed in chemical reactions.",
            "Compounds are formed when atoms of more than one element combine.",
            "Atoms are the smallest particles of all elements.",
            "Atoms are indivisible and indestructible.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Atomic Theory",
        explanation = "Discovery of subatomic particles (electrons, protons, neutrons) and nuclear reactions showed that atoms are divisible and can undergo nuclear transmutation.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q32",
        prompt = "32. Which of the following includes all of the known atomic models?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Bohr Model, the Quantum Mechanical Model, Rutherford Model, Thomson Model, Dalton's Atomic Model",
            "Bohr Model, Thomson Model, Rutherford Model, Dalton's Atomic Model, de Broglie Model",
            "Bohr Model, Quantum Mechanical Model, Dalton's Atomic Model, Valence Bond Model",
            "Bohr Model, the Quantum Mechanical Model, Thomson Model, Rutherford Model",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Atomic Models",
        explanation = "The five historical atomic models are Dalton's solid sphere, Thomson's plum pudding, Rutherford's nuclear, Bohr's planetary shell, and the Quantum Mechanical orbital model.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q33",
        prompt = "33. The electron configuration of Cu (Z = 29) is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("[Kr]4s²3d⁹", "[Ar]4s¹3d¹⁰", "[Ar]4s²3p⁸", "[Ar]4s²4d⁹"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Electron Configuration",
        explanation = "Copper (Z = 29) promotes one 4s electron to achieve a completely filled, lower-energy 3d¹⁰ subshell: [Ar]4s¹3d¹⁰.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q34",
        prompt = "34. What does Mendeleev's Periodic Law state? Properties of elements are periodic functions of their",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("electron configurations.", "atomic radius.", "atomic numbers.", "atomic masses."),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Periodic Law",
        explanation = "Mendeleev's original 1869 periodic law arranged elements by increasing atomic mass (later updated by Moseley to atomic number).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q35",
        prompt = "35. Among the following reactions which one shows a coordinate covalent bond formation?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "H• + •Cl: → H:Cl:",
            "H• + •H → H:H",
            ":N•• + 3H• → NH₃",
            "BF₃ + NH₃ → F₃B:NH₃ (nitrogen donates lone pair to boron)",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        diagramId = "e2014_nat_chem_q35_coord",
        topicTag = "Coordinate Covalent Bonding",
        explanation = "In BF₃ + NH₃ → F₃B–NH₃, ammonia acts as a Lewis base donating both electrons of its lone pair to form the B←N coordinate covalent (dative) bond.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q36",
        prompt = "36. What is the mole ratio of oxygen gas to carbon dioxide gas in the reaction: C₃H₈(g) + 5O₂(g) → 3CO₂(g) + 4H₂O(l)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "2 mole oxygen gas to 3 mole carbon dioxide",
            "7 mole oxygen gas to 5 mole carbon dioxide",
            "10 mole oxygen gas to 6 mole carbon dioxide",
            "5 mole oxygen gas to 3 mole carbon dioxide",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Stoichiometry",
        explanation = "From the balanced stoichiometric coefficients, 5 moles of O₂ produce 3 moles of CO₂ (5 : 3).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q37",
        prompt = "37. Consider the combustion of ethane: 2C₂H₆(g) + 7O₂(g) → 4CO₂(g) + 6H₂O(l). In this reaction:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "water is formed at a rate equal to 2/3 the rate of formation of CO₂.",
            "CO₂ is formed twice as fast as ethane is consumed.",
            "the rate of consumption of ethane is 7 times faster than the rate of consumption of oxygen.",
            "the rate of formation of CO₂ equals the rate of formation of water.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Chemical Kinetics",
        explanation = "From stoichiometry, (1/4)Δ[CO₂]/Δt = -(1/2)Δ[C₂H₆]/Δt, so Δ[CO₂]/Δt = 2(-Δ[C₂H₆]/Δt)—CO₂ forms twice as fast as C₂H₆ is consumed.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q38",
        prompt = "38. Which of the following factors DOES NOT affect the rate of a reaction?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Temperature", "Enthalpy", "Concentration", "Surface area"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Chemical Kinetics",
        explanation = "Reaction rate depends on activation energy, temperature, reactant concentration, surface area, and catalysts—not the overall enthalpy change ΔH.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q39",
        prompt = "39. How does a catalyst increase the rate of a reaction?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "By lowering the activation energy",
            "By changing the equilibrium constant",
            "By forming an intermediate complex (Wait: without changing the pathway)",
            "By increasing the activation energy",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Catalysis",
        explanation = "A catalyst accelerates both forward and reverse reactions by providing an alternative pathway with a lower activation energy barrier.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q40",
        prompt = "40. Which of the following statements correctly describes Boyle's Law?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The volume of a gas at a given temperature is proportional to the square root of the applied pressure.",
            "The volume of a gas at a given temperature is inversely proportional to the square root of the applied pressure.",
            "The volume of a gas at a given temperature is directly proportional to the applied pressure.",
            "The volume of a gas at a given temperature is inversely proportional to the applied pressure.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Gas Laws",
        explanation = "Boyle's Law states that at constant temperature and moles of gas, volume is inversely proportional to pressure (P₁V₁ = P₂V₂).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q41",
        prompt = "41. What are intermolecular forces? They are forces due to the attraction between",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("nuclei and electron pair.", "cations and delocalized electrons.", "molecules.", "cations and anions."),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Intermolecular Forces",
        explanation = "Intermolecular forces (dipole–dipole, hydrogen bonding, dispersion) act between neighboring molecules, unlike intramolecular covalent, ionic, or metallic bonds.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q42",
        prompt = "42. Which of the following belongs to chemical bonding theories?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Molecular orbital theory and kinetic-molecular theory.",
            "Valence bond theory and valence shell electron pair repulsion theory.",
            "Kinetic-molecular theory and valence shell electron pair repulsion theory.",
            "Valence bond theory and molecular orbital theory.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Chemical Bonding Theories",
        explanation = "Valence Bond Theory (VBT) and Molecular Orbital Theory (MOT) are the two quantum-mechanical theories describing how covalent chemical bonds form.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q43",
        prompt = "43. In which of the following molecules is the central atom sp² hybridized?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("SO₂", "CO", "CO₂", "N₂O"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Hybridization",
        explanation = "In SO₂, the central sulfur atom has 2 bonded oxygens and 1 lone pair (3 electron domains), requiring sp² hybridization and a bent geometry.",
    ),
)
