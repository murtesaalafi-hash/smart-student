package com.example.data

import com.example.model.*

object PhysicsGrade10Course {

    fun createCourse(): Course = Course(
        id = "course_g10_phys",
        title = "Physics",
        subject = "Physics",
        levelBadge = "Grade 10 • General",
        grade = GradeLevel.GRADE_10,
        description = "Complete 6-unit Grade 10 Physics curriculum covering vectors, uniformly accelerated motion, elasticity & static equilibrium, electricity, magnetism, and wave optics.",
        instructor = "Dr. Samuel Kebede",
        durationText = "11h 20m",
        totalLessonsLabel = "6 Units • 28 Lessons",
        rating = 4.9,
        progressPercent = 0,
        isEnrolled = true,
        isFavorite = false,
        isDownloaded = true,
        theme = SubjectTheme.PHYSICS,
        stream = AcademicStream.GENERAL,
        curriculumOrder = 2,
        coverTag = "6 Units • V=IR & Optics",
        overviewSummary = "Built directly from the complete 6-unit Grade 10 Physics curriculum: Vector Quantities, Uniformly Accelerated Motion, Elasticity & Equilibrium, Static & Current Electricity, Magnetism, and EM Waves & Geometrical Optics.",
        lessons = listOf(
            CourseLesson(
                id = "g10ph_l1",
                number = 1,
                unitTitle = "Unit 1 • Vector Quantities",
                title = "Scalars, Vectors, Addition & Resolution",
                subtitle = "1.1–1.5 Graphical & Analytical Vector Components",
                objectives = listOf(
                    "Distinguish scalar quantities (mass, time, speed) from vector quantities (displacement, velocity, force)",
                    "Represent vectors by magnitude, angle, and scale arrows",
                    "Add and subtract vectors using triangle, parallelogram, and analytical component methods",
                ),
                durationMinutes = 40,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Ax = A cosθ",
                lessonText = TextbookBookRepository.unitFullText("physics_g10", 1, "Physical quantities are grouped into scalars (completely specified by magnitude and unit, such as distance 50 m or temperature 25 °C) and vectors (requiring both magnitude and direction, such as displacement 50 m East or force 20 N downward)."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g10",
                    1,
                    listOf(
                        "Horizontal & Vertical Components: Ax = A cos θ   •   Ay = A sin θ",
                        "Resultant Magnitude: R = √(Rx² + Ry²)   •   Direction: θ = tan⁻¹(Ry / Rx)",
                        "Vector Subtraction: A − B = A + (−B) (reverse direction of B by 180°)",
                    ),
                ),
                workedExamples = listOf(
                    "A student walks 60 m East and 80 m North. Resultant displacement R = √(60² + 80²) = √10000 = 100 m at θ = tan⁻¹(80/60) ≈ 53.1° North of East.",
                    "A 100 N rope tension pulls at 37° above horizontal: Fx = 100 cos 37° ≈ 80 N and Fy = 100 sin 37° ≈ 60 N.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g10ph_ex1",
                        question = "Two perpendicular forces of 9 N East and 12 N North act on a crate. What is the magnitude of the resultant force?",
                        options = listOf("3 N", "15 N", "21 N", "108 N"),
                        correctOptionIndex = 1,
                        answerExplanation = "Using Pythagoras for perpendicular components: R = √(9² + 12²) = √(81 + 144) = √225 = 15 N.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g10ph_l2",
                number = 2,
                unitTitle = "Unit 2 • Kinematics",
                title = "Uniformly Accelerated Motion & Graphs",
                subtitle = "2.1–2.6 Equations of Motion, Free Fall & 1D Relative Velocity",
                objectives = listOf(
                    "Contrast position, distance, displacement, average velocity, and instantaneous velocity",
                    "Apply the four constant-acceleration equations to horizontal motion and vertical free fall",
                    "Interpret slopes and areas under s–t, v–t, and a–t graphs and compute 1D relative velocity",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "s = ut + ½at²",
                lessonText = TextbookBookRepository.unitFullText("physics_g10", 2, "Motion in a straight line is governed by position x, displacement Δx = x_f − x_i, average velocity v_avg = Δx / Δt, and acceleration a = (v − u) / t."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g10",
                    2,
                    listOf(
                        "v = u + a t   •   s = ½(u + v) t",
                        "s = u t + ½ a t²   •   v² = u² + 2 a s",
                        "Free Fall Height: h = ½ g t² (from rest, g ≈ 9.8 m/s²)   •   Relative Velocity: v_AB = v_A − v_B",
                    ),
                ),
                workedExamples = listOf(
                    "A bus accelerates uniformly from u = 4 m/s at a = 2 m/s² for t = 5 s: final speed v = 4 + 2(5) = 14 m/s, displacement s = 4(5) + ½(2)(25) = 45 m.",
                    "A stone dropped from a bridge hits water after 3 s: height h = ½(9.8)(3²) = 44.1 m.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g10ph_ex2",
                        question = "A car starts from rest and reaches 20 m/s in 4 s with uniform acceleration. How far does it travel during these 4 s?",
                        options = listOf("20 m", "40 m", "80 m", "160 m"),
                        correctOptionIndex = 1,
                        answerExplanation = "Acceleration a = 20 / 4 = 5 m/s², so s = ½ a t² = ½(5)(16) = 40 m (or s = ½(0 + 20)(4) = 40 m).",
                    ),
                ),
            ),
            CourseLesson(
                id = "g10ph_l3",
                number = 3,
                unitTitle = "Unit 3 • Solids & Statics",
                title = "Elasticity & Static Equilibrium of Rigid Bodies",
                subtitle = "3.1–3.5 Density, Stress, Strain, Young's Modulus & Torque Balance",
                objectives = listOf(
                    "Compare elastic and plastic deformation and define density and specific gravity",
                    "Calculate tensile stress, tensile strain, and Young's modulus for structural wires/rods",
                    "Solve rigid-body equilibrium beams using ΣF = 0 and Στ = 0",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "Y = σ / ε",
                lessonText = TextbookBookRepository.unitFullText("physics_g10", 3, "Materials that recover their original dimensions when external deforming forces are removed exhibit elasticity (Hooke's regime), whereas permanent shape change indicates plasticity."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g10",
                    3,
                    listOf(
                        "Density: ρ = m / V   •   Specific Gravity = ρ_substance / ρ_water",
                        "Stress: σ = F / A (Pa)   •   Strain: ε = ΔL / L₀   •   Young's Modulus: Y = (F · L₀) / (A · ΔL)",
                        "Equilibrium: ΣF = 0 (1st Condition)   •   Στ = Σ(F · r⊥) = 0 (2nd Condition)",
                    ),
                ),
                workedExamples = listOf(
                    "A 2 m steel wire of area 1×10⁻⁶ m² carries 200 N with Y = 2×10¹¹ Pa: extension ΔL = (200×2)/(1×10⁻⁶ × 2×10¹¹) = 0.002 m = 2 mm.",
                    "A uniform meter stick pivoted at 50 cm balances a 6 N weight at 20 cm with a weight W at 80 cm: 6(30) = W(30) ⇒ W = 6 N.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g10ph_ex3",
                        question = "Which pair of conditions guarantees complete static equilibrium of a rigid beam?",
                        options = listOf(
                            "Net force equals zero and net torque equals zero",
                            "Net force is positive and net torque is zero",
                            "Mass equals volume and stress equals strain",
                            "Velocity is increasing linearly with time",
                        ),
                        correctOptionIndex = 0,
                        answerExplanation = "Translational equilibrium requires ΣF = 0 and rotational equilibrium requires Στ = 0.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g10ph_l4",
                number = 4,
                unitTitle = "Unit 4 • Electricity",
                title = "Static & Current Electricity, Ohm's Law & Circuits",
                subtitle = "4.1–4.11 Charges, Coulomb's Law, Resistors, Meters & Safety",
                objectives = listOf(
                    "Explain charging by friction, conduction, induction, and electroscope detection",
                    "Calculate electrostatic force via Coulomb's law and electric field strength E = F / q",
                    "Analyze series/parallel DC resistor circuits, Ohm's law, voltmeter/ammeter hookups, and fuses",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "V = I · R",
                lessonText = TextbookBookRepository.unitFullText("physics_g10", 4, "Electric charge is quantized in multiples of elementary charge e = 1.6×10⁻¹⁹ C and conserved during charging by friction, conduction, or induction."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g10",
                    4,
                    listOf(
                        "Coulomb's Law: F = k |q₁ q₂| / r²   •   Electric Field: E = F / q = k|Q| / r²",
                        "Current: I = Q / t   •   Ohm's Law: V = I R   •   Power: P = V I = I² R = V² / R",
                        "Series: R_eq = R₁ + R₂   •   Parallel: 1/R_eq = 1/R₁ + 1/R₂",
                    ),
                ),
                workedExamples = listOf(
                    "Two 6 Ω resistors in parallel yield R_p = (6×6)/(6+6) = 3 Ω. Connected in series with a 5 Ω resistor across 24 V gives R_total = 8 Ω and I = 24 / 8 = 3 A.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g10ph_ex4",
                        question = "Three resistors of 4 Ω, 6 Ω, and 12 Ω are connected in parallel. What is their equivalent resistance?",
                        options = listOf("2 Ω", "6 Ω", "11 Ω", "22 Ω"),
                        correctOptionIndex = 0,
                        answerExplanation = "1/R_eq = 1/4 + 1/6 + 1/12 = (3 + 2 + 1)/12 = 6/12 = 1/2 ⇒ R_eq = 2 Ω.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g10ph_l5",
                number = 5,
                unitTitle = "Unit 5 • Electromagnetism",
                title = "Magnetism, Magnetic Forces & Parallel Conductors",
                subtitle = "5.1–5.8 Earth's Field, Moving Charges, F = BIL & Electric Motors",
                objectives = listOf(
                    "Map magnetic field lines around bar magnets, Earth, straight conductors, and solenoids",
                    "Compute magnetic force on moving charges (F = qvB sinθ) and wires (F = BIL sinθ)",
                    "Explain forces between parallel current-carrying wires and DC motor operation",
                ),
                durationMinutes = 45,
                isCompleted = false,
                isLocked = false,
                equationBadge = "F = B I L",
                lessonText = TextbookBookRepository.unitFullText("physics_g10", 5, "Magnetic poles always occur in North–South pairs; field lines leave North and enter South outside a magnet."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g10",
                    5,
                    listOf(
                        "Force on Charge: F = q v B sinθ   •   Force on Wire: F = B I L sinθ",
                        "Long Straight Wire: B = μ₀ I / (2π r)   •   Solenoid: B = μ₀ n I",
                        "Parallel Wires Force/Length: F/L = μ₀ I₁ I₂ / (2π d)",
                    ),
                ),
                workedExamples = listOf(
                    "A 0.4 m wire carrying 5 A perpendicular (sin 90° = 1) to a 0.25 T field experiences F = 0.25 × 5 × 0.4 = 0.5 N.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g10ph_ex5",
                        question = "What happens between two long parallel wires carrying electric currents in the same direction?",
                        options = listOf("They attract each other", "They repel each other", "No magnetic force acts", "Current stops immediately"),
                        correctOptionIndex = 0,
                        answerExplanation = "By the right-hand rule and F = I L × B, parallel currents flowing in the same direction attract.",
                    ),
                ),
            ),
            CourseLesson(
                id = "g10ph_l6",
                number = 6,
                unitTitle = "Unit 6 • Waves & Optics",
                title = "EM Waves, Mirrors, Lenses & Color Vision",
                subtitle = "6.1–6.9 EM Spectrum, Snell's Law, Eye Defects & Primary Colors",
                objectives = listOf(
                    "Order the electromagnetic spectrum by wavelength/frequency using c = f λ",
                    "Apply laws of reflection, Snell's law, and the mirror/thin-lens formula 1/f = 1/u + 1/v",
                    "Diagnose myopia/hyperopia corrections and explain RGB additive vs CMY subtractive color mixing",
                ),
                durationMinutes = 50,
                isCompleted = false,
                isLocked = false,
                equationBadge = "1/f = 1/u + 1/v",
                lessonText = TextbookBookRepository.unitFullText("physics_g10", 6, "Electromagnetic waves are transverse oscillations of perpendicular E and B fields traveling in vacuum at c = 3.0×10⁸ m/s."),
                formulas = TextbookBookRepository.unitFormulas(
                    "physics_g10",
                    6,
                    listOf(
                        "Wave Speed: c = f λ (3.0×10⁸ m/s)   •   Snell's Law: n₁ sin θ₁ = n₂ sin θ₂",
                        "Mirror/Lens Equation: 1/f = 1/u + 1/v   •   Power (Diopters): P = 1 / f(m)",
                        "Additive Light: Red + Green = Yellow   •   Red + Green + Blue = White",
                    ),
                ),
                workedExamples = listOf(
                    "An object placed u = 30 cm from a convex lens of f = 10 cm forms a real inverted image at 1/v = 1/10 − 1/30 = 2/30 ⇒ v = 15 cm, m = -0.5.",
                ),
                exercises = listOf(
                    LessonExercise(
                        id = "g10ph_ex6",
                        question = "Which lens corrects myopia (short-sightedness), where distant images focus in front of the retina?",
                        options = listOf("Concave (diverging) lens", "Convex (converging) lens", "Plane mirror", "Glass prism"),
                        correctOptionIndex = 0,
                        answerExplanation = "A concave diverging lens spreads incoming parallel rays slightly so the eye lens focuses them cleanly onto the retina.",
                    ),
                ),
            ),
        ).map { l ->
            FiveCoursesSubLessonsPart2.supplementFor(l.id)?.let { sup ->
                l.copy(subLessons = sup.subLessons, exercises = l.exercises + sup.extraExercises)
            } ?: l
        },
        notes = TextbookBookRepository.buildVerbatimUnitNotes(
            slug = "physics_g10",
            coursePrefix = "g10ph",
            chapterLabelPrefix = "Grade 10 Physics",
            unitTitles = listOf(
                "Vector Quantities",
                "Uniformly Accelerated Motion",
                "Elasticity & Static Equilibrium of Rigid Bodies",
                "Static and Current Electricity",
                "Magnetism",
                "Electromagnetic Waves and Geometrical Optics",
            ),
        ) + listOf(
            NoteArticle(
                id = "note_g10ph_u1_u3",
                title = "Units 1–3: Vectors, Kinematics & Rigid-Body Equilibrium",
                chapter = "Grade 10 Physics • Units 1–3",
                readTimeMinutes = 10,
                definition = "Vectors encode direction alongside magnitude, kinematics describes constant acceleration in 1D, and static equilibrium links Hooke's elasticity with balanced forces and torques.",
                formula = "Ax = A cosθ | v² = u² + 2as | Y = (F·L₀)/(A·ΔL) | ΣF = 0 & Στ = 0",
                explanation = """
### Unit 1: Vectors & Analytical Resolution
• Triangle vs. Parallelogram Rules: Graphical addition places arrows head-to-tail; subtraction adds the reversed vector −B.
• Analytical Components: Break every vector along x and y axes (Ax = A cosθ, Ay = A sinθ), sum Rx and Ry separately, then recombine R = √(Rx² + Ry²).

### Unit 2: Uniformly Accelerated Motion (UAM)
• Graphs: Slope of x–t = velocity; slope of v–t = acceleration; area under v–t = displacement.
• Free Fall: Neglecting air resistance, all bodies accelerate downward at g ≈ 9.8 m/s² regardless of mass.
[FORMULA] v = u + at  |  s = ut + ½at²  |  v² = u² + 2as

### Unit 3: Elasticity & Conditions of Equilibrium
• Young's Modulus: Stiffness constant Y = Stress / Strain = (F/A)/(ΔL/L₀), measured in N/m² (Pa).
• Two Equilibrium Rules: First condition (ΣFx = 0, ΣFy = 0) prevents linear drift; Second condition (Στ = 0) prevents rotation.
                """.trimIndent(),
                example = "Beam Check: If a uniform 40 N plank of length 4 m rests on a fulcrum at 1.5 m from the left end, its own weight acts at its center (2.0 m), producing clockwise torque 40 × 0.5 = 20 N·m.",
                keyTakeaways = listOf(
                    "Always resolve oblique forces into horizontal and vertical components before adding.",
                    "On a v–t graph, downward slope means negative acceleration; area below the axis is negative displacement.",
                    "Stress has units of Pascals (N/m²) whereas strain is dimensionless.",
                ),
                isBookmarked = false,
                isRead = false,
            ),
            NoteArticle(
                id = "note_g10ph_u4_u6",
                title = "Units 4–6: Electricity, Magnetism & Geometrical Optics",
                chapter = "Grade 10 Physics • Units 4–6",
                readTimeMinutes = 11,
                definition = "Electrostatic charges, ohmic DC circuits, Lorentz magnetic forces, and electromagnetic/optical wave behavior form the core second-semester Grade 10 Physics track.",
                formula = "F = k|q₁q₂|/r² | V = IR | F = BIL sinθ | n₁sinθ₁ = n₂sinθ₂ | 1/f = 1/u + 1/v",
                explanation = """
### Unit 4: Static & Current Electricity
• Gold-Leaf Electroscope: Detects sign and presence of net charge via leaf divergence.
• Circuit Hookup: Ammeters MUST go in series (near-zero resistance); Voltmeters MUST go in parallel (very high resistance).
• Safety: Fuses melt when current exceeds safe rating; earth wires channel fault current safely to ground.

### Unit 5: Magnetism & Electromagnetism
• Parallel Conductors: Same-direction currents attract; opposite-direction currents repel.
• Lorentz Force: F = qvB sinθ acts perpendicular to both v and B, curving charges into circular paths.

### Unit 6: EM Waves, Mirrors, Lenses & Colors
• Total Internal Reflection: Occurs only when light travels from denser to rarer medium (n₁ > n₂) at θᵢ > θc.
[COMPARISON] Light Mixing (Additive RGB): Red + Green = Yellow, Blue + Green = Cyan, Red + Blue = Magenta. Pigment Mixing (Subtractive CMY): absorbs complementary light wavelengths.
                """.trimIndent(),
                example = "Refraction Check: Water (n = 1.33) has critical angle θc = sin⁻¹(1/1.33) ≈ 48.8° into air.",
                keyTakeaways = listOf(
                    "Parallel resistance is always smaller than the smallest individual branch resistor.",
                    "A stationary charge experiences zero magnetic force (F = q·0·B = 0).",
                    "Convex lenses converge parallel light (+f) to correct hyperopia; concave lenses diverge (−f) to correct myopia.",
                ),
            ),
        ),
        flashcards = listOf(
            FlashcardItem("fc_g10ph_1", "Unit 1 • Vectors", "How do you calculate the horizontal and vertical components of vector A at angle θ?", "Ax = A cos θ and Ay = A sin θ."),
            FlashcardItem("fc_g10ph_2", "Unit 2 • Motion", "What do the slope and area of a velocity–time graph represent?", "Slope = acceleration (Δv/Δt); area under curve = displacement."),
            FlashcardItem("fc_g10ph_3", "Unit 3 • Elasticity", "Define Young's Modulus (Y) and state its SI unit.", "Y = Tensile Stress / Tensile Strain = (F·L₀)/(A·ΔL); SI unit is Pascal (N/m²)."),
            FlashcardItem("fc_g10ph_4", "Unit 4 • Electricity", "Why is an ammeter connected in series and a voltmeter in parallel?", "An ammeter measures current flowing through the loop (low resistance); a voltmeter measures potential difference across two points (high resistance)."),
            FlashcardItem("fc_g10ph_5", "Unit 5 • Magnetism", "When do two parallel current-carrying conductors attract each other?", "When their electric currents flow in the same direction."),
            FlashcardItem("fc_g10ph_6", "Unit 6 • Optics", "Name the three additive primary colors of light and what they combine to form.", "Red, Green, and Blue; together in equal intensity they form White light."),
        ),
        videos = listOf(
            VideoLesson("vid_g10ph_1", 1, "Unit 1–3: Vectors, Motion Graphs & Young's Modulus", "Step-by-step derivations of vector components, kinematic equations, and rigid-body torque balance.", "15:30", "smart_g10ph_1", 0.0f, false),
            VideoLesson("vid_g10ph_2", 2, "Unit 4–6: Series/Parallel Circuits, Lorentz Force & Thin Lenses", "Worked exam drills on Ohm's law, magnetic forces, Snell's law, and eye defect lenses.", "17:45", "smart_g10ph_2", 0.0f, false),
        ),
    )
}
