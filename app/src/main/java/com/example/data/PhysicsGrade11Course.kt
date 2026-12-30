package com.example.data

import com.example.model.*

object PhysicsGrade11Course {

    fun createCourse(): Course = Course(
        id = "course_g11_phys",
        title = "Physics",
        subject = "Physics",
        levelBadge = "Grade 11 • Natural Sci",
        grade = GradeLevel.GRADE_11,
        description = "Complete 7-unit Grade 11 Natural Science Physics course (FDRE MoE): Physics & Society, Vectors, 1D/2D Motion, Dynamics & Momentum, Heat & Calorimetry, Electrostatics/Circuits, and Nuclear Physics.",
        instructor = "Dr. Samuel Kebede",
        durationText = "13h 15m",
        totalLessonsLabel = "7 Units • 30 Lessons",
        rating = 4.9,
        progressPercent = 0,
        isEnrolled = true,
        isFavorite = false,
        isDownloaded = true,
        theme = SubjectTheme.PHYSICS,
        stream = AcademicStream.NATURAL_SCIENCE,
        curriculumOrder = 2,
        coverTag = "7 Units • p=mv & Nuclear",
        overviewSummary = "Covers all 7 units of the Grade 11 Physics curriculum: Scientific Method, Vectors & Products, Projectile & Circular Motion, Dynamics/Momentum/Friction, Calorimetry & Heat Transfer, Capacitors & Kirchhoff Circuits, and Nuclear Decay.",
        updatedAtMillis = 1765700000000L,
        lessons = listOf(
            CourseLesson(
                id = "g11ph_u1",
                number = 1,
                unitTitle = "Unit 1 • Physics & Human Society",
                title = "Nature of Physics, Scientific Method & Technology",
                subtitle = "Branches of Physics, Scientific Communities & Innovations",
                objectives = listOf(
                    "Connect classical mechanics, thermodynamics, electromagnetism, optics, and modern physics",
                    "Trace the scientific method steps from observation and hypothesis to controlled testing",
                    "Appreciate Ethiopian and global contributions linking physics to renewable energy, medicine, and IT",
                ),
                durationMinutes = 30,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Method & Society",
                lessonText = TextbookBookRepository.unitFullText("physics_g11", 1, "Physics investigates matter, energy, space, and time at all scales."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g11",
                    1,
                    listOf(
                        "Scientific Cycle: Observation → Question → Hypothesis → Controlled Experiment → Analysis → Theory",
                        "SI Base Units: m (length), kg (mass), s (time), A (current), K (temp), mol (amount), cd (intensity)",
                    ),
                ),
                workedExamples = listOf(
                    "Dimensional check: Kinetic energy ½mv² has units kg·(m/s)² = kg·m²/s² = Joules, matching Work F·d = (kg·m/s²)·m.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ph_ex_u1",
                        question = "Which branch of physics specifically governs nuclear reactors, radioactive decay, and particle binding energy?",
                        options = listOf("Nuclear physics", "Geometrical optics", "Acoustics", "Hydrostatics"),
                        correctOptionIndex = 0,
                        answerExplanation = "Nuclear physics studies atomic nuclei, binding energy, radioactive decay, fission, and fusion.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g11ph_u2",
                number = 2,
                unitTitle = "Unit 2 • Vectors",
                title = "Vector Algebra, Unit Vectors & Products",
                subtitle = "Graphical Addition, Components, Dot Product & Cross Product",
                objectives = listOf(
                    "Express 2D and 3D vectors in unit-vector notation Ax î + Ay ĵ + Az k̂",
                    "Compute scalar (dot) products A · B = AB cosθ to find work and angles",
                    "Evaluate vector (cross) products A × B and apply the right-hand rule for torque",
                ),
                durationMinutes = 40,
                isCompleted = false,
                isLocked = false,
                equationBadge = "A · B = AB cosθ",
                lessonText = TextbookBookRepository.unitFullText("physics_g11", 2, "Vectors in three dimensions are written using mutually perpendicular unit vectors î, ĵ, and k̂ as A = Ax î + Ay ĵ + Az k̂."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g11",
                    2,
                    listOf(
                        "Dot Product: A · B = AB cosθ = AxBx + AyBy + AzBz",
                        "Cross Product: |A × B| = AB sinθ   •   î × ĵ = k̂,  ĵ × k̂ = î,  k̂ × î = ĵ",
                        "Unit Vector: û = A / |A|",
                    ),
                ),
                workedExamples = listOf(
                    "If A = 3î + 4ĵ and B = 4î − 3ĵ, then A · B = (3)(4) + (4)(-3) = 12 − 12 = 0, confirming θ = 90°.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ph_ex_u2",
                        question = "If A = 2î + 3ĵ and B = 5î − 2ĵ, what is the dot product A · B?",
                        options = listOf("4", "10", "16", "−6"),
                        correctOptionIndex = 0,
                        answerExplanation = "A · B = (2)(5) + (3)(-2) = 10 − 6 = 4.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g11ph_u3",
                number = 3,
                unitTitle = "Unit 3 • 1D & 2D Motion",
                title = "Kinematics, Projectiles, Circular Motion & Gravitation",
                subtitle = "Projectile Trajectories, Centripetal Acceleration & Kepler/Newton Orbits",
                objectives = listOf(
                    "Analyze uniformly accelerated 1D motion graphs and free fall",
                    "Solve projectile time of flight, maximum height, and horizontal range problems",
                    "Apply uniform circular motion Fc = mv²/r and universal gravitation F = Gm₁m₂/r²",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "R = u²sin2θ / g",
                lessonText = TextbookBookRepository.unitFullText("physics_g11", 3, "Two-dimensional projectile motion decomposes into independent horizontal and vertical components."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g11",
                    3,
                    listOf(
                        "Time of Flight: T = (2u sinθ)/g   •   Max Height: H = (u² sin²θ)/(2g)   •   Range: R = (u² sin 2θ)/g",
                        "Centripetal Force: Fc = m v² / r = m ω² r",
                        "Universal Gravitation: Fg = G m₁ m₂ / r² (G = 6.67×10⁻¹¹ N·m²/kg²)",
                    ),
                ),
                workedExamples = listOf(
                    "A ball kicked at 20 m/s at 30° above level ground (g = 10 m/s²): T = 2(20)(0.5)/10 = 2.0 s, H = (400×0.25)/20 = 5.0 m, R = 400×sin60°/10 ≈ 34.6 m.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ph_ex_u3",
                        question = "A projectile is launched over level ground at speed u. Ignoring air resistance, which angle maximizes horizontal range?",
                        options = listOf("30°", "45°", "60°", "90°"),
                        correctOptionIndex = 1,
                        answerExplanation = "Since R = u² sin(2θ)/g, sin(2θ) reaches its maximum value of 1 when 2θ = 90°, i.e., θ = 45°.",
                    ),
                ),
            ),
            // Preserve exact ID "g11ph_l1" for Grade 11 Physics Momentum & Impulse + Dynamics!
            CourseLesson(
                id = "g11ph_l1",
                number = 4,
                unitTitle = "Unit 4 • Dynamics",
                title = "Dynamics: Momentum, Impulse, Forces & Friction",
                subtitle = "p = m · v, J = F·Δt = Δp, Friction & Center of Mass",
                objectives = listOf(
                    "Apply Newton's three laws and static/kinetic friction (fs ≤ μs N, fk = μk N) on level and inclined planes",
                    "Calculate linear momentum p = mv and impulse J = F·Δt = Δp in collisions",
                    "Distinguish elastic vs. inelastic collisions and locate system center of mass",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "p = m · v",
                lessonText = TextbookBookRepository.unitFullText("physics_g11", 4, "Newton's Laws, friction, linear momentum p = m·v, and impulse J = F·Δt = Δp."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g11",
                    4,
                    listOf(
                        "Momentum: p = m · v   •   Impulse: J = F · Δt = Δp = m(v_f − v_i)",
                        "Collision Conservation: m₁v₁ᵢ + m₂v₂ᵢ = m₁v₁f + m₂v₂f",
                        "Friction: fs ≤ μs N,  fk = μk N   •   Inclined Plane: mg sinθ (downslope), N = mg cosθ",
                    ),
                ),
                workedExamples = listOf(
                    "A 2 kg ball moving at 6 m/s has momentum p = 2 × 6 = 12 kg·m/s. Stopping it in 0.2 s requires average force F = 12 / 0.2 = 60 N.",
                    "A 4 kg cart at 5 m/s collides and sticks to a stationary 1 kg cart: v_f = (4×5)/(4+1) = 4 m/s.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ph_ex_l1",
                        question = "A 3 kg trolley moves at 4 m/s. What is its linear momentum?",
                        options = listOf("7 kg·m/s", "12 kg·m/s", "1.33 kg·m/s", "24 kg·m/s"),
                        correctOptionIndex = 1,
                        answerExplanation = "p = m · v = 3 kg × 4 m/s = 12 kg·m/s.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g11ph_u5",
                number = 5,
                unitTitle = "Unit 5 • Thermal Physics",
                title = "Heat Conduction, Thermal Expansion & Calorimetry",
                subtitle = "Specific Heat Q = mcΔT, Latent Heat Q = mL & Heat Transfer",
                objectives = listOf(
                    "Convert among Celsius, Fahrenheit, and Kelvin scales and calculate linear/volume expansion",
                    "Solve calorimetry energy-balance problems involving specific heat and phase changes",
                    "Compare conduction (Fourier rate), convection currents, and thermal radiation",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Q = m c ΔT",
                lessonText = TextbookBookRepository.unitFullText("physics_g11", 5, "Temperature, thermal expansion, specific heat Q = m c ΔT, latent heat, and heat transfer."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g11",
                    5,
                    listOf(
                        "Linear Expansion: ΔL = α L₀ ΔT   •   Volume Expansion: ΔV = β V₀ ΔT (β ≈ 3α)",
                        "Sensible Heat: Q = m c ΔT   •   Latent Heat: Q = m L",
                        "Conduction Rate: H = k A (T_hot − T_cold) / d",
                    ),
                ),
                workedExamples = listOf(
                    "Heating 2 kg of water (c = 4200 J/kg·K) from 20 °C to 70 °C requires Q = 2 × 4200 × 50 = 420,000 J = 420 kJ.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ph_ex_u5",
                        question = "During melting of ice at a steady 0 °C, absorbed thermal energy is used to:",
                        options = listOf(
                            "Break intermolecular bonds without raising temperature",
                            "Increase the temperature to 100 °C",
                            "Decrease water's mass",
                            "Eliminate latent heat",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Latent heat of fusion supplies potential energy to break rigid crystal bonds at constant 0 °C.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g11ph_u6",
                number = 6,
                unitTitle = "Unit 6 • Electrostatics & Circuits",
                title = "Electric Field, Capacitance & Kirchhoff's Circuit Rules",
                subtitle = "Potential, Capacitors, Internal Resistance & Multi-Loop Networks",
                objectives = listOf(
                    "Compute electric field and potential around point charges and uniform plates",
                    "Calculate capacitance C = ε₀A/d, stored energy ½CV², and series/parallel combinations",
                    "Apply Kirchhoff's Junction Rule (ΣI_in = ΣI_out) and Loop Rule (ΣΔV = 0)",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "ΣΔV = 0",
                lessonText = TextbookBookRepository.unitFullText("physics_g11", 6, "Electrostatics, parallel-plate capacitance, and Kirchhoff's circuit laws."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g11",
                    6,
                    listOf(
                        "Parallel-Plate Capacitor: C = κ ε₀ A / d   •   Energy: U = ½ C V² = ½ Q V",
                        "Series Capacitors: 1/C_eq = 1/C₁ + 1/C₂   •   Parallel Capacitors: C_eq = C₁ + C₂",
                        "Terminal Voltage: V = ε − I r   •   Kirchhoff: ΣI = 0,  ΣΔV = 0",
                    ),
                ),
                workedExamples = listOf(
                    "A 12 V battery with internal resistance 1 Ω drives a 5 Ω lamp: I = 12 / (5 + 1) = 2 A, terminal voltage V = 12 − 2(1) = 10 V.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ph_ex_u6",
                        question = "Kirchhoff's Loop Rule (ΣΔV = 0 around any closed circuit loop) is a direct consequence of conservation of:",
                        options = listOf("Energy", "Magnetic flux", "Mass", "Momentum"),
                        correctOptionIndex = 0,
                        answerExplanation = "Electrostatic potential is energy per unit charge, so net energy gain/loss around a closed loop sums to zero.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g11ph_u7",
                number = 7,
                unitTitle = "Unit 7 • Nuclear Physics",
                title = "Radioactivity, Binding Energy, Half-Life & Fission/Fusion",
                subtitle = "α/β/γ Decay, Mass Defect E = Δmc² & Nuclear Applications",
                objectives = listOf(
                    "Interpret nuclear notation ^A_Z X and distinguish isotopes of an element",
                    "Compute mass defect Δm and nuclear binding energy via E = Δm c²",
                    "Balance α/β/γ decay equations and calculate remaining nuclei with N = N₀(½)^(t/T½)",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "E = Δm c²",
                lessonText = TextbookBookRepository.unitFullText("physics_g11", 7, "Nuclear structure, binding energy E = Δm c², α/β/γ decay, half-life, fission and fusion."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g11",
                    7,
                    listOf(
                        "Alpha Decay: ^A_Z X → ^(A−4)_(Z−2) Y + ⁴₂He   •   Beta⁻ Decay: ^A_Z X → ^A_(Z+1) Y + ⁰₋₁e + ν̄",
                        "Binding Energy: E = Δm c²   (1 u = 931.5 MeV)",
                        "Half-Life Law: N(t) = N₀ · (1/2)^(t / T½)   •   Activity: A = λ N",
                    ),
                ),
                workedExamples = listOf(
                    "A 64 g sample of radioisotope with T½ = 5 days leaves 64 × (1/2)^(15/5) = 64 / 8 = 8 g undecayed after 15 days.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g11ph_ex_u7",
                        question = "When a nucleus of Thorium-234 (Z = 90) emits a beta-minus particle (⁰₋₁e), what are A and Z of the daughter nucleus?",
                        options = listOf("A = 234, Z = 91", "A = 230, Z = 88", "A = 234, Z = 89", "A = 233, Z = 90"),
                        correctOptionIndex = 0,
                        answerExplanation = "A neutron converts into a proton + electron: mass number A stays 234 while atomic number Z increases from 90 to 91 (Protactinium).",
                    ),
                ),
            ),
        ).map { l ->
            FiveCoursesSubLessonsPart2.supplementFor(l.id)?.let { sup ->
                l.copy(subLessons = sup.subLessons, exercises = l.exercises + sup.extraExercises)
            } ?: l
        },
        notes = TextbookBookRepository.buildVerbatimUnitNotes(
            slug = "physics_g11",
            coursePrefix = "g11ph",
            chapterLabelPrefix = "Grade 11 Physics",
            unitTitles = listOf(
                "Physics and Human Society",
                "Vectors",
                "Motion in One and Two Dimensions",
                "Dynamics",
                "Heat Conduction and Calorimetry",
                "Electrostatics and Electric Circuit",
                "Nuclear Physics",
            ),
        ) + listOf(
            NoteArticle(
                id = "note_g11ph_u1_u4",
                title = "Units 1–4: Vectors, 2D Projectiles, Circular Motion & Impulse",
                chapter = "Grade 11 Physics • Units 1–4",
                readTimeMinutes = 11,
                definition = "Vectors in 3D, parabolic projectile paths, centripetal acceleration, and impulse-momentum conservation form the foundation of Grade 11 Natural Science mechanics.",
                formula = "A·B = AB cosθ | R = u²sin2θ/g | Fc = mv²/r | J = FΔt = Δp",
                explanation = """
### Unit 2: Scalar vs. Vector Products
• Dot Product (A · B = AB cosθ): Symmetric scalar; equals zero when vectors are orthogonal (90°).
• Cross Product (A × B): Anticommutative vector (A × B = −B × A); equals zero when parallel (0° or 180°).

### Unit 3: Projectile & Circular Motion
• At the peak of an oblique projectile trajectory, vertical velocity vy = 0 while horizontal velocity remains vx = u cosθ (never zero unless launched vertically).
• Gravitational Field: Orbital speed v = √(GM/r) depends only on central planet mass M and radius r, not satellite mass.

### Unit 4: Dynamics, Friction & Collisions
[EXAM ALERT] Remember airbags and crumple zones do NOT reduce the momentum change Δp of a stopping passenger—they lengthen stopping time Δt to reduce impact force F = Δp / Δt!
                """.trimIndent(),
                example = "Friction Check: On a 30° incline, normal force N = mg cos30° and downslope gravity component is mg sin30° = 0.5 mg.",
                keyTakeaways = listOf(
                    "Horizontal and vertical projectile components share only one common variable: time t.",
                    "Static friction adjusts from 0 up to μs N; kinetic friction remains constant at μk N.",
                    "Total linear momentum is conserved in ALL isolated collisions, elastic or inelastic.",
                ),
                isBookmarked = false,
                isRead = false,
            ),
            NoteArticle(
                id = "note_g11ph_u5_u7",
                title = "Units 5–7: Calorimetry, Kirchhoff's Rules & Nuclear Decay",
                chapter = "Grade 11 Physics • Units 5–7",
                readTimeMinutes = 11,
                definition = "Thermal energy balances, multi-loop Kirchhoff circuit equations, capacitor networks, and radioactive half-life laws complete Grade 11 Natural Science Physics.",
                formula = "Q = mcΔT + mL | C = ε₀A/d | ΣI = 0 & ΣΔV = 0 | N = N₀(1/2)^(t/T½)",
                explanation = """
### Unit 5: Calorimetry & Phase Change
• Ice to Steam Check: Sum each segment separately (warm ice → melt at 0°C → warm water → boil at 100°C → heat steam).
• Area Expansion ≈ 2α and Volume Expansion ≈ 3α for isotropic solids.

### Unit 6: Capacitors & Kirchhoff Circuits
• Unlike resistors, PARALLEL capacitors add directly (C_eq = C₁ + C₂) while SERIES capacitors combine reciprocally (1/C_eq = 1/C₁ + 1/C₂).
• Loop Rule Sign Convention: Crossing a resistor in the direction of assumed current gives −IR; crossing a cell from − to + gives +ε.

### Unit 7: Nuclear Physics
• Alpha radiation has highest ionizing power but lowest penetration (stopped by paper/skin); Gamma rays penetrate deepest (require thick lead/concrete).
[FORMULA] Binding Energy per Nucleon peaks near Iron-56, explaining why light nuclei release energy by fusion and heavy Uranium-235 by fission.
                """.trimIndent(),
                example = "After 4 half-lives, only (1/2)⁴ = 1/16 (6.25%) of the original radioactive nuclei remain undecayed.",
                keyTakeaways = listOf(
                    "Temperature stays constant during melting and boiling while latent heat breaks bonds.",
                    "Capacitors combine opposite to resistors in series vs. parallel.",
                    "Both total nucleon number A and charge Z must balance in every nuclear equation.",
                ),
            ),
        ),
        flashcards = listOf(
            FlashcardItem("fc_g11ph_1", "Unit 2 • Vectors", "When does the dot product A · B equal zero for non-zero vectors?", "When A and B are perpendicular (θ = 90°, since cos 90° = 0)."),
            FlashcardItem("fc_g11ph_2", "Unit 3 • Projectiles", "What is the vertical velocity and acceleration at the highest point of an oblique projectile?", "Vertical velocity vy = 0, while acceleration remains g downward (~9.8 m/s²)."),
            FlashcardItem("fc_g11ph_3", "Unit 4 • Dynamics", "How do airbags reduce injury during collisions?", "They increase impact duration Δt, lowering average force F = Δp / Δt."),
            FlashcardItem("fc_g11ph_4", "Unit 5 • Thermal", "State the relation between linear expansion α and volume expansion β for solids.", "β ≈ 3α (and area expansion γ ≈ 2α)."),
            FlashcardItem("fc_g11ph_5", "Unit 6 • Circuits", "Contrast how series and parallel capacitors combine compared with resistors.", "Parallel capacitors add directly (C₁ + C₂); series capacitors combine reciprocally (1/C₁ + 1/C₂)."),
            FlashcardItem("fc_g11ph_6", "Unit 7 • Nuclear", "How do mass number A and atomic number Z change during alpha vs. beta-minus decay?", "Alpha: A drops by 4, Z drops by 2. Beta⁻: A stays constant, Z increases by 1."),
        ),
        videos = listOf(
            VideoLesson("vid_g11ph_1", 1, "Units 1–4: Dot/Cross Products, Projectiles & Collisions", "Master Grade 11 mechanics with derivations and ESSLCE-style worked numericals.", "16:40", "smart_g11ph_1", 0.0f, false),
            VideoLesson("vid_g11ph_2", 2, "Units 5–7: Calorimetry, Kirchhoff Loops & Nuclear Half-Life", "Clear step-by-step circuit loop setup, latent heat curves, and nuclear decay equations.", "18:10", "smart_g11ph_2", 0.0f, false),
        ),
    )
}
