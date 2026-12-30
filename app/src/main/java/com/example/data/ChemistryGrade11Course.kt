package com.example.data

import com.example.model.*

object ChemistryGrade11Course {

    fun createCourse(): Course = Course(
        id = "course_g11_nat_chem",
        title = "Chemistry",
        subject = "Chemistry",
        levelBadge = "Grade 11 • Natural Sci",
        grade = GradeLevel.GRADE_11,
        description = "Complete 6-unit Grade 11 New Curriculum Chemistry course (FDRE MoE): Atomic Structure & Periodic Properties, Chemical Bonding & MO Theory, Physical States of Matter, Chemical Kinetics, Chemical Equilibrium, and Oxygen-Containing Organic Compounds.",
        instructor = "Prof. Hanna Girma",
        durationText = "13h 20m",
        totalLessonsLabel = "6 Units • 24 Lessons",
        rating = 4.9,
        progressPercent = 0,
        isEnrolled = true,
        isFavorite = false,
        isDownloaded = true,
        theme = SubjectTheme.CHEMISTRY,
        stream = AcademicStream.NATURAL_SCIENCE,
        curriculumOrder = 3,
        coverTag = "6 Units • Quantum & Eq.",
        overviewSummary = "Covers every unit of the FDRE MoE Grade 11 New Curriculum Chemistry textbook: Quantum numbers & periodic trends, Ionic/Covalent/VSEPR/MO bonding, Gas laws & phase changes, Rate laws & catalysis, Kc/Kp & Le Chatelier's Principle, and Alcohols, Ethers, Aldehydes, Ketones, Carboxylic Acids & Esters.",
        updatedAtMillis = 1765700000000L,
        lessons = listOf(
            CourseLesson(
                id = "g11ch_u1",
                number = 1,
                unitTitle = "Unit 1 • Atomic Structure & Periodicity",
                title = "Atomic Models, Quantum Mechanics & Periodic Trends",
                subtitle = "1.1–1.8 Discovery of Subatomic Particles, Bohr Atom, Quantum Numbers & Ionization/Electronegativity",
                objectives = listOf(
                    "Compare Dalton's atomic theory, Thomson's e/m cathode-ray ratio, Rutherford's nuclear atom, and Chadwick's neutron",
                    "Apply c = λν, E = hν, Bohr energy levels, de Broglie waves, and the 4 quantum numbers (n, ℓ, mℓ, ms)",
                    "Write ground-state electron configurations (Aufbau, Pauli, Hund) and explain Z_eff, atomic radius, IE, EA, and EN trends",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "E = hν & n,ℓ,mℓ,ms",
                lessonText = TextbookBookRepository.unitFullText(
                    "chemistry_g11",
                    1,
                    "Modern atomic theory builds from Lavoisier's conservation of mass and Dalton's postulates through Thomson's electron discovery, Millikan's oil-drop charge, Rutherford's alpha-scattering nucleus, and Chadwick's neutron. Electromagnetic radiation obeys c = λν and Planck-Einstein's E = hν. Bohr quantized hydrogen orbits (Eₙ = −2.18×10⁻¹⁸ J / n²), while quantum mechanics describes 3D orbitals using principal (n), azimuthal (ℓ = 0..n−1), magnetic (mℓ = −ℓ..+ℓ), and spin (ms = ±½) quantum numbers. Effective nuclear charge drives periodic trends in atomic radius, ionization energy, electron affinity, and electronegativity.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "chemistry_g11",
                    1,
                    listOf(
                        "c = λ ν  (c = 3.0 × 10⁸ m/s)   •   E = h ν = h c / λ  (h = 6.63 × 10⁻³⁴ J·s)",
                        "Bohr Energy: Eₙ = −2.18 × 10⁻¹⁸ J / n²   •   de Broglie: λ = h / (m v)",
                        "Quantum Rules: n ≥ 1,  ℓ ∈ [0, n−1],  mℓ ∈ [−ℓ, +ℓ],  ms = ±½",
                    ),
                ),
                workedExamples = listOf(
                    "Sodium D-line emission at λ = 589 nm = 5.89 × 10⁻⁷ m has photon energy E = hc/λ = (6.63×10⁻³⁴ × 3.0×10⁸)/(5.89×10⁻⁷) = 3.38 × 10⁻¹⁹ J.",
                    "Cr³⁺ ion (Z = 24, 21 e⁻): removing 4s¹ and two 3d electrons gives [Ar] 3d³ with 3 unpaired electrons.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ch_ex_u1_1",
                        question = "Which set of quantum numbers is NOT allowed for an electron in a hydrogen atom?",
                        options = listOf(
                            "n = 4, ℓ = 3, mℓ = 4, ms = +½",
                            "n = 3, ℓ = 2, mℓ = 2, ms = −½",
                            "n = 1, ℓ = 0, mℓ = 0, ms = +½",
                            "n = 2, ℓ = 1, mℓ = −1, ms = −½",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Magnetic quantum number mℓ must lie between −ℓ and +ℓ; for ℓ = 3, mℓ = 4 exceeds +3.",
                    ),
                    LessonExercise(
                        id = "g11ch_ex_u1_2",
                        question = "Which orbital designation does NOT exist according to quantum mechanics?",
                        options = listOf("2d", "1s", "3p", "4f"),
                        correctOptionIndex = 0,
                        answerExplanation = "At principal level n = 2, allowed azimuthal values are ℓ = 0 (2s) and ℓ = 1 (2p); ℓ = 2 (d) requires n ≥ 3.",
                    ),
                    LessonExercise(
                        id = "g11ch_ex_u1_3",
                        question = "How many unpaired electrons are present in a ground-state Cr³⁺ ion (Z = 24)?",
                        options = listOf("3", "0", "1", "2"),
                        correctOptionIndex = 0,
                        answerExplanation = "Neutral Cr is [Ar] 3d⁵ 4s¹; removing 3 electrons removes 4s¹ and two 3d electrons, leaving [Ar] 3d³ (3 unpaired electrons by Hund's rule).",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11ch_u1_s1",
                        number = 1,
                        title = "1.1–1.4 Subatomic Particles & Nuclear Atom",
                        content = "Dalton's atomic theory explained mass conservation, definite composition, and multiple proportions, but experiments revealed internal structure: J.J. Thomson measured electron e/m from cathode rays, Millikan found electron charge (−1.602×10⁻¹⁹ C), Rutherford's gold-foil scattering proved a tiny dense positively charged nucleus, and Chadwick discovered uncharged neutrons. Isotopes share atomic number Z (protons) while differing in mass number A = Z + N.",
                        keyPoints = listOf(
                            "Law of Multiple Proportions: mass ratios of combining elements reduce to small whole numbers.",
                            "Mass number A = protons (Z) + neutrons (N).",
                        ),
                        formulas = listOf("Atomic Mass = Σ (% abundance / 100) × isotopic mass"),
                    ),
                    SubLesson(
                        id = "g11ch_u1_s2",
                        number = 2,
                        title = "1.5–1.6 Electromagnetic Spectra, Bohr & Quantum Numbers",
                        content = "Electromagnetic waves travel at c = λν and deliver energy in quantized photons E = hν (Planck & Einstein's photoelectric effect). Bohr accounted for hydrogen line spectra (Balmer visible lines) via discrete stationary states, and Heisenberg's uncertainty principle plus Schrödinger's wave equation replaced fixed orbits with 3D probability orbitals indexed by n, ℓ (s,p,d,f), mℓ, and ms.",
                        keyPoints = listOf(
                            "Maximum electrons in shell n equals 2n²; orbital capacity per subshell is 2(2ℓ + 1).",
                            "de Broglie matter waves: λ = h / mv.",
                        ),
                        formulas = listOf("ΔE = R_H (1/n_i² − 1/n_f²)", "mℓ ∈ {−ℓ, ..., 0, ..., +ℓ}"),
                    ),
                    SubLesson(
                        id = "g11ch_u1_s3",
                        number = 3,
                        title = "1.7–1.8 Electron Configurations & Periodic Properties",
                        content = "Orbitals fill in ascending (n + ℓ) energy order (Aufbau principle), obeying Pauli exclusion (max 2 e⁻ with opposite spins) and Hund's maximum-multiplicity rule. Across a period left-to-right, increasing Z_eff pulls valence shells tighter—decreasing atomic radius while raising ionization energy, electron affinity, and electronegativity.",
                        keyPoints = listOf(
                            "Noble-gas core notation highlights valence s/p/d electrons.",
                            "Isoelectronic ions shrink as nuclear charge Z rises (e.g., Mg²⁺ < Na⁺ < Ne < F⁻).",
                        ),
                        formulas = listOf("IE₁ generally increases left→right and bottom→top"),
                    ),
                ),
            ),
            CourseLesson(
                id = "g11ch_u2",
                number = 2,
                unitTitle = "Unit 2 • Chemical Bonding",
                title = "Ionic, Covalent, VSEPR Geometry, VB & MO Theories",
                subtitle = "2.1–2.6 Lewis Structures, Resonance, Hybridization, Intermolecular Forces & Molecular Orbitals",
                objectives = listOf(
                    "Explain ionic bond formation via Born-Haber lattice energy and properties of ionic crystals",
                    "Draw Lewis structures with formal charges, resonance, coordinate covalent bonds, and octet exceptions",
                    "Predict 3D shapes with VSEPR, explain sp/sp²/sp³ hybridization, σ vs π bonds, and MO bond order",
                ),
                durationMinutes = 60,
                isCompleted = false,
                isLocked = false,
                equationBadge = "VSEPR • sp³ • MO",
                lessonText = TextbookBookRepository.unitFullText(
                    "chemistry_g11",
                    2,
                    "Chemical bonds lower system potential energy through electron transfer (ionic bonds between low-IE metals and high-EA nonmetals) or electron sharing (covalent and coordinate covalent bonds). VSEPR theory arranges electron pairs to minimize repulsion—yielding linear, trigonal planar, tetrahedral, trigonal bipyramidal, or octahedral geometries. Valence Bond theory forms σ head-on and π sidewise overlaps using hybrid orbitals (sp, sp², sp³, sp³d, sp³d²), while Molecular Orbital theory combines atomic orbitals into bonding (σ, π) and antibonding (σ*, π*) molecular orbitals.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "chemistry_g11",
                    2,
                    listOf(
                        "Formal Charge = Valence e⁻ − Lone Pair e⁻ − ½(Bonding e⁻)",
                        "MO Bond Order = ½ (N_bonding − N_antibonding)",
                        "IMF Strength Order (non-ionic): H-Bonding > Dipole-Dipole > London Dispersion",
                    ),
                ),
                workedExamples = listOf(
                    "In NO₃⁻, nitrogen has 3 electron domains and 0 lone pairs (sp² hybridized), giving trigonal planar geometry (120°) with three resonance structures.",
                    "Water (H₂O) forms up to 4 hydrogen bonds per molecule (2 donors via H, 2 acceptors via oxygen lone pairs), explaining ice's open lattice.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ch_ex_u2_1",
                        question = "Which compound does NOT obey the octet rule around its central atom?",
                        options = listOf("AsF₅", "PCl₃", "CBr₄", "NF₃"),
                        correctOptionIndex = 0,
                        answerExplanation = "Arsenic in AsF₅ forms 5 single bonds (10 valence electrons around As), exhibiting an expanded valence shell.",
                    ),
                    LessonExercise(
                        id = "g11ch_ex_u2_2",
                        question = "A π (pi) covalent bond forms specifically by:",
                        options = listOf(
                            "Sidewise (lateral) overlap of two parallel p orbitals",
                            "Head-on overlap of two s orbitals",
                            "Overlap of an s and an sp³ orbital",
                            "Complete electron transfer between ions",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Sidewise overlap of parallel p orbitals places electron density above and below the internuclear axis, forming a π bond.",
                    ),
                    LessonExercise(
                        id = "g11ch_ex_u2_3",
                        question = "What is the maximum number of hydrogen bonds a single water (H₂O) molecule can form?",
                        options = listOf("4", "1", "2", "3"),
                        correctOptionIndex = 0,
                        answerExplanation = "Each water molecule can donate 2 hydrogen bonds through its two H atoms and accept 2 via oxygen's two lone pairs (4 total).",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11ch_u2_s1",
                        number = 1,
                        title = "2.1–2.2 Octet Rule, Ionic Bonds & Lattice Energy",
                        content = "Ionic bonding transfers valence electrons from electropositive metals to electronegative nonmetals. The Born-Haber cycle links ionization energy, electron affinity, and exothermic lattice energy U (which scales with q₁q₂/r₀). Ionic solids form rigid 3D crystal lattices with high melting points that conduct electricity only when molten or dissolved.",
                        keyPoints = listOf(
                            "Higher ionic charges and smaller ionic radii increase lattice energy.",
                            "Ionic crystals are hard yet brittle because shifting planes aligns like charges.",
                        ),
                        formulas = listOf("U ∝ (Q₁ · Q₂) / r"),
                    ),
                    SubLesson(
                        id = "g11ch_u2_s2",
                        number = 2,
                        title = "2.3–2.4 Covalent Bonding, VSEPR, Polarity & Metallic Bonds",
                        content = "Covalent Lewis structures minimize formal charges and respect exceptions (BeCl₂ incomplete, NO odd-electron, PCl₅/SF₆/IF₇ expanded). VSEPR separates bonding vs lone-pair domains (lone pairs repel more strongly, compressing NH₃ to 107.3° and H₂O to 104.5°). Metals use a mobile electron-sea model accounting for conductivity, malleability, and luster.",
                        keyPoints = listOf(
                            "Symmetrical molecules like CO₂, SO₃, and CCl₄ have zero net dipole despite polar bonds.",
                            "Hydrogen bonding requires H bonded to F, O, or N.",
                        ),
                        formulas = listOf("IF₇: Pentagonal Bipyramidal (sp³d³)", "NO₃⁻: Trigonal Planar (120°)"),
                    ),
                    SubLesson(
                        id = "g11ch_u2_s3",
                        number = 3,
                        title = "2.5–2.6 Valence Bond Hybridization & Molecular Orbital Theory",
                        content = "Valence Bond (VB) theory mixes s, p, and d orbitals into equivalent hybrids (sp in BeCl₂/C₂H₂, sp² in BF₃/C₂H₄, sp³ in CH₄). Molecular Orbital (MO) theory constructs delocalized bonding and antibonding orbitals across the whole molecule—explaining why O₂ has two unpaired electrons in π*2p orbitals and is paramagnetic.",
                        keyPoints = listOf(
                            "Single bond = 1σ; double bond = 1σ + 1π; triple bond = 1σ + 2π.",
                            "Positive MO bond order predicts a stable bond; zero bond order (e.g., He₂) does not bond.",
                        ),
                        formulas = listOf("O₂ Bond Order = ½(10 − 6) = 2 (paramagnetic)"),
                    ),
                ),
            ),
            CourseLesson(
                id = "g11ch_u3",
                number = 3,
                unitTitle = "Unit 3 • Physical States of Matter",
                title = "Kinetic Theory, Gas Laws, Liquids & Solid Crystals",
                subtitle = "3.1–3.5 Boyle, Charles, Ideal Gas, Graham's Diffusion, Phase Diagrams & Crystal Types",
                objectives = listOf(
                    "Explain particle motion, compressibility, and fluid behavior across solid, liquid, gas, and plasma states",
                    "Solve gas-law calculations using Boyle's, Charles's, Gay-Lussac's, Avogadro's, Dalton's, and Graham's laws",
                    "Analyze vapor pressure, normal boiling point, phase-change energetics (ΔH_fus, ΔH_vap), and solid structures",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "PV = nRT • r₁/r₂",
                lessonText = TextbookBookRepository.unitFullText(
                    "chemistry_g11",
                    3,
                    "Kinetic Molecular Theory models gases as tiny widely spaced particles in rapid random elastic motion whose average kinetic energy depends solely on Kelvin temperature (KE_avg ∝ T). Pressure, volume, temperature, and moles obey Boyle's Law (P₁V₁ = P₂V₂), Charles's Law (V₁/T₁ = V₂/T₂), Gay-Lussac's Law, Avogadro's Law, the Ideal Gas Equation (PV = nRT), Dalton's Law of Partial Pressures, and Graham's Diffusion Law (r₁/r₂ = √(M₂/M₁)). Liquids exhibit surface tension, viscosity, and equilibrium vapor pressure; boiling occurs when vapor pressure equals atmospheric pressure.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "chemistry_g11",
                    3,
                    listOf(
                        "Combined Gas Law: (P₁V₁)/T₁ = (P₂V₂)/T₂   •   Ideal Gas: P V = n R T",
                        "Gas Density: d = (P M) / (R T)   •   Dalton: P_total = P₁ + P₂ + ...",
                        "Graham's Law: r₁ / r₂ = √(M₂ / M₁) = √(d₂ / d₁)",
                    ),
                ),
                workedExamples = listOf(
                    "47.2 L O₂ at 1240 torr expands at constant 25°C to 730 torr: V₂ = (1240 × 47.2) / 730 = 80.2 L.",
                    "Diffusion comparison: H₂ (M = 2 g/mol) diffuses √(32/2) = 4 times faster than O₂ (M = 32 g/mol).",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ch_ex_u3_1",
                        question = "A sample of oxygen occupies 47.2 L at 1240 torr and 25°C. What volume will it occupy at 25°C if pressure drops to 730 torr?",
                        options = listOf("80.2 L", "27.8 L", "32.3 L", "29.3 L"),
                        correctOptionIndex = 0,
                        answerExplanation = "At constant temperature (Boyle's law), V₂ = P₁V₁/P₂ = (1240 × 47.2)/730 = 80.17 ≈ 80.2 L.",
                    ),
                    LessonExercise(
                        id = "g11ch_ex_u3_2",
                        question = "According to the Kinetic Molecular Theory, if a gas expands isothermally (at constant temperature):",
                        options = listOf(
                            "The average kinetic energy of the molecules remains unchanged",
                            "The average kinetic energy decreases sharply",
                            "Molar mass of the gas decreases",
                            "Pressure increases proportionally with volume",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Average molecular kinetic energy depends strictly on Kelvin temperature (KE_avg = (3/2)kT).",
                    ),
                    LessonExercise(
                        id = "g11ch_ex_u3_3",
                        question = "At fixed temperature and pressure, equal volumes of different gases contain equal numbers of molecules. Whose law is this?",
                        options = listOf("Avogadro's Law", "Boyle's Law", "Charles's Law", "Graham's Law"),
                        correctOptionIndex = 0,
                        answerExplanation = "Avogadro's Law states V ∝ n at constant T and P (1 mol ideal gas = 22.4 L at STP).",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11ch_u3_s1",
                        number = 1,
                        title = "3.1–3.2 Kinetic Theory & States of Matter",
                        content = "Matter exists as solid, liquid, gas, or plasma depending on the competition between intermolecular attractive forces and thermal kinetic energy. Solids hold fixed shapes and volumes via vibrational lattice motion; liquids flow with definite volume; gases expand to fill any container and compress easily due to vast intermolecular spacing.",
                        keyPoints = listOf(
                            "Always convert Celsius to Kelvin (K = °C + 273.15) before gas-law math.",
                            "STP is 273.15 K (0°C) and 1 atm (760 torr / 101.3 kPa).",
                        ),
                        formulas = listOf("T(K) = T(°C) + 273.15", "1 atm = 760 mmHg = 760 torr = 101.325 kPa"),
                    ),
                    SubLesson(
                        id = "g11ch_u3_s2",
                        number = 2,
                        title = "3.3 Gas Laws, Partial Pressures & Graham's Diffusion",
                        content = "Combining Boyle (V ∝ 1/P), Charles (V ∝ T), and Avogadro (V ∝ n) yields PV = nRT and molar mass determination M = mRT/(PV). In gas mixtures, each gas exerts pressure independently (Dalton's Law, useful when collecting gas over water: P_gas = P_atm − P_H₂O), and effusion/diffusion speed scales inversely with √M.",
                        keyPoints = listOf(
                            "Real gases deviate from ideal behavior at very high pressure and very low temperature.",
                            "Lighter gases travel faster at the same temperature because ½mv² is equalized.",
                        ),
                        formulas = listOf("M = (d R T) / P", "P_dry = P_total − P_water"),
                    ),
                    SubLesson(
                        id = "g11ch_u3_s3",
                        number = 3,
                        title = "3.4–3.5 Liquids, Phase Changes & Crystalline Solids",
                        content = "Endothermic phase transitions (melting/fusion, vaporization, sublimation) absorb latent heat without raising temperature while breaking intermolecular bonds; freezing, condensation, and deposition release heat. Solids classify into ionic, covalent-network (diamond, quartz), molecular, and metallic crystals.",
                        keyPoints = listOf(
                            "Normal boiling point occurs where equilibrium vapor pressure equals 1 atm.",
                            "Molar heat of vaporization ΔH_vap exceeds ΔH_fus because complete separation requires overcoming all IMFs.",
                        ),
                        formulas = listOf("q_phase = n · ΔH_vap (or m · L)"),
                    ),
                ),
            ),
            CourseLesson(
                id = "g11ch_u4",
                number = 4,
                unitTitle = "Unit 4 • Chemical Kinetics",
                title = "Reaction Rates, Collision Theory & Rate Factors",
                subtitle = "4.1–4.3 Stoichiometric Rate Expressions, Activation Energy Ea, Concentration, T & Catalysis",
                objectives = listOf(
                    "Express average and instantaneous reaction rates using stoichiometric coefficients",
                    "Explain collision theory, effective collisions, activation energy Eₐ, and reaction energy profiles",
                    "Predict how reactant nature, concentration, surface area, temperature, and catalysts shift reaction rates",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Rate = k[A]ᵐ[B]ⁿ",
                lessonText = TextbookBookRepository.unitFullText(
                    "chemistry_g11",
                    4,
                    "Chemical kinetics measures how fast reactants convert into products: for aA + bB → cC + dD, Rate = −(1/a)Δ[A]/Δt = +(1/c)Δ[C]/Δt. Collision theory states molecules only react via effective collisions possessing at least activation energy Eₐ and proper spatial orientation. Raising concentration increases collision frequency; grinding solids exposes more surface area; raising temperature boosts both collision frequency and the fraction exceeding Eₐ; and catalysts accelerate reactions by providing an alternative mechanism with lower Eₐ without altering ΔH or equilibrium position.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "chemistry_g11",
                    4,
                    listOf(
                        "Rate = −(1/a)(Δ[A]/Δt) = −(1/b)(Δ[B]/Δt) = +(1/c)(Δ[C]/Δt) = +(1/d)(Δ[D]/Δt)",
                        "Experimental Rate Law: Rate = k [A]ˣ [B]ʸ",
                        "Catalyst Effect: Lowers Eₐ for BOTH forward and reverse steps equally",
                    ),
                ),
                workedExamples = listOf(
                    "For 2C₂H₆ + 7O₂ → 4CO₂ + 6H₂O, CO₂ forms twice as fast as C₂H₆ is consumed because −½ Δ[C₂H₆]/Δt = +¼ Δ[CO₂]/Δt.",
                    "Powdering solid marble (CaCO₃) dramatically accelerates H₂ evolution in HCl compared with a large marble lump.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ch_ex_u4_1",
                        question = "When reactant concentration increases at fixed temperature, reaction rate increases primarily because:",
                        options = listOf(
                            "The frequency of molecular collisions increases",
                            "The activation energy decreases",
                            "Average molecular kinetic energy increases",
                            "The rate constant k changes with concentration",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "More molecules per unit volume cause more frequent collisions per second while temperature (and thus average KE and Eₐ) stay constant.",
                    ),
                    LessonExercise(
                        id = "g11ch_ex_u4_2",
                        question = "In a catalyzed reaction, which pair of statements correctly describes what a catalyst does?\n(I) Increases K_eq  (II) Lowers activation energy Eₐ  (III) Provides a new reaction pathway",
                        options = listOf("II and III only", "I and II only", "II only", "I and III only"),
                        correctOptionIndex = 0,
                        answerExplanation = "A catalyst provides an alternative lower-Eₐ mechanism speeding both forward and reverse rates equally, leaving equilibrium constant K_eq unchanged.",
                    ),
                    LessonExercise(
                        id = "g11ch_ex_u4_3",
                        question = "In 2C₂H₆(g) + 7O₂(g) → 4CO₂(g) + 6H₂O(l), how does the rate of CO₂ formation compare with ethane consumption?",
                        options = listOf(
                            "CO₂ is formed twice as fast as ethane is consumed",
                            "Ethane is consumed twice as fast as CO₂ forms",
                            "Water forms at two-thirds the rate of CO₂",
                            "Oxygen is consumed slower than ethane",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Stoichiometric ratio CO₂ : C₂H₆ is 4 : 2 = 2 : 1, so Δ[CO₂]/Δt = 2(−Δ[C₂H₆]/Δt).",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11ch_u4_s1",
                        number = 1,
                        title = "4.1–4.2 Average vs. Instantaneous Rate & Stoichiometry",
                        content = "Reaction rates are always positive quantities defined by dividing concentration change Δ[X]/Δt by each stoichiometric coefficient. Instantaneous rate at any time t equals the negative tangent slope on a [Reactant]-vs-time curve. Rate laws must be determined experimentally from initial-rate data rather than inferred from overall balanced equations.",
                        keyPoints = listOf(
                            "Units of reaction rate are commonly mol/(L·s) or M·s⁻¹.",
                            "Initial rate is measured near t = 0 before products accumulate.",
                        ),
                        formulas = listOf("Rate = −Δ[R]/(a Δt) = +Δ[P]/(c Δt)"),
                    ),
                    SubLesson(
                        id = "g11ch_u4_s2",
                        number = 2,
                        title = "4.2.2–4.2.3 Collision Theory & Activation Energy",
                        content = "Reactions require collisions that simultaneously (1) satisfy minimum activation energy Eₐ to break/stretch existing bonds into an activated complex (transition state) and (2) strike with favorable orientation. Lower Eₐ reactions proceed faster; in exothermic profiles products sit lower in enthalpy than reactants (ΔH < 0).",
                        keyPoints = listOf(
                            "Activation energy Eₐ is always positive (barrier from reactants to transition state).",
                            "ΔH = Eₐ(forward) − Eₐ(reverse).",
                        ),
                        formulas = listOf("ΔH_rxn = E_a,fwd − E_a,rev"),
                    ),
                    SubLesson(
                        id = "g11ch_u4_s3",
                        number = 3,
                        title = "4.3 Factors Controlling Rate & Catalysis",
                        content = "Four macroscopic levers control reaction velocity: (1) Nature/phase of reactants (aqueous ionic reactions are nearly instantaneous), (2) Concentration/pressure & solid surface area, (3) Temperature (typically doubling rate every ~10°C rise via Boltzmann tail), and (4) Homogeneous vs heterogeneous catalysts (e.g., V₂O₅ in Contact process, Fe in Haber process, biological enzymes).",
                        keyPoints = listOf(
                            "A catalyst participates temporarily in intermediate steps and regenerates intact.",
                            "Inhibitors slow reactions by raising effective barrier or blocking catalytic sites.",
                        ),
                        formulas = listOf("k increases exponentially with T and drops in Eₐ"),
                    ),
                ),
            ),
            CourseLesson(
                id = "g11ch_u5",
                number = 5,
                unitTitle = "Unit 5 • Chemical Equilibrium",
                title = "Dynamic Equilibrium, Kc/Kp, Q & Le Chatelier's Principle",
                subtitle = "5.1–5.2 Reversible Systems, ICE Tables, Heterogeneous Equilibria & Haber/Contact Industry",
                objectives = listOf(
                    "Distinguish static balance from dynamic chemical equilibrium where r_forward = r_reverse",
                    "Write Kc and Kp expressions (omitting pure solids/liquids) and convert Kp = Kc(RT)^Δn",
                    "Predict shift direction using Q vs K and apply Le Chatelier's Principle to industrial syntheses",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Kp = Kc(RT)^Δn",
                lessonText = TextbookBookRepository.unitFullText(
                    "chemistry_g11",
                    5,
                    "Reversible reactions in a closed system reach dynamic equilibrium when forward and reverse reaction rates equalize and macroscopic concentrations remain constant. Pure solids and pure liquids have constant activity and are omitted from Kc and Kp. Comparing reaction quotient Q to K predicts whether reactants shift forward (Q < K) or reverse (Q > K). By Le Chatelier's Principle, disturbing concentration, gas pressure/volume, or temperature shifts equilibrium to counteract the change—only temperature alters the numerical value of K.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "chemistry_g11",
                    5,
                    listOf(
                        "Kc = [C]ᶜ[D]ᵈ / ([A]ᵃ[B]ᵇ)   •   Kp = (P_Cᶜ P_Dᵈ) / (P_Aᵃ P_Bᵇ)",
                        "Kp = Kc (R T)^Δn   (Δn = Σn_gas,products − Σn_gas,reactants)",
                        "Reverse reaction: K_rev = 1 / K_fwd   •   Doubling equation: K_new = K²",
                    ),
                ),
                workedExamples = listOf(
                    "For C(s) + CO₂(g) ⇌ 2CO(g) with P(CO₂) = 2.0 atm and P(CO) = 4.0 atm: Kp = (4.0)² / 2.0 = 16 / 2 = 8.0 atm (pure solid C omitted).",
                    "Haber process (N₂ + 3H₂ ⇌ 2NH₃, ΔH = −92 kJ): High pressure favors fewer gas moles (2 vs 4), while ~450°C + Fe catalyst balances rate with yield.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ch_ex_u5_1",
                        question = "Which statement is ALWAYS true for a reversible chemical reaction at equilibrium?",
                        options = listOf(
                            "The forward and reverse reaction rates are equal",
                            "Reactant and product concentrations are always equal",
                            "Both forward and reverse reactions stop completely",
                            "The equilibrium constant equals 1",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Dynamic equilibrium means rate_forward = rate_reverse, keeping macroscopic concentrations constant (not necessarily equal).",
                    ),
                    LessonExercise(
                        id = "g11ch_ex_u5_2",
                        question = "For C(s) + CO₂(g) ⇌ 2CO(g), equilibrium pressures are P(CO₂) = 2.0 atm and P(CO) = 4.0 atm. What is Kp?",
                        options = listOf("8.0 atm", "0.5 atm", "4.0 atm", "32.0 atm"),
                        correctOptionIndex = 0,
                        answerExplanation = "Solid carbon C(s) is omitted: Kp = P(CO)² / P(CO₂) = (4.0)² / 2.0 = 16 / 2 = 8.0 atm.",
                    ),
                    LessonExercise(
                        id = "g11ch_ex_u5_3",
                        question = "If Q_c < K_c at a given moment, in which direction does the reaction proceed spontaneously to reach equilibrium?",
                        options = listOf(
                            "Forward toward products",
                            "Reverse toward reactants",
                            "Already at equilibrium; no net shift",
                            "Only temperature can restore equilibrium",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "When Q_c < K_c, product-to-reactant ratio is too small, so the forward reaction dominates until Q_c rises to equal K_c.",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11ch_u5_s1",
                        number = 1,
                        title = "5.1–5.2.3 Dynamic Equilibrium & Law of Mass Action",
                        content = "Equilibrium requires a closed system at constant temperature where opposite molecular processes occur at identical rates. Homogeneous equilibria involve one phase; heterogeneous equilibria include solids or pure liquids whose fixed molar densities fold into Kc and Kp.",
                        keyPoints = listOf(
                            "Large K (> 10³) favors products strongly; small K (< 10⁻³) favors reactants.",
                            "Summing multi-step reactions multiplies their equilibrium constants: K_net = K₁ × K₂.",
                        ),
                        formulas = listOf("2C(s) + O₂(g) ⇌ 2CO(g) ⇒ Kc = [CO]² / [O₂]"),
                    ),
                    SubLesson(
                        id = "g11ch_u5_s2",
                        number = 2,
                        title = "5.2.4–5.2.5 Kp–Kc Conversion, Reaction Quotient Q & ICE Tables",
                        content = "Because gas pressures relate to molarity via P = (n/V)RT = [C]RT, Kp equals Kc(RT)^Δn where Δn counts ONLY gaseous moles. Comparing Q = [Products]^p/[Reactants]^r against K predicts direction; ICE (Initial–Change–Equilibrium) tables solve unknown equilibrium concentrations algebraically.",
                        keyPoints = listOf(
                            "When Δn = 0 (e.g., H₂ + I₂ ⇌ 2HI), Kp equals Kc identically.",
                            "Adding an inert gas at constant volume leaves partial pressures and equilibrium unchanged.",
                        ),
                        formulas = listOf("Q < K → Forward", "Q > K → Reverse", "Q = K → Equilibrium"),
                    ),
                    SubLesson(
                        id = "g11ch_u5_s3",
                        number = 3,
                        title = "5.2.6–5.2.7 Le Chatelier's Principle & Industrial Processes",
                        content = "Raising pressure (shrinking volume) shifts equilibrium toward fewer gas moles; increasing temperature shifts in the endothermic direction (increasing K if ΔH > 0, decreasing K if ΔH < 0). In industry, ammonia synthesis (Haber-Bosch) and sulfuric acid SO₃ oxidation (Contact Process over V₂O₅) balance moderate temperatures with catalyst speed and continuous product removal.",
                        keyPoints = listOf(
                            "Temperature is the ONLY stress that alters the numerical value of Kc or Kp.",
                            "In H₂O(s) ⇌ H₂O(l), higher pressure melts ice because liquid water has smaller molar volume.",
                        ),
                        formulas = listOf("N₂ + 3H₂ ⇌ 2NH₃ (ΔH = −92 kJ/mol)   •   2SO₂ + O₂ ⇌ 2SO₃ (V₂O₅)"),
                    ),
                ),
            ),
            CourseLesson(
                id = "g11ch_u6",
                number = 6,
                unitTitle = "Unit 6 • Oxygen-Containing Organics",
                title = "Alcohols, Ethers, Aldehydes, Ketones, Acids, Esters & Lipids",
                subtitle = "6.1–6.6 Functional Groups, IUPAC Naming, Oxidation/Esterification & Fats/Oils",
                objectives = listOf(
                    "Classify and name alcohols (1°, 2°, 3°), ethers, aldehydes, ketones, carboxylic acids, and esters",
                    "Predict boiling-point & solubility trends from hydrogen bonding and carbonyl polarity",
                    "Write reactions for fermentation, alcohol oxidation, carboxylic acid neutralization, esterification, and oil hydrogenation",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "–OH • C=O • –COOR",
                lessonText = TextbookBookRepository.unitFullText(
                    "chemistry_g11",
                    6,
                    "Oxygen functional groups govern reactivity and physical properties across organic families: Alcohols (R–OH, suffixes -ol) form strong H-bonds giving high boiling points; Ethers (R–O–R') lack O–H bonds and boil lower; Aldehydes (R–CHO, -al) and Ketones (R–CO–R', -one) undergo nucleophilic addition and Tollens/Fehling oxidation tests (aldehydes positive, ketones negative); Carboxylic acids (R–COOH, -oic acid) form H-bonded dimers and react with alcohols to produce fragrant Esters (R–COOR'); Fats and oils are glycerol triesters (triglycerides) hardened by catalytic hydrogenation.",
                ),
                formulas = TextbookBookRepository.unitFormulas(
                    "chemistry_g11",
                    6,
                    listOf(
                        "1° Alcohol → Aldehyde → Carboxylic Acid   •   2° Alcohol → Ketone   •   3° Alcohol → Resists mild oxidation",
                        "Esterification: R–COOH + R'–OH ⇌ R–COOR' + H₂O (H⁺ catalyst)",
                        "Saponification: Triglyceride + 3 NaOH → Glycerol + 3 Sodium Carboxylate (Soap)",
                    ),
                ),
                workedExamples = listOf(
                    "CH₃OH + CH₃COOH (acid catalyst) → CH₃COOCH₃ (methyl ethanoate / methyl acetate) + H₂O.",
                    "Tollens' reagent [Ag(NH₃)₂]⁺ forms a silver mirror with pentanal (aldehyde) but gives no reaction with 2-pentanone (ketone).",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ch_ex_u6_1",
                        question = "Methanol (CH₃OH) and ethanoic acid (CH₃COOH) react in the presence of an acid catalyst to form:",
                        options = listOf("An ester (methyl ethanoate)", "An ether", "An aldehyde", "A ketone"),
                        correctOptionIndex = 0,
                        answerExplanation = "Fischer esterification reacts a carboxylic acid with an alcohol under acid catalysis to produce an ester + water.",
                    ),
                    LessonExercise(
                        id = "g11ch_ex_u6_2",
                        question = "Which class of alcohols yields ketones upon controlled oxidation?",
                        options = listOf("Secondary alcohols", "Primary alcohols", "Tertiary alcohols", "Phenols"),
                        correctOptionIndex = 0,
                        answerExplanation = "Secondary alcohols (R₂CHOH) oxidize to ketones (R₂C=O), whereas primary alcohols oxidize to aldehydes and carboxylic acids.",
                    ),
                    LessonExercise(
                        id = "g11ch_ex_u6_3",
                        question = "Which of the following compounds is an ether?",
                        options = listOf("CH₃CH₂OCH₃", "CH₃CH₂COOCH₃", "CH₃CH₂CH₂CHO", "CH₃CH₂CH₂COOH"),
                        correctOptionIndex = 0,
                        answerExplanation = "CH₃CH₂OCH₃ (methoxyethane) features an oxygen atom bonded to two alkyl carbons (R–O–R').",
                    ),
                ),
                subLessons = listOf(
                    SubLesson(
                        id = "g11ch_u6_s1",
                        number = 1,
                        title = "6.1–6.2 Alcohols & Ethers: Properties, Fermentation & Synthesis",
                        content = "Alcohols classify as monohydric/polyhydric and 1°/2°/3° by carbon substitution at the –OH carbon. Ethanol is produced industrially by hydration of ethene or glucose fermentation via yeast enzymes. Dehydrating ethanol with H₂SO₄ at 170°C gives ethene, while at 140°C it yields diethyl ether (Williamson ether synthesis reacts alkoxides with alkyl halides).",
                        keyPoints = listOf(
                            "1-Butanol boils much higher than diethyl ether of equal molar mass due to intermolecular H-bonding.",
                            "3° alcohols resist K₂Cr₂O₇ / KMnO₄ oxidation because the α-carbon carries no H atom.",
                        ),
                        formulas = listOf("C₆H₁₂O₆ → 2 C₂H₅OH + 2 CO₂   •   R–ONa + R'–X → R–O–R' + NaX"),
                    ),
                    SubLesson(
                        id = "g11ch_u6_s2",
                        number = 2,
                        title = "6.3–6.4 Aldehydes, Ketones & Carboxylic Acids",
                        content = "Aldehydes place the carbonyl C=O at a chain terminus (-al), whereas ketones place C=O internally (-one). Reducing a ketone with NaBH₄/LiAlH₄ yields a secondary alcohol. Carboxylic acids (–COOH) display strong acidity (pKa ~4–5) compared with alcohols (pKa ~16) because resonance stabilizes the carboxylate anion RCOO⁻.",
                        keyPoints = listOf(
                            "Tollens' and Fehling's tests oxidize aldehydes to carboxylates while leaving ketones untouched.",
                            "Vinegar contains dilute acetic (ethanoic) acid produced by aerobic fermentation of ethanol.",
                        ),
                        formulas = listOf("R–CHO + 2[Ag(NH₃)₂]⁺ + 3OH⁻ → RCOO⁻ + 2Ag↓ + 4NH₃ + 2H₂O"),
                    ),
                    SubLesson(
                        id = "g11ch_u6_s3",
                        number = 3,
                        title = "6.5–6.6 Esters, Fruit Fragrances & Fats/Oils",
                        content = "Esters (R–COOR') impart natural fruit aromas (ethyl butyrate in pineapple, isopentyl acetate in banana) and serve as solvents and flavorings. Fats (saturated, solid at room temperature) and vegetable oils (unsaturated C=C tails causing lower melting points) are glycerol triesters; catalytic hydrogenation turns liquid oils into margarine, while exposure to air/moisture causes hydrolytic or oxidative rancidity.",
                        keyPoints = listOf(
                            "Hydrolysis of esters in base (saponification) yields glycerol + soap salts irreversibly.",
                            "Lower carbon oxidation state in fatty chains corresponds to higher stored energy density.",
                        ),
                        formulas = listOf("Unsaturated Oil + H₂ (Ni catalyst) → Hardened Solid Fat"),
                    ),
                ),
            ),
        ),
        notes = TextbookBookRepository.buildVerbatimUnitNotes(
            slug = "chemistry_g11",
            coursePrefix = "g11chem",
            chapterLabelPrefix = "Grade 11 Chemistry",
            unitTitles = listOf(
                "Atomic Structure and Periodic Properties of the Elements",
                "Chemical Bonding",
                "Physical States of Matter",
                "Chemical Kinetics",
                "Chemical Equilibrium",
                "Some Important Oxygen-Containing Organic Compounds",
            ),
        ) + listOf(
            NoteArticle(
                id = "note_g11chem_u1_u3",
                title = "Units 1–3: Quantum Structure, VSEPR/MO Bonding & Gas Laws",
                chapter = "Grade 11 Chemistry • Units 1–3 Summary",
                readTimeMinutes = 10,
                definition = "Mastery of quantum numbers, hybridization/MO bond order, and ideal-gas/Graham stoichiometry underpins Grade 11 Natural Science Chemistry.",
                formula = "c = λν | E = hν | Bond Order = ½(N_b − N_a) | PV = nRT | r₁/r₂ = √(M₂/M₁)",
                explanation = """
### Unit 1: Atomic Quantum Rules & Periodic Trends
• Allowed quantum sets require n ≥ 1, 0 ≤ ℓ ≤ n−1, −ℓ ≤ mℓ ≤ +ℓ, and ms = ±½.
• Across a period, atomic radius shrinks while IE₁ and EN increase because effective nuclear charge Z_eff rises with nearly constant shielding.

### Unit 2: VSEPR Shapes, Hybridization & MO Theory
• sp = 2 domains (linear, 180°); sp² = 3 domains (trigonal planar, 120°); sp³ = 4 domains (tetrahedral, 109.5°).
• Paramagnetism in O₂ (Bond Order = 2) arises from two unpaired electrons in degenerate π*₂p orbitals.

### Unit 3: Gas Laws & Kinetic Theory
[EXAM ALERT] Always convert °C to Kelvin (T + 273.15) and verify R = 0.0821 L·atm/(mol·K) matches liters & atm!
                """.trimIndent(),
                example = "O₂ (32 g/mol) vs CH₄ (16 g/mol): r(CH₄)/r(O₂) = √(32/16) = √2 ≈ 1.414.",
                keyTakeaways = listOf(
                    "Chromium (Cr) [Ar]3d⁵4s¹ and Copper (Cu) [Ar]3d¹⁰4s¹ adopt half-filled/filled d-subshell stability.",
                    "Hydrogen bonds raise H₂O, NH₃, and HF boiling points far above heavier group hydrides.",
                    "Gas density d = PM/(RT) increases with molar mass M and pressure P.",
                ),
            ),
            NoteArticle(
                id = "note_g11chem_u4_u6",
                title = "Units 4–6: Kinetics, Chemical Equilibrium & Organic Functional Groups",
                chapter = "Grade 11 Chemistry • Units 4–6 Summary",
                readTimeMinutes = 10,
                definition = "Collision theory, Kc/Kp equilibrium shifts, and oxygen organic reactions complete Grade 11 New Curriculum Chemistry.",
                formula = "Rate = k[A]ˣ[B]ʸ | Kp = Kc(RT)^Δn | R–COOH + R'–OH ⇌ R–COOR' + H₂O",
                explanation = """
### Unit 4: Reaction Rates & Catalysis
• Catalysts lower activation energy Eₐ via an alternative pathway, boosting k without shifting equilibrium constants.
• Doubling concentration in a second-order reactant ([A]²) quadruples the initial rate.

### Unit 5: Kc, Kp & Le Chatelier's Principle
• Omit pure solids (s) and pure liquids (l) from Kc, Kp, and Q expressions.
• Only temperature changes K; concentration and pressure stresses shift Q temporarily until equilibrium re-establishes the same K.

### Unit 6: Oxygen-Containing Organics
• Oxidation hierarchy: 1° Alcohol → Aldehyde → Carboxylic Acid; 2° Alcohol → Ketone; 3° Alcohol → No reaction.
• Esters smell fruity; catalytic hydrogenation hardens unsaturated vegetable oils into solid fats.
                """.trimIndent(),
                example = "For N₂ + 3H₂ ⇌ 2NH₃, Δn = 2 − 4 = −2, so Kp = Kc(RT)⁻².",
                keyTakeaways = listOf(
                    "If Q < K, reaction shifts right (products); if Q > K, shifts left (reactants).",
                    "Carboxylic acids are stronger organic acids than alcohols/phenols due to carboxylate resonance.",
                    "Aldehydes reduce Tollens' silver reagent; ketones do not.",
                ),
            ),
        ),
        flashcards = listOf(
            FlashcardItem("fc_g11chem_1", "Unit 1 • Quantum", "State the allowed range of azimuthal (ℓ) and magnetic (mℓ) quantum numbers.", "ℓ ranges from 0 to n−1 (s=0, p=1, d=2, f=3); mℓ ranges from −ℓ to +ℓ."),
            FlashcardItem("fc_g11chem_2", "Unit 1 • Periodicity", "How do atomic radius and first ionization energy vary across a period left to right?", "Atomic radius decreases and ionization energy generally increases due to rising Z_eff."),
            FlashcardItem("fc_g11chem_3", "Unit 2 • Bonding", "Contrast σ (sigma) and π (pi) covalent bonds.", "σ bonds form by head-on overlap along the internuclear axis; π bonds form by sidewise overlap of parallel p orbitals."),
            FlashcardItem("fc_g11chem_4", "Unit 2 • MO Theory", "Why is molecular oxygen (O₂) paramagnetic?", "MO filling leaves two unpaired electrons with parallel spins in degenerate π*₂p antibonding orbitals (Bond Order = 2)."),
            FlashcardItem("fc_g11chem_5", "Unit 3 • Gas Laws", "State Graham's Law of Diffusion.", "Rate of diffusion is inversely proportional to the square root of molar mass or density: r₁/r₂ = √(M₂/M₁)."),
            FlashcardItem("fc_g11chem_6", "Unit 3 • Liquids", "Define normal boiling point in terms of vapor pressure.", "The temperature at which a liquid's equilibrium vapor pressure equals 1 atm (760 torr)."),
            FlashcardItem("fc_g11chem_7", "Unit 4 • Kinetics", "Does a catalyst alter ΔH or the equilibrium constant K?", "No—a catalyst lowers activation energy Eₐ equally for forward and reverse steps, speeding attainment without changing ΔH or K."),
            FlashcardItem("fc_g11chem_8", "Unit 5 • Equilibrium", "When is Kp numerically equal to Kc?", "Whenever the change in moles of gas Δn = n_gas(products) − n_gas(reactants) equals zero."),
            FlashcardItem("fc_g11chem_9", "Unit 5 • Le Chatelier", "Which single factor changes the numerical value of Kc?", "Temperature (higher T raises K for endothermic reactions and lowers K for exothermic reactions)."),
            FlashcardItem("fc_g11chem_10", "Unit 6 • Organics", "How do you distinguish pentanal from 2-pentanone chemically?", "Tollens' or Fehling's test: pentanal (aldehyde) gives a silver mirror / brick-red precipitate; 2-pentanone (ketone) does not react."),
            FlashcardItem("fc_g11chem_11", "Unit 6 • Esters & Fats", "What chemical process converts liquid vegetable oils into solid fats?", "Catalytic hydrogenation—adding H₂ across C=C double bonds in unsaturated fatty acid chains."),
            FlashcardItem("fc_g11chem_12", "Unit 6 • Acids", "Why are carboxylic acids much more acidic than alcohols?", "Deprotonation forms a carboxylate ion (RCOO⁻) stabilized by resonance delocalization across two oxygen atoms."),
        ),
        videos = listOf(
            VideoLesson("vid_g11chem_1", 1, "Units 1–3: Quantum Numbers, Bonding & Gas Laws", "Step-by-step walkthrough of quantum orbitals, VSEPR shapes, MO diagrams, and PV = nRT calculations.", "17:30", "smart_g11chem_1", 0.0f, false),
            VideoLesson("vid_g11chem_2", 2, "Units 4–6: Kinetics, Equilibrium & Oxygen Organics", "Exam-focused review of reaction rates, Kc/Kp ICE tables, Le Chatelier shifts, and organic reactions.", "18:20", "smart_g11chem_2", 0.0f, false),
        ),
    )
}
