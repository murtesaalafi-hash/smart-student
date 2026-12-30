package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

/**
 * ESSLCE Hamlie 2015 E.C. (July 2023) — Chemistry (Natural Science) | 80 Questions Total
 * Subject Code: 05 | Booklet Code: 495
 */
fun createEntrance2015NatChemistryQuestions(): List<ExamQuestion> =
    createEntrance2015NatChemistryPart1() + createEntrance2015NatChemistryPart2()

fun createEntrance2015NatChemistryPart2(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_nat_chem_q41",
        prompt = "41. What are the four quantum numbers for an electron in a 2s orbital?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "2, 0, 0, +1/2",
            "2, 0, 1, +1/2",
            "2, 1, 0, +1/2",
            "2, 1, 1, +1/2",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Quantum Numbers",
        explanation = "For a 2s orbital, principal quantum number n = 2, azimuthal l = 0 (s subshell), magnetic m_l = 0, and spin m_s = +1/2 (or -1/2).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q42",
        prompt = "42. A student uses a digital balance (±0.02), a thermometer (±0.1), a measuring cylinder (±0.05), and a beaker (±0.5) during an experiment. Which of the above instruments is more precise?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The Beaker",
            "The measuring cylinder",
            "The thermometer",
            "The digital balance",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Measurement & Precision",
        explanation = "Smaller absolute uncertainty corresponds to higher instrument precision; ±0.02 on the digital balance is the smallest uncertainty listed.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q43",
        prompt = "43. Which one of the following explains that light has BOTH wave and particle nature?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Microscopic systems, such as atoms and molecules can possess dual properties.",
            "Light consists of electromagnetic waves which have an oscillating electric and magnetic disturbance that spreads electromagnetic radiation.",
            "A beam of light is a stream of particles of electromagnetic energy, with energy proportional to the observed frequency of the light.",
            "An electron that is bound to the nucleus behaves like a standing wave and its position is given in terms of probability.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Wave-Particle Duality",
        explanation = "Planck and Einstein's relation E = hf unites particle behavior (a stream of discrete photons) with wave behavior (frequency f of the light).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q44",
        prompt = "44. A nuclear breakdown in which particles or electromagnetic radiation is emitted is _______________.",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Radio wave",
            "Radioactive decay",
            "Radioactive isotopes",
            "Radioactivity",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Nuclear Chemistry",
        explanation = "Radioactive decay is the nuclear disintegration/breakdown process in which an unstable nucleus emits particles (α, β) or electromagnetic radiation (γ rays).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q45",
        prompt = "45. Which statement describes valence shell electron pair repulsion (VSEPR) theory?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Atomic orbitals are capable of combining to produce new electron distribution.",
            "A covalent bond is formed when orbitals of two atoms overlap and the overlap region is occupied by a pair of electrons.",
            "Each degenerate orbital is occupied by a single electron before the second electrons of opposite spin enter the orbitals.",
            "Electron pairs will be as far apart from each other in three dimensional spaces as possible.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "VSEPR Theory",
        explanation = "VSEPR theory predicts 3D molecular geometry by stating that valence bonding and lone electron pairs arrange themselves to minimize mutual repulsion.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q46",
        prompt = "46. Which one of the following is the reducing agent in the following reaction?\n8NH₃(g) + 6NO₂(g) → 7N₂(g) + 12H₂O(l)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("H₂O", "N₂", "NO₂", "NH₃"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Redox Agents",
        explanation = "In NH₃, nitrogen's oxidation state increases from -3 to 0 (oxidation), meaning NH₃ donates electrons and acts as the reducing agent.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q47",
        prompt = "47. Carbon forms two stable compounds with oxygen, namely, carbon monoxide and carbon dioxide. For a fixed mass of carbon, the ratio of oxygen in carbon monoxide to oxygen in carbon dioxide is 1:2. This result is consistent with the law of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "constant composition.",
            "multiple proportion.",
            "definite proportion.",
            "conservation of mass",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Laws of Chemical Combination",
        explanation = "When two elements form more than one compound, the masses of one element combining with a fixed mass of the other are in small whole-number ratios (1:2)—the Law of Multiple Proportions.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q48",
        prompt = "48. When a system at equilibrium is disturbed by a change of variable, the system shifts the equilibrium position in a way that tends to counteract this change of variable. This is a statement for",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Heisenberg uncertainty principle",
            "Le Chatelier Principle",
            "Pauli's exclusion principle",
            "Aufbau principle",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Chemical Equilibrium",
        explanation = "Le Chatelier's Principle states that any system at equilibrium responds to an external stress (concentration, pressure, or temperature change) by shifting to oppose the disturbance.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q49",
        prompt = "49. Which one of the following graphs illustrates the rate change in terms of change in reactant concentration with time?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Graph A (Linearly increasing straight line from origin)",
            "Graph B (Increasing curve leveling off toward asymptote)",
            "Graph C (Constant horizontal line)",
            "Graph D (Exponentially decreasing curve approaching zero)",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        diagramId = "e2015_nat_chem_q49_rate",
        topicTag = "Chemical Kinetics Graphs",
        explanation = "As a reaction progresses, reactants are consumed so their concentration (and reaction rate) decreases nonlinearly over time, shown by the decaying curve in Graph D.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q50",
        prompt = "50. Which one of the following gas laws states the volume of a fixed amount of gas maintained at constant pressure is directly proportional to the absolute temperature of the gas?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Avogadro's law",
            "Combined gas law",
            "Charles' law",
            "Boyle's law",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Gas Laws",
        explanation = "Charles' law states that V ∝ T (in Kelvin) at constant pressure and moles of gas.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q51",
        prompt = "51. Which of the properties of solvents WOULD NOT be affected by the formation of a solution with a non-volatile solute?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Chemical identity",
            "Freezing Point",
            "Boiling Point",
            "Chemical potential",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Colligative Properties",
        explanation = "Adding a non-volatile solute alters colligative properties (vapor pressure, chemical potential, freezing point, and boiling point), but leaves the solvent's chemical identity unchanged.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q52",
        prompt = "52. The partial pressure of acetylene, C₂H₂, in a container is 10 atm at 25°C. What is the solubility in molarity of C₂H₂, assume that C₂H₂ obeys Henry's law? (K_H = 1.04 mol/L atm)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("104", "10.4", "9.62", "0.104"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Henry's Law & Solubility",
        explanation = "By Henry's law, C = K_H × P = 1.04 mol/(L·atm) × 10 atm = 10.4 mol/L.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q53",
        prompt = "53. What is the normality of a solution that contains 19.6 g of H₂SO₄ in 20 mL of the solution?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("20", "10", "0.02", "0.01"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Solution Concentration & Normality",
        explanation = "Equivalent mass of H₂SO₄ = 98 / 2 = 49 g/eq. Equivalents = 19.6 / 49 = 0.40 eq. Volume = 0.020 L. Normality N = 0.40 / 0.020 = 20 N.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q54",
        prompt = "54. Which one of the following illustrates an extensive property?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Doubling the volume of a sample also doubles the mass; so the ratio of mass to volume remains the same.",
            "If water in two beakers at the same temperature are mixed to make a single quantity of water and the temperature of the combined quantity of water is the same as it was in the two separate beakers.",
            "The electrode potential at standard condition for the half-reaction 2Cu²⁺ + 4e⁻ → 2Cu is the same as for Cu²⁺ + 2e⁻ → Cu.",
            "If a system is divided into parts and it is found that the property of the complete system has a value that is the sum of the values of the property of all the parts.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Thermodynamic Properties",
        explanation = "An extensive property (such as mass, volume, or enthalpy) is additive across subsystems and scales directly with the amount of matter; density, temperature, and E° are intensive.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q55",
        prompt = "55. The point in a titration at which the number of moles of OH⁻ ions added to a solution is equal to the number of moles of H⁺ ions originally present",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Triple point",
            "Equivalence point",
            "Zero point",
            "End point",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Acid-Base Titrations",
        explanation = "The equivalence point is the stoichiometric point where added titrant moles exactly neutralize all initial acid or base moles.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q56",
        prompt = "56. Which one of the following is an example of molecular crystals?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Solid carbon dioxide",
            "Magnesium",
            "Diamond",
            "Sodium Chloride",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Types of Solids",
        explanation = "Solid CO₂ (dry ice) consists of discrete covalent molecules held in a lattice by weak intermolecular dispersion forces (molecular crystal). Mg is metallic, diamond is covalent network, NaCl is ionic.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q57",
        prompt = "57. Which one of the following COULD NOT be considered as factor influencing the rate of chemical reaction?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The rate constant of the reaction",
            "Temperature of reactants",
            "Presence of catalyst",
            "Surface area of reactants",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Factors Affecting Reaction Rate",
        explanation = "Temperature, catalyst, concentration, and surface area are physical factors that influence the rate; the rate constant k is an empirical constant determined by temperature and activation energy.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q58",
        prompt = "58. Which one of the following shows the hybridization scheme of the central atom in H₂O?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Scheme A: 2s + 2p → sp³ with [↑↓][↑][↑][↑] (5 electrons)",
            "Scheme B: 2s + 2p → sp³ with [↑↓][↑↓][↑][↑] (2 lone pairs + 2 bonding e⁻)",
            "Scheme C: 2s + 2p → sp² with [↑↓][↑][↑]",
            "Scheme D: 2s + 2p → sp² with [↑↓][↑↓][↑]",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        diagramId = "e2015_nat_chem_q58_hybrid",
        topicTag = "Hybridization",
        explanation = "Oxygen in H₂O has 6 valence electrons (2s² 2p⁴) and undergoes sp³ hybridization to form four equivalent sp³ orbitals: two filled with lone pairs and two half-filled for O–H σ bonds (Scheme B).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q59",
        prompt = "59. In which of the following order of a reaction, a plot of ln [A]ₜ versus time is a straight line whose slope is -k?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Third", "Second", "First", "Zero"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Integrated Rate Laws",
        explanation = "For a first-order reaction, ln[A]ₜ = -kt + ln[A]₀, so plotting ln[A]ₜ against t produces a straight line of slope -k.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q60",
        prompt = "60. A forward and reverse reaction continues to take place at equal rate in microscopic level without change in composition at macroscopic level. This statement is the definition of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Degree of freedom",
            "The law of mass action",
            "Chemical kinetics",
            "Dynamic equilibrium",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Chemical Equilibrium",
        explanation = "At dynamic equilibrium, forward and reverse elementary processes continue at identical rates, keeping net macroscopic concentrations constant.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q61",
        prompt = "61. The pH of a 0.1 M solution of formic acid (HCOOH) is 3. What is the K_a of the acid?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("9.99 × 10⁻⁴", "9.99 × 10⁻⁵", "1.01 × 10⁻⁵", "1.01 × 10⁻⁷"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Weak Acid Ionization",
        explanation = "pH = 3 implies [H⁺] = [HCOO⁻] = 10⁻³ M. K_a = (10⁻³)² / (0.1 - 0.001) = 10⁻⁶ / 0.099 = 1.01 × 10⁻⁵.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q62",
        prompt = "62. A system does 15 J of work and no other changes take place. Which of the following function has fallen by 15 J?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Enthalpy", "Entropy", "Internal energy", "Specific heat"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "First Law of Thermodynamics",
        explanation = "With q = 0 and work done by the system w = -15 J, the First Law gives ΔU = q + w = -15 J, so internal energy falls by 15 J.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q63",
        prompt = "63. Which of the following is CORRECTLY stated about the spontaneity of a reaction?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "For an endothermic reaction with positive reaction entropy, the reaction is non-spontaneous at low temperature.",
            "For an exothermic reaction with negative reaction entropy, the reaction is spontaneous at high temperature.",
            "For an endothermic reaction with negative reaction entropy, the reaction is spontaneous at all temperature.",
            "For an exothermic reaction with positive reaction entropy, the reaction is non-spontaneous at all temperature.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Gibbs Free Energy & Spontaneity",
        explanation = "Using ΔG = ΔH - TΔS: when ΔH > 0 and ΔS > 0, ΔG > 0 (non-spontaneous) at low T, becoming spontaneous only above T = ΔH/ΔS.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q64",
        prompt = "64. In thermodynamics: solutions in a beaker, a gas in a cylinder, a reaction vessel, a biological cell are examples of a",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "path function",
            "thermodynamic system",
            "thermodynamic variables",
            "state function",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Thermodynamic Systems",
        explanation = "The specific part of the universe selected for thermodynamic investigation (separated from surroundings by a boundary) is a thermodynamic system.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q65",
        prompt = "65. Given the bond energies (kJ/mol) and the enthalpy for the reaction:\n1/2 N₂(g) + 3/2 H₂(g) → NH₃(g); ΔH = -45 kJ/mol\nWhat is the bond energy for NH₃?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("960", "1080", "1125", "1170"),
        correctOptionIndex = 3, // D
        marks = 1,
        contextPassage = "Average Bond Energies (kJ/mol):\nH–H = 436 | N–N = 193 | N=N = 409 | N≡N = 942",
        topicTag = "Bond Enthalpies",
        explanation = "ΔH = BE(bonds broken) - BE(bonds formed) ⇒ -45 = [0.5(942) + 1.5(436)] - BE(NH₃) = [471 + 654] - BE(NH₃) = 1125 - BE(NH₃) ⇒ BE(NH₃) = 1170 kJ/mol.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q66",
        prompt = "66. Which of the following compounds reacts with basic oxide to form salt and water?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Base", "Neutral oxide", "Acid", "Acidic oxide"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Acids, Bases & Oxides",
        explanation = "Acids neutralize basic metal oxides to produce a salt and water (e.g., CaO + 2HCl → CaCl₂ + H₂O).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q67",
        prompt = "67. Which one of the following reactions represents formation of an acid from its salt?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "NaNO₃(s) + H₂SO₄(l) → NaHSO₄(s) + HNO₃(l)",
            "AgNO₃(aq) + NaCl(aq) → NaNO₃(aq) + AgCl(s)",
            "CH₃COOH(aq) + CH₃OH(aq) → CH₃CO₂CH₃(aq) + H₂O(l)",
            "P₄O₁₀(s) + 6NaOH(aq) → 2Na₃PO₄(s) + 3H₂O(l)",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Preparation of Acids",
        explanation = "Treating a volatile-acid salt (NaNO₃) with non-volatile concentrated H₂SO₄ displaces nitric acid (HNO₃) from its salt.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q68",
        prompt = "68. The negative logarithm of the molar concentration of hydrogen ion to the base ten is known as",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("K_a", "pOH", "pH", "K_w"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "pH Scale",
        explanation = "pH is defined as pH = -log₁₀[H⁺] (or -log₁₀[H₃O⁺]).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q69",
        prompt = "69. Which one of the following galvanic cells is an example of secondary cell?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Leclanche dry cell",
            "Zinc-carbon dry cell",
            "Daniel's cell",
            "Lead storage cell",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Batteries & Secondary Cells",
        explanation = "The lead-acid storage battery is rechargeable by reversing its electrode reactions (a secondary cell), unlike single-use dry/primary cells.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q70",
        prompt = "70. Which one of the following is responsible for electrolytic conductivity?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Electrons held in a fixed position.",
            "Movement of ions.",
            "Ions strongly held in a fixed position.",
            "Free electrons.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Electrolytic Conduction",
        explanation = "Electrolytes conduct electric current via the physical migration of mobile positive and negative ions toward opposite electrodes.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q71",
        prompt = "71. Which of the following would occur during the formation of ions?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The electronic configuration of an atom forming the ion remains unaffected.",
            "Valence electrons are transferred from one atom to another.",
            "Inner most shell electrons are involved.",
            "Valence electrons are shared between atoms.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Ionic Bond Formation",
        explanation = "Ions form when valence electrons are completely transferred from an electropositive atom (forming a cation) to an electronegative atom (forming an anion).",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q72",
        prompt = "72. In order to illustrate the structure and properties of a solid, a student put hundred marble balls into a box representing metal cations and the empty space between and around the marble representing the electron sea. Which one of the following bonding is represented by this model?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Metallic bonding",
            "Dative bonding",
            "Covalent bonding",
            "Ionic bonding",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Metallic Bonding",
        explanation = "The electron-sea model describes metallic bonding as a lattice of positive metal cations immersed in a mobile sea of delocalized valence electrons.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q73",
        prompt = "73. Which one of the following explains dipole-dipole force?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "An attractive force resulting from temporary dipoles induced in molecules.",
            "An electrostatic attraction between metal ions and valence electrons.",
            "A type of intermolecular force that exists between non-polar molecules.",
            "The intermolecular attraction between oppositely charged poles of nearby polar molecules.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Intermolecular Forces",
        explanation = "Dipole–dipole interactions occur when the partial positive (δ+) end of one polar molecule attracts the partial negative (δ-) end of a neighboring polar molecule.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q74",
        prompt = "74. Which one of the following reactions creates energy in our bodies during respiration?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "C₆H₁₂O₆(s) → 2C₂H₅OH(l) + 2CO₂(g)",
            "N₂H₄CO(g) + H₂O(g) → 2NH₃(l) + CO₂(g)",
            "C₆H₁₂O₆(s) + 6O₂(g) → 6CO₂(g) + 6H₂O(l)",
            "6CO₂(g) + 6H₂O(l) → C₆H₁₂O₆(s) + 6O₂(g)",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Biochemistry & Respiration",
        explanation = "Cellular aerobic respiration oxidizes glucose with oxygen to yield CO₂, H₂O, and metabolic energy: C₆H₁₂O₆ + 6O₂ → 6CO₂ + 6H₂O.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q75",
        prompt = "75. \"A reaction that involves the exchange of positive and negative ions of each reactant\". This is a definition of a",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Double displacement reaction",
            "Single displacement reaction",
            "Decomposition reaction",
            "Combination reaction",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Types of Chemical Reactions",
        explanation = "In a double displacement (metathesis) reaction AB + CD → AD + CB, the cations and anions of two compounds swap partners.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q76",
        prompt = "76. In a kinetic experiment, a student placed crystals of iodine in a closed reaction vessel, introduced a given quantity of hydrogen gas, and collected data to calculate the rate of formation of hydrogen iodide. What would be the effect obtained on the rate of the reaction, if the student takes more amount of iodine from that used in the first experiment?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The formation of hydrogen iodide will be decreased.",
            "The rate of the reaction will be constant.",
            "It speeds up the rate of the reaction",
            "It lowers the rate of the reaction.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Heterogeneous Kinetics",
        explanation = "Because solid iodine is a pure condensed phase maintaining a fixed saturation concentration/vapor pressure at constant temperature in the closed vessel, adding extra solid iodine leaves the reaction rate unchanged.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q77",
        prompt = "77. Which of the following CORRECTLY relates the vapor pressure of a liquid with its boiling point? Boiling point is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "the temperature at which molecules present in the vapor phase go back to the liquid state.",
            "the temperature at which the kinetic energy of molecules is much less than the intermolecular force.",
            "the temperature at which all the three physical states co-exist.",
            "the temperature at which the vapor pressure becomes equal to the external pressure.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Vapor Pressure & Boiling Point",
        explanation = "A liquid boils when its saturated vapor pressure rises to equal the surrounding external atmospheric pressure.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q78",
        prompt = "78. Consider this equilibrium system:\nCO(g) + Fe₃O₄(s) ⇌ CO₂(g) + 3FeO(s)\nWhich of the following disturbances shift the equilibrium position to the right?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Removing FeO(s)",
            "Adding Fe₃O₄(s)",
            "Removing CO₂(g)",
            "Removing CO(g)",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Heterogeneous Equilibrium",
        explanation = "Pure solids (FeO, Fe₃O₄) have constant activity and do not shift equilibrium. Removing gaseous product CO₂(g) causes the reaction to shift right to replenish it.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q79",
        prompt = "79. Which one of the following resulted from interaction of the atomic orbitals of bonding atoms to produce new electron distribution associated with the entire molecule?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Electron orbit",
            "Bohr orbit",
            "Hybrid orbital",
            "Molecular orbital",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Molecular Orbital Theory",
        explanation = "Molecular orbitals form from linear combinations of atomic orbitals across different atoms and are delocalized over the entire molecule.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q80",
        prompt = "80. Which type of organic substances would be produced by heating a mixture of a carboxylic acid and an alcohol in the presence of H₂SO₄?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Esters", "Ethers", "Ketones", "Aldehydes"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Esterification",
        explanation = "Heating a carboxylic acid with an alcohol in the presence of catalytic concentrated H₂SO₄ (Fischer esterification) produces an ester and water.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q81",
        prompt = "81. What is the conjugate base of the hydrogen phosphate ion, HPO₄²⁻?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("H₂PO₄⁻", "H₃PO₄", "PO₄³⁻", "P₂O₅"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Brønsted–Lowry Acids & Bases",
        explanation = "Removing one proton (H⁺) from HPO₄²⁻ yields its conjugate base, the phosphate ion PO₄³⁻.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q82",
        prompt = "82. How many faradays of electricity are required to deposit 1 mole of aluminum metal from molten Al₂O₃?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1 F", "2 F", "3 F", "6 F"),
        correctOptionIndex = 2,
        marks = 1,
        topicTag = "Faraday's Laws of Electrolysis",
        explanation = "Because Al³⁺ + 3e⁻ → Al(s), 3 moles of electrons (3 faradays) are needed per mole of aluminum.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q83",
        prompt = "83. In the Haber–Bosch synthesis of ammonia, what is the role of the iron catalyst promoted with K₂O and Al₂O₃?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Increases the equilibrium constant Kc",
            "Lowers the activation energy of both forward and reverse steps",
            "Makes the enthalpy change more negative",
            "Shifts equilibrium exclusively to the product side",
        ),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Catalysis & Equilibrium",
        explanation = "A catalyst speeds up equilibrium attainment by providing an alternative pathway with lower activation energy without changing Kc or ΔH.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q84",
        prompt = "84. Which intermolecular force is primarily responsible for the unusually high boiling point of water compared with H₂S?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("London dispersion forces", "Hydrogen bonding", "Ion–dipole attraction", "Metallic bonding"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Intermolecular Forces",
        explanation = "Strong intermolecular hydrogen bonds between O–H groups in H₂O require much more thermal energy to break than dipole or dispersion forces in H₂S.",
    ),
    ExamQuestion(
        id = "ee2015_nat_chem_q85",
        prompt = "85. Which monomer unit polymerizes via addition polymerization to produce polyvinyl chloride (PVC)?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("CH₂=CH₂", "CH₂=CHCl", "CF₂=CF₂", "CH₂=C(CH₃)₂"),
        correctOptionIndex = 1,
        marks = 1,
        topicTag = "Polymers",
        explanation = "Polyvinyl chloride (PVC) is an addition polymer formed from chloroethene (vinyl chloride), CH₂=CHCl.",
    ),
)
