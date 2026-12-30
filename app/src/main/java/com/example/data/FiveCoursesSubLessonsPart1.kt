package com.example.data

import com.example.model.LessonExercise
import com.example.model.SubLesson

data class UnitCurriculumSupplement(
    val subLessons: List<SubLesson>,
    val extraExercises: List<LessonExercise>,
)

/**
 * Structured unit sub-lessons and practice quiz expansions for:
 * - Grade 10 Physics (New Curriculum 6-unit textbook)
 * - Grade 11 Physics (New Curriculum 7-unit textbook)
 * - Grade 12 Physics (8-unit textbook + New Curriculum Units 1–5 synthesis)
 */
object FiveCoursesSubLessonsPart1 {

    val physicsGrade10: Map<String, UnitCurriculumSupplement> = mapOf(
        "g10ph_l1" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson(
                    id = "g10ph_l1_s1",
                    number = 1,
                    title = "1.1–1.2 Scalars, Vectors & Scale Representations",
                    content = "Physical quantities fall into scalars (completely described by magnitude + unit, e.g., distance, mass, temperature, speed, work) and vectors (requiring magnitude, unit, AND direction, e.g., displacement, velocity, acceleration, force, momentum). Graphically, vectors are drawn as scaled arrows oriented from tail to head.",
                    keyPoints = listOf("Negative vector −A has equal length but rotates 180° opposite A.", "Two vectors are equal only when both magnitude and direction match."),
                    formulas = listOf("Displacement Δx = x_final − x_initial", "Polar ↔ Compass bearing notation"),
                    workedExamples = listOf("Walking 30 m North then 30 m South yields 60 m distance but 0 m net displacement."),
                ),
                SubLesson(
                    id = "g10ph_l1_s2",
                    number = 2,
                    title = "1.3–1.4 Triangle & Parallelogram Vector Addition",
                    content = "Graphical vector addition connects arrows head-to-tail (Triangle/Polygon Rule) or draws both tails from a common vertex to construct a diagonal (Parallelogram Rule). Vector subtraction A − B equals A + (−B).",
                    keyPoints = listOf("Vector addition is commutative: A + B = B + A.", "Zero resultant forms a closed head-to-tail vector polygon."),
                    formulas = listOf("Cosine Law Resultant: R = √(A² + B² + 2AB cos θ)"),
                    workedExamples = listOf("Two forces 6 N and 8 N separated by 60° combine to R = √(36 + 64 + 2·6·8·0.5) = √148 ≈ 12.2 N."),
                ),
                SubLesson(
                    id = "g10ph_l1_s3",
                    number = 3,
                    title = "1.5 Analytical Component Resolution",
                    content = "Every 2D vector A at standard angle θ resolves orthogonally along x and y axes. Summing independent x-components and y-components simplifies multi-vector navigation and static force problems.",
                    keyPoints = listOf("Always resolve forces into x and y before combining non-collinear vectors.", "Quadrant signs of Rx and Ry pinpoint exact resultant angle θ."),
                    formulas = listOf("Ax = A cos θ,  Ay = A sin θ", "R = √(Rx² + Ry²),  θ = tan⁻¹(Ry / Rx)"),
                    workedExamples = listOf("A 50 N cable pulling at 53° (cos 53° ≈ 0.6, sin 53° ≈ 0.8) delivers Fx = 30 N and Fy = 40 N."),
                ),
            ),
            extraExercises = listOf(
                LessonExercise(
                    id = "g10ph_ex1b",
                    question = "Which list contains ONLY vector quantities?",
                    options = listOf("Displacement, velocity, force, acceleration", "Mass, speed, work, distance", "Temperature, density, force, volume", "Time, pressure, velocity, length"),
                    correctOptionIndex = 0,
                    answerExplanation = "Displacement, velocity, force, and acceleration each require both magnitude and direction.",
                ),
                LessonExercise(
                    id = "g10ph_ex1c",
                    question = "A hiker walks 5 km East and 12 km South. What is the magnitude of the resultant displacement?",
                    options = listOf("13 km", "7 km", "17 km", "60 km"),
                    correctOptionIndex = 0,
                    answerExplanation = "Perpendicular components satisfy Pythagoras: R = √(5² + 12²) = √169 = 13 km.",
                ),
            ),
        ),
        "g10ph_l2" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson(
                    id = "g10ph_l2_s1",
                    number = 1,
                    title = "2.1–2.2 Position, Average & Instantaneous Velocity",
                    content = "Average velocity v_avg = Δx / Δt measures overall displacement over elapsed time, whereas instantaneous velocity is the limiting tangent slope dx/dt at a single instant.",
                    keyPoints = listOf("Average speed ≥ |average velocity| because path length ≥ displacement magnitude.", "Uniform velocity maintains constant speed in an unchanging straight direction."),
                    formulas = listOf("v_avg = (x₂ − x₁) / (t₂ − t₁)", "a_avg = (v − u) / t"),
                    workedExamples = listOf("Traveling 120 km East in 2 h gives v_avg = 60 km/h East = 16.7 m/s East."),
                ),
                SubLesson(
                    id = "g10ph_l2_s2",
                    number = 2,
                    title = "2.3–2.4 Equations of Uniformly Accelerated Motion & Free Fall",
                    content = "When acceleration remains constant, four kinematic equations link u, v, a, t, and s. Vertical free fall is constant acceleration a = −g ≈ −9.8 m/s² near Earth's surface.",
                    keyPoints = listOf("At peak height of a vertically thrown stone, v = 0 while acceleration stays 9.8 m/s² downward.", "Stopping distance scales as u² (doubling speed quadruples braking distance)."),
                    formulas = listOf("v = u + at", "s = ut + ½at²", "v² = u² + 2as", "s = ½(u + v)t"),
                    workedExamples = listOf("Throwing upward at u = 19.6 m/s reaches H = u²/(2g) = 19.6² / 19.6 = 19.6 m in 2.0 s."),
                ),
                SubLesson(
                    id = "g10ph_l2_s3",
                    number = 3,
                    title = "2.5–2.6 Motion Graphs & Relative Velocity",
                    content = "Motion graphs reveal physical rates via geometry: slope of x–t is velocity; slope of v–t is acceleration; signed area under v–t equals displacement. Relative velocity compares motion between two observers.",
                    keyPoints = listOf("Horizontal line on a v–t graph indicates zero acceleration (constant velocity).", "Opposite-direction vehicles have relative approach speed equal to the sum vA + vB."),
                    formulas = listOf("Slope(x–t) = v", "Slope(v–t) = a", "Area(v–t) = Δx", "v_AB = v_A − v_B"),
                    workedExamples = listOf("Train A moves 25 m/s East and Train B moves 15 m/s West: v_AB = 25 − (−15) = 40 m/s East."),
                ),
            ),
            extraExercises = listOf(
                LessonExercise(
                    id = "g10ph_ex2b",
                    question = "What physical quantity is represented by the slope of a velocity–time (v–t) graph?",
                    options = listOf("Acceleration", "Displacement", "Instantaneous speed", "Momentum"),
                    correctOptionIndex = 0,
                    answerExplanation = "Rise over run on a v–t graph equals Δv / Δt, which is acceleration.",
                ),
                LessonExercise(
                    id = "g10ph_ex2c",
                    question = "A ball is dropped from rest (g = 10 m/s²). How far does it fall during the first 3 seconds?",
                    options = listOf("45 m", "30 m", "15 m", "90 m"),
                    correctOptionIndex = 0,
                    answerExplanation = "h = ½ g t² = ½(10)(3²) = 45 m.",
                ),
            ),
        ),
        "g10ph_l3" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson(
                    id = "g10ph_l3_s1",
                    number = 1,
                    title = "3.1–3.2 Elasticity, Plasticity & Density",
                    content = "Elastic solids snap back to original dimensions when small loads are removed; exceeding the elastic limit produces irreversible plastic deformation until fracture. Density ρ = m/V identifies pure substances.",
                    keyPoints = listOf("Water reaches maximum density ~1000 kg/m³ at 4 °C.", "Specific gravity is a pure dimensionless ratio relative to water."),
                    formulas = listOf("ρ = m / V (kg/m³)", "Specific Gravity = ρ_substance / ρ_water"),
                    workedExamples = listOf("An aluminum block of mass 540 g and volume 200 cm³ has ρ = 2.7 g/cm³ = 2,700 kg/m³."),
                ),
                SubLesson(
                    id = "g10ph_l3_s2",
                    number = 2,
                    title = "3.3–3.4 Hooke's Law, Stress, Strain & Young's Modulus",
                    content = "Tensile stress σ = F/A measures internal restoring force per cross-sectional area, while tensile strain ε = ΔL/L₀ measures fractional elongation. Inside the linear limit, Young's Modulus Y = σ / ε characterizes material stiffness.",
                    keyPoints = listOf("Higher Young's modulus means stiffer resistance to stretching (steel ≫ rubber).", "Strain has no units because length divides length."),
                    formulas = listOf("σ = F / A (Pa)", "ε = ΔL / L₀", "Y = σ / ε = (F · L₀) / (A · ΔL)"),
                    workedExamples = listOf("Doubling wire cross-sectional area A halves the stretch ΔL under identical hanging weight."),
                ),
                SubLesson(
                    id = "g10ph_l3_s3",
                    number = 3,
                    title = "3.5 Static Equilibrium of Rigid Bodies",
                    content = "A rigid beam, crane, or bridge remains in complete static equilibrium only when BOTH net external force equals zero (no linear acceleration) and net torque around any pivot equals zero (no rotation).",
                    keyPoints = listOf("Uniform beam weight acts downward at its geometric midpoint.", "Sum of clockwise torques equals sum of counterclockwise torques."),
                    formulas = listOf("ΣFx = 0,  ΣFy = 0", "Στ = Σ(F · r⊥) = 0"),
                    workedExamples = listOf("A 20 N child sitting 2.0 m left of a seesaw pivot is balanced by a 40 N child sitting 1.0 m right."),
                ),
            ),
            extraExercises = listOf(
                LessonExercise(
                    id = "g10ph_ex3b",
                    question = "What is the SI unit of tensile strain ε = ΔL / L₀?",
                    options = listOf("Dimensionless (no unit)", "Newton per square meter (Pa)", "Newton-meter (N·m)", "Kilogram per cubic meter"),
                    correctOptionIndex = 0,
                    answerExplanation = "Strain divides change in length (m) by original length (m), canceling units.",
                ),
                LessonExercise(
                    id = "g10ph_ex3c",
                    question = "A 30 N force sits 1.2 m left of a pivot. How far right of the pivot must a 45 N force be placed to balance the beam?",
                    options = listOf("0.8 m", "1.8 m", "0.6 m", "1.5 m"),
                    correctOptionIndex = 0,
                    answerExplanation = "Torque balance: 30 × 1.2 = 45 × d ⇒ d = 36 / 45 = 0.8 m.",
                ),
            ),
        ),
        "g10ph_l4" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson(
                    id = "g10ph_l4_s1",
                    number = 1,
                    title = "4.1–4.5 Electrostatics, Coulomb's Law & Fields",
                    content = "Materials charge by friction (electron transfer), direct conduction, or induction (polarizing and grounding). Gold-leaf electroscopes test charge presence and polarity; Coulomb's law quantifies electric force.",
                    keyPoints = listOf("Elementary electron charge e = 1.6×10⁻¹⁹ C; charge is always conserved and quantized.", "Field lines point outward from +Q and inward toward −Q."),
                    formulas = listOf("Q = ±n e", "F = k |q₁ q₂| / r²  (k = 9×10⁹ N·m²/C²)", "E = F / q = k |Q| / r²"),
                    workedExamples = listOf("Doubling separation distance r reduces electrostatic Coulomb force to one-fourth (F/4)."),
                ),
                SubLesson(
                    id = "g10ph_l4_s2",
                    number = 2,
                    title = "4.6–4.9 Current, Voltage, Ohm's Law & Resistor Networks",
                    content = "Electric current I = Q/t measures charge flow in Amperes. Metallic conductors obey Ohm's law V = I R at constant temperature. Resistors in series share equal current; parallel resistors share equal voltage.",
                    keyPoints = listOf("Conventional current flows + to − (opposite to electron drift).", "Adding parallel branches lowers total circuit resistance and raises main battery current."),
                    formulas = listOf("I = Q / t", "V = I · R", "Series: R_eq = R₁ + R₂", "Parallel: 1/R_eq = 1/R₁ + 1/R₂"),
                    workedExamples = listOf("Two 10 Ω resistors in parallel yield 5 Ω; connected to 15 V draws I = 15/5 = 3 A."),
                ),
                SubLesson(
                    id = "g10ph_l4_s3",
                    number = 3,
                    title = "4.10–4.11 Meters, Power, Household Wiring & Safety",
                    content = "Ammeters connect in series (tiny internal resistance); voltmeters connect in parallel (very high resistance). Electrical safety uses earthing wires, double insulation, fuses, and miniature circuit breakers.",
                    keyPoints = listOf("Household sockets and appliances are wired in parallel across 220 V AC so each operates independently.", "Power dissipated in a resistor is P = VI = I²R = V²/R."),
                    formulas = listOf("P = V I = I² R = V² / R", "Electrical Energy: E = P · t  (1 kWh = 3.6×10⁶ J)"),
                    workedExamples = listOf("A 1,100 W electric kettle plugged into 220 V draws I = 1100 / 220 = 5.0 A (protected by an 8–10 A fuse)."),
                ),
            ),
            extraExercises = listOf(
                LessonExercise(
                    id = "g10ph_ex4b",
                    question = "How must an ammeter and a voltmeter be connected to measure current through and voltage across a lamp?",
                    options = listOf("Ammeter in series; Voltmeter in parallel", "Both in series", "Both in parallel", "Ammeter in parallel; Voltmeter in series"),
                    correctOptionIndex = 0,
                    answerExplanation = "An ammeter goes in series to carry the circuit current; a voltmeter goes in parallel across two nodes.",
                ),
                LessonExercise(
                    id = "g10ph_ex4c",
                    question = "A 220 V heater draws 5 A for 2 hours. How much electrical energy does it consume in kilowatt-hours (kWh)?",
                    options = listOf("2.2 kWh", "1.1 kWh", "4.4 kWh", "0.55 kWh"),
                    correctOptionIndex = 0,
                    answerExplanation = "P = 220 × 5 = 1100 W = 1.1 kW. Energy = 1.1 kW × 2 h = 2.2 kWh.",
                ),
            ),
        ),
        "g10ph_l5" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson(
                    id = "g10ph_l5_s1",
                    number = 1,
                    title = "5.1–5.3 Magnets, Field Lines & Earth's Magnetism",
                    content = "Magnetic poles always appear in North–South pairs; breaking a magnet yields two smaller dipoles. Earth acts like a huge magnet tilted from its geographic axis, guiding navigation compasses.",
                    keyPoints = listOf("Exterior field lines run North → South and never cross.", "Magnetic declination separates true geographic north from magnetic compass north."),
                    formulas = listOf("Uniform solenoid core field: B = μ₀ n I  (n = N/L)"),
                    workedExamples = listOf("Soft iron magnetizes rapidly inside a solenoid and loses magnetism quickly when current switches off (ideal for electromagnets)."),
                ),
                SubLesson(
                    id = "g10ph_l5_s2",
                    number = 2,
                    title = "5.4–5.6 Oersted Field & Lorentz Magnetic Force",
                    content = "Any steady current I produces concentric circular magnetic field lines obeying the Right-Hand Grip Rule. Moving charges q and current wires L experience perpendicular forces F = qvB sinθ and F = BIL sinθ.",
                    keyPoints = listOf("A charge moving parallel to B (θ = 0° or 180°) feels ZERO magnetic force.", "Magnetic force bends charges into circular cyclotron paths without changing speed."),
                    formulas = listOf("B_wire = μ₀ I / (2π r)", "F = q v B sinθ", "F = B I L sinθ"),
                    workedExamples = listOf("An electron moving perpendicular to a uniform 0.5 T field orbits clockwise or counter-clockwise at constant kinetic energy."),
                ),
                SubLesson(
                    id = "g10ph_l5_s3",
                    number = 3,
                    title = "5.7–5.8 Parallel Conductors, Motors & Loudspeakers",
                    content = "Parallel wires carrying currents interact mutually via each other's magnetic field—attracting when currents flow identically and repelling when opposed. Current coils in magnetic fields spin DC electric motors and vibrate loudspeakers.",
                    keyPoints = listOf("Split-ring commutator reverses coil current every half turn so DC motor torque stays unidirectional.", "Galvanometers convert small currents into pointer deflection via magnetic torque."),
                    formulas = listOf("Parallel Wire Force/Length: F / L = μ₀ I₁ I₂ / (2π d)"),
                    workedExamples = listOf("Doubling currents in both parallel wires quadruples the attractive force between them."),
                ),
            ),
            extraExercises = listOf(
                LessonExercise(
                    id = "g10ph_ex5b",
                    question = "Under what condition does a charged particle moving through a uniform magnetic field B experience ZERO magnetic force?",
                    options = listOf("When its velocity v is parallel (or antiparallel) to B", "When v is perpendicular to B", "When the charge is negative", "Whenever speed v increases"),
                    correctOptionIndex = 0,
                    answerExplanation = "F = q v B sinθ; when θ = 0° or 180°, sinθ = 0, so F = 0.",
                ),
                LessonExercise(
                    id = "g10ph_ex5c",
                    question = "What is the role of the split-ring commutator inside a DC electric motor?",
                    options = listOf("Reverse current direction in the armature every half rotation to maintain continuous torque", "Convert AC into magnetic monopoles", "Increase resistance of the copper coil", "Block Earth's magnetic field"),
                    correctOptionIndex = 0,
                    answerExplanation = "Reversing armature current every 180° keeps the magnetic turning torque in the same rotational sense.",
                ),
            ),
        ),
        "g10ph_l6" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson(
                    id = "g10ph_l6_s1",
                    number = 1,
                    title = "6.1–6.3 EM Spectrum & Laws of Reflection/Refraction",
                    content = "From Radio → Microwave → Infrared → Visible → UV → X-ray → Gamma rays, all EM waves share c = 3.0×10⁸ m/s in vacuum. Snell's law governs refraction across media boundaries; Total Internal Reflection occurs for dense→rare incidence above θc.",
                    keyPoints = listOf("Gamma rays have shortest wavelength, highest frequency, and highest photon energy.", "At critical angle θc, refracted angle equals 90° (sin θc = n₂/n₁ for n₁ > n₂)."),
                    formulas = listOf("c = f λ = 3.0×10⁸ m/s", "n = c / v", "n₁ sin θ₁ = n₂ sin θ₂", "sin θc = n₂ / n₁"),
                    workedExamples = listOf("Light entering glass (n = 1.5) slows from 3.0×10⁸ m/s to v = 2.0×10⁸ m/s while frequency stays unchanged."),
                ),
                SubLesson(
                    id = "g10ph_l6_s2",
                    number = 2,
                    title = "6.4–6.7 Curved Mirrors, Thin Lenses & Image Formation",
                    content = "Spherical mirrors (concave/convex) and thin lenses form real inverted or virtual upright images governed by 1/f = 1/u + 1/v and magnification m = −v/u. Convex mirrors always give diminished upright wide-angle views.",
                    keyPoints = listOf("Real-Is-Positive sign convention: converging mirror/lens has f > 0; diverging mirror/lens has f < 0.", "Lens power D = 1/f(m) is measured in Diopters."),
                    formulas = listOf("1/f = 1/u + 1/v", "m = hᵢ / h₀ = −v / u", "P = 1 / f(m)"),
                    workedExamples = listOf("A diverging lens with f = −0.25 m has optical power P = −4.0 Diopters."),
                ),
                SubLesson(
                    id = "g10ph_l6_s3",
                    number = 3,
                    title = "6.8–6.9 Human Eye Defects & Light/Pigment Color Mixing",
                    content = "Myopia (distant objects focus in front of retina) needs diverging concave lenses; Hyperopia (near objects focus behind retina) needs converging convex lenses. Additive RGB light differs fundamentally from subtractive CMY paint pigments.",
                    keyPoints = listOf("Additive primary lights: Red + Green = Yellow, Blue + Green = Cyan, Red + Blue = Magenta, R+G+B = White.", "Cyan paint absorbs Red light and reflects Blue + Green."),
                    formulas = listOf("Dispersion order (prism): Violet bends most (highest n), Red bends least"),
                    workedExamples = listOf("Shining pure Red light on a pure Blue shirt makes the shirt look Black because Blue pigment absorbs Red."),
                ),
            ),
            extraExercises = listOf(
                LessonExercise(
                    id = "g10ph_ex6b",
                    question = "Which condition is required for Total Internal Reflection (TIR) inside an optical fiber?",
                    options = listOf("Light travels from denser core (n₁) toward rarer cladding (n₂) at θᵢ > θc", "Light travels from air into glass at 0°", "Frequency drops to zero inside the glass", "Angle of incidence is smaller than critical angle"),
                    correctOptionIndex = 0,
                    answerExplanation = "TIR only happens moving from higher to lower refractive index (n₁ > n₂) at angles exceeding θc.",
                ),
                LessonExercise(
                    id = "g10ph_ex6c",
                    question = "In additive color mixing of stage lights, what color appears when pure Red and pure Green spotlights overlap equally?",
                    options = listOf("Yellow", "Magenta", "Cyan", "Black"),
                    correctOptionIndex = 0,
                    answerExplanation = "Additive RGB mixing combines Red + Green → Yellow; Red + Blue → Magenta; Green + Blue → Cyan.",
                ),
            ),
        ),
    )

    val physicsGrade11: Map<String, UnitCurriculumSupplement> = mapOf(
        "g11ph_u1" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g11ph_u1_s1", 1, "1.1 Importance of Physics & Technology", "Physics drives clean energy (solar PV, hydroelectric turbines, geothermal), medical diagnostics (MRI, laser surgery), and global ICT infrastructure.", listOf("Physical laws link energy, matter, space, and time."), listOf("1 kW·h = 3.6 MJ"), listOf("Ethiopia's GERD hydropower converts gravitational PE mgh into electrical energy.")),
                SubLesson("g11ph_u1_s2", 2, "1.2–1.3 Scientific Method & Physics Knowledge", "Physics builds reliable models via systematic observation, hypothesis formulation, controlled experimentation, error analysis, and peer-reviewed theory testing.", listOf("Theories remain open to refinement when new measurements emerge."), listOf("Hypothesis → Experiment → Law / Theory"), listOf("Galileo's inclined-plane experiments tested free-fall acceleration systematically.")),
                SubLesson("g11ph_u1_s3", 3, "1.4 Mission of Physics & Career Awareness", "Grade 11 Physics prepares learners for careers across civil/electrical/mechanical engineering, astrophysics, biophysics, meteorology, and data science.", listOf("Dimensional analysis checks physical consistency of equations."), listOf("[Force] = [M][L][T]⁻² = kg·m/s²"), listOf("Verify KE = ½mv² has same dimensions [M][L]²[T]⁻² as Work = F·d.")),
            ),
            extraExercises = listOf(
                LessonExercise("g11ph_ex_u1b", "Which sequence correctly reflects the scientific method in physics research?", listOf("Observation → Hypothesis → Controlled Experiment → Data Analysis → Conclusion", "Conclusion → Hypothesis → Guess → Ignore data", "Axiom → Opinion → Publication without testing", "Data alteration → Hypothesis → Confirmation"), 0, "Scientific knowledge grows through testable hypotheses verified or falsified by controlled experiments."),
                LessonExercise("g11ph_ex_u1c", "Which set contains ONLY SI fundamental base units?", listOf("Meter, kilogram, second, ampere, kelvin", "Newton, joule, watt, volt, meter", "Kilogram, newton, second, pascal", "Meter, hertz, coulomb, watt"), 0, "Length (m), mass (kg), time (s), electric current (A), and temperature (K) are SI base units."),
            ),
        ),
        "g11ph_u2" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g11ph_u2_s1", 1, "2.1–2.3 Unit Vectors î, ĵ, k̂ & Component Resolution", "Vectors in 3D space decompose cleanly onto mutually perpendicular unit axes î, ĵ, k̂, turning geometric vector sums into direct component algebra.", listOf("Any vector A = |A| û where û = A / |A| is a dimensionless direction unit vector."), listOf("A = Ax î + Ay ĵ + Az k̂", "|A| = √(Ax² + Ay² + Az²)"), listOf("Vector V = 3î − 4ĵ + 12k̂ has magnitude √(9 + 16 + 144) = √169 = 13.")),
                SubLesson("g11ph_u2_s2", 2, "2.4 Scalar (Dot) Product & Orthogonality", "The dot product A · B yields a scalar equal to AB cosθ, widely applied to work W = F · d and finding angles between spatial vectors.", listOf("Orthogonal vectors always have A · B = 0."), listOf("A · B = AB cosθ = AxBx + AyBy + AzBz"), listOf("For A = 4î + 2ĵ and B = 3î − 6ĵ, A · B = 12 − 12 = 0 (perpendicular).")),
                SubLesson("g11ph_u2_s3", 3, "2.5 Vector (Cross) Product & Right-Hand Rule", "The cross product A × B yields a vector perpendicular to the plane of A and B with magnitude AB sinθ—defining torque τ = r × F and magnetic Lorentz force q(v × B).", listOf("Anticommutative: A × B = −(B × A).", "Parallel vectors yield A × B = 0."), listOf("|A × B| = AB sinθ", "î × ĵ = k̂,  ĵ × k̂ = î,  k̂ × î = ĵ"), listOf("If r = 2î m and F = 5ĵ N, torque τ = r × F = 10 k̂ N·m.")),
            ),
            extraExercises = listOf(
                LessonExercise("g11ph_ex_u2b", "If vector A = 6î + 8ĵ, what is the unit vector û pointing in the direction of A?", listOf("0.6î + 0.8ĵ", "6î + 8ĵ", "0.8î − 0.6ĵ", "10î + 10ĵ"), 0, "|A| = √(6² + 8²) = 10, so û = A / 10 = 0.6î + 0.8ĵ."),
                LessonExercise("g11ph_ex_u2c", "What is the value of ĵ × î in standard right-handed Cartesian unit vectors?", listOf("−k̂", "+k̂", "0", "+1"), 0, "Because î × ĵ = +k̂ and cross products are anticommutative, ĵ × î = −k̂."),
            ),
        ),
        "g11ph_u3" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g11ph_u3_s1", 1, "3.1–3.2 Uniformly Accelerated 1D Motion", "Reviews kinematic equations and instantaneous slope/area analysis of x–t, v–t, and a–t curves across braking, acceleration, and free fall.", listOf("Objects thrown upward spend equal time ascending and descending back to launch height."), listOf("Δx = u t + ½ a t²", "v² = u² + 2 a Δx"), listOf("A train decelerating at −2 m/s² from 30 m/s stops in t = 15 s over Δx = 225 m.")),
                SubLesson("g11ph_u3_s2", 2, "3.3–3.4 Horizontal & Oblique Projectile Motion", "Horizontal velocity vx = u cosθ stays constant while gravity accelerates vy downward at −g, tracing a parabolic trajectory.", listOf("Complementary angles (e.g. 20° & 70°) yield equal level-ground range.", "45° maximizes level horizontal range."), listOf("T = 2u sinθ / g", "H = u² sin²θ / (2g)", "R = u² sin(2θ) / g"), listOf("A stone fired horizontally at 15 m/s from a 20 m cliff (g=10) hits water at t = 2 s, R = 30 m.")),
                SubLesson("g11ph_u3_s3", 3, "3.5–3.6 Circular Motion & Universal Gravitation", "Uniform circular motion constantly accelerates toward center with a_c = v²/r = ω²r; Newton's F = Gm₁m₂/r² binds moons, planets, and satellites.", listOf("Orbital speed v = √(GM/r) is independent of satellite mass."), listOf("Fc = mv² / r", "Fg = G m₁ m₂ / r²", "v_esc = √(2GM / R)"), listOf("At 2 Earth radii from center (altitude R), gravity drops to g / 4 ≈ 2.45 m/s².")),
            ),
            extraExercises = listOf(
                LessonExercise("g11ph_ex_u3b", "At the highest point of a projectile fired at 40° above the horizon, what is the direction of its acceleration?", listOf("Vertically downward at 9.8 m/s²", "Zero", "Horizontally forward", "Tangent at 40° upward"), 0, "Gravity acts continuously downward throughout flight at g = 9.8 m/s²."),
                LessonExercise("g11ph_ex_u3c", "If a car rounds a flat curve at double its previous speed, by what factor does required centripetal friction force change?", listOf("Increases by factor 4", "Doubles", "Halves", "Stays constant"), 0, "Fc = mv² / r; doubling v quadruples Fc."),
            ),
        ),
        "g11ph_l1" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g11ph_l1_s1", 1, "4.1–4.2 Newton's Laws, Inclines & Friction", "Draws Free-Body Diagrams resolving mg sinθ along slopes and N = mg cosθ perpendicular to slopes; applies static (fs ≤ μsN) and kinetic (fk = μkN) friction.", listOf("Coefficient of static friction μs generally exceeds kinetic coefficient μk."), listOf("fs,max = μs N", "fk = μk N", "a_slope = g(sinθ − μk cosθ)"), listOf("On a 30° frictionless ramp (g=10), acceleration downslope is g sin30° = 5.0 m/s².")),
                SubLesson("g11ph_l1_s2", 2, "4.3 Impulse, Momentum & Collision Conservation", "Linear momentum p = mv changes under net impulse J = F_avg Δt = Δp. When net external force equals zero, total system momentum is strictly conserved.", listOf("Elastic collisions conserve both p and KE; perfectly inelastic collisions conserve p ONLY (objects stick together)."), listOf("p = m v", "J = F Δt = m(v_f − v_i)", "m₁v₁ᵢ + m₂v₂ᵢ = m₁v₁f + m₂v₂f"), listOf("A 0.15 kg ball reversing from +20 m/s to −20 m/s experiences Δp = 6.0 kg·m/s.")),
                SubLesson("g11ph_l1_s3", 3, "4.4 Center of Mass & Rotational Equilibrium", "The center of mass moves as if total mass were concentrated there under net external force; levers and beams obey Στ = 0.", listOf("Torque increases both with force and perpendicular lever arm r⊥."), listOf("x_cm = (m₁x₁ + m₂x₂) / (m₁ + m₂)", "τ = r F sinθ"), listOf("Two masses 2 kg at x=0 and 6 kg at x=4 m have x_cm = 24 / 8 = 3.0 m.")),
            ),
            extraExercises = listOf(
                LessonExercise("g11ph_ex_l1b", "Which quantity is ALWAYS conserved in an isolated two-body collision, regardless of whether kinetic energy is lost as heat?", listOf("Total linear momentum", "Total kinetic energy", "Individual body speed", "Potential energy"), 0, "Absent net external impulses, internal action–reaction forces cancel so total linear momentum is conserved in every collision."),
                LessonExercise("g11ph_ex_l1c", "A 5 kg block rests on a horizontal floor with μs = 0.40 (g = 10 m/s²). What minimum horizontal push starts it sliding?", listOf("20 N", "50 N", "12.5 N", "4 N"), 0, "fs,max = μs N = 0.40 × (5 × 10) = 20 N."),
            ),
        ),
        "g11ph_u5" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g11ph_u5_s1", 1, "5.1–5.2 Temperature Scales & Thermal Expansion", "Relates Celsius, Fahrenheit, and Kelvin scales; calculates 1D, 2D, and 3D solid/liquid expansion with coefficients α, γ ≈ 2α, β ≈ 3α.", listOf("Bimetallic strips bend upon heating because the two bonded metals have different α."), listOf("T_K = T_C + 273.15", "ΔL = α L₀ ΔT", "ΔV = β V₀ ΔT  (β ≈ 3α)"), listOf("Railroad steel tracks leave small expansion gaps to prevent summer buckling.")),
                SubLesson("g11ph_u5_s2", 2, "5.3–5.4 Specific Heat & Phase-Change Calorimetry", "Applies Q_lost + Q_gained = 0 inside insulated calorimeters, pairing sensible warming Q = mcΔT with isothermal latent melting/boiling Q = mL.", listOf("Water's high c = 4200 J/kg·K moderates coastal climates and makes it an ideal engine coolant."), listOf("Q = m c ΔT", "Q = ± m L"), listOf("Melting 0.5 kg of 0 °C ice (Lf = 3.34×10⁵ J/kg) absorbs 167 kJ at constant 0 °C.")),
                SubLesson("g11ph_u5_s3", 3, "5.5 Heat Transfer: Conduction, Convection & Radiation", "Compares conductive heat flow H = kAΔT/d in solids, buoyant convection currents in fluids, and Stefan-Boltzmann electromagnetic radiation P = εσAT⁴ across vacuum.", listOf("Vacuum flasks silver inner walls to curb radiation and evacuate air to block conduction/convection."), listOf("H_cond = k A (Th − Tc) / d", "P_rad = ε σ A T⁴"), listOf("Black matte surfaces act as both better absorbers and better emitters of thermal radiation than polished silver.")),
            ),
            extraExercises = listOf(
                LessonExercise("g11ph_ex_u5b", "If a metal's coefficient of linear expansion is α, what is its approximate coefficient of volume expansion β?", listOf("3α", "2α", "α / 3", "α²"), 0, "For isotropic solids, β ≈ 3α and area expansion γ ≈ 2α."),
                LessonExercise("g11ph_ex_u5c", "By which heat transfer mechanism does thermal energy cross empty space from the Sun to Earth?", listOf("Electromagnetic radiation", "Molecular conduction", "Fluid convection", "Latent vaporization"), 0, "Radiation requires no material medium and travels across vacuum as infrared/visible EM waves."),
            ),
        ),
        "g11ph_u6" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g11ph_u6_s1", 1, "6.1–6.2 Electric Fields, Potential & Equipotentials", "Connects vector electric field E = F/q with scalar electric potential V = kQ/r and potential difference ΔV = −E·Δd (zero work moving along equipotential surfaces).", listOf("Work done moving charge q across ΔV is W = q ΔV."), listOf("V = k Q / r", "E_uniform = ΔV / d", "U = q V"), listOf("Moving a +2 μC charge across ΔV = 500 V requires W = 1.0 mJ.")),
                SubLesson("g11ph_u6_s2", 2, "6.3–6.4 Capacitors & Dielectric Energy Storage", "Explores parallel-plate capacitance C = κε₀A/d, stored electrostatic energy U = ½CV², and series vs. parallel capacitor combinations.", listOf("Parallel capacitors add directly (C₁+C₂); series capacitors combine reciprocally (like parallel resistors!)."), listOf("C = Q / V = κ ε₀ A / d", "U = ½ C V² = ½ Q V = Q² / (2C)"), listOf("Two 6 μF capacitors in series yield 3 μF; in parallel they yield 12 μF.")),
                SubLesson("g11ph_u6_s3", 3, "6.5–6.6 Internal Resistance & Kirchhoff's Circuit Laws", "Models real batteries with EMF ε and internal resistance r (V_term = ε − Ir) and solves multi-loop networks using Junction (ΣI = 0) and Loop (ΣΔV = 0) rules.", listOf("Junction rule conserves electric charge; Loop rule conserves energy."), listOf("V_terminal = ε − I r", "ΣI_in = ΣI_out", "ΣΔV_loop = 0"), listOf("If an ammeter reads 2 A across a 4 Ω external resistor powered by ε = 9 V cell, internal resistance r = 0.5 Ω.")),
            ),
            extraExercises = listOf(
                LessonExercise("g11ph_ex_u6b", "Three 12 μF capacitors are connected in series. What is their equivalent capacitance?", listOf("4 μF", "36 μF", "12 μF", "6 μF"), 0, "1/C_eq = 1/12 + 1/12 + 1/12 = 3/12 ⇒ C_eq = 4 μF."),
                LessonExercise("g11ph_ex_u6c", "A 12 V battery with internal resistance 2 Ω supplies 1.5 A to an external load. What is the terminal voltage across the battery?", listOf("9.0 V", "12.0 V", "15.0 V", "3.0 V"), 0, "V_terminal = ε − I r = 12 − (1.5 × 2) = 9.0 V."),
            ),
        ),
        "g11ph_u7" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g11ph_u7_s1", 1, "7.1–7.2 Atomic Nucleus, Isotopes & Binding Energy", "Protons Z and neutrons N form nucleons (A = Z + N) bound by the short-range Strong Nuclear Force. Mass defect Δm converts into Binding Energy ΔE = Δm c².", listOf("Binding energy per nucleon peaks around Iron-56 (highest stability)."), listOf("A = Z + N", "BE = [Z m_p + N m_n − M_nucleus] c²"), listOf("1 atomic mass unit (1 u) converts to 931.5 MeV of nuclear binding energy.")),
                SubLesson("g11ph_u7_s2", 2, "7.3 Radioactive α, β, γ Decay & Penetration", "Unstable nuclei emit Alpha (⁴₂He, stopped by paper), Beta (⁰₋₁e or ⁰₊₁e, stopped by aluminum), or Gamma photons (high-energy EM, stopped by thick lead/concrete).", listOf("Ionizing strength runs α > β > γ; penetrating power runs γ > β > α."), listOf("α: ΔA = −4, ΔZ = −2", "β⁻: ΔA = 0, ΔZ = +1", "γ: ΔA = 0, ΔZ = 0"), listOf("²³⁸₉₂U → ²³⁴₉₀Th + ⁴₂He (alpha emission).")),
                SubLesson("g11ph_u7_s3", 3, "7.4–7.5 Half-Life Kinetics, Fission & Fusion", "Exponential decay follows N = N₀ (1/2)^(t/T½). Fission splits heavy nuclei (²³⁵U) while Fusion merges light hydrogen isotopes (stars/Sun) releasing massive energy.", listOf("Half-life T½ is intrinsic to each isotope and unaffected by temperature, pressure, or chemical bonding."), listOf("N(t) = N₀ (½)^(t / T½)", "Fraction decayed = 1 − (½)^n"), listOf("After 3 half-lives (n=3), 1/8 (12.5%) of original nuclei remain and 7/8 (87.5%) have decayed.")),
            ),
            extraExercises = listOf(
                LessonExercise("g11ph_ex_u7b", "If a radioactive sample has a half-life of 6 hours, what fraction of the original undecayed nuclei remains after 24 hours?", listOf("1/16", "1/4", "1/8", "1/32"), 0, "n = 24 / 6 = 4 half-lives; remaining fraction = (1/2)⁴ = 1/16."),
                LessonExercise("g11ph_ex_u7c", "Rank Alpha (α), Beta (β), and Gamma (γ) radiation in order of INCREASING penetrating power through matter.", listOf("α < β < γ", "γ < β < α", "β < α < γ", "All penetrate equally"), 0, "Alpha particles have lowest penetration (paper stops them), Beta stops in thin aluminum, and Gamma rays penetrate deepest."),
            ),
        ),
    )

    val physicsGrade12: Map<String, UnitCurriculumSupplement> = mapOf(
        "ph_l1" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("ph_l1_s1", 1, "1.1–1.3 Temperature, Thermal Equilibrium & Ideal Gas Kinetic Theory", "Zeroth Law establishes thermal equilibrium and temperature scales; Kinetic Molecular Theory links pressure P = (1/3)ρ v_rms² and average translational kinetic energy KE_avg = (3/2) k_B T directly to Kelvin temperature.", listOf("Doubling Kelvin temperature T doubles average molecular KE and scales v_rms by √2."), listOf("PV = nRT = Nk_B T", "KE_avg = (3/2) k_B T", "v_rms = √(3RT / M)"), listOf("At 0 °C (273 K), warming gas to 819 °C (1092 K = 4×273 K) doubles molecular v_rms.")),
                SubLesson("ph_l1_s2", 2, "1.4–1.5 First Law & Thermodynamic Processes (Isobaric, Isochoric, Isothermal, Adiabatic)", "Energy conservation gives ΔU = ΔQ − W_by (or ΔQ + ΔW_on). Applies cleanly across Isobaric (W = PΔV), Isochoric (W = 0), Isothermal (ΔU = 0), and Adiabatic (Q = 0, PV^γ = const) paths.", listOf("Area enclosed by a closed P–V loop equals net work output W_net."), listOf("ΔU = Q − W_by", "Adiabatic: P₁V₁^γ = P₂V₂^γ  (γ = Cp/Cv)", "Mayer: Cp − Cv = R"), listOf("Isothermal expansion of 1 mol ideal gas at 300 K from V to 2V absorbs Q = W = nRT ln(2) ≈ 1,729 J.")),
                SubLesson("ph_l1_s3", 3, "1.6–1.7 Second Law, Entropy & Carnot Heat Engines", "No cyclic heat engine can reach 100% thermal efficiency (Kelvin-Planck statement); maximum theoretical efficiency depends solely on reservoir Kelvin temperatures.", listOf("Always convert °C to Kelvin before evaluating η_Carnot = 1 − Tc/Th!"), listOf("η = W_out / Q_h = 1 − (Q_c / Q_h)", "η_Carnot = 1 − (T_c / T_h)", "COP_fridge = Q_c / W"), listOf("Carnot engine operating between 600 K and 300 K has max η = 1 − 300/600 = 50%.")),
            ),
            extraExercises = listOf(
                LessonExercise("ph_ex1b", "During which thermodynamic process does an ideal gas exchange ZERO heat with its surroundings (ΔQ = 0)?", listOf("Adiabatic process", "Isobaric process", "Isothermal process", "Isochoric process"), 0, "An adiabatic process happens inside insulated walls or so rapidly that Q = 0, giving ΔU = −W_by."),
                LessonExercise("ph_ex1c", "Calculate the maximum Carnot efficiency of an engine operating between a 527 °C steam reservoir and a 27 °C condenser.", listOf("62.5%", "94.9%", "37.5%", "50.0%"), 0, "Th = 527 + 273 = 800 K; Tc = 27 + 273 = 300 K. η = 1 − 300/800 = 5/8 = 62.5%."),
            ),
        ),
        "g12ph_u2" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g12ph_u2_s1", 1, "2.1–2.2 Simple Harmonic Motion (Springs & Pendulums)", "Restoring force F = −kx produces sinusoidal oscillation x(t) = A cos(ωt + φ) with period T = 2π√(m/k) for mass-springs and T = 2π√(L/g) for small-angle pendulums.", listOf("SHM period does NOT depend on oscillation amplitude A or pendulum bob mass m."), listOf("ω = √(k/m)", "v_max = ωA", "a_max = ω²A", "E_total = ½ k A²"), listOf("Quadrupling pendulum length L doubles oscillation period T.")),
                SubLesson("g12ph_u2_s2", 2, "2.3–2.4 Mechanical Waves, Standing Harmonics & Resonance", "Transverse/longitudinal waves satisfy v = fλ (on stretched strings v = √(T/μ)). Superposition creates stationary nodes (zero amplitude) and antinodes on strings and organ pipes.", listOf("Open pipe supports all integer harmonics fₙ = nv/(2L); closed pipe supports odd harmonics only fₙ = nv/(4L)."), listOf("v_string = √(T / μ)", "f₁(closed) = v / (4L)", "f₁(open) = v / (2L)"), listOf("String fundamental frequency doubles if tension increases 4×.")),
                SubLesson("g12ph_u2_s3", 3, "2.5–2.6 Sound Intensity (dB) & Doppler Effect", "Sound level β = 10 log₁₀(I / I₀) compresses 12 orders of intensity into decibels. Relative source/observer motion shifts observed frequency.", listOf("Every +10 dB multiplies sound intensity by 10×; approaching sources raise observed frequency."), listOf("β(dB) = 10 log₁₀(I / 10⁻¹²)", "f' = f (v ± v_o) / (v ∓ v_s)"), listOf("An ambulance siren moving toward a stationary listener shifts pitch higher.")),
            ),
            extraExercises = listOf(
                LessonExercise("g12ph_ex2b", "What happens to the period T of a simple pendulum if you quadruple its string length L while keeping g constant?", listOf("Period T doubles", "Period T quadruples", "Period T halves", "Period stays unchanged"), 0, "T = 2π √(L/g) ⇒ multiplying L by 4 multiplies T by √4 = 2."),
                LessonExercise("g12ph_ex2c", "Sound intensity increases from 10⁻⁸ W/m² to 10⁻⁵ W/m². By how many decibels (dB) does the sound level rise?", listOf("30 dB", "3 dB", "1000 dB", "10 dB"), 0, "Intensity grows by 10³ = 1000×, so Δβ = 10 log₁₀(1000) = 30 dB."),
            ),
        ),
        "g12ph_u3" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g12ph_u3_s1", 1, "3.1–3.2 Wavefronts, Huygens' Principle & Coherent Interference", "Every point on a wavefront emits secondary spherical wavelets. Coherent monochromatic sources produce stable constructive (δ = mλ) and destructive (δ = (m+½)λ) interference patterns.", listOf("Young's double-slit fringe spacing Δy = λD / d shrinks when wavelength λ decreases inside water."), listOf("d sinθ = m λ (maxima)", "Δy = λ D / d"), listOf("Red laser (650 nm) produces wider fringes than violet laser (400 nm) on the same double slit.")),
                SubLesson("g12ph_u3_s2", 2, "3.3–3.4 Single-Slit Diffraction & Diffraction Gratings", "Wave bending around finite slit width a places destructive minima at a sinθ = mλ (m = 1, 2,...), with central bright peak twice as wide as side fringes. Gratings sharpen maxima via d sinθ = nλ.", listOf("Narrowing slit width a widens the central diffraction band."), listOf("Single Slit Minima: a sinθ = m λ", "Grating Line Spacing: d = 1 / N"), listOf("A grating with 500 lines/mm has slit spacing d = 2×10⁻⁶ m.")),
                SubLesson("g12ph_u3_s3", 3, "3.5 Thin-Film Interference & Polarization", "Phase reversal occurs upon reflection from higher refractive index (π or λ/2 shift), creating soap/oil color bands; polarizers prove light is strictly a transverse wave.", listOf("Malus's Law governs polarized intensity transmitted through an analyzer: I = I₀ cos²θ."), listOf("I = I₀ cos²θ  (Malus's Law)"), listOf("Unpolarized light drops to 50% after passing the first ideal polarizing sheet.")),
            ),
            extraExercises = listOf(
                LessonExercise("g12ph_ex3b", "In Young's double-slit experiment, how does fringe spacing Δy change if screen distance D is doubled and slit separation d is halved?", listOf("Increases 4 times", "Doubles", "Halves", "Stays unchanged"), 0, "Δy = λ D / d; doubling D and halving d yields (2 / 0.5) = 4× Δy."),
                LessonExercise("g12ph_ex3c", "Optical phenomenon proving light waves are transverse rather than longitudinal:", listOf("Polarization", "Reflection", "Refraction", "Doppler shift"), 0, "Only transverse waves can be polarized along a preferred plane perpendicular to propagation."),
            ),
        ),
        "ph_l2" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("ph_l2_s1", 1, "4.1–4.3 Coulomb's Law, Gauss's Law & Flux", "Evaluates vector electric fields via superposition and applies Gauss's Law Φ_E = ∮ E·dA = Q_enclosed / ε₀ to symmetric spheres, cylinders, and conducting shells.", listOf("Inside a charged conductor in electrostatic equilibrium, E = 0 and excess charge sits entirely on the outer surface."), listOf("Φ_E = Q_enc / ε₀", "E_sheet = σ / (2ε₀)"), listOf("Electric field just outside a sphere of charge Q equals kQ/R², while inside a hollow charged shell E = 0.")),
                SubLesson("ph_l2_s2", 2, "4.4 Electric Potential, Work & Equipotentials", "Potential V = kQ/r is a signed scalar quantity summing algebraically around discrete charges. Negative charges naturally drift toward higher V.", listOf("Electric field points perpendicular to equipotential lines toward decreasing potential."), listOf("V = Σ k qᵢ / rᵢ", "E_x = −dV / dx", "W_ext = q ΔV"), listOf("At midpoint between +q and −q, electric potential V = 0 while electric field E ≠ 0.")),
                SubLesson("ph_l2_s3", 3, "4.5–4.6 Dielectrics, Capacitance & New Curriculum Bridges", "Dielectric polarization lowers internal E field by κ, increasing capacitance C = κ C₀ and changing stored energy differently whether connected to a battery (V constant) or isolated (Q constant).", listOf("Cross-link to New Curriculum Unit 3 Fluids: compare scalar potential energy pressure analogies in closed hydraulic lines."), listOf("C = κ ε₀ A / d", "U = ½ C V² = ½ Q² / C"), listOf("Inserting κ = 4 glass into an isolated capacitor lowers voltage to V/4 and energy to U/4.")),
            ),
            extraExercises = listOf(
                LessonExercise("ph_ex2b", "An isolated parallel-plate capacitor holds charge Q₀. If a dielectric slab (κ = 3) is inserted while disconnected, what happens to its stored energy U?", listOf("Drops to U₀ / 3", "Triples to 3 U₀", "Drops to U₀ / 9", "Stays U₀"), 0, "With Q constant and C' = 3C₀, U' = Q²/(2C') = U₀ / 3."),
                LessonExercise("ph_ex2c", "What is the net electric field inside a solid copper sphere carrying +5 μC in electrostatic equilibrium?", listOf("Zero", "kQ / R² radially outward", "Uniform 5 μC/m²", "Infinite at the center"), 0, "Free electrons inside any conductor redistribute until internal electric field E = 0."),
            ),
        ),
        "g12ph_u5" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g12ph_u5_s1", 1, "5.1 Drift Velocity, Resistivity & Temperature Coefficient", "Microscopic current I = n A v_d e depends on charge carrier density and slow drift speed; metallic resistance scales linearly over modest temperatures.", listOf("Semiconductors have NEGATIVE α (conduct better when warmed), unlike metals."), listOf("I = n A v_d e", "R = ρ L / A", "R(T) = R₀[1 + α(T − T₀)]"), listOf("Stretching a wire to double length while halving area increases resistance 4×.")),
                SubLesson("g12ph_u5_s2", 2, "5.2–5.3 Kirchhoff Multi-Loop Analysis & Maximum Power Transfer", "Solves multi-EMF DC circuits systematically using Kirchhoff's two laws and proves a load R receives max power when R = r_internal.", listOf("Junction rule ΣI = 0 holds at every node; Loop rule ΣΔV = 0 applies to every closed loop."), listOf("P_max occurs at R_load = r_internal", "η_maxPower = 50%"), listOf("A 10 V, 2 Ω source delivers peak power of 12.5 W into a matched 2 Ω resistor.")),
                SubLesson("g12ph_u5_s3", 3, "5.4–5.5 Wheatstone Bridge, Potentiometer & Semiconductor Review", "Balances Wheatstone ratios R₁/R₂ = R₃/R₄ for precision resistance measurement and uses null-deflection potentiometers for zero-current EMF calibration.", listOf("Bridge with zero galvanometer current also applies across Grade 12 Electronics diode/sensor Wheatstone interfaces."), listOf("R_x = R₃ (R₂ / R₁)", "ε₁ / ε₂ = L₁ / L₂"), listOf("Potentiometer measures true cell EMF because zero current flows through the test cell at balance length.")),
            ),
            extraExercises = listOf(
                LessonExercise("g12ph_ex5b", "A cylindrical copper wire is melted and recast to twice its original length with constant volume. By what factor does its electrical resistance change?", listOf("Increases 4 times", "Doubles", "Halves", "Stays equal"), 0, "Constant volume (A' = A/2) with L' = 2L yields R' = ρ(2L)/(A/2) = 4R."),
                LessonExercise("g12ph_ex5c", "When a Wheatstone bridge is balanced (zero galvanometer current), if R₁ = 10 Ω, R₂ = 20 Ω, and R₃ = 15 Ω, what is R₄?", listOf("30 Ω", "7.5 Ω", "45 Ω", "15 Ω"), 0, "R₁/R₂ = R₃/R₄ ⇒ 10/20 = 15/R₄ ⇒ R₄ = 30 Ω."),
            ),
        ),
        "g12ph_u6" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g12ph_u6_s1", 1, "6.1 Lorentz Cyclotron & Velocity Selectors", "Calculates circular gyro-radius r = mv/(qB), cyclotron period T = 2πm/(qB) independent of speed, and crossed E×B Wien velocity selection v = E/B.", listOf("Mass spectrometers separate isotopes by radius r proportional to mass m."), listOf("r = m v / (q B)", "T = 2π m / (q B)", "v_select = E / B"), listOf("Doubling proton speed doubles cyclotron radius r while keeping revolution period T fixed.")),
                SubLesson("g12ph_u6_s2", 2, "6.2 Biot-Savart, Ampere's Law & Torque on Current Coils", "Evaluates magnetic fields of straight wires, circular loops (B = μ₀I/2R), and long solenoids (B = μ₀nI), plus galvanometer/motor torque τ = NIAB sinθ.", listOf("1 Ampere is officially linked to the magnetic force between two parallel wires."), listOf("τ = N I A B sinθ", "B_loop = μ₀ I / (2R)", "B_sol = μ₀ n I"), listOf("Increasing solenoid turns per unit length doubles interior magnetic flux density B.")),
                SubLesson("g12ph_u6_s3", 3, "6.3 Earth's Magnetism & New Curriculum Unit 4 Preview", "Connects geomagnetic horizontal/vertical components (dip angle tanδ = B_v / B_h) with modern applications like MRI superconducting magnets and particle accelerators.", listOf("At Earth's magnetic poles, dip angle δ = 90° and compass needles would point vertically."), listOf("B_H = B cos δ", "B_V = B sin δ"), listOf("Auroras form as solar wind protons spiral along Earth's field lines toward magnetic poles.")),
            ),
            extraExercises = listOf(
                LessonExercise("g12ph_ex6b", "In a crossed electric and magnetic velocity selector, which speed v passes straight through undeflected?", listOf("v = E / B", "v = B / E", "v = qEB", "v = √(E/B)"), 0, "Electric force qE balances magnetic force qvB when qE = qvB ⇒ v = E / B."),
                LessonExercise("g12ph_ex6c", "What does cyclotron orbital period T = 2πm/(qB) depend on for non-relativistic ions?", listOf("Mass, charge, and magnetic field B ONLY (independent of ion speed)", "Kinetic energy only", "Radius of orbit linearly", "Electric power frequency"), 0, "As speed v rises, radius r increases proportionally so ratio 2πr / v = 2πm/(qB) stays constant."),
            ),
        ),
        "g12ph_u7" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g12ph_u7_s1", 1, "7.1 Faraday's Law, Lenz's Law & Motional EMF", "Explores flux linkage NΦ_B = NBA cosθ, calculates induced EMF ε = −N ΔΦ/Δt and moving-rod motional EMF ε = BLv, and resolves induced polarity via Lenz's law.", listOf("Cutting flux faster doubles induced voltage ε."), listOf("Φ_B = B A cosθ", "ε = −N (ΔΦ_B / Δt)", "ε_rod = B L v"), listOf("A 0.5 m wingtip bar slicing 0.4 T field at 10 m/s induces ε = 0.4×0.5×10 = 2.0 V.")),
                SubLesson("g12ph_u7_s2", 2, "7.2 Transformers, Self-Inductance & Generators", "Derives self-induced back-EMF ε = −L dI/dt, stored inductor energy ½LI², AC generator waveforms, and step-up/down transformer grid ratios.", listOf("Laminated silicon-steel transformer cores suppress circulating eddy-current losses."), listOf("U_L = ½ L I²", "V_s / V_p = N_s / N_p = I_p / I_s"), listOf("Stepping voltage up 10× cuts transmission line current 10× and slashes line I²R heating 100×.")),
                SubLesson("g12ph_u7_s3", 3, "7.3 AC Phasors, Series RLC Impedance & Resonance", "Distinguishes capacitive reactance Xc = 1/(ωC) (current leads by 90°) and inductive reactance XL = ωL (voltage leads by 90°), combining into impedance Z and resonant frequency f₀ = 1/(2π√LC).", listOf("At resonance XL = Xc, Z drops to minimum R, current surges, and power factor cosφ = 1."), listOf("XL = 2π f L", "Xc = 1 / (2π f C)", "Z = √(R² + (XL − Xc)²)", "f₀ = 1 / (2π √(LC))"), listOf("Ideal capacitors and inductors consume zero average real power (cos 90° = 0).")),
            ),
            extraExercises = listOf(
                LessonExercise("g12ph_ex7b", "In a series RLC AC circuit, what occurs at the resonant frequency f₀ = 1 / (2π √LC)?", listOf("XL equals Xc, impedance reaches minimum Z = R, and RMS current maximizes", "Impedance becomes infinite and current drops to zero", "Capacitor voltage drops to zero", "Power factor becomes 0"), 0, "At resonance inductive and capacitive reactances cancel (XL − Xc = 0), leaving purely resistive Z = R."),
                LessonExercise("g12ph_ex7c", "Why does a transformer fail to step up a steady DC battery voltage?", listOf("Steady DC produces constant flux with ΔΦ_B / Δt = 0, inducing zero secondary EMF", "Copper coils melt under DC", "Soft iron demagnetizes in DC", "DC violates Ohm's law"), 0, "Faraday's law requires changing magnetic flux (AC or pulsed current) to induce EMF across the secondary coil."),
            ),
        ),
        "g12ph_u8" to UnitCurriculumSupplement(
            subLessons = listOf(
                SubLesson("g12ph_u8_s1", 1, "8.1 Einstein's Photoelectric Effect & Wave-Particle Duality", "Explains threshold frequency f₀, instantaneous electron emission, stopping potential eVs = hf − φ, and de Broglie matter wavelength λ = h/p = h/(mv).", listOf("Doubling light intensity raises electron count per second (photocurrent) WITHOUT raising K_max."), listOf("E = h f = h c / λ", "K_max = h f − φ = e Vs", "λ = h / p"), listOf("3.5 eV photons striking a metal with work function φ = 2.0 eV eject electrons with K_max = 1.5 eV.")),
                SubLesson("g12ph_u8_s2", 2, "8.2 Rutherford, Bohr Hydrogen Atom & Line Spectra", "Connects discrete hydrogen energy levels E_n = −13.6 / n² eV to spectral series: Lyman (UV → n=1), Balmer (Visible → n=2), Paschen (IR → n=3).", listOf("Shorter emitted wavelength corresponds to larger energy jump ΔE = Eᵢ − Ef."), listOf("E_n = −13.6 / n² eV", "ΔE = E_high − E_low = h c / λ"), listOf("Hydrogen transition n=2 → n=1 emits a 10.2 eV Lyman-alpha UV photon.")),
                SubLesson("g12ph_u8_s3", 3, "8.3 Heisenberg Uncertainty, X-Rays & Electronics Link", "Introduces Δx·Δp ≥ ħ/2, X-ray minimum cutoff wavelength λ_min = hc/(eV), and connects solid-state quantum bands directly to New Curriculum Unit 5 Semiconductors, Diodes & Logic Gates.", listOf("Increasing X-ray tube accelerating voltage lowers λ_min and produces more penetrating X-rays."), listOf("λ_min = h c / (e V)", "Δx · Δp ≥ h / (4π)"), listOf("Quantum band gaps (~1.1 eV in Silicon) bridge atomic physics directly into modern transistor ICs.")),
            ),
            extraExercises = listOf(
                LessonExercise("g12ph_ex8b", "In the photoelectric effect, how can a student increase the MAXIMUM kinetic energy (K_max) of ejected electrons?", listOf("Use incident light of higher frequency (shorter wavelength)", "Increase light beam intensity at the same color", "Use a thicker cathode metal plate", "Shine light for a longer duration"), 0, "K_max = hf − φ depends exclusively on photon frequency f and metal work function φ."),
                LessonExercise("g12ph_ex8c", "Which hydrogen electron transition emits a photon belonging to the visible Balmer series?", listOf("n = 4 → n = 2", "n = 3 → n = 1", "n = 5 → n = 3", "n = 1 → n = 2"), 0, "Balmer emissions occur when electrons cascade down from higher states (n ≥ 3) to n = 2."),
            ),
        ),
    )
}
