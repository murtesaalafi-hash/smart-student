package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Tikimt 2014/15 (October 2022) — Chemistry (Natural Science)
 * Subject Code: 05 | Booklet Code: 113 | Scanned Items 44 – 80
 */
fun createEntrance2014NatChemistryPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2014_nat_chem_q44",
        prompt = "44. For a reaction: (1/2) A → 2B, the rate of disappearance of 'A' is related to the appearance of 'B' by the expression:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "-Δ[A]/Δt = (1/2) Δ[B]/Δt",
            "-Δ[A]/Δt = (1/4) Δ[B]/Δt",
            "-Δ[A]/Δt = Δ[B]/Δt",
            "-Δ[A]/Δt = 4 Δ[B]/Δt",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Reaction Rates",
        explanation = "Rate = -(1/(1/2)) Δ[A]/Δt = (1/2) Δ[B]/Δt ⇒ -2 Δ[A]/Δt = (1/2) Δ[B]/Δt ⇒ -Δ[A]/Δt = (1/4) Δ[B]/Δt.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q45",
        prompt = "45. The half-life of a reaction is the time taken for the",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "rate constant to decrease by 50% of its initial value.",
            "complete conversion of a reactant into a product.",
            "reactant concentration to decrease by 50% of its initial value.",
            "rate constant to increase by 50% of its initial value.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Chemical Kinetics",
        explanation = "By definition, half-life (t₁/₂) is the time required for the concentration of a reactant to decrease to half (50%) of its initial value.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q46",
        prompt = "46. For the conversion of 3.5 yards into meter using the factor label method (using given booklet conversion values: 1 yard = 3.5 feet; 1 foot = 12 inch; 1 inch = 2.54 cm; 1 m = 100 cm), which of the following is the correct step?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "(3.5 yards/1)(3.5 feet/1 yard)(12 in/1 foot)(1 in/2.54 m)(1 m/100 cm)",
            "(3.5 yards/1)(3.5 feet/1 yard)(1 foot/12 in)(2.54 cm/1 in)(1 m/100 cm)",
            "(3.5 yards/1)(3.5 feet/1 yard)(12 in/1 foot)(2.54 cm/1 in)(1 m/100 cm)",
            "(3.5 yards/1)(1 yard/3.5 feet)(12 in/1 foot)(2.54 cm/1 in)(1 m/100 cm)",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Dimensional Analysis",
        explanation = "In option C, every intermediate unit cancels consecutively: yards → feet → inches → cm → meters.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q47",
        prompt = "47. In the scientific method, a predictive statement that can be tested experimentally is:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("proof.", "hypothesis.", "truth.", "evidence."),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Scientific Method",
        explanation = "A hypothesis is a tentative, testable explanation or prediction that can be evaluated through experimentation.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q48",
        prompt = "48. Which of the following is NOT true about cathode rays? Cathode rays",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "contain particles, which are positively charged.",
            "are common constituents of all matter and their m/e is constant for all gases.",
            "contain particles, which are negatively charged.",
            "travel in straight lines from cathode to the anode.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Discovery of Electron",
        explanation = "Cathode rays consist of streams of negatively charged electrons (not positively charged particles).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q49",
        prompt = "49. Which of the following statements is correct about the energy of a photon?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It is directly related to the intensity of the light.",
            "It is directly proportional to the wave length of the light.",
            "It is directly proportional to the observed frequency of the light.",
            "It is inversely proportional to the observed frequency of the light.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Quantum Theory",
        explanation = "By Planck's equation E = hν, the energy of a single photon is directly proportional to its frequency ν.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q50",
        prompt = "50. Which of the following explains the emission spectra of atoms consisting of a series of fine lines?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The energy of the atoms is continuous with discrete frequencies.",
            "An electron that revolves around the nucleus emits radiation.",
            "An electron can have specific energy values in an atom.",
            "An electron undergoes a transition by energy changes corresponding to photon of specific wavelength.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Atomic Spectra",
        explanation = "Atomic line emission spectra arise when excited electrons drop between quantized energy levels, emitting photons whose specific energies ΔE = hc/λ produce discrete lines.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q51",
        prompt = "51. Which of the following is a polyprotic acid?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("HF", "HNO₃", "HCl", "H₃PO₄"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Acids & Bases",
        explanation = "Phosphoric acid (H₃PO₄) can donate three ionizable protons per molecule (triprotic), whereas HF, HNO₃, and HCl are monoprotic.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q52",
        prompt = "52. Which of the following represents a general property of a base?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Soluble bases release hydronium ion in aqueous solution.",
            "Aqueous solution of bases turns methyl orange into red.",
            "Solutions of strong bases are good conductors of electricity.",
            "Aqueous solution of bases turns blue litmus paper to red.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Acids & Bases",
        explanation = "Strong bases ionize completely into cations and OH⁻ ions in water, making them strong electrolytes that conduct electricity well.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q53",
        prompt = "53. What are salts? Salts are",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "ionic compounds that derive their cations from a base and their anions from an acid.",
            "ionic compounds formed by partial replacement of ionizable hydroxide by metal cations.",
            "ionic compounds formed by complete replacement of ionizable hydrogen by anions of the acid.",
            "ionic compounds that result from the reaction between metal hydroxide and water.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Salts & Neutralization",
        explanation = "In acid-base neutralization, a salt is an ionic compound whose cation comes from the base and whose anion comes from the acid.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q54",
        prompt = "54. The process in which a compound absorbs electrical energy and decomposes into its elements is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("hydrolysis.", "electroplating.", "electrolysis.", "solvolysis."),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Electrochemistry",
        explanation = "Electrolysis uses an external electrical current to drive non-spontaneous chemical decomposition.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q55",
        prompt = "55. Which of the following is true about galvanic cells used in commercial lead storage batteries? In lead storage batteries,",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "half of the galvanic cells are connected in series.",
            "the galvanic cells are made up of PbO₂ of anodes.",
            "galvanic cells are connected in series.",
            "galvanic cells are connected in parallel.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Batteries & Electrochemistry",
        explanation = "A standard 12 V lead-acid automotive battery connects six 2 V lead storage cells in series to sum their voltages (Pb acts as the anode and PbO₂ as the cathode).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q56",
        prompt = "56. The self-ionization of water is H₂O(l) + H₂O(l) ⇌ H₃O⁺(aq) + OH⁻(aq). Which of the following is the correct expression of the ionic product of water?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "K_w = [H₃O⁺][OH⁻]",
            "K_w = [H₃O⁺][OH⁻] / [H₂O]",
            "K_w = K_c [H₂O]²",
            "K_w = K_c [H₂O]",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Ionic Equilibria",
        explanation = "Because pure liquid water has virtually constant activity/concentration absorbed into the equilibrium constant, K_w = [H₃O⁺][OH⁻] = 1.0 × 10⁻¹⁴ at 25°C.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q57",
        prompt = "57. What is the effect of a common ion in an electrolytic solution?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "It decreases the solubility of a solute.",
            "It has no effect on the pH of a solution.",
            "It suppresses the ionization of a weak acid and raises the pH.",
            "It suppresses the ionization of a weak base and lowers the pOH.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Common Ion Effect",
        explanation = "Adding the conjugate base of a weak acid shifts HA ⇌ H⁺ + A⁻ to the left by Le Chatelier's principle, suppressing weak acid ionization, lowering [H⁺], and raising pH.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q58",
        prompt = "58. Sodium carbonate is a basic salt because it is a salt of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "a weak acid and a weak base and the cation of the weak base can be hydrolyzed.",
            "a strong acid and a weak base and the anion of the strong acid can be hydrolyzed.",
            "a strong base and a weak acid and the anion of the weak acid can be hydrolyzed.",
            "a strong base and a strong acid and the anion of the strong acid can be hydrolyzed.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Salt Hydrolysis",
        explanation = "Na₂CO₃ comes from a strong base (NaOH) and a weak acid (H₂CO₃). The carbonate anion (CO₃²⁻) hydrolyzes water to produce OH⁻ ions, making the solution basic.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q59",
        prompt = "59. Which of the following statements is true for an acid-base titration?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "An acid-base titration is a method of quantitative analysis for determining the concentration of an acid or base.",
            "An acid-base titration is a method of qualitative analysis for determining the concentration of an acid or base.",
            "Indicators catalyze an acid-base titration to show the inflection point of the titration curve.",
            "Acid-base titrations cannot be carried out in the absence of indicators.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Volumetric Analysis",
        explanation = "Acid-base titration is a quantitative volumetric technique used to determine an unknown concentration using a standard solution (and can also be tracked via pH meter).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q60",
        prompt = "60. What is the change in internal energy (ΔE) for a reaction, in which the system absorbs 650 J of heat and 125 J of work is done on the system?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("-775 J", "-535 J", "775 J", "535 J"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "First Law of Thermodynamics",
        explanation = "Heat absorbed q = +650 J; work done on system w = +125 J. ΔE = q + w = 650 + 125 = +775 J.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q61",
        prompt = "61. Which statement describes the formation of a covalent bond? In covalent bond electrons are",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "shared between non-metallic atoms.",
            "transferred from non-metallic atoms to metallic atoms.",
            "shared between metallic atoms.",
            "transferred from metallic atoms to non-metallic atoms.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Chemical Bonding",
        explanation = "Covalent bonds form when non-metal atoms share valence electron pairs.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q62",
        prompt = "62. How do the elements of Group IIA form ions?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("By losing 2 electrons", "By gaining 2 electrons", "By gaining one electron", "By losing one electron"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Periodic Table & Ions",
        explanation = "Alkaline earth metals (Group IIA, ns²) lose their 2 valence electrons to achieve a noble-gas octet as M²⁺ cations.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q63",
        prompt = "63. How is hydrogen bonding formed? It is formed when a hydrogen atom is bonded to",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "highly electronegative elements, chlorine, oxygen and nitrogen.",
            "highly electronegative elements, fluorine, oxygen and nitrogen.",
            "highly electronegative elements, fluorine, chlorine and oxygen.",
            "highly electronegative elements, fluorine, oxygen and phosphorus.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Hydrogen Bonding",
        explanation = "Strong hydrogen bonding requires H covalently bonded to one of the three smallest, most electronegative elements: F, O, or N.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q64",
        prompt = "64. Which one of the following forms of energy change occurs from the combustion of carbon in oxygen?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("heat energy", "solar energy", "light energy", "electrical energy"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Thermochemistry",
        explanation = "C(s) + O₂(g) → CO₂(g) is an exothermic combustion reaction that releases thermal (heat) energy.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q65",
        prompt = "65. What is the molar volume of a gas?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The volume of a gas at STP (standard temperature 0°C and pressure 1 kPa), equal to 22.4 L/mol.",
            "The volume of a gas at STP (standard temperature 25°C and pressure 1 kPa), equal to 22.4 L/mol.",
            "The volume of a gas at STP (standard temperature 0°C and pressure 1 atm), equal to 22.4 L/mol.",
            "The volume of a gas at STP (standard temperature 25°C and pressure 1 atm), equal to 22.4 L/mol.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Gas Laws & Molar Volume",
        explanation = "One mole of any ideal gas occupies 22.4 L at STP (0°C = 273.15 K and 1 atm pressure).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q66",
        prompt = "66. Which of the following assumptions of the kinetic molecular theory of gases explains the high compressibility of gases?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Particles are always in random motion.",
            "Different particles have different speeds.",
            "The actual volume of gas molecules is negligible.",
            "There is no force of attraction between gas molecules.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Kinetic Molecular Theory",
        explanation = "Because individual gas molecules occupy negligible volume relative to the empty space separating them, pressure can easily force them closer together.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q67",
        prompt = "67. Consider a bottle containing water, water vapor and air in equilibrium. If the temperature decreases slightly, the amount of water vapor:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "will decrease and the vapor pressure will increase.",
            "will decrease and vapor pressure will decrease.",
            "will increase and vapor pressure will increase.",
            "will increase and the vapor pressure will decrease.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Phase Equilibrium",
        explanation = "Lowering temperature slows evaporation relative to condensation, so both the amount of water vapor and the equilibrium vapor pressure decrease.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q68",
        prompt = "68. Why do water droplets collect on the outside of a glass of water on a hot day?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "There will be a condensation of water vapor on the glass.",
            "There will be a sublimation of water vapor on the outside of a glass.",
            "There is heat exchange between the water in the glass and the surrounding.",
            "Water from the glass starts to vaporize.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Phase Changes",
        explanation = "Warm humid air touching the cold glass surface cools below its dew point, causing water vapor to condense into liquid droplets.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q69",
        prompt = "69. What are hydrocarbons? Compounds that contain",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "benzene rings only.",
            "benzene and its derivatives only.",
            "hydrogen and carbon with no benzene rings.",
            "hydrogen and carbon only.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Organic Chemistry",
        explanation = "Hydrocarbons are organic compounds composed exclusively of carbon and hydrogen atoms.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q70",
        prompt = "70. Which of the following statements is INCORRECT regarding the boiling points of alkanes?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Boiling points of straight chain alkanes is greater than that of branched chain alkanes.",
            "The boiling point of cycloalkanes is higher than that of linear alkanes.",
            "Boiling points increase with stronger Van der Waals forces.",
            "Surface area is the only factor that determines the boiling points of alkanes.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Alkanes & Physical Properties",
        explanation = "Boiling points of alkanes depend on molecular mass (chain length/number of electrons) as well as molecular shape and surface area.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q71",
        prompt = "71. Which of the following statements is NOT correct about minerals and ores?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Minerals are the natural forms in which various metals exist.",
            "Ores are usually used to extract metals economically.",
            "All minerals are ores.",
            "All ores are minerals.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Metallurgy",
        explanation = "All ores are minerals, but only those minerals from which metals can be extracted profitably/economically are classified as ores.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q72",
        prompt = "72. Why is CaCl₂ added to NaCl in a 1 : 1.5 ratio in the Down's cell for the manufacturing of sodium metal?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "CaCl₂ is used to lower the density of the mixture.",
            "CaCl₂ is used as an electrolyte.",
            "CaCl₂ is used as a catalyst.",
            "CaCl₂ is used to lower the melting temperature of NaCl.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Industrial Electrolysis",
        explanation = "Pure NaCl melts at 801°C; mixing CaCl₂ lowers the eutectic melting point to ~600°C, saving energy and preventing sodium vaporization.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q73",
        prompt = "73. Which of the following is NOT a major step in metallurgical processes?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Pretreatment",
            "Extracting the metal and refining",
            "Mining the ore",
            "Concentrating the ore",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Metallurgy",
        explanation = "The principal steps of metallurgy are preliminary treatment/concentrating the ore, extracting (reducing) the metal, and refining it; mining precedes metallurgical processing.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q74",
        prompt = "74. Which monomers are used for the synthesis of Teflon?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Styrene and Phenol", "Tetrafluoroethylene", "Isoprene", "Propylene"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Polymers",
        explanation = "Teflon (PTFE, polytetrafluoroethylene) is formed by addition polymerization of tetrafluoroethylene (CF₂=CF₂).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q75",
        prompt = "75. Which of the following represents the structure of a disaccharide?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Structure A (open-chain 6-carbon aldose Fischer projection)",
            "Structure B (two cyclic pyranose rings joined via a glycosidic oxygen bridge)",
            "Structure C (open-chain D-glucose Fischer projection)",
            "Structure D (single cyclic pyranose monosaccharide ring)",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        diagramId = "e2014_nat_chem_q75_carbs",
        topicTag = "Biomolecules & Carbohydrates",
        explanation = "A disaccharide consists of two monosaccharide sugar rings covalently linked by an O-glycosidic bond (Structure B).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q76",
        prompt = "76. Which of the following carboxylic acids is a solid substance at room temperature?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Nonanoic acid", "Decanoic acid", "Heptanoic acid", "Octanoic acid"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Carboxylic Acids",
        explanation = "Saturated unbranched carboxylic acids with 10 or more carbon atoms—starting with decanoic acid (C₁₀, mp ≈ 31.6°C)—are solids at room temperature (25°C), while C₁–C₉ are liquids.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q77",
        prompt = "77. What is the IUPAC name of an ester having the molecular formula C₆H₁₂O₂?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Ethyl butyrate", "Pentyl butyrate", "Ethyl butanoate", "Methyl butyrate"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Esters & IUPAC Nomenclature",
        explanation = "An ester with 6 carbons has ethyl (2C) + butanoate (4C) = ethyl butanoate (CH₃CH₂CH₂COOCH₂CH₃, C₆H₁₂O₂). 'Ethyl butyrate' is a common name rather than systematic IUPAC.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q78",
        prompt = "78. What is the formula of pentanoic acid?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("CH₃(CH₂)₂COOH", "CH₃(CH₂)₅COOH", "CH₃(CH₂)₄COOH", "CH₃(CH₂)₃COOH"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Carboxylic Acids",
        explanation = "Pentanoic acid has 5 carbons in total: CH₃–(CH₂)₃–COOH (1 + 3 + 1 = 5 carbons).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q79",
        prompt = "79. What is the rate of dissolution? It is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the rate at which a solid dissociates.",
            "the speed at which a solid sublimes.",
            "the rate at which a solid turns to liquid.",
            "the speed at which a solid substrate goes into solution.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Solutions",
        explanation = "Rate of dissolution measures how rapidly a solid solute dissolves into a solvent to form a solution.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q80",
        prompt = "80. Which one of the following is correctly stated regarding solubility as an equilibrium process?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Supersaturated solution is a solution that contains more than the equilibrium amount of dissolved solute.",
            "Supersaturated solution is more stable than saturated solution.",
            "Unsaturated solution is a solution that is in equilibrium with respect to a given dissolved substance.",
            "Saturated solution is a solution in which more of the solute can be dissolved.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Solubility & Equilibria",
        explanation = "A supersaturated solution holds more dissolved solute than a saturated equilibrium solution at the same temperature and is metastable.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q81",
        prompt = "81. Which salt forms an acidic aqueous solution upon hydrolysis at 25°C?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("CH₃COONa", "NH₄Cl", "NaNO₃", "K₂CO₃"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Salt Hydrolysis",
        explanation = "NH₄Cl is formed from a weak base (NH₃) and a strong acid (HCl); NH₄⁺ donates a proton to water, making the solution acidic.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q82",
        prompt = "82. What is the oxidation number of chromium in the dichromate ion (Cr₂O₇²⁻)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("+3", "+5", "+6", "+7"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Redox & Oxidation Numbers",
        explanation = "Let oxidation state of Cr be x: 2x + 7(−2) = −2, so 2x = +12 and x = +6.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q83",
        prompt = "83. In a galvanic cell represented by Zn(s) | Zn²⁺(1 M) || Cu²⁺(1 M) | Cu(s), which species undergoes reduction?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Zn(s)", "Zn²⁺(aq)", "Cu²⁺(aq)", "Cu(s)"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Galvanic Cells",
        explanation = "The right-hand half-cell in standard cell notation is the cathode where Cu²⁺(aq) gains two electrons to be reduced to Cu(s).",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q84",
        prompt = "84. According to Raoult's law, adding a non-volatile solute to a pure solvent causes the vapor pressure of the solvent to:",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Increase above the pure solvent vapor pressure",
            "Decrease in proportion to the mole fraction of solute",
            "Remain completely unchanged regardless of concentration",
            "Equal zero at all temperatures below boiling",
        ),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Colligative Properties",
        explanation = "Raoult's law states P_solvent = X_solvent × P°_solvent, so lowering X_solvent decreases the vapor pressure proportionally.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q85",
        prompt = "85. Which quantum number determines the three-dimensional orientation of an atomic orbital in space?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Principal quantum number (n)", "Azimuthal quantum number (l)", "Magnetic quantum number (mₗ)", "Spin quantum number (mₛ)"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Atomic Structure & Quantum Numbers",
        explanation = "The magnetic quantum number mₗ (−l to +l) specifies the spatial orientation of an orbital within a subshell.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q86",
        prompt = "86. Which of the following molecules exhibits sp² hybridization at its central carbon atom?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("CH₄", "C₂H₄", "C₂H₂", "CO₂"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Chemical Bonding • Hybridization",
        explanation = "Each carbon atom in ethene (C₂H₄) forms three sigma bonds and one pi bond, corresponding to trigonal planar sp² hybridization.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q87",
        prompt = "87. For the equilibrium N₂(g) + 3H₂(g) ⇌ 2NH₃(g) (ΔH° = −92.4 kJ), which condition maximizes the equilibrium yield of ammonia?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Low pressure and high temperature",
            "High pressure and low temperature",
            "Low pressure and addition of a catalyst",
            "High temperature and continuous removal of N₂",
        ),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Le Chatelier's Principle",
        explanation = "Since the forward reaction reduces gas moles (4 → 2) and is exothermic (ΔH < 0), high pressure and low temperature shift equilibrium toward NH₃.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q88",
        prompt = "88. What mass of NaOH (molar mass = 40 g/mol) is required to prepare 250 mL of a 0.40 M aqueous solution?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2.0 g", "4.0 g", "8.0 g", "16.0 g"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Solution Stoichiometry",
        explanation = "Moles = M × V = 0.40 mol/L × 0.250 L = 0.10 mol. Mass = 0.10 mol × 40 g/mol = 4.0 g.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q89",
        prompt = "89. Which ore is the primary raw material for the commercial extraction of aluminum by the Hall–Héroult process?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Hematite", "Bauxite", "Galena", "Cinnabar"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Metallurgy & Industrial Chemistry",
        explanation = "Bauxite (hydrated Al₂O₃) is purified via the Bayer process to alumina and electrolyzed in molten cryolite in the Hall–Héroult process.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q90",
        prompt = "90. Which reagent distinguishes an aldehyde from a ketone by forming a silver mirror on warming?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Lucas reagent", "Tollens' reagent", "Br₂ in CCl₄", "Baeyer's cold KMnO₄"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Carbonyl Compounds",
        explanation = "Ammoniacal silver nitrate (Tollens' reagent) oxidizes aldehydes to carboxylate ions while reducing Ag⁺ to metallic silver.",
    ),
    ExamQuestion(
        id = "ee2014_nat_chem_q91",
        prompt = "91. Which thermodynamic criterion confirms that a chemical process is spontaneous at constant temperature and pressure?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("ΔH > 0", "ΔS_system < 0", "ΔG < 0", "ΔG > 0"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Chemical Thermodynamics",
        explanation = "At constant T and P, a negative Gibbs free energy change (ΔG < 0) indicates a thermodynamically spontaneous process.",
    ),
)

fun createEntrance2014NatChemistryQuestions(): List<ExamQuestion> =
    createEntrance2014NatChemistryPart1() + createEntrance2014NatChemistryPart2()
