package com.example.data

import com.example.model.ExamQuestion
import com.example.model.QuestionFormat

private const val PHYS_2015_CONTEXT =
    "ESSLCE Hamlie 2015 E.C. (July 2023) — Physics (Natural Science) | Subject Code: 04 | Booklet Code: 527"

/**
 * ESSLCE Hamlie 2015 E.C. (July 2023) — Physics (Natural Science)
 * Subject Code: 04 | Booklet Code: 527 | Total Items: 50
 */
fun createEntrance2015NatPhysicsQuestions(): List<ExamQuestion> = listOf(
    ExamQuestion(
        id = "ee2015_nat_phys_q01",
        prompt = "1. Which one of the following units is NOT a possible unit of electric field strength?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Newton/Coulomb",
            "Joule/Coulomb",
            "Volt/meter",
            "Joule/(Coulomb×meter)",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        contextPassage = PHYS_2015_CONTEXT,
        topicTag = "Electrostatics & Units",
        explanation = "Electric field E = F/q = ΔV/d has units N/C = V/m = J/(C·m). Joule/Coulomb (J/C) equals Volt, which is electric potential, NOT electric field strength.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q02",
        prompt = "2. Which one of the following statements does NOT describe magnetic nature of a material?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "There is no a single magnetic North or magnetic South Pole.",
            "Magnetic dipoles of a material aligned parallel when the magnetic material is placed in external magnetic field.",
            "Magnetic molecules in a magnet will align when they are heated or hammered.",
            "Magnetic molecules (dipoles) are oriented randomly when a material lose its magnetism.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Magnetism",
        explanation = "Heating or hammering a magnet agitates and randomizes its magnetic domains/dipoles, causing demagnetization rather than alignment.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q03",
        prompt = "3. Which one of the following statements is correct about conduction in semiconductors?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "N-type semiconductor is made from half-filled shell atoms doped with acceptor atoms.",
            "P-type semiconductors have holes as minority charge carriers in the crystal lattice of the material.",
            "The majority charge carriers in N-type semiconductors are electrons due to doping.",
            "When atoms with half-filled electrons are doped with atoms of five valence electrons, the majority charge carriers are holes.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Semiconductors",
        explanation = "Doping a Group IV semiconductor with pentavalent (donor) atoms supplies extra free electrons, making electrons the majority charge carriers in N-type semiconductors.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q04",
        prompt = "4. A small source emits sound waves which are spherical. The intensity of the sound wave measured at a distance r = 3.0 m from the source is 1.5 W/m². At what distance from the source would the intensity be one-fourth as much as it is at r = 3.0 m?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("12.0 m", "9.0 m", "4.5 m", "6.0 m"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Sound Waves & Intensity",
        explanation = "By the inverse-square law I ∝ 1/r², reducing intensity to 1/4 requires doubling the distance: r₂ = 2 × 3.0 m = 6.0 m.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q05",
        prompt = "5. Consider a system of two point masses M₁ and M₂, with M₁ = 0.5 M₂. The two masses are located on the x-y plane as shown in the figure below. Which one of the following alternatives indicates the position of center of mass of the system?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("(5, 4) cm", "(5/3, 7/3) cm", "(16/3, 11/3) cm", "(11/3, 16/3) cm"),
        correctOptionIndex = 2, // C
        marks = 1,
        diagramId = "e2015_nat_phys_q05_cm",
        topicTag = "Center of Mass",
        explanation = "From the grid, M₁ is at (4, 5) cm and M₂ is at (6, 3) cm with M₁ = 0.5 M₂. x_cm = (0.5·4 + 1·6)/1.5 = 8/1.5 = 16/3 cm, and y_cm = (0.5·5 + 1·3)/1.5 = 5.5/1.5 = 11/3 cm.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q06",
        prompt = "6. What is the acceleration due to gravity at an altitude twice the radius of the Earth? (g_E is the gravitational acceleration on the surface of the Earth).",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("g_E / 3", "g_E / 9", "3 g_E", "g_E / 4"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Gravitation",
        explanation = "At altitude h = 2R_E, distance from Earth's center is r = R_E + 2R_E = 3R_E. Thus g' = g_E(R_E/3R_E)² = g_E/9.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q07",
        prompt = "7. Four capacitors are connected in a capacitor network as shown in the figure below. The equivalent capacitance between terminals a and b in μF is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3/4", "12", "4", "1/4"),
        correctOptionIndex = 3, // D
        marks = 1,
        diagramId = "e2015_nat_phys_q07_caps",
        topicTag = "Capacitors",
        explanation = "The middle parallel branch (2 μF || 1 μF) gives 3 μF. Combining in series with 3/7 μF and 3/4 μF: 1/C_eq = 7/3 + 1/3 + 4/3 = 12/3 = 4 ⇒ C_eq = 1/4 μF.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q08",
        prompt = "8. A 64 V battery is connected to a series combination of 3 kΩ bulb and 4 kΩ electric iron. If the total current in the circuit is 8 mA, what is the internal resistance of the battery?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1 kΩ", "7 kΩ", "8 kΩ", "15 kΩ"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "DC Circuits & Internal Resistance",
        explanation = "Total circuit resistance R_total = V / I = 64 V / 0.008 A = 8 kΩ. Subtracting the external series resistors (3 + 4 = 7 kΩ) gives internal resistance r = 1 kΩ.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q09",
        prompt = "9. A solenoid with 5000 turns and length 1 m carries 15 A of current. If no iron core is inserted in the solenoid, what is the magnetic field strength at the center of the solenoid?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("20π×10⁻² T", "6π×10⁻² T", "3π×10⁻² T", "4π×10⁻² T"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Electromagnetism",
        explanation = "B = μ₀ n I = (4π×10⁻⁷)(5000/1)(15) = 300,000π×10⁻⁷ T = 3π×10⁻² T.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q10",
        prompt = "10. Light ray is allowed to enter from air medium (n_air = 1) into water medium (index of refraction n_w = 4/3) at an angle of 30° with the normal to air-water interface (boundary). Which one of the following is correct about the ray of light?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The sine of the angle of refraction of the light ray in water is equal to 0.5.",
            "The sine of the angle of refraction of the light ray in water is equal to 0.38.",
            "The speed of the light ray in water is 1.33 times that of its speed in air.",
            "The speed of the light ray in water is 0.9 times that of its speed in air.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Refraction & Snell's Law",
        explanation = "By Snell's law: n₁ sin θ₁ = n₂ sin θ₂ ⇒ 1 × sin 30° = (4/3) sin θ₂ ⇒ sin θ₂ = (3/4)(0.5) = 0.375 ≈ 0.38.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q11",
        prompt = "11. A fluid travelling over an object's surface exerts less pressure than if the fluid was static. This is a statement of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Bernoulli's principle.",
            "principle of continuity.",
            "Pascal's principle.",
            "Archimedes' principle.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Fluid Dynamics",
        explanation = "Bernoulli's principle states that an increase in fluid flow speed corresponds to a decrease in static pressure.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q12",
        prompt = "12. Which one of the following activities of experiment is NOT necessary to determine the specific latent heat of vaporization of water?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Measuring temperature",
            "Measuring volume",
            "Measuring time",
            "Measuring mass",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Thermal Physics",
        explanation = "To determine L_v from P·t = m·L_v (at boiling point), you measure power/time, temperature (to verify 100°C), and mass of water vaporized; measuring volume is unnecessary.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q13",
        prompt = "13. Which one of the following statements is correct about critical and boiling points of a substance?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The critical point and the boiling point of a substance occur at the same specific temperature and pressure.",
            "Both critical temperature and boiling point of a substance can be increased or decreased based on the pressure of the surrounding.",
            "The boiling point of a substance can be different based on the pressure of the surrounding whereas critical point occurs at one specific pressure and temperature.",
            "The critical temperature of a substance can be increased or decreased based on the pressure of the surrounding whereas boiling point does not vary with the pressure of the surrounding.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Phase Changes",
        explanation = "The boiling point shifts with external pressure, whereas the critical point (T_c, P_c) is a unique, fixed thermodynamic state for a given pure substance.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q14",
        prompt = "14. A 30 kg rigid object has a moment of inertia 45 kg·m² about its center of mass. What is the object's moment of inertia when it rotates through an axis 2 m away and parallel to the axis through its center of mass?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("90 kg·m²", "165 kg·m²", "180 kg·m²", "105 kg·m²"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Rotational Inertia",
        explanation = "By the parallel-axis theorem: I = I_cm + M d² = 45 + 30 × (2)² = 45 + 120 = 165 kg·m².",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q15",
        prompt = "15. Two coplanar forces act on a uniform beam as shown in the figure below. The moment of force on the beam is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("48.0 Nm.", "12.0 Nm.", "30.0 Nm.", "24.0 Nm."),
        correctOptionIndex = 3, // D
        marks = 1,
        diagramId = "e2015_nat_phys_q15_beam",
        topicTag = "Torque & Couples",
        explanation = "Two equal opposite parallel forces (F = 30 N) separated by d = 0.80 m form a couple whose torque is τ = F × d = 30 × 0.80 = 24.0 N·m.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q16",
        prompt = "16. Water flows at the rate of 500.0 cm³/s at small cross-section 5 cm². The larger cross-section is 25 cm². What is the ratio of the speed of the water at A₁ to A₂?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("5", "100", "0.2", "20"),
        correctOptionIndex = 0, // A
        marks = 1,
        diagramId = "e2015_nat_phys_q16_pipe",
        topicTag = "Equation of Continuity",
        explanation = "From A₁v₁ = A₂v₂, v₁/v₂ = A₂/A₁ = 25 cm² / 5 cm² = 5.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q17",
        prompt = "17. An ideal monoatomic gas expands adiabatically from an initial volume of 2 liters at a temperature of 300 K to 16 liters of volume. What is the final temperature of the gas? (Use the ratio of specific heat capacity at constant pressure to that at constant volume to be 5/3.)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("37.5 K", "75 K", "2400 K", "1200 K"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Thermodynamics & Adiabatic Process",
        explanation = "For an adiabatic process, T₁ V₁^(γ-1) = T₂ V₂^(γ-1) with γ - 1 = 5/3 - 1 = 2/3. Thus T₂ = 300 × (2/16)^(2/3) = 300 × (1/8)^(2/3) = 300 × (1/4) = 75 K.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q18",
        prompt = "18. Consider a particle performing a circular motion around a circle of radius r, with an angular velocity ω and the particle's projection on the horizontal diameter of the circle (between points Q and R) as shown in the figure below. Which one of the following statements is correct about the motion of the particle and its projection on QR?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The projection of the particle on QR swings between points Q and R with constant speed.",
            "The circular motion of the particle can be taken as a simple harmonic motion.",
            "The projection of the particle on QR demonstrates simple harmonic motion.",
            "The projection of the particle on QR demonstrates motion with constant acceleration.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        diagramId = "e2015_nat_phys_q18_shm",
        topicTag = "Simple Harmonic Motion",
        explanation = "The projection of uniform circular motion onto any diameter obeys x(t) = r cos(ωt), which is simple harmonic motion (with varying speed and restoring acceleration a = -ω²x).",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q19",
        prompt = "19. Air molecules vibrate in a pipe of length L closed at one end but open at the other. If the speed of sound through the pipe is V, which one of the following statements is correct about the resonance effects of vibration of air molecules in the pipe?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The fundamental resonance frequency is V/(4L).",
            "The fundamental wavelength of resonance is equal to 2L.",
            "The resonance frequency of the first harmonics is V/L.",
            "The wavelength of the third harmonic is equal to L.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Standing Waves in Pipes",
        explanation = "For a pipe closed at one end, the fundamental mode has L = λ₁/4 ⇒ λ₁ = 4L and f₁ = V/λ₁ = V/(4L).",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q20",
        prompt = "20. A monochromatic light of wavelength λ passes through double slits separated by a distance d. If the path difference between the lights is p and n being an integer (0, 1, 2, 3, ...), which one of the following would be observed on screen behind the slits?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "constructive interference if p = (n + 1/2)λ.",
            "constructive interference if p = nλ",
            "destructive interference if p = 2nλ",
            "destructive interference if p = 0",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Wave Optics & Interference",
        explanation = "Waves arrive in phase and interfere constructively whenever the path difference p is an integer multiple of wavelength: p = nλ.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q21",
        prompt = "21. Suppose you are standing on a horizontal floor, in a room, with one of your feet and leaning the wall of the room with the other foot. The number of action reaction pair of forces you experience is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1.", "3.", "2.", "4."),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Newton's Third Law",
        explanation = "You interact with three separate bodies: the Earth (gravitational pull pair), the horizontal floor (supporting contact reaction pair), and the wall (contact reaction pair) — 3 action-reaction pairs.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q22",
        prompt = "22. The amount of heat energy required to change a substance from a liquid to a gaseous state is known as",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "specific heat capacity.",
            "quantity of heat.",
            "latent heat of fusion.",
            "latent heat of vaporization.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Calorimetry & Phase Change",
        explanation = "Latent heat of vaporization is the thermal energy absorbed per unit mass to transform a liquid into gas at constant temperature.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q23",
        prompt = "23. Which one of the following is correct about mechanical waves?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The maximum height in a transverse wave is known as the trough of the wave.",
            "The time taken for one complete wave to pass a given point is called the frequency of the wave.",
            "The distance between two identical points on adjacent waves is known as the wavelength of the wave.",
            "The number of complete waves that passes a given point per time is called the period of the wave.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Mechanical Waves",
        explanation = "Wavelength λ is defined as the distance between two consecutive in-phase (identical) points on a wave, such as crest to crest.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q24",
        prompt = "24. A boy in a journey covers his route by travelling 3.0 km east and 4.0 km north. What is the magnitude of his resultant displacement?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("5.0 km", "1.0 km", "7.0 km", "2.7 km"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Vectors & Displacement",
        explanation = "East and north are perpendicular: |r| = √(3.0² + 4.0²) = √25 = 5.0 km.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q25",
        prompt = "25. The graph given below shows the velocity of a man travelling on a motorcycle as a function of time. Which one of the following statements is correct about the velocity-time graph?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The displacement during the time interval from t = 6 s to t = 14 s is equal to the area of region II minus the area of region III.",
            "The displacement during the time interval t = 0 to t = 6 s is equal to the area under the velocity-time graph in the given interval.",
            "The acceleration during the time interval from t = 6 s to t = 10 s is equal to the gradient of the curve in the given interval and is negative.",
            "The acceleration in the first 6 s is equal to the gradient of the curve in the given interval and it is positive.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        diagramId = "e2015_nat_phys_q25_vt",
        topicTag = "Kinematics Graphs",
        explanation = "The area under a velocity-time graph over a time interval equals the displacement during that interval. Since regions II and III are both positive velocity, total displacement from 6–14 s adds their areas.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q26",
        prompt = "26. A car of mass 1.50×10³ kg collides with a wall and rebounds. The initial and final velocities of the car are vᵢ = -15.0 m/s and v_f = 2.60 m/s, respectively. If the collision lasts for 0.15 s, what is the magnitude of the average force exerted on the car?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2.60 × 10⁴ N", "3.96 × 10³ N", "2.64 × 10⁴ N", "1.76 × 10⁵ N"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Impulse & Momentum",
        explanation = "F_avg = m(v_f - vᵢ)/Δt = 1500 × (2.60 - (-15.0)) / 0.15 = 1500 × 17.6 / 0.15 = 1.76 × 10⁵ N.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q27",
        prompt = "27. Starting from rest, a block of mass 5.0 kg slides 2.5 m down a rough 37° incline. The coefficient of kinetic friction between the block and the incline is μ_k = 0.44. What is the work done by the friction force on block?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("-75.00 J", "-18.92 J", "-44.00 J", "-59.00 J"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Work & Friction",
        explanation = "Using g = 10 m/s² and cos 37° = 0.8: N = mg cos 37° = 5(10)(0.8) = 40 N. Friction f_k = 0.44 × 40 = 17.6 N. W_f = -f_k d = -17.6 × 2.5 = -44.00 J.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q28",
        prompt = "28. An inclined plane is 20 m long and is inclined at an angle of 15° to the horizontal. If the effort required to push a block of weight 3,000 N up the slope is 900 N, what is the efficiency of the inclined plane?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("100 %", "86.7 %", "25.9 %", "30.0 %"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Simple Machines",
        explanation = "Efficiency η = (W · L sin 15°) / (F_effort · L) = (3000 × 0.26) / 900 = 780/900 ≈ 86.7%.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q29",
        prompt = "29. A wooden block of volume 5.00 × 10⁻⁴ m³ floats partially submerged in water, and a small steel object of mass m is placed on top of the block. When m = 0.25 kg, the system is in equilibrium and the top of the wooden block is at the level of the water. What is the density of the wood?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("1000 kg·m⁻³", "1500 kg·m⁻³", "500 kg·m⁻³", "800 kg·m⁻³"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Archimedes' Principle & Density",
        explanation = "Displaced water mass = ρ_w V = 1000 × 5.00×10⁻⁴ = 0.50 kg. Thus m_wood = 0.50 - 0.25 = 0.25 kg, and ρ_wood = 0.25 / (5.00×10⁻⁴) = 500 kg/m³.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q30",
        prompt = "30. A bimetallic strip made up of iron and brass bonded together is used in a thermostat. The coefficient of linear expansions for iron and brass are 1.1 × 10⁻⁵/K and 1.9 × 10⁻⁵/K, respectively. Which one of the following phenomena occurs when the temperature changes?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "When the temperature decreases, the brass section of the bimetallic strip contracts slowly than the iron and the strip bends towards the brass section.",
            "When the temperature increases, the iron section of the bimetallic strip expands faster than the brass and the strip bends towards the brass section.",
            "When the temperature increases, the brass section of the bimetallic strip expands faster than the iron and the strip bends towards the iron section.",
            "When the temperature decreases, the iron section of the bimetallic strip contracts faster than the brass and the strip bends towards the iron section.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Thermal Expansion",
        explanation = "Because brass has a larger linear expansion coefficient than iron, when heated brass becomes longer than iron and curves around the outside, bending the strip toward the iron side.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q31",
        prompt = "31. Which one of the following statements does NOT describe coherent light or interference of coherent light?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Two waves which maintain constant phase relationship can produce sustained interference.",
            "Sustainable interference pattern can be formed by two waves with variable phase difference.",
            "In order for two waves to be coherent, they must be the same type of wave.",
            "Coherent light waves have the same frequency and wavelength.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Coherence & Interference",
        explanation = "Sustained interference requires coherent sources with a constant (not variable) phase difference and the same frequency.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q32",
        prompt = "32. Kirchhoff's junction rule is a consequence of conservation of",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("momentum.", "mass.", "charge.", "electrical energy."),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Kirchhoff's Laws",
        explanation = "The sum of currents entering a circuit junction equals the sum leaving because electric charge cannot accumulate at a node (conservation of charge).",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q33",
        prompt = "33. Which one of the following statements describes the photoelectric effect interaction of radiation with matter?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "When radiation of certain frequency f interacts with atoms of a material, electrons will be emitted with energies proportional to the radiation energy.",
            "Any value of energy of photons (radiations) is capable of producing photoelectrons from a metal.",
            "In photoelectric effect, the photoelectron energy is directly proportional to the wavelength of incident radiation.",
            "The intensity of radiation incident on a material can affect the energy of photoelectrons emitted from the metal surface.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Photoelectric Effect",
        explanation = "In the photoelectric effect, photons above threshold frequency eject electrons whose kinetic energy depends linearly on the radiation frequency/photon energy, not on intensity or directly on wavelength.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q34",
        prompt = "34. A positive point charge of 2 μC is placed on the x-axis at the origin and a positive charge of 6 μC and a negative point charge of -4 μC are placed, respectively at x = -3 cm and x = +3 cm on the x-axis. What is the net electric force on the 2 μC charge?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "200 N toward the negative x-axis",
            "200 N toward the positive x-axis",
            "40 N toward the positive x-axis",
            "40 N toward the negative x-axis",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Coulomb's Law",
        explanation = "The +6 μC charge at -3 cm repels +2 μC in the +x direction (F₁ = 9×10⁹·12×10⁻¹²/0.03² = 120 N). The -4 μC charge at +3 cm attracts +2 μC also in the +x direction (F₂ = 9×10⁹·8×10⁻¹²/0.03² = 80 N). F_net = 200 N toward +x.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q35",
        prompt = "35. Consider a point charge Q in an electrostatic field and a point mass m in a gravitational field. Which one of the following statements is correct about the potential energy of the objects?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The electric potential decreases as a positive charge moves opposite to the electric field while the gravitational potential of the mass increases when it moves along the gravitational field.",
            "The potential energy of the point charge and that of the point mass changes as they move over equipotential surfaces in their respective fields.",
            "The potential energies at distance r from the field sources for both Q and m vary inversely with r².",
            "The gravitational force on mass m is in the same direction of gravitational field while electric force on Q in the same or opposite directions of electric field depending the sign of the charge.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Fields & Potential Energy",
        explanation = "Mass is always positive so gravitational force is always along g; electric charge can be + or -, so F_e = qE points along E for +Q and opposite E for -Q.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q36",
        prompt = "36. Four resistors are connected to a voltage source as shown in the circuit diagram shown below. What are the current through the 3 Ω resistor and the voltage drop across the 4 Ω resistor, respectively?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2/3 A and 4 V", "2 A and 3/4 V", "4/3 A and 8 V", "3/4 A and 8 V"),
        correctOptionIndex = 2, // C
        marks = 1,
        diagramId = "e2015_nat_phys_q36_circuit",
        topicTag = "DC Circuits",
        explanation = "The parallel 3 Ω || 6 Ω pair equals 2 Ω. Total resistance R_eq = 2 + 1 + 4 = 7 Ω, so total current I = 14 V / 7 Ω = 2 A. Current through 3 Ω = 2 × (6/9) = 4/3 A, and voltage across 4 Ω = 2 A × 4 Ω = 8 V.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q37",
        prompt = "37. An electron moving with a speed of 2.2×10⁷ m/s east enters in the region of magnetic field strength of 5×10⁻⁴ T directed north. What is the magnetic force experienced by the electron?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "1.76×10⁻¹⁵ N, perpendicular to north and east directions",
            "8×10⁻¹⁵ N, perpendicular to north and east directions.",
            "3.64×10⁻³⁰ N, towards east direction",
            "1.76×10⁻¹⁵ N towards north direction",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Lorentz Magnetic Force",
        explanation = "F = |q| v B sin 90° = (1.6×10⁻¹⁹)(2.2×10⁷)(5×10⁻⁴) = 1.76×10⁻¹⁵ N, oriented perpendicular to both v (east) and B (north).",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q38",
        prompt = "38. A magnetic field intensity of 4×10⁻⁴ T crosses a coil having face area 100 cm² and 5×10⁴ turns perpendicular to the face of the coil. If the magnetic flux in the coil set to zero within 2 ms. What is the magnitude of the induced emf in the coil?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("4×10⁻¹ V", "100 V", "10 V", "2×10⁻⁵ V"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Faraday's Law of Induction",
        explanation = "A = 100 cm² = 10⁻² m², Δt = 2×10⁻³ s. |ε| = N B A / Δt = (5×10⁴)(4×10⁻⁴)(10⁻²) / (2×10⁻³) = 0.2 / 0.002 = 100 V.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q39",
        prompt = "39. In a simple a.c circuit, an inductor of 4 μH and a capacitor of 9 pF are connected in series to each other and the combination is connected to an a.c source. What is the angular frequency at resonance of the circuit?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3.8×10⁸ rad/s", "2.7×10⁵ rad/s", "3.6×10⁷ rad/s", "1.67×10⁸ rad/s"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "AC Resonance",
        explanation = "ω₀ = 1/√(LC) = 1/√(4×10⁻⁶ × 9×10⁻¹²) = 1/(6×10⁻⁹) ≈ 1.67×10⁸ rad/s.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q40",
        prompt = "40. Electrons in a Sodium atom emit radiation when they move from a higher energy level of -0.81 eV to a lower energy level of -2.21 eV. What is the frequency of radiation emitted in the process?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("3.38×10¹⁴ Hz", "1.40×10¹⁵ Hz", "8.10×10¹⁵ Hz", "2.21×10¹⁴ Hz"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Atomic Spectra",
        explanation = "ΔE = (-0.81) - (-2.21) = 1.40 eV = 2.24×10⁻¹⁹ J. f = ΔE/h = 2.24×10⁻¹⁹ / 6.626×10⁻³⁴ ≈ 3.38×10¹⁴ Hz.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q41",
        prompt = "41. Which one of the following statements is NOT correct about power of a lens?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The power of a lens decreases as the focal length of the lens increases.",
            "The larger the focal length of the lens the greater is the power of the lens.",
            "The power of a lens is the measure of the strength of the lens.",
            "Optician gives the name diopters for the unit of power of a lens.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Lenses & Optical Power",
        explanation = "Lens power P = 1/f (in meters) is inversely proportional to focal length f, so a larger focal length yields a smaller power.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q42",
        prompt = "42. Which one of the following groups of physical quantities contains only vectors?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "Work, Electric field, Displacement and Force",
            "Acceleration, Speed, Force and Electric field",
            "Momentum, Energy, Magnetic field and Force",
            "Displacement, Velocity, Magnetic field and Momentum",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Scalars vs Vectors",
        explanation = "Displacement, velocity, magnetic field, and momentum all have both magnitude and direction. Work, speed, and energy are scalars.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q43",
        prompt = "43. Which rule about the number of significant figures is correct? Zeros in the number",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "450.0 are significant figures.",
            "0.0023 are significant figures.",
            "1.1000 are not significant figures.",
            "2.70018 are not significant figures.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Significant Figures",
        explanation = "In 450.0, all trailing zeros at or after a decimal point are significant (4 significant figures). Leading zeros in 0.0023 are placeholders only.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q44",
        prompt = "44. Given two vectors v₁ = 10 units along the positive y-axis and v₂ = 6 units at an angle of 37° above the positive x-axis. What is the scalar product of the vectors in square of units?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("45", "36", "48", "60"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Dot Product",
        explanation = "The angle between +y (90°) and 37° above +x is θ = 90° - 37° = 53°. v₁ · v₂ = 10 × 6 × cos 53° = 60 × 0.6 = 36.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q45",
        prompt = "45. An airplane takes-off at airport A and travels 500 km due east within one hour and then turning to south it flies for 20 minutes to land on airport B which is 100 km away from the turning point. The magnitude of average velocity of the plane during its flight between the two airports is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("75√24 km/h.", "100√34 km/h.", "450 km/h.", "75√26 km/h."),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Average Velocity",
        explanation = "Net displacement = √(500² + 100²) = 100√26 km. Total time = 1 h + 1/3 h = 4/3 h. Average velocity = (100√26) / (4/3) = 75√26 km/h.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q46",
        prompt = "46. A bullet is fired with an initial speed v at an angle θ with the horizontal. It takes a time T to reach its maximum vertical displacement h_max. It hits the target point a distance R away and exactly in the horizontal level to the point where it was fired. Which one of the following statements is NOT correct about the motion of the bullet?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "The bullet hits the target at a time 2T after it was fired.",
            "h_max is directly proportional to the initial speed v.",
            "R will be maximum if cos θ = √2/2.",
            "θ should be different from 90° to hit the target at a distance R.",
        ),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Projectile Motion",
        explanation = "Maximum height h_max = (v² sin²θ)/(2g) is proportional to v², NOT directly proportional to v.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q47",
        prompt = "47. A man pushes a 25.0 kg object by 250 N force along an inclined plane inclined at an angle of 37° to the horizontal. If the object moves with constant speed, the friction force exerted on the block is",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "250.0 N, up the inclined plane.",
            "100.0 N, up the inclined plane.",
            "100.0 N, down the inclined plane.",
            "250.0 N, down the inclined plane.",
        ),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Dynamics on Inclined Planes",
        explanation = "Gravity component down the slope is mg sin 37° = 25(10)(0.6) = 150 N. Since pushing up with 250 N gives constant speed (a = 0), friction opposes upward motion with f = 250 - 150 = 100.0 N down the plane.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q48",
        prompt = "48. The following three collisions occur in different systems:\nI. A billiard ball A collides with an identical ball B and comes to rest after collision, while ball B moves with the same velocity as ball A was moving before.\nII. A bullet moving with speed v hits a suspended mass and is embedded in it and the combination moves with common velocity.\nIII. Two cars moving in opposite direction become at rest after collision.\nWhich of the following statements is correct about these collisions?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "II and III are inelastic collisions.",
            "I and II are elastic collisions.",
            "I, II and III are inelastic collisions.",
            "I and III are elastic collisions.",
        ),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Collisions & Kinetic Energy",
        explanation = "In (I), kinetic energy is completely conserved (elastic). In (II) and (III), objects stick together or lose all kinetic energy (inelastic).",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q49",
        prompt = "49. An object of mass M is attached to a spring of spring constant K, as shown in the figure below. If the mass is pulled to a point P, which is at distance A from equilibrium position O, and released, which one of the following statements is correct about energy of the system? (assume the surface is frictionless)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf(
            "At point O, the system has both kinetic and potential energy.",
            "At point P, the system has both kinetic energy and potential energy.",
            "At point P, the mass attains its maximum velocity.",
            "At point Q the system has both kinetic energy and potential energy.",
        ),
        correctOptionIndex = 3, // D
        marks = 1,
        diagramId = "e2015_nat_phys_q49_spring",
        topicTag = "Elastic Potential & Mechanical Energy",
        explanation = "At equilibrium O, PE = 0 (all KE). At turning point P (x = A), KE = 0 (all PE). At intermediate point Q (0 < x < A), the system possesses both kinetic and elastic potential energy.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q50",
        prompt = "50. A force F⃗ = (î - 3 k̂) N acts on a wooden bar and drags the bar through a displacement of r⃗ = 4 î m. What is the torque due to the force in N·m?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("4î + 12ĵ", "-12ĵ", "12ĵ", "12k̂"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Torque & Cross Product",
        explanation = "τ⃗ = r⃗ × F⃗ = (4î) × (î - 3k̂) = 4(î × î) - 12(î × k̂) = 0 - 12(-ĵ) = 12ĵ N·m.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q51",
        prompt = "51. A projectile is fired horizontally with an initial speed of 30 m/s from a building 45 m high. How long does it take to hit the ground? (g = 10 m/s²)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2.0 s", "3.0 s", "4.5 s", "6.0 s"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Horizontal Projectile",
        explanation = "Vertical motion: h = ½gt² ⇒ 45 = ½(10)t² ⇒ t² = 9 ⇒ t = 3.0 s.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q52",
        prompt = "52. A solid disk of mass 2 kg and radius 0.5 m rotates about its central axis with an angular speed of 10 rad/s. What is its rotational kinetic energy?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("25 J", "50 J", "100 J", "12.5 J"),
        correctOptionIndex = 3, // D
        marks = 1,
        topicTag = "Rotational Kinetic Energy",
        explanation = "Moment of inertia of disk I = ½ M r² = ½(2)(0.5)² = 0.25 kg·m². Rotational KE = ½ I ω² = ½(0.25)(10)² = 12.5 J.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q53",
        prompt = "53. What is the escape velocity of an object from the surface of Earth? (M_E = 6 × 10²⁴ kg, R_E = 6400 km, G = 6.67 × 10⁻¹¹ N·m²/kg²)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("7.9 km/s", "11.2 km/s", "3.0 km/s", "24.5 km/s"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Gravitation & Escape Velocity",
        explanation = "Escape velocity v_esc = √(2GM_E / R_E) ≈ 11.2 km/s.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q54",
        prompt = "54. A simple pendulum has a period of 2.0 s on Earth. If it is taken to the Moon where gravitational acceleration is 1/6th of Earth's, what is its new period?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("2.0 s", "4.9 s", "12.0 s", "0.82 s"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Simple Pendulum",
        explanation = "T = 2π√(L/g). Since T ∝ 1/√g, when g is reduced by factor 6, period increases by factor √6 ≈ 2.45, giving T_moon = 2.0 × 2.45 ≈ 4.9 s.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q55",
        prompt = "55. The sound intensity level of a busy street is 80 dB. What is the sound intensity in W/m²? (I₀ = 10⁻¹² W/m²)",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("10⁻⁴ W/m²", "10⁻⁶ W/m²", "10⁻⁸ W/m²", "10⁻¹⁰ W/m²"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Sound Intensity Level",
        explanation = "β = 10 log(I / I₀) ⇒ 80 = 10 log(I / 10⁻¹²) ⇒ 8 = log(I / 10⁻¹²) ⇒ I = 10⁸ × 10⁻¹² = 10⁻⁴ W/m².",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q56",
        prompt = "56. A straight wire of length 0.5 m carrying 4 A current is placed perpendicular to a uniform magnetic field of 0.2 T. What is the magnetic force on the wire?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("0.4 N", "0.8 N", "4.0 N", "0.2 N"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "Magnetic Force on Conductor",
        explanation = "F = I L B sin θ = 4 A × 0.5 m × 0.2 T × sin(90°) = 0.4 N.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q57",
        prompt = "57. A step-down transformer has 1000 turns in its primary coil and 50 turns in its secondary coil. If 220 V AC is applied to primary, what is the secondary output voltage?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("4400 V", "220 V", "11 V", "55 V"),
        correctOptionIndex = 2, // C
        marks = 1,
        topicTag = "Transformers",
        explanation = "V_s = V_p (N_s / N_p) = 220 V × (50 / 1000) = 11 V.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q58",
        prompt = "58. Which of the following semiconductor devices is specifically designed to operate in reverse breakdown region for voltage regulation?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("Photodiode", "Zener diode", "Light emitting diode", "Transistor"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Zener Diodes",
        explanation = "A Zener diode is heavily doped to exhibit a stable, sharp reverse breakdown voltage, making it ideal for voltage regulation.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q59",
        prompt = "59. The binding energy per nucleon reaches a maximum value of approximately 8.8 MeV for nuclei with mass number around",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("A = 4 (Helium)", "A = 56 (Iron)", "A = 235 (Uranium)", "A = 1 (Hydrogen)"),
        correctOptionIndex = 1, // B
        marks = 1,
        topicTag = "Nuclear Physics & Binding Energy",
        explanation = "Iron-56 (A = 56) has the highest binding energy per nucleon (~8.8 MeV/nucleon), making it the most stable nuclide.",
    ),
    ExamQuestion(
        id = "ee2015_nat_phys_q60",
        prompt = "60. According to de Broglie's hypothesis, what is the wavelength associated with an electron of mass m moving with velocity v?",
        format = QuestionFormat.MULTIPLE_CHOICE,
        options = listOf("λ = h / (mv)", "λ = mv / h", "λ = h mv", "λ = h / v"),
        correctOptionIndex = 0, // A
        marks = 1,
        topicTag = "De Broglie Wavelength",
        explanation = "De Broglie matter wavelength is given by λ = h / p = h / (mv).",
    ),
)
