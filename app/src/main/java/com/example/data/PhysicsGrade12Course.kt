package com.example.data

import com.example.model.*

object PhysicsGrade12Course {

    fun createCourse(): Course = Course(
        id = "course_g12_phys",
        title = "Physics",
        subject = "Physics",
        levelBadge = "Grade 12 • Natural Sci",
        grade = GradeLevel.GRADE_12,
        description = "Complete 8-unit Grade 12 Natural Science Physics course: Thermodynamics, Oscillations & Waves, Wave Optics, Electrostatics, Steady Circuits, Magnetism, EM Induction & AC Circuits, and Atomic Physics.",
        instructor = "Dr. Samuel Kebede",
        durationText = "15h 20m",
        totalLessonsLabel = "8 Units • 40 Lessons",
        rating = 4.9,
        progressPercent = 0,
        isEnrolled = true,
        isFavorite = false,
        isDownloaded = true,
        theme = SubjectTheme.PHYSICS,
        stream = AcademicStream.NATURAL_SCIENCE,
        curriculumOrder = 2,
        coverTag = "8 Units • ΔU & RLC",
        overviewSummary = "Covers every unit of the Grade 12 Physics curriculum plus Extreme Series entrance summaries: Thermodynamics, SHM & Sound, Wave Optics, Electrostatics, Kirchhoff & Wheatstone Circuits, Magnetism, EM Induction & AC Circuits, and Atomic/Quantum Physics.",
        lessons = listOf(
            // Preserve "ph_l1" ID cleanly while delivering Unit 1: Thermodynamics
            CourseLesson(
                id = "ph_l1",
                number = 1,
                unitTitle = "Unit 1 • Thermodynamics",
                title = "Thermodynamics, Kinetic Theory & Heat Engines",
                subtitle = "1.1–1.5 Zeroth/1st/2nd Laws, Gas Processes & Carnot Efficiency",
                objectives = listOf(
                    "State the Zeroth, First (ΔU = ΔQ + ΔW), and Second Laws of Thermodynamics",
                    "Distinguish isothermal, isobaric, isochoric, and adiabatic processes on P–V diagrams",
                    "Calculate kinetic gas pressure/temperature relations and Carnot engine efficiency η = 1 − Tc/Th",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "ΔU = ΔQ + ΔW",
                lessonText = TextbookBookRepository.unitFullText("physics_g12", 1, "Thermodynamics, kinetic theory, and Carnot efficiency."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g12",
                    1,
                    listOf(
                        "1st Law: ΔU = ΔQ − PΔV (ΔU = 0 isothermal; ΔQ = 0 adiabatic; W = 0 isochoric)",
                        "Ideal Gas & Kinetic Theory: PV = nRT = Nk_BT   •   KE_avg = (3/2) k_B T   •   v_rms = √(3RT/M)",
                        "Carnot Efficiency: η_max = 1 − (T_c / T_h)   •   Real Engine: η = W_out / Q_h",
                    ),
                ),
                workedExamples = listOf(
                    "A Carnot engine operating between Th = 600 K and Tc = 300 K has maximum efficiency η = 1 − 300/600 = 0.50 (50%).",
                    "Isothermal expansion absorbing Q = 800 J does work W_by = 800 J since ΔU = 0.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ph_ex1",
                        question = "What is the maximum theoretical efficiency of a heat engine operating between reservoirs at 27 °C and 327 °C?",
                        options = listOf("25%", "50%", "75%", "91%"),
                        correctOptionIndex = 1,
                        answerExplanation = "Convert to Kelvin: Tc = 300 K, Th = 600 K. η_max = 1 − 300/600 = 0.50 = 50%.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12ph_u2",
                number = 2,
                unitTitle = "Unit 2 • Oscillations & Waves",
                title = "Simple Harmonic Motion, Waves & Doppler Effect",
                subtitle = "2.1–2.3 Spring/Pendulum SHM, Decibels & Acoustic Doppler Shifts",
                objectives = listOf(
                    "Analyze displacement x = A cos(ωt), velocity, acceleration a = −ω²x, and energy in SHM",
                    "Compute periods of mass-spring (2π√(m/k)) and simple pendulum (2π√(L/g)) oscillators",
                    "Solve sound intensity decibels β = 10 log(I/I₀) and Doppler shifted frequencies",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "T = 2π√(L/g)",
                lessonText = TextbookBookRepository.unitFullText("physics_g12", 2, "Simple Harmonic Motion, mechanical waves, sound intensity, and Doppler effect."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g12",
                    2,
                    listOf(
                        "SHM Period: T_spring = 2π √(m/k)   •   T_pendulum = 2π √(L/g)   •   v_max = ω A",
                        "Wave Speed: v = f λ   •   Decibels: β = 10 log₁₀(I / 10⁻¹²)",
                        "Doppler Effect: f' = f · (v ± v_observer) / (v ∓ v_source)",
                    ),
                ),
                workedExamples = listOf(
                    "A 1.0 m pendulum where g = π² m/s² swings with period T = 2π√(1/π²) = 2.0 s.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ph_ex2",
                        question = "If the length of a simple pendulum is quadrupled (4L), what happens to its oscillation period T?",
                        options = listOf("Halves", "Doubles", "Quadruples", "Unchanged"),
                        correctOptionIndex = 1,
                        answerExplanation = "Since T = 2π√(L/g), multiplying L by 4 multiplies T by √4 = 2.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12ph_u3",
                number = 3,
                unitTitle = "Unit 3 • Wave Optics",
                title = "Huygens' Principle, Interference & Diffraction",
                subtitle = "3.1–3.7 Coherent Waves, Young's Double Slit & Diffraction Gratings",
                objectives = listOf(
                    "Apply Huygens' wave-front construction to derive laws of reflection and refraction",
                    "Derive constructive/destructive path difference conditions in Young's double-slit experiment",
                    "Calculate fringe spacing Δy = λD/d and angular maxima of single slits and gratings",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Δy = λ D / d",
                lessonText = TextbookBookRepository.unitFullText("physics_g12", 3, "Huygens' principle, Young's double-slit interference, single-slit diffraction, and diffraction gratings."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g12",
                    3,
                    listOf(
                        "Double-Slit Bright Maxima: d sinθ = m λ   •   Dark Minima: d sinθ = (m + ½) λ",
                        "Fringe Spacing: Δy = λ D / d   •   Single-Slit Minima: a sinθ = m λ",
                        "Diffraction Grating (N lines/m): d = 1 / N   •   d sinθ = n λ",
                    ),
                ),
                workedExamples = listOf(
                    "Green light λ = 500 nm hits slits spaced d = 0.25 mm with screen at D = 2.0 m: fringe spacing Δy = (500×10⁻⁹ × 2.0) / (0.25×10⁻³) = 4.0 mm.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ph_ex3",
                        question = "In Young's double-slit experiment, what path difference between two coherent waves produces a bright constructive fringe?",
                        options = listOf("Integer multiples mλ", "Half-odd multiples (m + ½)λ", "Quarter wavelengths λ/4", "Zero only"),
                        correctOptionIndex = 0,
                        answerExplanation = "Waves arrive in phase to interfere constructively whenever path difference equals mλ (m = 0, 1, 2...).",
                    ),
                ),
            ),
            // Preserve "ph_l2" on Unit 4: Electrostatics!
            CourseLesson(
                id = "ph_l2",
                number = 4,
                unitTitle = "Unit 4 • Electrostatics",
                title = "Coulomb's Law, Electric Potential & Dielectrics",
                subtitle = "4.1–4.3 Gauss Flux, Potential V = kQ/r & Capacitor Energy",
                objectives = listOf(
                    "Apply Coulomb's law and electric flux Φ_E = E A cosθ = Q_enc / ε₀",
                    "Calculate electric potential V = kQ/r and potential difference ΔV = −E Δd",
                    "Evaluate capacitor networks with dielectric constants κ and stored energy U = ½ C V²",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "V = kQ/r",
                lessonText = TextbookBookRepository.unitFullText("physics_g12", 4, "Coulomb's law, Gauss's flux, electric potential V = kQ/r, capacitors, and dielectrics."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g12",
                    4,
                    listOf(
                        "Potential: V = kQ / r   •   Uniform Field: E = −ΔV / Δd",
                        "Capacitor: C = Q / V = κ ε₀ A / d   •   Energy: U = ½ C V²",
                        "Series: C_eq = (C₁C₂)/(C₁+C₂)   •   Parallel: C_eq = C₁ + C₂",
                    ),
                ),
                workedExamples = listOf(
                    "Two 6 μF and 3 μF capacitors in series combine to C_eq = (6×3)/(6+3) = 2 μF; in parallel they give 6 + 3 = 9 μF.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ph_ex4",
                        question = "What is the equivalent capacitance of two 6 μF capacitors connected in parallel?",
                        options = listOf("3 μF", "6 μF", "12 μF", "36 μF"),
                        correctOptionIndex = 2,
                        answerExplanation = "Parallel capacitors add directly: C_eq = 6 μF + 6 μF = 12 μF.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12ph_u5",
                number = 5,
                unitTitle = "Unit 5 • Steady Electric Current",
                title = "Kirchhoff's Rules, Wheatstone Bridge & Potentiometer",
                subtitle = "5.1–5.4 Drift Velocity, Multi-Loop Analysis & Null Precision Bridges",
                objectives = listOf(
                    "Relate microscopic drift velocity I = n A v_d q and resistivity R = ρ L / A",
                    "Solve multi-source circuits systematically using Kirchhoff's Junction & Loop Rules",
                    "Balance Wheatstone bridges (R₁/R₂ = R₃/R₄) and calibrate EMF via a potentiometer",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "R₁R₄ = R₂R₃",
                lessonText = TextbookBookRepository.unitFullText("physics_g12", 5, "Drift velocity, Kirchhoff's circuit laws, Wheatstone bridges, and potentiometers."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g12",
                    5,
                    listOf(
                        "Drift Current: I = n A v_d e   •   Resistance: R = ρ L / A",
                        "Wheatstone Null Condition: R₁ / R₂ = R₃ / Rₓ",
                        "Potentiometer Null Condition: ε₁ / ε₂ = L₁ / L₂",
                    ),
                ),
                workedExamples = listOf(
                    "In a balanced meter bridge with known 10 Ω in the left gap and null point at L₁ = 40 cm (L₂ = 60 cm), Rₓ = 10 × (60/40) = 15 Ω.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ph_ex5",
                        question = "In a balanced Wheatstone bridge, what current flows through the central galvanometer?",
                        options = listOf("Zero", "Maximum battery current", "Half the supply current", "Alternating current"),
                        correctOptionIndex = 0,
                        answerExplanation = "Bridge balance occurs when both middle nodes are at equal potential, giving zero current across the galvanometer.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12ph_u6",
                number = 6,
                unitTitle = "Unit 6 • Magnetism",
                title = "Charged Particle Orbits, Ampere's Law & Earth Magnetism",
                subtitle = "6.1–6.6 Cyclotron Radius r = mv/qB, Biot-Savart & Torque on Coils",
                objectives = listOf(
                    "Compute circular cyclotron radius r = mv / (qB) and period T = 2πm / (qB)",
                    "Calculate magnetic torque τ = N B I A sinθ on rectangular motor/galvanometer coils",
                    "Apply Ampere's Circuital Law ∮ B·dl = μ₀ I_enc to straight wires, toroids, and solenoids",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "r = mv / qB",
                lessonText = TextbookBookRepository.unitFullText("physics_g12", 6, "Cyclotron motion, magnetic torque on current coils, Ampere's circuital law, and Earth magnetism."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g12",
                    6,
                    listOf(
                        "Cyclotron Radius: r = m v / (q B)   •   Period: T = 2π m / (q B)",
                        "Coil Torque: τ = N B I A sinθ   •   Ampere's Law: ∮ B·dl = μ₀ I_enc",
                        "Earth Field Component: B_total = √(B_H² + B_V²)   •   tan(dip) = B_V / B_H",
                    ),
                ),
                workedExamples = listOf(
                    "An electron (q = 1.6×10⁻¹⁹ C, m = 9.1×10⁻³¹ kg) moving at 2×10⁶ m/s in B = 0.01 T orbits with radius r ≈ 1.14 mm.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ph_ex6",
                        question = "If the speed of a proton orbiting perpendicular to a uniform magnetic field is doubled, its orbital radius r = mv/(qB):",
                        options = listOf("Doubles", "Halves", "Stays the same", "Quadruples"),
                        correctOptionIndex = 0,
                        answerExplanation = "Radius r = mv/(qB) is directly proportional to speed v (while cyclotron period T stays constant).",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12ph_u7",
                number = 7,
                unitTitle = "Unit 7 • EM Induction & AC",
                title = "Faraday/Lenz Induction, Generators & AC RLC Circuits",
                subtitle = "7.1–7.4 Transformers, Reactance, Impedance & Resonance Power Factor",
                objectives = listOf(
                    "Calculate induced EMF ε = −N ΔΦ_B / Δt and determine current direction via Lenz's Law",
                    "Analyze AC generators, RMS values (I_rms = I₀/√2), and step-up/step-down transformers",
                    "Compute inductive/capacitive reactance, RLC impedance Z, resonance f₀, and true power P = VI cosφ",
                ),
                durationMinutes = 55,
                isCompleted = false,
                isLocked = false,
                equationBadge = "ε = -N dΦ/dt",
                lessonText = TextbookBookRepository.unitFullText("physics_g12", 7, "Faraday/Lenz electromagnetic induction, AC generators, transformers, and series RLC impedance."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g12",
                    7,
                    listOf(
                        "Faraday/Lenz: ε = −N (ΔΦ_B / Δt)   •   Transformer: Vs / Vp = Ns / Np",
                        "Reactance: XL = 2π f L   •   XC = 1 / (2π f C)   •   Z = √(R² + (XL − XC)²)",
                        "Resonance: f₀ = 1 / (2π √(L C))   •   AC Power: P_avg = V_rms I_rms cosφ",
                    ),
                ),
                workedExamples = listOf(
                    "A series circuit with R = 30 Ω, XL = 70 Ω, XC = 30 Ω across 100 V_rms has Z = √(30² + 40²) = 50 Ω, current I = 2 A, and cosφ = 30/50 = 0.6.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ph_ex7",
                        question = "In a series RLC AC circuit, what condition defines electrical resonance?",
                        options = listOf("XL = XC so Z = R", "R = 0", "XL = 0", "Power factor cosφ = 0"),
                        correctOptionIndex = 0,
                        answerExplanation = "At resonant frequency f₀, inductive and capacitive reactances cancel (XL = XC), minimizing impedance Z = R and maximizing current.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g12ph_u8",
                number = 8,
                unitTitle = "Unit 8 • Atomic & Quantum Physics",
                title = "Photoelectric Effect, de Broglie Waves & Atomic Spectra",
                subtitle = "8.1–8.2 Wave–Particle Duality, Bohr Hydrogen Levels & X-Rays",
                objectives = listOf(
                    "Solve Einstein's photoelectric equation K_max = h f − φ and find threshold frequency f₀",
                    "Compute de Broglie wavelength λ = h / p for matter particles",
                    "Calculate Bohr hydrogen energy transitions ΔE = Eᵢ − Ef = h f and shortest X-ray λ_min",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "K = hf − φ",
                lessonText = TextbookBookRepository.unitFullText("physics_g12", 8, "Photoelectric effect, de Broglie matter waves, Bohr hydrogen levels, and atomic spectra."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g12",
                    8,
                    listOf(
                        "Photon & Photoelectric: E = h f   •   K_max = h f − φ = e V_stop",
                        "de Broglie Matter Wave: λ = h / (m v)",
                        "Hydrogen Atom Levels: E_n = −13.6 / n² eV   •   Rotational: τ = I α, L = I ω",
                    ),
                ),
                workedExamples = listOf(
                    "Photons of energy 4.2 eV strike potassium (work function φ = 2.2 eV): K_max = 4.2 − 2.2 = 2.0 eV ⇒ stopping potential Vs = 2.0 V.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g12ph_ex8",
                        question = "In the photoelectric effect, doubling the intensity of monochromatic light (above threshold frequency) causes:",
                        options = listOf(
                            "Twice as many electrons emitted per second, same K_max",
                            "Double the maximum kinetic energy of each electron",
                            "Zero electron emission",
                            "Half the work function",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Intensity controls photon arrival rate (photocurrent), whereas photon frequency f controls individual electron K_max = hf − φ.",
                    ),
                ),
            ),
        ).map { l ->
            FiveCoursesSubLessonsPart2.supplementFor(l.id)?.let { sup ->
                l.copy(subLessons = sup.subLessons, exercises = l.exercises + sup.extraExercises)
            } ?: l
        },
        notes = TextbookBookRepository.buildVerbatimUnitNotes(
            slug = "physics_g12",
            coursePrefix = "g12ph",
            chapterLabelPrefix = "Grade 12 Physics",
            unitTitles = listOf(
                "Thermodynamics",
                "Oscillations and Waves",
                "Wave Optics",
                "Electrostatics",
                "Steady Electric Current and Circuit Properties",
                "Magnetism",
                "Electromagnetic Induction and AC Circuits",
                "Atomic Physics",
            ),
        ) + listOf(
            NoteArticle(
                id = "note_g12ph_u1_u4",
                title = "Units 1–4: Thermodynamics, SHM, Wave Optics & Electrostatics",
                chapter = "Grade 12 Physics • Units 1–4",
                readTimeMinutes = 12,
                definition = "Master the First & Second Laws of Thermodynamics, Carnot cycles, SHM/Doppler waves, double-slit wave optics, and capacitor dielectrics.",
                formula = "ΔU = ΔQ + ΔW | η_c = 1 − Tc/Th | Δy = λD/d | C = κ ε₀ A / d",
                explanation = """
### Unit 1: Gas Processes Quick Map
• Isobaric (ΔP = 0): Q = n Cp ΔT, W_by = P ΔV.
• Isochoric (ΔV = 0): W = 0, Q = ΔU = n Cv ΔT.
• Isothermal (ΔT = 0): ΔU = 0, Q = W_by = nRT ln(Vf/Vi).
• Adiabatic (Q = 0): ΔU = −W_by, P V^γ = constant (γ = Cp/Cv).

### Units 2–3: Waves, Sound & Diffraction
• Doubling sound intensity increases decibels by +3 dB; 10× intensity adds +10 dB.
• In Young's double slit, immersing apparatus in water reduces wavelength λ' = λ / n, shrinking fringe spacing Δy!

### Unit 4: Capacitors & Dielectrics
[EXAM ALERT] Disconnected charged capacitor + dielectric inserted: Q constant, V drops to V/κ, energy U drops to U/κ. Connected to battery + dielectric: V constant, Q increases to κQ, energy rises to κU!
                """.trimIndent(),
                example = "Carnot Check: Never substitute °C into η = 1 − Tc/Th! Always add 273.15 first.",
                keyTakeaways = listOf(
                    "Entropy of an isolated system never decreases during spontaneous processes.",
                    "Diffraction minima for single slit use slit width a sinθ = mλ; double slit bright fringes use d sinθ = mλ.",
                    "Potential is scalar (adds algebraically), while electric field is vector.",
                ),
                isBookmarked = false,
                isRead = false,
            ),
            NoteArticle(
                id = "note_g12ph_u5_u8",
                title = "Units 5–8: Bridges, EM Induction, AC RLC & Quantum Physics",
                chapter = "Grade 12 Physics • Units 5–8",
                readTimeMinutes = 12,
                definition = "Essential Grade 12 second-half mastery: precision DC bridges, Lorentz cyclotron orbits, Faraday transformers, AC impedance/resonance, and quantum photons.",
                formula = "R₁/R₂ = R₃/R₄ | ε = −N dΦ/dt | Z = √(R² + (XL−XC)²) | K_max = hf − φ",
                explanation = """
### Unit 5–6: Wheatstone & Cyclotron Motion
• Magnetic force does ZERO work on a moving charge (F ⊥ v always), changing velocity direction while keeping kinetic energy constant!
• Potentiometer draws zero current from the test cell at balance, giving true EMF ε (not terminal voltage).

### Unit 7: Faraday Induction & AC Impedance
• Average power in AC circuits is dissipated ONLY in resistors: P = I_rms² R = V_rms I_rms cosφ (ideal inductors and capacitors consume zero average real power).

### Unit 8: Einstein Photoelectric & Bohr Atom
[FORMULA] Work Function φ = h f₀; Threshold Wavelength λ₀ = h c / φ; Photon Energy E(eV) ≈ 1240 / λ(nm).
                """.trimIndent(),
                example = "Photon Shortcut: A 310 nm UV photon carries E ≈ 1240 / 310 = 4.0 eV.",
                keyTakeaways = listOf(
                    "Step-up transformers raise voltage (Ns > Np) and reduce current proportionally (Is < Ip) to cut I²R line losses.",
                    "At AC resonance, XL = XC, impedance equals R, and phase angle φ = 0°.",
                    "Bohr transition from n = 3 to n = 2 emits red Balmer H-alpha line (ΔE = 1.89 eV).",
                ),
            ),
        ) + PhysicsGrade12NewCurriculumNotes.allUnitNotes.map { it.copy(isBookmarked = false, isRead = false) } +
            ExtremeSeriesNotesNatural.physicsNotes.map { it.copy(isBookmarked = false, isRead = false) },
        flashcards = listOf(
            FlashcardItem("fc_g12ph_1", "Unit 1 • Thermodynamics", "What happens to internal energy ΔU during an isothermal vs. adiabatic process?", "Isothermal: ΔT = 0 ⇒ ΔU = 0 (for ideal gas). Adiabatic: ΔQ = 0 ⇒ ΔU = ΔW."),
            FlashcardItem("fc_g12ph_2", "Unit 2 • SHM", "Where are speed and acceleration maximized during Simple Harmonic Motion?", "Speed is maximum at equilibrium (x = 0); acceleration is maximum at turning points (x = ±A)."),
            FlashcardItem("fc_g12ph_3", "Unit 3 • Optics", "What happens to Young's double-slit fringe spacing Δy if slit separation d decreases?", "Δy = λD / d increases—closer slits spread interference fringes wider apart."),
            FlashcardItem("fc_g12ph_4", "Unit 4 • Electrostatics", "How does inserting a dielectric (κ > 1) affect a capacitor's capacitance?", "C = κ ε₀ A / d increases by factor κ."),
            FlashcardItem("fc_g12ph_5", "Unit 6 • Magnetism", "Why does a uniform magnetic field never change the speed of a moving proton?", "Magnetic force q(v × B) is always perpendicular to velocity v, so it does zero work."),
            FlashcardItem("fc_g12ph_6", "Unit 7 • Induction & AC", "What does the negative sign in Faraday's Law ε = −N dΦ_B/dt represent?", "Lenz's Law: induced EMF creates current whose magnetic flux opposes the original flux change."),
            FlashcardItem("fc_g12ph_7", "Unit 8 • Quantum", "Write Einstein's photoelectric equation and define stopping potential Vs.", "K_max = h f − φ = e Vs; Vs is the reverse voltage just needed to halt the fastest photoelectrons."),
        ),
        videos = listOf(
            VideoLesson("vid_g12ph_1", 1, "Units 1–4: Carnot Cycles, Waves & Capacitor Networks", "High-yield Grade 12 thermodynamics, Doppler shifts, interference, and dielectrics.", "18:30", "smart_g12ph_1", 0.0f, false),
            VideoLesson("vid_g12ph_2", 2, "Units 5–8: Bridges, RLC Resonance & Photoelectric Effect", "Step-by-step phasor diagrams, Lenz's law drills, and Bohr spectral transitions.", "19:15", "smart_g12ph_2", 0.0f, false),
        ),
    )
}
